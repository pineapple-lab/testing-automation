package com.papa.SPACELOGIK.locations.data;

import com.papa.SPACELOGIK.base.SpacelogikDataGenerator;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder(toBuilder = true)

public class LocationData {
    private static SpacelogikDataGenerator data = new SpacelogikDataGenerator();
    public final String address = "Dallas North Tollway, Dallas, TX, USA";
    private String locationName;
    private String image;
    private String rsf;
    private String atOccupancy;
    private String expirationDate;
    private String occupationDate;
    private String annualIncreases;
    private String discountRate;
    private String constructionQuality;
    private String furnitureQuality;

    public String getImage(){
        return data.image();
    }
    public static LocationData.LocationDataBuilder random(SpacelogikDataGenerator data) {
        return LocationData.builder()
                .locationName(data.companyName()+System.currentTimeMillis())
                .rsf(data.rsf())
                .atOccupancy(data.atOccupancy())
                .annualIncreases(data.number())
                .discountRate(data.number())
                .constructionQuality(data.construction())
                .furnitureQuality(data.furniture())
                .expirationDate(data.expirationDay())
                .occupationDate(data.occupationDay())
                .image(data.image());
    }
}
