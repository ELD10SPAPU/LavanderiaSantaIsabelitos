DROP TABLE PEDIDOS_PRENDA CASCADE CONSTRAINTS;
CREATE TABLE PEDIDOS_PRENDA(
    id              number generated always as identity primary key,
    tipo            varchar2(20) not null check (tipo in ('ROPA CAMA','ROPA DIARIA','TRAJE FORMAL')),
    fechaIngreso    date         not null,
    estado          varchar2(15) not null check (estado in ('RECIBIDO','EN PROCESO','LISTO','ENTREGADO')),
    observaciones   varchar2(120),
    nombreCliente   varchar2(100) not null,

    tamano          varchar2(10) check (tamano in ('1 plaza', '2 plazas', 'King')),
    esPlumonAlcolchado char(1) check (esPlumonAlcolchado in ('S', 'N')),

    pesoKg          number(4,1) check (pesoKg between 1.0 and 30.0),
    tipoDetergente  varchar2(20) check (tipoDetergente in ('Estándar', 'Hipoalergénico', 'Suavizante Extra')),
    
    cantidadPiezas  number(2) check (cantidadPiezas between 1 and 10),
    tipoTela        varchar2(15) check (tipoTela in ('Lana', 'Seda', 'Lino', 'Poliéster'))
);

INSERT INTO pedidos_prenda (tipo, fechaIngreso, estado, observaciones, nombreCliente, tamano , esPlumonAlcolchado)
values ('ROPA CAMA', to_Date('2026-12-10' , 'YYYY-MM-DD'), 'RECIBIDO', 'Mancha en una esquina', 'Santa isabel', 'King', 'S');

INSERT INTO pedidos_prenda (tipo, fechaIngreso, estado, observaciones, nombreCliente, pesoKg, tipoDetergente)
values ('ROPA DIARIA', to_Date('2026-12-09' , 'YYYY-MM-DD'), 'EN PROCESO', 'Sin suavizante', 'Luis Suárez', 12.5, 'Hipoalergénico');

INSERT INTO pedidos_prenda (tipo, fechaIngreso, estado, observaciones, nombreCliente, cantidadPiezas, tipoTela)
values ('TRAJE FORMAL', to_Date('2026-12-08' , 'YYYY-MM-DD'), 'LISTO', 'Retira el sábado', 'Maria Lagos', 3, 'Seda');

INSERT INTO pedidos_prenda (tipo, fechaIngreso, estado, observaciones, nombreCliente, tamano , esPlumonAlcolchado)
values ('ROPA CAMA', to_Date('2026-12-09' , 'YYYY-MM-DD'), 'RECIBIDO', 'Mancha en una esquina', 'Santa isabel', 'King', 'S');


INSERT INTO pedidos_prenda (tipo, fechaIngreso, estado, observaciones, nombreCliente, tamano , esPlumonAlcolchado)
values ('ROPA CAMA', to_Date('2026-12-05' , 'YYYY-MM-DD'), 'EN PROCESO', 'Sin suavizaznte', 'Sofia Cordero', 'King', 'S');

INSERT INTO pedidos_prenda (tipo, fechaIngreso, estado, observaciones, nombreCliente, tamano , esPlumonAlcolchado)
values ('ROPA CAMA', to_Date('2026-12-01' , 'YYYY-MM-DD'), 'LISTO', 'Limpieza mensual', 'Felipe Toro', '2 plazas', 'N');

INSERT INTO pedidos_prenda (tipo, fechaIngreso, estado, observaciones, nombreCliente, tamano , esPlumonAlcolchado)
values ('ROPA CAMA', to_Date('2026-11-28' , 'YYYY-MM-DD'), 'LISTO', 'Extra Suavizante', 'Tomas Garcia', '1 plaza', 'S');

INSERT INTO pedidos_prenda (tipo, fechaIngreso, estado, observaciones, nombreCliente, pesoKg, tipoDetergente)
values ('ROPA DIARIA', to_Date('2026-12-07' , 'YYYY-MM-DD'), 'RECIBIDO', 'Mancha de café', 'Juan Sanchez', 10.2, 'Estándar');


INSERT INTO pedidos_prenda (tipo, fechaIngreso, estado, observaciones, nombreCliente, pesoKg, tipoDetergente)
values ('ROPA DIARIA', to_Date('2026-12-08' , 'YYYY-MM-DD'), 'RECIBIDO', 'Retira el martes', 'Julian Navarro', 11.6, 'Hipoalergénico');


INSERT INTO pedidos_prenda (tipo, fechaIngreso, estado, observaciones, nombreCliente, pesoKg, tipoDetergente)
values ('ROPA DIARIA', to_Date('2026-12-09' , 'YYYY-MM-DD'), 'LISTO', 'Limpieza mensual', 'Andres Fuentes', 13.1, 'Suavizante Extra');


INSERT INTO pedidos_prenda (tipo, fechaIngreso, estado, observaciones, nombreCliente, cantidadPiezas, tipoTela)
values ('TRAJE FORMAL', to_Date('2026-12-05' , 'YYYY-MM-DD'), 'ENTREGADO', 'Ropa blanca', 'Macarena Toro', 2, 'Lino');

INSERT INTO pedidos_prenda (tipo, fechaIngreso, estado, observaciones, nombreCliente, cantidadPiezas, tipoTela)
values ('TRAJE FORMAL', to_Date('2026-11-20' , 'YYYY-MM-DD'), 'ENTREGADO', 'Mancha espalda', 'Julieta Perez', 1, 'Seda');

INSERT INTO pedidos_prenda (tipo, fechaIngreso, estado, observaciones, nombreCliente, cantidadPiezas, tipoTela)
values ('TRAJE FORMAL', to_Date('2026-12-05' , 'YYYY-MM-DD'), 'EN PROCESO', 'Ropa negra', 'Marcos Leiva', 2, 'Poliéster');


commit;

SELECT * FROM PEDIDOS_PRENDA;