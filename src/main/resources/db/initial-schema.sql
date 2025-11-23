create table pacientes (
    paciente_id serial primary key,
    nombre VARCHAR(100) not null,
    apellido VARCHAR(100) not null,
    telefono VARCHAR(20),
    email VARCHAR(100)
);

create table dentistas (
    dentista_id serial primary key,
    nombre VARCHAR(100) not null,
    apellido VARCHAR(100) not null,
    email VARCHAR(100),
    especialidad VARCHAR(100)
);

create table citas (
    cita_id serial primary key,
    paciente_id INT not null,
    dentista_id INT not null,
    fecha DATE not null,
    hora TIME not null,
    foreign key (paciente_id) references pacientes(paciente_id),
    foreign key (dentista_id) references dentistas(dentista_id),
    unique (dentista_id, fecha, hora)
);

create table tratamientos (
    tratamiento_id serial primary key,
    cita_id INT not null,
    tratamiento varchar(100) not null, 
    foreign key (cita_id) references citas(cita_id)
);