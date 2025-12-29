package com.example.carbonfootprintapi.controller;

import com.example.carbonfootprintapi.model.CarbonRequest;
import com.example.carbonfootprintapi.model.CarbonResponse;
import com.example.carbonfootprintapi.service.CarbonFootprintService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CarbonFootprintController {

    private final CarbonFootprintService carbonFootprintService;

    public CarbonFootprintController(CarbonFootprintService carbonFootprintService) {
        this.carbonFootprintService = carbonFootprintService;
    }

    @PostMapping("/calculate-carbon")
    public CarbonResponse calculateCarbon(@RequestBody CarbonRequest request) {
        return carbonFootprintService.processCarbonData(request);
    }

}
