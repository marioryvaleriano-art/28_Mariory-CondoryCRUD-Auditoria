package pe.edu.vallegrande.valeriano.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.vallegrande.valeriano.model.Payment;
import pe.edu.vallegrande.valeriano.repository.PaymentRepository;
import pe.edu.vallegrande.valeriano.service.PaymentService;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private PaymentRepository repository;

    @Override
    public List<Payment> listActive() {
        return repository.findByDeletionDateIsNull();
    }

    @Override
    public Payment register(Payment payment) {
        payment.setRegistrationDate(LocalDateTime.now());
        return repository.save(payment);
    }

    @Override
    public Payment update(Payment payment) {
        payment.setUpdateDate(LocalDateTime.now());
        return repository.save(payment);
    }

    @Override
    public void deleteLogical(Integer id) {
        Payment payment = repository.findById(id).orElseThrow();
        payment.setDeletionDate(LocalDateTime.now());
        repository.save(payment);
    }

    @Override
    public void restoreLogical(Integer id) {
        Payment payment = repository.findById(id).orElseThrow();
        payment.setDeletionDate(null);
        payment.setRestorationDate(LocalDateTime.now());
        repository.save(payment);
    }
}