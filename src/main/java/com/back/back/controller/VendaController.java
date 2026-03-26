package com.back.back.controller;


import com.back.back.model.VendaModel;
import com.back.back.service.VendaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/venda")
public class VendaController {

    @Autowired
    private VendaService vendaService;

    @GetMapping()
    public ResponseEntity<List<VendaModel>> listarVendas() {
        return vendaService.getVendas();
    }

    @GetMapping("{id}")
    public ResponseEntity<VendaModel> buscarVenda(@PathVariable String id) {
        return vendaService.getVenda(id);
    }

    @GetMapping("/cliente/{id}")
    public ResponseEntity<List<VendaModel>> buscarVendaClienteId(@PathVariable String id) {
        return vendaService.getVendasClienteId(id);
    }

    @PostMapping("/create")
    public ResponseEntity<String> createVenda(@Valid @RequestBody VendaModel vendaModel) {
        return vendaService.createVenda(vendaModel);
    }

    @PutMapping()
    public ResponseEntity<VendaModel> updateVenda(@Valid @RequestBody VendaModel vendaModel) {
        return vendaService.updateVenda(vendaModel);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteVenda(@PathVariable String id) {
        return vendaService.deleteVenda(id);
    }

}
