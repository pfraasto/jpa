package com.cibertec.jpa.infrastructure.demo.mapper;

import com.cibertec.jpa.domain.demo.model.DemoModel;
import com.cibertec.jpa.infrastructure.demo.entity.DemoEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DemoMapper {

    @Mapping(target = "demoId", source = "demoId")
    @Mapping(target = "nombre", source = "nombre")
    @Mapping(target = "descripcion", source = "descripcion")
    DemoModel DemoMap(DemoEntity entity);


//    default String mapBuscarCategoria(String valor) {
//        return valor.contains("pa") ? "Admin" : "Empleado";
//    }

}
