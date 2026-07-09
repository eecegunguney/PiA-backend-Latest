package com.pia.inventory.service;

import com.pia.inventory.dto.request.InventoryStockRequest;
import com.pia.inventory.dto.response.InventoryStockItem;
import com.pia.inventory.dto.response.InventoryStockResponse;
import com.pia.inventory.dto.response.SalesChannelStockResponse;
import com.pia.inventory.entity.InventoryStock;
import com.pia.inventory.entity.ProductCatalog;
import com.pia.inventory.entity.SalesChannel;
import com.pia.inventory.exception.ResourceNotFoundException;
import com.pia.inventory.repository.InventoryStockRepository;
import com.pia.inventory.repository.ProductRepository;
import com.pia.inventory.repository.SalesChannelRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class InventoryStockService {

    private final InventoryStockRepository inventoryStockRepository;
    private final ProductRepository productRepository;
    private final SalesChannelRepository salesChannelRepository;

    public InventoryStockService(InventoryStockRepository inventoryStockRepository,
                                  ProductRepository productRepository,
                                  SalesChannelRepository salesChannelRepository) {
        this.inventoryStockRepository = inventoryStockRepository;
        this.productRepository = productRepository;
        this.salesChannelRepository = salesChannelRepository;
    }

    public List<InventoryStockResponse> getAll() {
        return inventoryStockRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public InventoryStockResponse getById(Long stockId) {
        return toResponse(findEntity(stockId));
    }

    public List<InventoryStockResponse> getBySalesChannel(Long salesChannelId) {
        if (!salesChannelRepository.existsById(salesChannelId)) {
            throw new ResourceNotFoundException("Satış kanalı bulunamadı: " + salesChannelId);
        }
        return inventoryStockRepository.findBySalesChannel_SalesChannelId(salesChannelId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<SalesChannelStockResponse> getAllGroupedBySalesChannel() {
        Map<Long, List<InventoryStock>> stocksByChannel = inventoryStockRepository.findAll()
                .stream()
                .collect(Collectors.groupingBy(s -> s.getSalesChannel().getSalesChannelId()));

        return salesChannelRepository.findAll()
                .stream()
                .map(channel -> new SalesChannelStockResponse(
                        channel.getSalesChannelId(),
                        channel.getChannelName(),
                        stocksByChannel.getOrDefault(channel.getSalesChannelId(), List.of())
                                .stream()
                                .map(s -> new InventoryStockItem(
                                        s.getProduct().getProductCode(),
                                        s.getProduct().getProductName(),
                                        s.getCurrentStock(),
                                        s.getMinimumStockLevel(),
                                        s.getMaximumStockLevel()
                                ))
                                .toList()
                ))
                .toList();
    }

    @Transactional
    public InventoryStockResponse create(InventoryStockRequest request) {
        InventoryStock stock = new InventoryStock();
        applyRequest(stock, request);
        return toResponse(inventoryStockRepository.save(stock));
    }

    @Transactional
    public InventoryStockResponse update(Long stockId, InventoryStockRequest request) {
        InventoryStock stock = findEntity(stockId);
        applyRequest(stock, request);
        return toResponse(inventoryStockRepository.save(stock));
    }

    @Transactional
    public void delete(Long stockId) {
        inventoryStockRepository.delete(findEntity(stockId));
    }

    private InventoryStock findEntity(Long stockId) {
        return inventoryStockRepository.findById(stockId)
                .orElseThrow(() -> new ResourceNotFoundException("Stok kaydı bulunamadı: " + stockId));
    }

    private void applyRequest(InventoryStock stock, InventoryStockRequest request) {
        ProductCatalog product = productRepository.findById(request.productCode())
                .orElseThrow(() -> new ResourceNotFoundException("Ürün bulunamadı: " + request.productCode()));
        SalesChannel salesChannel = salesChannelRepository.findById(request.salesChannelId())
                .orElseThrow(() -> new ResourceNotFoundException("Satış kanalı bulunamadı: " + request.salesChannelId()));

        stock.setProduct(product);
        stock.setSalesChannel(salesChannel);
        stock.setCurrentStock(request.currentStock());
        stock.setMinimumStockLevel(request.minimumStockLevel());
        stock.setMaximumStockLevel(request.maximumStockLevel());
        stock.setLastRestockDate(request.lastRestockDate());
    }

    private InventoryStockResponse toResponse(InventoryStock entity) {
        return new InventoryStockResponse(
                entity.getStockId(),
                entity.getProduct().getProductCode(),
                entity.getProduct().getProductName(),
                entity.getSalesChannel().getSalesChannelId(),
                entity.getSalesChannel().getChannelName(),
                entity.getCurrentStock(),
                entity.getMinimumStockLevel(),
                entity.getMaximumStockLevel(),
                entity.getLastRestockDate()
        );
    }
}
