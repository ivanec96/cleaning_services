package com.citalocal.services;

import com.citalocal.dto.AppointmentRequest;
import com.citalocal.dto.AppointmentResponse;
import com.citalocal.entity.Appointment;
import com.citalocal.entity.CleaningService;
import com.citalocal.entity.Client;
import com.citalocal.repository.AppointmentRepository;
import com.citalocal.repository.CleaningServiceRepository;
import com.citalocal.repository.ClientRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AppointmentService {

    // INYECCION DE DEPENDENCIA
    private final AppointmentRepository appointmentRepository;
    private final CleaningServiceRepository cleaningServiceRepository;
    private final ClientRepository clientRepository;

    // INICIALIZACION DE LA DEPENDENCIA
    public AppointmentService(AppointmentRepository appointmentRepository, CleaningServiceRepository cleaningServiceRepository,
                              ClientRepository clientRepository) {
        this.appointmentRepository = appointmentRepository;
        this.cleaningServiceRepository = cleaningServiceRepository;
        this.clientRepository = clientRepository;

    }


    // CREAR UN APPOINTMENT -- CREATE ONE
    @Transactional
    public AppointmentResponse createOne (AppointmentRequest request) {

        // BUSCAR ID CLIENT de la peticion y verificamos si existe
        Long clientId = request.clientId();
        Client client = clientRepository.findById(clientId)
                .orElseThrow(
                        () -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Cliente no encontrado")
                );

        // BUSCAR ID DEL SERVICIO DE LIMPIEZA
        Long limpiezaId = request.cleaningServiceId();
        CleaningService cleaningService = cleaningServiceRepository.findById(limpiezaId)
                .orElseThrow(
                        () -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Servicio de limpieza no encontrado")
                );

        // Extraer los datos de la peticion y la converitmos a datos de entity y persistimos en la BD
        Appointment appointment = new Appointment();

        appointment.setDate(request.date());
        appointment.setTime(request.time());
        appointment.setCleaningService(cleaningService);
        appointment.setStatus(request.status());
        appointment.setNotes(request.notes());
        appointment.setClient(client);

        Appointment savedAppointment = appointmentRepository.save(appointment);

        // Mostrar los datos
        return new AppointmentResponse(

                savedAppointment.getId(),
                savedAppointment.getDate(),
                savedAppointment.getTime(),
                savedAppointment.getCleaningService().getId(),
                savedAppointment.getStatus(),
                savedAppointment.getNotes(),
                savedAppointment.getClient().getId()


        );

    }


    // GET ONE BY ID
    @Transactional(readOnly = true)
    public AppointmentResponse findById (long id) {

        Appointment appointment = appointmentRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Cita no encontrada")
        );

        return new AppointmentResponse(
                appointment.getId(),
                appointment.getDate(),
                appointment.getTime(),
                appointment.getCleaningService().getId(),
                appointment.getStatus(),
                appointment.getNotes(),
                appointment.getClient().getId()
        );
    }


    // UPDATE ONE BY ID
    @Transactional
    public AppointmentResponse updateById (long id, AppointmentRequest request) {
        //Encontrar la cita
        Appointment appointment =
                appointmentRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Cita no encontrada. Pruebe de nuevo.")
        );

        // Encontar id del servicio de la request
        CleaningService cleaningService = cleaningServiceRepository
                .findById(request.cleaningServiceId())
                        .orElseThrow(
                                () -> new ResponseStatusException(
                                        HttpStatus.NOT_FOUND,
                                        "Servicio de la cita no encontrado"
                                )
                        );
        
        // Encontrar id del cliente
        Client client = clientRepository.findById(request.clientId())
                .orElseThrow(
                        () -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Cliente de la cita no encontrado"
                        )
                );

        // Guardar datos nuevos
        appointment.setDate(request.date());
        appointment.setTime(request.time());
        appointment.setCleaningService(cleaningService);
        appointment.setStatus(request.status());
        appointment.setNotes(request.notes());
        appointment.setClient(client);
        
        Appointment saved = appointmentRepository.save(appointment);



        return new AppointmentResponse(
                saved.getId(), 
                saved.getDate(),
                saved.getTime(),
                saved.getCleaningService().getId(),
                saved.getStatus(),
                saved.getNotes(),
                saved.getClient().getId()
        );
    }
}













