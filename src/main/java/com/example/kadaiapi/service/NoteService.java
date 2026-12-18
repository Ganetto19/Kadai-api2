package com.example.kadaiapi.service;

import com.example.kadaiapi.dto.Note;
import com.example.kadaiapi.mapper.NoteMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class NoteService {

    private final NoteMapper noteMapper;

    public NoteService(NoteMapper noteMapper) {
        this.noteMapper = noteMapper;
    }

    public List<Note> findAll() {
        return noteMapper.findAll();
    }


    public Note saveNote(Note note) {
        if (note.getTitle() == null || note.getTitle().isEmpty()) {
            throw new IllegalArgumentException("title is empty");
        }
        if (note.getContent() == null || note.getContent().isEmpty()) {
            throw new IllegalArgumentException("content is empty");
        }

        noteMapper.insert(note);

        return note;
    }

    public Note findById(long id) {
        Note note = noteMapper.findById(id);
        if (note == null) {
            throw new IllegalArgumentException("Note not found: " + id);
        }
        return note;
    }

    public boolean delete(long id) {
        Note note = noteMapper.findById(id);
        if (note == null) {
            throw new IllegalArgumentException("Note not found: " + id);
        }
        noteMapper.delete(id);
        return true;
    }

    @Transactional
    public Note update(Note note, long id) {

        if (note.getTitle() == null || note.getTitle().isEmpty()) {
            throw new IllegalArgumentException("title is empty");
        }

        if (note.getContent() == null || note.getContent().isEmpty()) {
            throw new IllegalArgumentException("content is empty");
        }

        Note targetNote = noteMapper.findById(id);

        if (targetNote == null) {
            throw new IllegalArgumentException("Note not found: " + id);
        }

        note.setId(id);
        note.setCreatedAt(targetNote.getCreatedAt());

        noteMapper.update(note);
        return note;
    }
}
