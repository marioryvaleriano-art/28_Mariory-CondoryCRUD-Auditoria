-- Script para crear la tabla de pagos en SQL Server
CREATE DATABASE pago
CREATE TABLE payment (
                         id_payment INT IDENTITY(1,1) PRIMARY KEY,
                         amount_paid DECIMAL(10, 2) NOT NULL,
                         payment_date DATETIME NOT NULL,
                         transaction_reference VARCHAR(100),
                         id_payment_method INT NOT NULL,
                         id_sale INT NOT NULL

    /* Nota: Si ya tienes las tablas "payment_method" y "sale" creadas, 
    puedes descomentar las siguientes líneas para activar las llaves foráneas:
    
    , CONSTRAINT FK_Payment_Method FOREIGN KEY (id_payment_method) REFERENCES payment_method(id_payment_method)
    , CONSTRAINT FK_Payment_Sale FOREIGN KEY (id_sale) REFERENCES sale(id_sale)
    */
);
SELECT * FROM payment;