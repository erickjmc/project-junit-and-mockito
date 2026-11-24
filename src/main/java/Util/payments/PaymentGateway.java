package Util.payments;

public interface PaymentGateway {

    PaymentResponse requestPayment(PaymentRequest request);
}
