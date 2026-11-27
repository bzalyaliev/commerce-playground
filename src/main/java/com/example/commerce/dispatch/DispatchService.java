package com.example.commerce.dispatch;

import java.util.List;
import java.util.Optional;

public final class DispatchService {

    private final DispatchPlanner planner;
    private final ManifestRepository repository;
    private final DispatchAudit audit;

    public DispatchService(DispatchPlanner planner, ManifestRepository repository, DispatchAudit audit) {
        this.planner = planner;
        this.repository = repository;
        this.audit = audit;
    }

    public DispatchManifest create(DispatchRequest request) {
        DispatchManifest manifest = planner.plan(request);
        repository.save(manifest);
        audit.manifestCreated(manifest.id(), manifest.parcelCount());
        return manifest;
    }

    public Optional<DispatchManifest> find(String id) {
        return repository.find(id);
    }

    public List<DispatchManifest> list(String warehouseCode) {
        return repository.findByWarehouse(warehouseCode);
    }
}
