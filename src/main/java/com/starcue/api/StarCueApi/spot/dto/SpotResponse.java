package com.starcue.api.StarCueApi.spot.dto;

import com.starcue.api.StarCueApi.spot.domain.Spot;
import java.math.BigDecimal;
import java.time.Instant;

public class SpotResponse {

    private final Long id;
    private final String name;
    private final String region;
    private final String address;
    private final BigDecimal latitude;
    private final BigDecimal longitude;
    private final Integer bortleScale;
    private final Boolean parkingAvailable;
    private final Boolean carCampingAvailable;
    private final String memo;
    private final Instant createdAt;
    private final Instant updatedAt;

    public SpotResponse(
            Long id,
            String name,
            String region,
            String address,
            BigDecimal latitude,
            BigDecimal longitude,
            Integer bortleScale,
            Boolean parkingAvailable,
            Boolean carCampingAvailable,
            String memo,
            Instant createdAt,
            Instant updatedAt
    ) {
        this.id = id;
        this.name = name;
        this.region = region;
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;
        this.bortleScale = bortleScale;
        this.parkingAvailable = parkingAvailable;
        this.carCampingAvailable = carCampingAvailable;
        this.memo = memo;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static SpotResponse from(Spot spot) {
        return new SpotResponse(
                spot.getId(),
                spot.getName(),
                spot.getRegion(),
                spot.getAddress(),
                spot.getLatitude(),
                spot.getLongitude(),
                spot.getBortleScale(),
                spot.getParkingAvailable(),
                spot.getCarCampingAvailable(),
                spot.getMemo(),
                spot.getCreatedAt(),
                spot.getUpdatedAt()
        );
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getRegion() { return region; }
    public String getAddress() { return address; }
    public BigDecimal getLatitude() { return latitude; }
    public BigDecimal getLongitude() { return longitude; }
    public Integer getBortleScale() { return bortleScale; }
    public Boolean getParkingAvailable() { return parkingAvailable; }
    public Boolean getCarCampingAvailable() { return carCampingAvailable; }
    public String getMemo() { return memo; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
}