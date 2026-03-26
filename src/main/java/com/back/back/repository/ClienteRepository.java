package com.back.back.repository;

import com.back.back.model.ClienteModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<ClienteModel, String> {

//    List<ClienteModel> getClienteModelByNome(String nome);

}
