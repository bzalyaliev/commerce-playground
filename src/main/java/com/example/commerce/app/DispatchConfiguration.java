package com.example.commerce.app;

import com.example.commerce.dispatch.CarrierRouting;
import com.example.commerce.dispatch.DispatchPlanner;
import com.example.commerce.dispatch.DispatchService;
import com.example.commerce.dispatch.InMemoryManifestRepository;
import com.example.commerce.dispatch.ParcelPacker;
import com.example.commerce.dispatch.Warehouse;
import com.example.commerce.dispatch.WarehouseDirectory;
import com.example.commerce.dispatch.ZonalDispatchAudit;
import com.example.commerce.order.OrderRepository;
import java.util.List;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DispatchConfiguration {

    @Bean
    DispatchService dispatchService(OrderRepository orders) {
        var warehouses = new WarehouseDirectory(List.of(
                new Warehouse("EAST", "US", 20_000),
                new Warehouse("NORTH", "CA", 15_000)));
        var planner = new DispatchPlanner(orders, warehouses, new ParcelPacker(), new CarrierRouting());
        return new DispatchService(planner, new InMemoryManifestRepository(), new ZonalDispatchAudit("NA"));
    }
}
