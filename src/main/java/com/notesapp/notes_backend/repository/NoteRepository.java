package com.notesapp.notes_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.notesapp.notes_backend.model.Note;

import java.util.List;
import java.util.Optional;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {
    List<Note> findByUser_IdOrderByCreatedAtDesc(Long userId);
    Optional<Note> findByIdAndIsPublicTrue(Long id);
}