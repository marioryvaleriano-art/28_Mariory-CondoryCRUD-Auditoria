package pe.edu.vallegrande.valeriano.service;

import pe.edu.vallegrande.valeriano.model.Payment;
import java.util.List;

public interface PaymentService {
    List<Payment> listActive();
    Payment register(Payment payment);
    Payment update(Payment payment);
    void deleteLogical(Integer id);
    void restoreLogical(Integer id);
}