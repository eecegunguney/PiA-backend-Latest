package com.pia.inventory.repository;

import com.pia.inventory.entity.SalesChannel;
import com.pia.inventory.enums.ChannelType;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

@Repository
public interface SalesChannelRepository extends JpaRepository<SalesChannel, Long> {

    @Query("SELECT s FROM SalesChannel s WHERE " +
           "(CAST(:search AS string) IS NULL OR " +
           " LOWER(s.channelName) LIKE LOWER(CONCAT('%', CAST(:search AS string), '%')) OR " +
           " LOWER(s.city) LIKE LOWER(CONCAT('%', CAST(:search AS string), '%')) OR " +
           " LOWER(s.district) LIKE LOWER(CONCAT('%', CAST(:search AS string), '%'))) AND " +
           "(:channelType IS NULL OR s.channelType = :channelType)")
    List<SalesChannel> searchAndFilter(
            @Param("search") String search,
            @Param("channelType") ChannelType channelType);
}
