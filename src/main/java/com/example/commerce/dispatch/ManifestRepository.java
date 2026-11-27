package com.example.commerce.dispatch;

import java.util.List;
import java.util.Optional;

public interface ManifestRepository {

    void save(DispatchManifest manifest);

    Optional<DispatchManifest> find(String id);

    List<DispatchManifest> findByWarehouse(String warehouseCode);
}
