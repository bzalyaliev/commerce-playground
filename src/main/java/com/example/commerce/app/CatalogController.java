package com.example.commerce.app;

import com.example.commerce.catalog.Catalog;
import com.example.commerce.catalog.Product;
import java.util.Comparator;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/catalog")
public final class CatalogController {

    private final Catalog catalog;

    public CatalogController(Catalog catalog) {
        this.catalog = catalog;
    }

    @GetMapping
    public List<Product> list() {
        return catalog.all().stream().sorted(Comparator.comparing(Product::sku)).toList();
    }
}
