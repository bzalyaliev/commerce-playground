package com.example.commerce.app;

import com.example.commerce.dispatch.DispatchManifest;
import com.example.commerce.dispatch.DispatchRequest;
import com.example.commerce.dispatch.DispatchService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dispatch")
public final class DispatchController {

    private final DispatchService service;

    public DispatchController(DispatchService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<DispatchManifest> create(@RequestBody DispatchRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DispatchManifest> find(@PathVariable String id) {
        return ResponseEntity.of(service.find(id));
    }

    @GetMapping
    public List<DispatchManifest> list(@RequestParam String warehouseCode) {
        return service.list(warehouseCode);
    }
}
