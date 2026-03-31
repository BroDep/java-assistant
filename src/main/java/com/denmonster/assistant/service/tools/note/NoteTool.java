package com.denmonster.assistant.service.tools.note;

import dev.langchain4j.agent.tool.Tool;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class NoteTool {

    private final NoteRepository noteRepository;

    @Tool("Saves a new note or memo for the user. Use this when the user asks to remember something.")
    @Transactional
    public String saveNote(String content) {
        Note note = new Note(content);
        noteRepository.save(note);
        return "Note saved successfully with ID: " + note.getId();
    }

    @Tool("Searches for existing notes containing specific keywords.")
    public String searchNotes(String keyword) {
        List<Note> notes = noteRepository.findByContentContainingIgnoreCase(keyword);
        if (notes.isEmpty()) {
            return "No notes found matching '" + keyword + "'";
        }
        return notes.stream()
                .map(n -> "[" + n.getCreatedAt().toLocalDate() + "] " + n.getContent())
                .collect(Collectors.joining("\n"));
    }

    @Tool("Lists the most recent notes created by the user.")
    public String listRecentNotes() {
        List<Note> notes = noteRepository.findTop10ByOrderByCreatedAtDesc();
        if (notes.isEmpty()) {
            return "You have no notes yet.";
        }
        return notes.stream()
                .map(n -> "[" + n.getCreatedAt().toLocalDate() + "] " + n.getContent())
                .collect(Collectors.joining("\n"));
    }
}
