package com.cn.homeControlSystem.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cn.homeControlSystem.dto.DeviceDTO;
import com.cn.homeControlSystem.excpetion.InvalidStatusException;
import com.cn.homeControlSystem.model.SmartDevice;
import com.cn.homeControlSystem.service.SmartDeviceService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/devices")
public class DevicesController {

    private final SmartDeviceService deviceService;

    // GET “/devices/all”
    @GetMapping("/all")
    public ResponseEntity<List<SmartDevice>> getAllDevices() {
	return ResponseEntity.ok(deviceService.getAllDevices());
    }

    // GET “/devices/id/{id}”
    @GetMapping("/id/{id}")
    public ResponseEntity<SmartDevice> getDeviceById(@PathVariable int id) {
	return ResponseEntity.ok(deviceService.getDeviceById(id));
    }

    // POST “/devices/add” (@RequestBody DeviceDTO deviceDto)
    @PostMapping("/add")
    public void addDevice(@RequestBody DeviceDTO deviceDTO) throws InvalidStatusException {
	if (deviceDTO.getStatus().equalsIgnoreCase("On") || deviceDTO.getStatus().equalsIgnoreCase("Off"))
	    deviceService.addDevice(deviceDTO);
	else
	    throw new InvalidStatusException("Invalid Status");
    }

    // PUT “/devices/changeStatus” using path variables for id and status
    // Example: PUT /devices/changeStatus/id/5/status/On
    @PutMapping("/changeStatus")
    public void updateDeviceStatus(@RequestBody DeviceDTO deviceDTO) throws InvalidStatusException {
	if (deviceDTO.getStatus().equalsIgnoreCase("On") || deviceDTO.getStatus().equalsIgnoreCase("Off"))
	    deviceService.updateDeviceStatus(deviceDTO);
	else
	    throw new InvalidStatusException("Invalid Status");
    }

    // DELETE "/devices/delete/id/{id}"
    @DeleteMapping("/delete/id/{id}")
    public void deleteDevice(@PathVariable Integer id) {
	deviceService.deleteDevice(id);
    }

}
