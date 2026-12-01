package com.example.kadaiapi.controller;

import com.example.kadaiapi.entity.Memo;
import com.example.kadaiapi.mapper.MemoMapper;
import com.example.kadaiapi.mapper.UserMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/memos")
@RequiredArgsConstructor
public class MemoApiController {

    private final MemoMapper memoMapper;
    private final UserMapper userMapper;

    private Long currentUserId(Principal principal) {
        return userMapper.findByUsername(principal.getName()).getId();
    }

    @GetMapping
    public List<Memo> list(Principal principal) {
        return memoMapper.findByUserId(currentUserId(principal));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Memo> get(@PathVariable Long id, Principal principal) {
        Memo memo = memoMapper.findByIdAndUserId(id, currentUserId(principal));
        return memo == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(memo);
    }

    @PostMapping
    public ResponseEntity<Memo> create(@Valid @RequestBody Memo memo, Principal principal) {
        memo.setUserId(currentUserId(principal));
        memoMapper.insert(memo);
        return ResponseEntity.status(HttpStatus.CREATED).body(memo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Memo> update(@PathVariable Long id, @Valid @RequestBody Memo memo, Principal principal) {
        memo.setId(id);
        memo.setUserId(currentUserId(principal));
        return memoMapper.update(memo) == 0 ? ResponseEntity.notFound().build() : ResponseEntity.ok(memo);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id, Principal principal) {
        return memoMapper.delete(id, currentUserId(principal)) == 0
                ? ResponseEntity.notFound().build()
                : ResponseEntity.noContent().build();
    }
}
