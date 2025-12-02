package com.example.RazorPay1.Controller;

import com.example.RazorPay1.Model.*;
import com.example.RazorPay1.Repository.paymentdetailrepo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@RestController
@RequestMapping("/OrderDetails")

public class controller {
    private final WebClient razorPay;
    private final orderIdFetch orderIdFetch;
    private final paymentdetailrepo repo;
    public controller(WebClient razorPay, orderIdFetch orderIdFetch, paymentdetailrepo repo) {
        this.razorPay = razorPay;
        this.orderIdFetch = orderIdFetch;
        this.repo=repo;
    }


    @PostMapping("/customer")
    public Mono<customerResponseDto> createCustomers(@RequestBody customerRequestDto customers)
    {
        return razorPay.post()
                .uri("/customers")
                .bodyValue(customers)
                .retrieve()
                .bodyToMono(customerResponseDto.class);
    }


//    @PostMapping("/order")
//    public Mono<OrderResponseDto> createOrders(@RequestBody orderRequestDto orders) {
//        return razorPay.post()
//                .uri("/orders")
//                .bodyValue(orders)
//                .retrieve()
//                .bodyToMono(OrderResponseDto.class);
//    }

    @PostMapping("/order")
    public Mono<OrderResponseDto> getOrders(@RequestBody orderRequestDto orders)
    {
        return razorPay.post()
                .uri("/orders")
                .bodyValue(orders)
                .retrieve()
                .bodyToMono(OrderResponseDto.class)
                .doOnNext(order->orderIdFetch.setOrder_id(Mono.just(order.getId())));

    }

    @PostMapping("/payment/card")
    public Mono<String> processCard(@RequestBody cardDto dto) {
        orderRequestDto orderRequest = new orderRequestDto();
        orderRequest.setAmount(dto.getAmount());
        orderRequest.setCurrency(dto.getCurrency());
        orderRequest.setReceipt("Receipt no. 1");

        Map<String, String> notes = new HashMap<>();
        notes.put("notes_key_1", "Tea, Earl Grey, Hot");
        notes.put("notes_key_2", "Tea, Earl Grey… decaf.");
        orderRequest.setNotes(notes);

        return razorPay.post()
                .uri("/orders")
                .bodyValue(orderRequest)
                .retrieve()
                .bodyToMono(OrderResponseDto.class)
                .flatMap(order -> {
                    dto.setOrderId(order.getId());

                    return razorPay.post()
                            .uri("/payments/create")
                            .bodyValue(dto)
                            .retrieve()
                            .bodyToMono(String.class)
                            .flatMap(html -> {
                                // Step 1: Extract payment_id
                                Matcher matcher = Pattern.compile("payment_id: '([^']+)'").matcher(html);
                                if (!matcher.find()) {
                                    return Mono.error(new IllegalStateException("Payment ID not found in HTML"));
                                }
                                String paymentId = matcher.group(1);

                                // Step 2: Save pending transaction
                                paymentdata tx = new paymentdata(
                                        null,
                                        paymentId,
                                        dto.getOrderId(),
                                        "pending",
                                        dto.getAmount(),
                                        null,
                                        null
                                );

                                return repo.save(tx)
                                        // Step 3: Return the original HTML to the user
                                        .thenReturn(html);
                            });
                });
    }


    @PostMapping("/payment/upi")
    public Mono<String> processUpi(@RequestBody upiDto dto) {
        orderRequestDto orderRequest = new orderRequestDto();
        orderRequest.setAmount(dto.getAmount());
        orderRequest.setCurrency(dto.getCurrency());
        orderRequest.setReceipt("Receipt no. 1");

        Map<java.lang.String, java.lang.String> notes = new HashMap<>();
        notes.put("notes_key_1", "Tea, Earl Grey, Hot");
        notes.put("notes_key_2", "Tea, Earl Grey… decaf.");
        orderRequest.setNotes(notes);

        return razorPay.post()
                .uri("/orders")
                .bodyValue(orderRequest)
                .retrieve()
                .bodyToMono(OrderResponseDto.class)
                .flatMap(order -> {
                    dto.setOrderId(order.getId());

                    return razorPay.post()
                            .uri("/payments/create")
                            .bodyValue(dto)
                            .retrieve()
                            .bodyToMono(java.lang.String.class)
                            .flatMap(html -> {

                                Pattern pattern = Pattern.compile("\"payment_id\"\\s*:\\s*\"([^\"]+)\"");
                                Matcher matcher = pattern.matcher(html);
                                if (!matcher.find()) {
                                    return Mono.error(new IllegalStateException("Payment ID not found in HTML"));
                                }
                                java.lang.String paymentId = matcher.group(1);


                                paymentdata tx = new paymentdata(
                                        null,
                                        paymentId,
                                        dto.getOrderId(),
                                        "pending",
                                        dto.getAmount(),
                                        null,
                                        null
                                );

                                return repo.save(tx)

                                        .thenReturn(html);
                            });
                });
    }









    }
