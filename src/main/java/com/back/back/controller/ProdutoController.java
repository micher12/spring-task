package com.back.back.controller;

import com.back.back.model.ProdutoModel;
import com.back.back.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produto")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @GetMapping()
    public ResponseEntity<List<ProdutoModel>> listarProdutos(){
        return produtoService.getProdutos();
    }

    @GetMapping("{id}")
    public ResponseEntity<ProdutoModel> buscarProduto(@PathVariable String id){
        return produtoService.getProduto(id);
    }

    @PostMapping("/create")
    public ResponseEntity<String> createProduto(@Valid @RequestBody ProdutoModel produto){
        return produtoService.createProduto(produto);
    }

    @PutMapping()
    public ResponseEntity<ProdutoModel> updateProduto(@Valid @RequestBody ProdutoModel produto){
        return produtoService.updateProduto(produto);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteProduto(@PathVariable String id){
        return produtoService.deleteProduto(id);
    }

}
