package com.back.back.service;

import com.back.back.model.ClienteModel;
import com.back.back.repository.ClienteRepository;
import com.back.back.utils.Painel;
import jakarta.persistence.EntityExistsException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.List;


@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public ResponseEntity<String> createCliente(ClienteModel cliente) {

        String uuid = Painel.generateRandomUUID();
        cliente.setId(uuid);

        clienteRepository.save(cliente);

        return ResponseEntity.status(HttpStatus.CREATED).body("Cliente "+ uuid +" salvo com sucesso");
    }

    public ResponseEntity<ClienteModel> getCliente(String id) {

        var data = clienteRepository.findById(id);

        return data.map(clienteModel ->
            ResponseEntity.status(HttpStatus.OK).body(clienteModel)
        ).orElse( ResponseEntity.status(HttpStatus.NOT_FOUND).body(null));

    }

    public ResponseEntity<List<ClienteModel>> getClientes() {

        return ResponseEntity.status(HttpStatus.OK).body(clienteRepository.findAll());

    }

    public ResponseEntity<ClienteModel> updateCliente(ClienteModel cliente) {
        return ResponseEntity.status(HttpStatus.OK).body(clienteRepository.save(cliente));
    }

    public ResponseEntity<String> deleteCliente(String id) {
        try{
            clienteRepository.deleteById(id);
            return ResponseEntity.status(HttpStatus.OK).body("Cliente "+ id +" deletado com sucesso");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Não foi possível excluir este cliente: "+ e.getMessage());
        }

    }

}
