package com.papa.SPACELOGIK.programs.data;

import com.papa.SPACELOGIK.base.SpacelogikDataGenerator;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder(toBuilder = true)
public class ProgramData {
    private static SpacelogikDataGenerator data = new SpacelogikDataGenerator();
    @Builder.Default
    private String TOAST_TEXT_SUCCESS = "Changes saved successfully";
    private String programName;
    private String roomName;
    private String quantity;

    public static ProgramData.ProgramDataBuilder random(SpacelogikDataGenerator data) {
        return ProgramData.builder()
                .programName(data.companyName()+ System.currentTimeMillis())
                .roomName(data.companyName())
                .quantity(data.number());
    }
}
