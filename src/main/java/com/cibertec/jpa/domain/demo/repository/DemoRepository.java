package com.cibertec.jpa.domain.demo.repository;

import com.cibertec.jpa.domain.demo.model.DemoModel;
import com.cibertec.jpa.infrastructure.demo.entity.DemoEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface DemoRepository {
    Optional<DemoModel> buscaPorId(Long demoId);

    List<DemoModel> todosLosDemos();

    DemoModel guardar(DemoModel model);

    Page<DemoEntity> todosLosDemosPage(Pageable pageable);

    Page<DemoEntity> demosPage(String nombre,String asto, Pageable pageable);
}
