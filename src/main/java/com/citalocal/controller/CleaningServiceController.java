package com.citalocal.controller;

import com.citalocal.dto.CleaningServiceRequest;
import com.citalocal.dto.CleaningServiceResponse;
import com.citalocal.services.CleaningServiceService;
import jakarta.validation.Valid;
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
    public CleaningServiceResponse createOne (@Valid @RequestBody CleaningServiceRequest request) {
        return cleaningServiceService.createOne(request);
    }

    @GetMapping("/cleaning-service/{id}")
    public CleaningServiceResponse findById(@PathVariable long id) {
        return cleaningServiceService.findById(id);
    }


    @PutMapping("/cleaning-service/{id}")
    public CleaningServiceResponse updateOne(@Valid @PathVariable  long id, @RequestBody CleaningServiceRequest request) {
       return cleaningServiceService.updateById(id,request);
    }

    @GetMapping("/cleaning-service")
    public List<CleaningServiceResponse> getAll () {
        return cleaningServiceService.getAll();
    }

    // BUSCAR SERVICIO CON PRECIO MAYOR AL DE LA PETICION
    @GetMapping("/cleaning-service/price/greater")
    public List<CleaningServiceResponse> findPriceGreaterThan (@RequestParam BigDecimal price) {
        return cleaningServiceService.findByPriceGreaterThan(price);
    }

    // BUSCAR SERVICIO CON PRECIO MENOR AL DE LA PETICION
    @GetMapping("/cleaning-service/price/less")
    public List<CleaningServiceResponse> findByPriceLessThan (@RequestParam BigDecimal price) {
        return cleaningServiceService.findByPriceLessThan(price);
    }
}
