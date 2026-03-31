package com.denmonster.assistant.service.tools.note;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NoteRepository extends JpaRepository<Note, Long> {
    
    // Простой поиск по частичному совпадению текста (без учета регистра)
    List<Note> findByContentContainingIgnoreCase(String keyword);
    
    // Получить последние N заметок
    List<Note> findTop10ByOrderByCreatedAtDesc();
}
