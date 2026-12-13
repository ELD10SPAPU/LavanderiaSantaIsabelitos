drop table if exists    pedidos_prenda ;
CREATE TABLE pedidos_prenda(
    id              number generated always as identity primary key,
    tipo            varchar2(20) not null,
    fechaIngreso    date         not null,
    estado          varchar2(15) not null,
    observaciones   varchar2(120),
    nombreCliente   varchar2(100) not null,

    --para ropa de cama
    tamano          varchar2(10),
    esPlumonAlcolchado char(1),


    --para ropa diaria
    pesoKg          number(4,1),
    tipoDetergente  varchar2(20),
    

    --para traje formal
    cantidadPiezas  number(2),
    tipoTela        varchar2(15),

constraint ck_pedido_tipo check (tipo in ('ROPA CAMA','ROPA DIARIA','TRAJE FORMAL')),
constraint ck_pedido_estado check (estado in ('RECIBIDO','EN PROCESO','LISTO','ENTREGADO')),
constraint ck_pedido_plumon check (esPlumonAlcolchado in ('S', 'N')),
constraint ck_pedido_tamano check (tamano   in ('1 plaza', '2 plazas', 'King')),
constraint ck_pedido_peso check (pesoKg between 1.0 and 30.0),
constraint ck_pedido_piezas check (cantidadPiezas between 1 and 10),
constraint ck_pedido_deterg check (tipoDetergente in ('Estándar', 'Hipoalergénico', 'Suavizante Extra')),
constraint ck_pedido_tela check (tipoTela in ('Lana', 'Seda', 'Lino', 'Poliéster'))

);

insert into pedidos_prenda (tipo, fechaIngreso, estado, observaciones, nombreCliente, tamano , esPlumonAlcolchado)
values ('ROPA CAMA', to_Date('2026-12-10' , 'YYYY-MM-DD'), 'RECIBIDO', 'Mancha en una esquina', 'Santa isabel', 'King', 'S');

INSERT INTO pedidos_prenda (tipo, fechaIngreso, estado, observaciones, nombreCliente, pesoKg, tipoDetergente)
values ('ROPA DIARIA', to_Date('2026-12-09' , 'YYYY-MM-DD'), 'EN PROCESO', 'Sin suavizante', 'Luis Suárez', '12.5', 'Hipoalergénico');

INSERT INTO pedidos_prenda (tipo, fechaIngreso, estado, observaciones, nombreCliente, cantidadPiezas, tipoTela)
values ('TRAJE FORMAL', to_Date('2026-12-08' , 'YYYY-MM-DD'), 'LISTO', 'Retira el sábado', 'Maria Lagos', 3, 'Seda');

insert into pedidos_prenda (tipo, fechaIngreso, estado, observaciones, nombreCliente, tamano , esPlumonAlcolchado)
values ('ROPA CAMA', to_Date('2026-12-09' , 'YYYY-MM-DD'), 'RECIBIDO', 'Mancha en una esquina', 'Santa isabel', 'King', 'S');



insert into pedidos_prenda (tipo, fechaIngreso, estado, observaciones, nombreCliente, tamano , esPlumonAlcolchado)
values ('ROPA CAMA', to_Date('2026-12-05' , 'YYYY-MM-DD'), 'EN PROCESO', 'Sin suavizaznte', 'Sofia Cordero', 'King', 'S');

insert into pedidos_prenda (tipo, fechaIngreso, estado, observaciones, nombreCliente, tamano , esPlumonAlcolchado)
values ('ROPA CAMA', to_Date('2026-12-01' , 'YYYY-MM-DD'), 'LISTO', 'Limpieza mensual', 'Felipe Toro', '2 plazas', 'N');

insert into pedidos_prenda (tipo, fechaIngreso, estado, observaciones, nombreCliente, tamano , esPlumonAlcolchado)
values ('ROPA CAMA', to_Date('2026-11-28' , 'YYYY-MM-DD'), 'LISTO', 'Extra Suavizante', 'Tomas Garcia', '1 plaza', 'S');





INSERT INTO pedidos_prenda (tipo, fechaIngreso, estado, observaciones, nombreCliente, pesoKg, tipoDetergente)
values ('ROPA DIARIA', to_Date('2026-12-07' , 'YYYY-MM-DD'), 'RECIBIDO', 'Mancha de café', 'Juan Sanchez', '10.2', 'Estándar');


INSERT INTO pedidos_prenda (tipo, fechaIngreso, estado, observaciones, nombreCliente, pesoKg, tipoDetergente)
values ('ROPA DIARIA', to_Date('2026-12-08' , 'YYYY-MM-DD'), 'RECIBIDO', 'Retira el martes', 'Julian Navarro', '11.6', 'Hipoalergénico');


INSERT INTO pedidos_prenda (tipo, fechaIngreso, estado, observaciones, nombreCliente, pesoKg, tipoDetergente)
values ('ROPA DIARIA', to_Date('2026-12-09' , 'YYYY-MM-DD'), 'LISTO', 'Limpieza mensual', 'Andres Fuentes', '13.1', 'Suavizante Extra');


INSERT INTO pedidos_prenda (tipo, fechaIngreso, estado, observaciones, nombreCliente, cantidadPiezas, tipoTela)
values ('TRAJE FORMAL', to_Date('2026-12-05' , 'YYYY-MM-DD'), 'ENTREGADO', 'Ropa blanca', 'Macarena Toro', 2, 'Lino');

INSERT INTO pedidos_prenda (tipo, fechaIngreso, estado, observaciones, nombreCliente, cantidadPiezas, tipoTela)
values ('TRAJE FORMAL', to_Date('2026-11-20' , 'YYYY-MM-DD'), 'ENTREGADO', 'Mancha espalda', 'Julieta Perez', 1, 'Seda');

INSERT INTO pedidos_prenda (tipo, fechaIngreso, estado, observaciones, nombreCliente, cantidadPiezas, tipoTela)
values ('TRAJE FORMAL', to_Date('2026-12-05' , 'YYYY-MM-DD'), 'EN PROCESO', 'Ropa negra', 'Marcos Leiva', 2, 'Poliéster');


commit;