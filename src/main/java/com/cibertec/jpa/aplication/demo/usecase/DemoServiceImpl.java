package com.cibertec.jpa.aplication.demo.usecase;

import com.cibertec.jpa.domain.demo.model.DemoModel;
import com.cibertec.jpa.domain.demo.repository.DemoRepository;
import com.cibertec.jpa.domain.demo.service.DemoService;
import com.cibertec.jpa.infrastructure.demo.entity.DemoEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DemoServiceImpl implements DemoService {

    private final DemoRepository demoRepository;

    @Override
    public Optional<DemoModel> buscarDemo(Long demoId) {
        return demoRepository.buscaPorId(demoId);
    }

    @Override
    public DemoModel guardar() {
        DemoModel demo = new DemoModel();
        demo.setDemoId(3L);
        demo.setNombre("Franklin Prueba");
        demo.setDescripcion("Prueba de registro");

        return demoRepository.guardar(demo);
    }

    @Override
    public List<DemoModel> demos() {
        return demoRepository.todosLosDemos();
    }

    @Override
    public Page<DemoEntity> demosPage(Pageable pageable) {
        return demoRepository.todosLosDemosPage(pageable);
    }

    @Override
    public Page<DemoEntity> demosPage(String nombre, String asto, Pageable pageable) {
        return demoRepository.demosPage(nombre, asto, pageable);
    }
}
