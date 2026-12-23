package com.starcue.api.StarCueApi.spot.domain;

import com.starcue.api.StarCueApi.spot.dto.SpotCreateRequest;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "spots")
public class Spot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 50)
    private String region;

    @Column(length = 255)
    private String address;

    @Column(nullable = false, precision = 10, scale = 7)
    private BigDecimal latitude;

    @Column(nullable = false, precision = 10, scale = 7)
    private BigDecimal longitude;

    @Column(name = "bortle_scale", nullable = false, columnDefinition = "TINYINT UNSIGNED")
    private Integer bortleScale;

    @Column(name = "is_parking_available", nullable = false)
    private Boolean parkingAvailable;

    @Column(name = "is_car_camping_available", nullable = false)
    private Boolean carCampingAvailable;

    @Column(columnDefinition = "TEXT")
    private String memo;

    @Column(name = "created_at", nullable = false, insertable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false, insertable = false, updatable = false)
    private Instant updatedAt;

    protected Spot() {
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getRegion() { return region; }
    public String getAddress() { return address; }
    public BigDecimal getLatitude() { return latitude; }
    public Double getLongitudeOrDouble() { return longitude != null ? longitude.doubleValue() : null; }
    public BigDecimal getLongitude() { return longitude; }
    public Integer getBortleScale() { return bortleScale; }
    public Boolean getParkingAvailable() { return parkingAvailable; }
    public Boolean getCarCampingAvailable() { return carCampingAvailable; }
    public String getMemo() { return memo; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }

    public Spot(
            String name,
            String region,
            String address,
            BigDecimal latitude,
            BigDecimal longitude,
            Integer bortleScale,
            Boolean parkingAvailable,
            Boolean carCampingAvailable,
            String memo

    ) {
        this.name = name;
        this.region = region;
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;
        this.bortleScale = bortleScale;
        this.parkingAvailable = parkingAvailable;
        this.carCampingAvailable = carCampingAvailable;
        this.memo = memo;
    }

    public static Spot from(SpotCreateRequest request) {
        return new Spot(
            request.name(),
            request.region(),
            request.address(),
            request.latitude(),
            request.longitude(),
            request.bortleScale(),
            request.parkingAvailable(),
            request.carCampingAvailable(),
            request.memo()
        );
    }

}

