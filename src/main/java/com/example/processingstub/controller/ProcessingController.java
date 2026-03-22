package com.example.processingstub.controller;

import com.example.processingstub.model.*;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
public class ProcessingController {

    private static final Logger log = LoggerFactory.getLogger(ProcessingController.class);

    private final MeterRegistry meterRegistry;

    @Value("${stub.delay.seconds:1}")
    private int delaySeconds;

    public ProcessingController(MeterRegistry meterRegistry) {
        this.meterRegistry = meterRegistry;
    }

    @GetMapping("/v2/checkAccount")
    public ResponseEntity<AccountCheckResponse> checkAccount(@RequestParam String acc, @RequestParam int days) {

        log.info("GET /v2/checkAccount called with acc={}, days={}", acc, days);
        meterRegistry.counter("api.checkaccount.calls").increment();

        AccountCheckResponse response = new AccountCheckResponse();
        response.setAccount(acc);

        char lastChar = acc.charAt(acc.length() - 1);
        boolean isVip = Character.isDigit(lastChar) && (Character.getNumericValue(lastChar) % 2 != 0);
        response.setVipClient(isVip);
        response.setBlocked(false);
        response.setInn(acc + "111");

        List<Debt> debts = new ArrayList<>();
        String[] descriptions = {"parking", "gkh", "credit", "tax", "fine"};

        for (int i = 0; i < days; i++) {
            Debt debt = new Debt();
            debt.setSum(1000 * (2 * i + 1));
            debt.setDescription(descriptions[i % descriptions.length]);
            debts.add(debt);
        }
        response.setDebt(debts);

        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
    }

    @PostMapping("/v2/payment")
    public ResponseEntity<PaymentResponse> makePayment(@RequestHeader("BankCode") String bankCode, @RequestBody PaymentRequest request) {

        log.info("POST /v2/payment called with bankCode={}, request={}", bankCode, request);
        meterRegistry.counter("api.payment.calls").increment();

        int sumOfDigits = bankCode.chars()
                .filter(Character::isDigit)
                .map(Character::getNumericValue)
                .sum();

        int telecomCount = sumOfDigits > 0 ? sumOfDigits : 1;

        List<String> telecom = new ArrayList<>();
        for (int i = 0; i < telecomCount; i++) {
            telecom.add(generateRandomString());
        }

        PaymentResponse.Contact contact = createContact(telecom);

        PaymentResponse response = new PaymentResponse();
        response.setTransactionId(request.getTransactionId());
        response.setBankBik(generateBankBik());
        response.setStatus("accepted");
        response.setContact(Collections.singletonList(contact));

        HttpHeaders headers = new HttpHeaders();
        headers.add("ProcessingTIme", LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")));

        return ResponseEntity.status(HttpStatus.OK).headers(headers).body(response);
    }

    @DeleteMapping("/v1/transactions/cleare/{id}")
    public ResponseEntity<String> clearTransaction(@PathVariable String id) throws InterruptedException {

        log.info("DELETE /v1/transactions/cleare/{} called, delaying for {} seconds", id, delaySeconds);
        meterRegistry.counter("api.clear.calls").increment();

        Thread.sleep(delaySeconds * 1000L);
        log.info("Transaction {} cleared successfully", id);

        return ResponseEntity.status(100).body("deleted success");
    }

    private PaymentResponse.Contact createContact(List<String> telecom) {
        PaymentResponse.Contact contact = new PaymentResponse.Contact();
        contact.setName("HL pay company");
        contact.setTelecom(telecom);
        return contact;
    }

    private String generateBankBik() {
        Random random = new Random();
        StringBuilder bik = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            bik.append(random.nextInt(10));
        }
        return bik.toString();
    }

    private String generateRandomString() {
        String chars = "abcdefghijklmnopqrstuvwxyz0123456789";
        Random random = new Random();
        int length = 6 + random.nextInt(5);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }
}