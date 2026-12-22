package com.citalocal.controller;

import com.citalocal.dto.ClientRequest;
import com.citalocal.dto.ClientResponse;
import com.citalocal.entity.Client;
import com.citalocal.services.ClientService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ClientController {

    /* INYECCION DE LA DEPENDENCIA SERVICIO CLIENT
    *
    * e INICIALIZACION CON EL CONSTRUCTOR
    * */
    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }


    /*      METODOS        */
    @PostMapping("/client/register")
    public ClientResponse registerOne(@Valid @RequestBody ClientRequest request) {
        return clientService.createOne(request);
    }

    @GetMapping("/client/todos")
    public List<ClientResponse> getAll() {
        return clientService.getAll();
    }

    @GetMapping("/client/{id}")
    public ClientResponse findById(@PathVariable Long id) {
        return clientService.findById(id);
    }

    @DeleteMapping("/client/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {

         clientService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/client/{id}")
    public ClientResponse updateById(@PathVariable Long id,@Valid @RequestBody ClientRequest request) {
        return clientService.updateOne(id, request);
    }


}
