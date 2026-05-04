package com.cn.homeControlSystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//Add the lombok annotations a for auto generating constructors, getters and setters.
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DeviceDTO {

    private String name;
    private String type;
    private String status;
    private Integer roomId;

}