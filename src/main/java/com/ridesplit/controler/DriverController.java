package com.ridesplit.controler;

import com.ridesplit.dto.DriverRequest;
import com.ridesplit.dto.LocationUpdateRequest;
import com.ridesplit.service.DriverService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/drivers")
@RequiredArgsConstructor
public class DriverController {

    @Autowired
    private final DriverService driverService;

    @PostMapping("/profile")
    public ResponseEntity<String> createDriverProfile(
            @RequestBody DriverRequest request,
            Authentication authentication
    ) {

        //String email = authentication.getName();
        //System.out.println(authentication);
        //System.out.println(authentication.getName());

        return ResponseEntity.ok(driverService.createDriverProfile(request, authentication.getName()));
    }


    @PutMapping("/location")
    public ResponseEntity<String> updateLocation(
            @RequestBody LocationUpdateRequest request,
            Authentication authentication
    ) {

        return ResponseEntity.ok(driverService.updateLocation(request, authentication.getName()));
    }
}