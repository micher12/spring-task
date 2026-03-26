package com.back.back.repository;

import com.back.back.model.VendaModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VendaRepository extends JpaRepository<VendaModel, String> {

    List<VendaModel> getVendaModelByCliente_Id(String id);
}
