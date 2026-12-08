package co.ecommerce.payment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EnableJpaRepositories(basePackages = "co.ecommerce.payment.persistence")
@EntityScan(basePackages = "co.ecommerce.payment.persistence")
@SpringBootApplication
public class PaymentApplicationService {
  public static void main(String[] args) {
    SpringApplication.run(PaymentApplicationService.class, args);
  }
}
