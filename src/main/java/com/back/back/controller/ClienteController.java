package com.back.back.controller;


import com.back.back.model.ClienteModel;
import com.back.back.service.ClienteService;
import jakarta.validation.Valid;
import org.hibernate.annotations.Parameter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cliente")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @PostMapping("/create")
    public ResponseEntity<String> createUser(@Valid @RequestBody ClienteModel cliente) {
        return clienteService.createCliente(cliente);
    }

    @GetMapping("{id}")
    public ResponseEntity<ClienteModel> getCliente(@PathVariable String id) {
        return clienteService.getCliente(id);
    }

    @GetMapping()
    public ResponseEntity<List<ClienteModel>> getAllCliente() {
        return clienteService.getClientes();
    }

    @PutMapping()
    public ResponseEntity<ClienteModel> updateCliente(@Valid @RequestBody ClienteModel cliente) {
        return clienteService.updateCliente(cliente);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteCliente(@PathVariable String id) {
        return clienteService.deleteCliente(id);
    }

}
