package pe.edu.vallegrande.valeriano.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import pe.edu.vallegrande.valeriano.model.Payment;
import pe.edu.vallegrande.valeriano.service.PaymentService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/payments")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class PaymentRest {

    private final PaymentService paymentService;

    @GetMapping
    public List<Payment> getAll() {
        return paymentService.listActive();
    }

    @PostMapping
    public Payment save(@RequestBody Payment payment) {
        return paymentService.register(payment);
    }

    @PutMapping
    public Payment update(@RequestBody Payment payment) {
        return paymentService.update(payment);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        paymentService.deleteLogical(id);
    }

    @PutMapping("/restore/{id}")
    public void restore(@PathVariable Integer id) {
        paymentService.restoreLogical(id);
    }
}