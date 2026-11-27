package com.example.commerce.dispatch;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public final class InMemoryManifestRepository implements ManifestRepository {

    private final Map<String, DispatchManifest> manifests = new ConcurrentHashMap<>();

    @Override
    public void save(DispatchManifest manifest) {
        manifests.put(manifest.id(), manifest);
    }

    @Override
    public Optional<DispatchManifest> find(String id) {
        return Optional.ofNullable(manifests.get(id));
    }

    @Override
    public List<DispatchManifest> findByWarehouse(String warehouseCode) {
        return manifests.values().stream()
                .filter(manifest -> manifest.warehouseCode().equals(warehouseCode))
                .sorted(Comparator.comparing(DispatchManifest::dispatchDate).thenComparing(DispatchManifest::id))
                .toList();
    }
}
