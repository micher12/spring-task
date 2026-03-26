package com.back.back.service;

import com.back.back.model.ClienteModel;
import com.back.back.model.ProdutoModel;
import com.back.back.repository.ProdutoRepository;
import com.back.back.utils.Painel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public ResponseEntity<String> createProduto(ProdutoModel produto) {

        var uid = Painel.generateRandomUUID();

        produtoRepository.save(new ProdutoModel(
                uid,
                produto.getNome(),
                produto.getValor(),
                produto.getQuantidade()
        ));

        return ResponseEntity.status(HttpStatus.CREATED).body("Produto: " + uid + " salvo com sucesso!");
    }

    public ResponseEntity<List<ProdutoModel>> getProdutos() {
        List<ProdutoModel> data = produtoRepository.findAll();

        return ResponseEntity.status(HttpStatus.OK).body(data);
    }

    public ResponseEntity<ProdutoModel> getProduto(String id) {

        return produtoRepository.findById(id).map(produto ->
                ResponseEntity.status(HttpStatus.OK).body(produto)
        ).orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(null));

    }

    public ResponseEntity<ProdutoModel> updateProduto(ProdutoModel produto) {
        return ResponseEntity.status(HttpStatus.OK).body(produtoRepository.save(produto));
    }

    public ResponseEntity<String> deleteProduto(String id) {
        try {
            produtoRepository.deleteById(id);
            return ResponseEntity.status(HttpStatus.OK).body("Produto "+ id +" deletado com sucesso");
        }  catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Não foi possível excluir este produto: " + e.getMessage());
        }

    }


}
