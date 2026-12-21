package com.starcue.api.StarCueApi.spot.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.starcue.api.StarCueApi.spot.domain.Spot;
import java.math.BigDecimal;



public record SpotCreateRequest(
        String name,
        String region,
        String address,
        BigDecimal latitude,
        BigDecimal longitude,
        Integer bortleScale,
        @JsonProperty("is_parking_available") Boolean parkingAvailable,
        @JsonProperty("is_car_camping_available") Boolean carCampingAvailable,
        String memo
) {

    public Spot toEntity() {
        return new Spot(
            name,
            region,
            address,
            latitude,
            longitude,
            bortleScale,
            parkingAvailable,
            carCampingAvailable,
            memo
        );
    }

}
