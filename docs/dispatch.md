# Dispatch manifests

A dispatcher plans parcels for a batch of paid orders. Each item is packed within
the warehouse weight limit, with a carrier chosen according to the destination,
weight and requested service. Invalid orders are returned as rejections instead of
preventing the remaining batch from being planned.

The manifest can be persisted in the local store, retrieved by ID or listed by
warehouse. The CSV exporter and carrier summary are available as domain services.
Planning does not mark orders as shipped and does not contact external carriers.

## HTTP API

- `POST /api/dispatch` — create a manifest.
- `GET /api/dispatch/{id}` — fetch a manifest.
- `GET /api/dispatch?warehouseCode=EAST` — list manifests for a warehouse.

Example request:

```json
{
  "warehouseCode": "EAST",
  "dispatchDate": "2026-02-01",
  "orderIds": ["order-1", "order-2"],
  "expedited": false
}
```

The in-memory order store must be seeded with paid orders for a non-empty result.
