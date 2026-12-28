package com.citalocal.services;

import com.citalocal.dto.ClientRequest;
import com.citalocal.dto.ClientResponse;
import com.citalocal.entity.Client;
import com.citalocal.repository.ClientRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ClientService {

    /* INYECTION OF CLIENT REPOSITORY*/

    private final ClientRepository clientRepository;

    public ClientService (ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }





    /*   REGISTAR UN CLIENT   */

    @Transactional
    public ClientResponse createOne(ClientRequest request) {
        // Creo Client
        Client client = new Client();
        // Asignamos data de request a la entity
        client.setFirstName(request.firstName());
        client.setLastName(request.lastName());
        client.setMail(request.email());
        client.setPhone(request.phone());
        client.setBirthDate(request.birthDate());

        // Guardar client entity en el repository (PostgreSQL)
        Client saveClient = clientRepository.save(client);

        return new ClientResponse(
                "Cliente guardado correctamente",
                saveClient.getFirstName(),
                saveClient.getLastName(),
                saveClient.getMail(),
                saveClient.getPhone(),
                saveClient.getBirthDate()

        );
    }


    /*   OBTENER TODOS LOS CLIENT*/
    public List<ClientResponse> getAll() {
        return clientRepository.findAll()
                .stream()
                .map(client -> new ClientResponse(
                        "Cliente encontrado",
                        client.getFirstName(),
                        client.getLastName(),
                        client.getMail(),
                        client.getPhone(),
                        client.getBirthDate()
                ))
                .toList();
    }

    /*   OBTENER UN CLIENT POR SU ID  */
    @Transactional(readOnly = true)
    public ClientResponse findById(Long id) {

        // Buscamos el cliente del repositorio y lo guardamos en una entity
        // Sino lo encuentra lanza una excepcion
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Cliente no encontrado"
                ));

        // Respuesta con los datos del client
        return new ClientResponse(
                "Client Encontrado",
                client.getFirstName(),
                client.getLastName(),
                client.getMail(),
                client.getPhone(),
                client.getBirthDate()

        );
    }

    @Transactional
    public ClientResponse updateOne(Long id, ClientRequest request) {
        // Busco el client por su id
        Client client = clientRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Cliente no encontrado"
                )
        );
        // Modifcar datos
        client.setFirstName(request.firstName());
        client.setLastName(request.lastName());
        client.setMail(request.email());
        client.setPhone(request.phone());
        client.setBirthDate(request.birthDate());
        // Guardar Datos en el repository
        Client saveClient = clientRepository.save(client);
        // Mostrar datos
        return new ClientResponse(
                "Client con id: " + id + " modificado",
                saveClient.getFirstName(),
                saveClient.getLastName(),
                saveClient.getMail(),
                saveClient.getPhone(),
                saveClient.getBirthDate()
        );
    }

    @Transactional
    public void deleteById(Long id) {

        // Buscar client segun id
        Client client = clientRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Cliente no encontrado"
                )
        );
        clientRepository.delete(client);
    }


}
