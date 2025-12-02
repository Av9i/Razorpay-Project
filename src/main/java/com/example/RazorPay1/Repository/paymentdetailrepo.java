package com.example.RazorPay1.Repository;

import com.example.RazorPay1.Model.paymentdata;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface paymentdetailrepo extends ReactiveCrudRepository<paymentdata,String>{
    Mono<paymentdata> findByPaymentId(String id);
    Flux<paymentdata> findByPaymentStatus(String status);
    Mono<paymentdata> findById(String txnId);
}
