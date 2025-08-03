package com.cibertec.jpa.domain.demo.service;

import com.cibertec.jpa.domain.demo.model.DemoModel;
import com.cibertec.jpa.infrastructure.demo.entity.DemoEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface DemoService {
    Optional<DemoModel> buscarDemo(Long demoId);

    DemoModel guardar();

    List<DemoModel> demos();

    Page<DemoEntity> demosPage(Pageable pageable);

    Page<DemoEntity> demosPage(String nombre,String asto, Pageable pageable);
}
