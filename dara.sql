create table demo
(
    demo_id               int auto_increment
        primary key,
    nombre                varchar(50)  not null,
    descripcion           varchar(100) null,
    fecha_creacion        datetime     null,
    usuario_creacion      varchar(50)  null,
    fecha_actualizacion   datetime     null,
    usuario_actualizacion varchar(50)  null
);