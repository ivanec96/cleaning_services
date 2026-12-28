package com.citalocal.services;

import com.citalocal.dto.CleaningServiceRequest;
import com.citalocal.dto.CleaningServiceResponse;
import com.citalocal.entity.CleaningService;
import com.citalocal.repository.CleaningServiceRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
public class CleaningServiceService {

    // INYECION DE DEPENDENCIA Y SU INICIALIZACION CON CONSTRUCTOR
    private final CleaningServiceRepository cleaningServiceRepository;

    public CleaningServiceService(CleaningServiceRepository cleaningServiceRepository) {
        this.cleaningServiceRepository = cleaningServiceRepository;
    }





    // CREAR UN SERVICIO -- CREATE ONE
    @Transactional
    public CleaningServiceResponse createOne(CleaningServiceRequest request) {

        // Normalizar el texto del nombre y verificar si ya existe
        String normalizeName = request.name().trim().toLowerCase();

        if(cleaningServiceRepository.existsByName(normalizeName)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "El servicio a introducir ya existe"
            );
        }

        // CONVERTIR DATOS DE REQUEST EN LA ENTITY
        CleaningService cleaningService = new CleaningService();

        cleaningService.setName(normalizeName);
        cleaningService.setDescription(request.description());
        cleaningService.setDuration(request.duration());
        cleaningService.setPrice(request.price());

        CleaningService cleaningServiceSaved = cleaningServiceRepository.save(cleaningService);

        // CREAMOS LA RESPUESTA
        return new CleaningServiceResponse(
                cleaningServiceSaved.getId(),
                cleaningServiceSaved.getName(),
                cleaningServiceSaved.getDescription(),
                cleaningServiceSaved.getPrice(),
                cleaningServiceSaved.getDuration()
        );

        }

    // GET ALL SERVICES
    @Transactional(readOnly = true)
    public List<CleaningServiceResponse> getAll () {

        return cleaningServiceRepository.findAll()
                .stream()
                .map(cleaningService -> new CleaningServiceResponse(
                        cleaningService.getId(),
                        cleaningService.getName(),
                        cleaningService.getDescription(),
                        cleaningService.getPrice(),
                        cleaningService.getDuration()
                ))
                .toList();
    }

    // GET ONE BY ID
    @Transactional(readOnly = true)
    public CleaningServiceResponse findById (long id) {
        // Buscar por su id
        CleaningService cleaningService = cleaningServiceRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Cliente no encontrado.")
        );

        // Creamos la respuesta
        return new CleaningServiceResponse(
                cleaningService.getId(),
                cleaningService.getName(),
                cleaningService.getDescription(),
                cleaningService.getPrice(),
                cleaningService.getDuration()
        );

    }

    // Update a service
    @Transactional
    public CleaningServiceResponse updateById (long id, CleaningServiceRequest request) {
        //Buscar el servicio segun su id
        CleaningService cleaningService = cleaningServiceRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Servicio no encontrado")
        );

        // CONVERTIR INFO DE REQUEST A ENTITY
        cleaningService.setName(request.name());
        cleaningService.setDescription(request.description());
        cleaningService.setPrice(request.price());
        cleaningService.setDuration(request.duration());
        // GUARDAR EN LA BD
        CleaningService cleaningServiceSaved = cleaningServiceRepository.save(cleaningService);

        return new CleaningServiceResponse(
                cleaningServiceSaved.getId(),
                cleaningServiceSaved.getName(),
                cleaningServiceSaved.getDescription(),
                cleaningServiceSaved.getPrice(),
                cleaningServiceSaved.getDuration()
        );
    }

    // Price greater than
    public List<CleaningServiceResponse> findByPriceGreaterThan (BigDecimal price) {
        return cleaningServiceRepository.findByPriceGreaterThan(price)
                .stream()
                .map(cleaningService -> new CleaningServiceResponse(
                        cleaningService.getId(),
                        cleaningService.getName(),
                        cleaningService.getDescription(),
                        cleaningService.getPrice(),
                        cleaningService.getDuration()
                ))
                .toList();
    }

    // PRICE LESS THAN
    public List<CleaningServiceResponse> findByPriceLessThan (BigDecimal price) {

       return cleaningServiceRepository.findByPriceLessThan(price)
                .stream()
                .map( cleaningService -> new CleaningServiceResponse(
                        cleaningService.getId(),
                        cleaningService.getName(),
                        cleaningService.getDescription(),
                        cleaningService.getPrice(),
                        cleaningService.getDuration()
                ))
               .toList();

    }
}
