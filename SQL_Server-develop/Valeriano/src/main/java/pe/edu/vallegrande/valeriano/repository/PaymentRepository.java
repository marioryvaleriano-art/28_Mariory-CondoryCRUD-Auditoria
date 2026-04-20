package pe.edu.vallegrande.valeriano.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.vallegrande.valeriano.model.Payment;
import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Integer> {

    // Esta es la línea que el compilador dice no encontrar:
    List<Payment> findByDeletionDateIsNull();

}