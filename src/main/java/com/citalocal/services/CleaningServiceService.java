package com.citalocal.services;

import com.citalocal.dto.CleaningServiceRequest;
import com.citalocal.dto.CleaningServiceResponse;
import com.citalocal.entity.CleaningService;
import com.citalocal.repository.CleaningServiceRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Locale;

@Service
public class CleaningServiceService {

    // INYECION DE DEPENDENCIA Y SU INICIALIZACION CON CONSTRUCTOR
    private final CleaningServiceRepository cleaningServiceRepository;

    public CleaningServiceService(CleaningServiceRepository cleaningServiceRepository) {
        this.cleaningServiceRepository = cleaningServiceRepository;
    }



    // CREAR UN SERVICIO -- CREATE ONE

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



}
