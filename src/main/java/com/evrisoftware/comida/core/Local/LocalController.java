package com.evrisoftware.comida.core.Local;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/locales")
@RequiredArgsConstructor
public class LocalController {

    private final LocalService localService;

    @GetMapping
    public List<Local> getAll() {
        return localService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Local> getById(@PathVariable Long id) {
        return ResponseEntity.ok(localService.findById(id));
    }

    @PostMapping
    public Local create(@RequestBody Local local) {
        return localService.save(local);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Local> update(@PathVariable Long id, @RequestBody Local local) {
        return ResponseEntity.ok(localService.update(id, local));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        localService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
