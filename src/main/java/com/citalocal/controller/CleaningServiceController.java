package com.citalocal.controller;

import com.citalocal.dto.CleaningServiceRequest;
import com.citalocal.dto.CleaningServiceResponse;
import com.citalocal.services.CleaningServiceService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
public class CleaningServiceController {

    private final CleaningServiceService cleaningServiceService;

    public CleaningServiceController (CleaningServiceService cleaningServiceService) {
        this.cleaningServiceService = cleaningServiceService;
    }


    @PostMapping("/cleaning-service")
    public CleaningServiceResponse createOne (@RequestBody CleaningServiceRequest request) {
        return cleaningServiceService.createOne(request);
    }

    @GetMapping("/cleaning-service/{id}")
    public CleaningServiceResponse findById(@PathVariable long id) {
        return cleaningServiceService.findById(id);
    }


    @PutMapping("/cleaning-service/{id}")
    public CleaningServiceResponse updateOne(@PathVariable  long id, @RequestBody CleaningServiceRequest request) {
       return cleaningServiceService.updateById(id,request);
    }

    @GetMapping("/cleaning-service/{price}")
    public List<CleaningServiceResponse> findPriceHighThan (@PathVariable BigDecimal price) {
        return cleaningServiceService.findPriceHighThan(price);
    }
    @GetMapping("/cleaning-service")
    public List<CleaningServiceResponse> getAll () {
        return cleaningServiceService.getAll();
    }

}
