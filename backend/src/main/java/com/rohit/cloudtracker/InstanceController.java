package com.rohit.cloudtracker;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/instances")
public class InstanceController {

    private final InstanceRepository repo;

    public InstanceController(InstanceRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Instance> all() {
        return repo.findAll();
    }

    @PostMapping
    public Instance create(@RequestBody Instance instance) {
        instance.setId(null);
        instance.setStatus("STOPPED");
        return repo.save(instance);
    }

    @PutMapping("/{id}/toggle")
    public ResponseEntity<Instance> toggle(@PathVariable Long id) {
        return repo.findById(id).map(i -> {
            i.setStatus("RUNNING".equals(i.getStatus()) ? "STOPPED" : "RUNNING");
            return ResponseEntity.ok(repo.save(i));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
