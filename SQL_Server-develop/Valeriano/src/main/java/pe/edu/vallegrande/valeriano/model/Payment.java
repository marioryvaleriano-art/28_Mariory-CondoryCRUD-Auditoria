package pe.edu.vallegrande.valeriano.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "payment")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_payment")
    private Integer idPayment;

    @Column(name = "amount_paid", precision = 10, scale = 2)
    private BigDecimal amountPaid;

    @Column(name = "payment_date")
    private LocalDateTime paymentDate;

    @Column(name = "transaction_reference", length = 100)
    private String transactionReference;

    @Column(name = "id_payment_method")
    private Integer idPaymentMethod;

    @Column(name = "id_sale")
    private Integer idSale;

    // --- SOLO CAMPOS DE AUDITORÍA EN INGLÉS ---
    @Column(name = "registration_date")
    private LocalDateTime registrationDate;

    @Column(name = "update_date")
    private LocalDateTime updateDate;

    @Column(name = "deletion_date")
    private LocalDateTime deletionDate;

    @Column(name = "restoration_date")
    private LocalDateTime restorationDate;
}