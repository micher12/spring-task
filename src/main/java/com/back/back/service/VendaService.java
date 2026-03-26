package com.back.back.service;

import com.back.back.model.VendaModel;
import com.back.back.repository.VendaRepository;
import com.back.back.utils.Painel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VendaService {

    @Autowired
    private VendaRepository vendaRepository;

    @Autowired
    private ProdutoService produtoService;

    public ResponseEntity<VendaModel> getVenda(String id) {
        return vendaRepository.findById(id).map(venda ->
                ResponseEntity.status(HttpStatus.OK).body(venda)
        ).orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(null));
    }

    public ResponseEntity<List<VendaModel>> getVendasClienteId(String id) {
        return ResponseEntity.status(HttpStatus.OK).body(vendaRepository.getVendaModelByCliente_Id(id));
    }

    public ResponseEntity<List<VendaModel>> getVendas() {
        return ResponseEntity.status(HttpStatus.OK).body(vendaRepository.findAll());
    }

    public ResponseEntity<String> createVenda(VendaModel venda) {
        try {
            var uid = Painel.generateRandomUUID();
            var res = produtoService.getProduto(venda.getProduto().getId()).getBody();
            if(res == null)
                throw new Exception("Produto não existe");

            var quantidade = res.getQuantidade() - venda.getUnidades();

            if(quantidade < 0 && res.getQuantidade() > 0)
                throw new Exception("Número máximo em estoque: "+ res.getQuantidade());

            if(res.getQuantidade() <= 0)
                throw new Exception("Sem estoque disponível no momento!");

            venda.setId(uid);
            res.setQuantidade(quantidade);
            vendaRepository.save(venda);
            produtoService.updateProduto(res);

            return ResponseEntity.status(HttpStatus.OK).body("Venda " + uid + " criada com sucesso");

        }  catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erro ao criar venda: "+ e.getMessage());
        }
    }

    public ResponseEntity<VendaModel> updateVenda(VendaModel venda) {
        return ResponseEntity.status(HttpStatus.OK).body(vendaRepository.save(venda));
    }

    public ResponseEntity<String> deleteVenda(String id) {
        try {
            vendaRepository.deleteById(id);
            return ResponseEntity.status(HttpStatus.OK).body("Venda "+ id +" removido com sucesso");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Não foi possível excluir está venda: "+ e.getMessage());
        }
    }

}
