package com.notesapp.notes_backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.notesapp.notes_backend.model.Note;
import com.notesapp.notes_backend.repository.NoteRepository;

import java.time.LocalDateTime;
import java.util.List;



import com.notesapp.notes_backend.model.User;  // Add this impor

// ...rest of the file remains the same...

@Service
public class NoteService {
    
    @Autowired
    private NoteRepository noteRepository;
    
    @Autowired
    private UserService userService;
    
    public List<Note> getAllNotes() {
        // For demo, get all notes - we'll filter by user later
        return noteRepository.findAll();
    }
    
    public Note createNote(String title, String content, Boolean isPublic) {
        User defaultUser = userService.getOrCreateDefaultUser();
        Note note = new Note(title, content, isPublic);
        note.setUser(defaultUser);
        note.setCreatedAt(LocalDateTime.now());
        note.setUpdatedAt(LocalDateTime.now());
        return noteRepository.save(note);
    }
    
    public Note getNoteById(Long id) {
        return noteRepository.findById(id).orElse(null);
    }
    
    public Note updateNote(Long id, String title, String content, Boolean isPublic) {
        Note note = noteRepository.findById(id).orElse(null);
        if (note != null) {
            note.setTitle(title);
            note.setContent(content);
            note.setIsPublic(isPublic);
            note.setUpdatedAt(LocalDateTime.now());
            return noteRepository.save(note);
        }
        return null;
    }
    
    public boolean deleteNote(Long id) {
        if (noteRepository.existsById(id)) {
            noteRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    public Note getPublicNote(Long id) {
        return noteRepository.findByIdAndIsPublicTrue(id).orElse(null);
    }
}