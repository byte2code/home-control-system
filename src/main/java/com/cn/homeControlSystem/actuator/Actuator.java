package com.cn.homeControlSystem.actuator;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.actuate.endpoint.annotation.Endpoint;
import org.springframework.boot.actuate.endpoint.annotation.ReadOperation;
import org.springframework.stereotype.Component;

import com.cn.homeControlSystem.repositories.SmartDevicesRepository;

// Annotate as a Spring Component and Actuator endpoint with id "statusInfo"
@Component
@Endpoint(id = "statusInfo")
public class Actuator {

    // Autowire the SmartDevicesRepository object
    @Autowired
    private SmartDevicesRepository smartDevicesRepository;

    /**
     * Fetch a map of all smart devices with their status (device name -> status).
     * Annotate as Actuator Read Operation.
     */
    @ReadOperation
    public Map<String, String> getDeviceStatus() {
	Map<String, String> data = new HashMap<>();
	smartDevicesRepository.findAll().forEach(device -> data.put(device.getName(), device.getStatus()));
	return data;
    }
}
