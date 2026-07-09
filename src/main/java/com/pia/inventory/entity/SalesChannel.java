package com.pia.inventory.entity;

import com.pia.inventory.enums.ChannelType;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "sales_channel")
@Getter
@Setter
@NoArgsConstructor
public class SalesChannel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sales_channel_id")
    private Long salesChannelId;

    @Column(name = "channel_name", nullable = false, unique = true, length = 150)
    @NotBlank(message = "Channel name cannot be blank")
    @Size(min = 2, max = 150, message = "Channel name must be between 2 and 150 characters")
    private String channelName;

    @Enumerated(EnumType.STRING)
    @Column(name = "channel_type", nullable = false, length = 30)
    @NotNull(message = "Channel type must be selected")
    private ChannelType channelType;

    @Column(name = "city", length = 100)
    @Size(max = 100, message = "City name cannot exceed 100 characters")
    private String city;

    @Column(name = "district", length = 100)
    @Size(max = 100, message = "District name cannot exceed 100 characters")
    private String district;
}
