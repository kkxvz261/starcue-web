package com.starcue.api.StarCueApi.spot.dto;

import com.starcue.api.StarCueApi.spot.domain.Spot;
import java.math.BigDecimal;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


public record SpotCreateRequest(
       @NotBlank @Size(max = 100) String name,
       @NotBlank @Size(max = 50) String region,
       @Size(max = 255) String address,
       @NotNull @DecimalMin("-90.0") BigDecimal latitude,
       @NotNull @DecimalMin("-180.0") BigDecimal longitude,
       @NotNull @Min(1) @Max(9) Integer bortleScale,
       @NotNull Boolean parkingAvailable,
       @NotNull Boolean carCampingAvailable,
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
