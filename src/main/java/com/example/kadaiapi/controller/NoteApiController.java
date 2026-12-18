package com.example.kadaiapi.controller;

import com.example.kadaiapi.dto.Note;
import com.example.kadaiapi.dto.SampleMessage;
import com.example.kadaiapi.mapper.NoteMapper;
import com.example.kadaiapi.mapper.UserMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class NoteApiController {

    private final NoteMapper noteMapper;
    private final UserMapper userMapper;

    private Long currentUserId(Principal principal) {
        return userMapper.findByUsername(principal.getName()).getUserId();
    }

    @GetMapping("/api/notes")
    public List<Note> list(Principal principal) {
        return noteMapper.findByUserId(currentUserId(principal));
    }

    @GetMapping("/api/notes/{id}")
    public ResponseEntity<Note> get(
            @PathVariable Long id,
            Principal principal) {

        Note note = noteMapper.findByIdAndUserId(
                id, currentUserId(principal));

        return note == null
                ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(note);
    }

    @PostMapping("/api/notes")
    public ResponseEntity<Note> create(
            @Valid @RequestBody Note note,
            Principal principal) {

        note.setUserId(currentUserId(principal));
        noteMapper.insert(note);

        return ResponseEntity.status(HttpStatus.CREATED).body(note);
    }

    @PutMapping("/api/notes/{id}")
    public ResponseEntity<Note> update(
            @PathVariable Long id,
            @Valid @RequestBody Note note,
            Principal principal) {

        note.setId(id);
        note.setUserId(currentUserId(principal));

        return noteMapper.update(note) == 0
                ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(note);
    }

    @DeleteMapping("/api/notes/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id,
            Principal principal) {

        return noteMapper.delete(id, currentUserId(principal)) == 0
                ? ResponseEntity.notFound().build()
                : ResponseEntity.noContent().build();
    }

    @GetMapping("/sample")
    public String sample() {
        return "Hello, Spring Boot API!";
    }

    @GetMapping("/sample/api")
    public ResponseEntity<SampleMessage> sampleApi() {

        SampleMessage sampleMessage = new SampleMessage();
        sampleMessage.setId(100);
        sampleMessage.setMessage("Hello, Spring API");

        return new ResponseEntity<>(sampleMessage, HttpStatus.OK);
    }
}
