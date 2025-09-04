package com.notesapp.notes_backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.notesapp.notes_backend.model.Note;
import com.notesapp.notes_backend.service.NoteService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000", allowedHeaders = "*", methods = {
    RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, 
    RequestMethod.DELETE, RequestMethod.OPTIONS
})
public class NotesController {
    
    @Autowired
    private NoteService noteService;
    
    @GetMapping("/notes")
    public List<Note> getAllNotes() {
        return noteService.getAllNotes();
    }
    
    @PostMapping("/notes")
    public ResponseEntity<Note> createNote(@RequestBody Map<String, Object> request) {
        try {
            String title = (String) request.get("title");
            String content = (String) request.get("content");
            Boolean isPublic = (Boolean) request.getOrDefault("isPublic", false);
            
            Note newNote = noteService.createNote(title, content, isPublic);
            return ResponseEntity.ok(newNote);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/notes/{id}")
    public ResponseEntity<Note> getNoteById(@PathVariable Long id) {
        Note note = noteService.getNoteById(id);
        return note != null ? ResponseEntity.ok(note) : ResponseEntity.notFound().build();
    }
    
    @PutMapping("/notes/{id}")
    public ResponseEntity<Note> updateNote(@PathVariable Long id, @RequestBody Map<String, Object> request) {
        String title = (String) request.get("title");
        String content = (String) request.get("content");
        Boolean isPublic = (Boolean) request.getOrDefault("isPublic", false);
        
        Note updated = noteService.updateNote(id, title, content, isPublic);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/notes/{id}")
    public ResponseEntity<Map<String, Object>> deleteNote(@PathVariable Long id) {
        boolean deleted = noteService.deleteNote(id);
        if (deleted) {
            return ResponseEntity.ok(Map.of("success", true, "message", "Note deleted successfully"));
        }
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping("/share/{id}")
    public ResponseEntity<Note> getPublicNote(@PathVariable Long id) {
        Note note = noteService.getPublicNote(id);
        return note != null ? ResponseEntity.ok(note) : ResponseEntity.notFound().build();
    }
}