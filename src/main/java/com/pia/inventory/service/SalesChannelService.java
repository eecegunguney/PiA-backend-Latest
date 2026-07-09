package com.pia.inventory.service;

import com.pia.inventory.dto.request.SalesChannelRequest;
import com.pia.inventory.dto.response.SalesChannelResponse;
import com.pia.inventory.entity.SalesChannel;
import com.pia.inventory.exception.ResourceNotFoundException;
import com.pia.inventory.repository.SalesChannelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SalesChannelService {

    private final SalesChannelRepository salesChannelRepository;

    public SalesChannelService(SalesChannelRepository salesChannelRepository) {
        this.salesChannelRepository = salesChannelRepository;
    }

    public List<SalesChannelResponse> getAll() {
        return getAll(null, null);
    }

    public List<SalesChannelResponse> getAll(String search, com.pia.inventory.enums.ChannelType channelType) {
        String searchParam = (search == null || search.trim().isEmpty()) ? null : search.trim();
        return salesChannelRepository.searchAndFilter(searchParam, channelType)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public SalesChannelResponse getById(Long salesChannelId) {
        return toResponse(findEntity(salesChannelId));
    }

    public SalesChannelResponse create(SalesChannelRequest request) {
        SalesChannel salesChannel = new SalesChannel();
        applyRequest(salesChannel, request);
        return toResponse(salesChannelRepository.save(salesChannel));
    }

    public SalesChannelResponse update(Long salesChannelId, SalesChannelRequest request) {
        SalesChannel salesChannel = findEntity(salesChannelId);
        applyRequest(salesChannel, request);
        return toResponse(salesChannelRepository.save(salesChannel));
    }

    public void delete(Long salesChannelId) {
        salesChannelRepository.delete(findEntity(salesChannelId));
    }

    private SalesChannel findEntity(Long salesChannelId) {
        return salesChannelRepository.findById(salesChannelId)
                .orElseThrow(() -> new ResourceNotFoundException("Satış kanalı bulunamadı: " + salesChannelId));
    }

    private void applyRequest(SalesChannel salesChannel, SalesChannelRequest request) {
        salesChannel.setChannelName(request.channelName());
        salesChannel.setChannelType(request.channelType());
        salesChannel.setCity(request.city());
        salesChannel.setDistrict(request.district());
    }

    private SalesChannelResponse toResponse(SalesChannel entity) {
        return new SalesChannelResponse(
                entity.getSalesChannelId(),
                entity.getChannelName(),
                entity.getChannelType(),
                entity.getCity(),
                entity.getDistrict()
        );
    }
}
