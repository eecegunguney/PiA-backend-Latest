package com.pia.inventory.controller;

import com.pia.inventory.dto.request.SalesChannelRequest;
import com.pia.inventory.dto.response.SalesChannelResponse;
import com.pia.inventory.service.SalesChannelService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sales-channels")
public class SalesChannelController {

    private final SalesChannelService salesChannelService;

    public SalesChannelController(SalesChannelService salesChannelService) {
        this.salesChannelService = salesChannelService;
    }

    @GetMapping
    public ResponseEntity<List<SalesChannelResponse>> getAll(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) com.pia.inventory.enums.ChannelType channelType) {
        return ResponseEntity.ok(salesChannelService.getAll(search, channelType));
    }

    @GetMapping("/{salesChannelId}")
    public ResponseEntity<SalesChannelResponse> getById(@PathVariable Long salesChannelId) {
        return ResponseEntity.ok(salesChannelService.getById(salesChannelId));
    }

    @PostMapping
    public ResponseEntity<SalesChannelResponse> create(@Valid @RequestBody SalesChannelRequest request) {
        return ResponseEntity.ok(salesChannelService.create(request));
    }

    @PutMapping("/{salesChannelId}")
    public ResponseEntity<SalesChannelResponse> update(@PathVariable Long salesChannelId, @Valid @RequestBody SalesChannelRequest request) {
        return ResponseEntity.ok(salesChannelService.update(salesChannelId, request));
    }

    @DeleteMapping("/{salesChannelId}")
    public ResponseEntity<Void> delete(@PathVariable Long salesChannelId) {
        salesChannelService.delete(salesChannelId);
        return ResponseEntity.noContent().build();
    }
}
