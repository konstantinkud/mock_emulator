package com.example.newMock.controller;
import com.example.newMock.model.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;
import java.math.BigDecimal;
import java.util.concurrent.ThreadLocalRandom;

@RestController
public class MainController {

    private Logger log = LoggerFactory.getLogger(MainController.class);
    private ObjectMapper mapper = new ObjectMapper();

    @PostMapping(
            value = "/info/postBalances",
            produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    public Object postBalances(@RequestBody RequestDTO requestDTO) {

        try {

            String RqUID = requestDTO.getRqUID();
            String ClientId = requestDTO.getClientId();
            String Account = requestDTO.getAccount();

            char currencyType = ClientId.charAt(0);
            String currency;
            BigDecimal maxLimit;

            switch (currencyType) {
                case '8':
                    currency = "UE";
                    maxLimit = new BigDecimal(2000);
                    break;
                case '9':
                    currency = "EU";
                    maxLimit = new BigDecimal(1000);
                    break;
                default:
                    currency = "RUB";
                    maxLimit = new BigDecimal(10000);
                    break;
            }

            BigDecimal randomBalance = BigDecimal.valueOf(Math.random()).multiply(maxLimit);
            String balance = String.format("%.2f", randomBalance);

            ResponseDTO responseDTO = new ResponseDTO(
                    RqUID,
                    ClientId,
                    Account,
                    currency,
                    balance,
                    maxLimit.toString()
            );

            log.info("\n*********** ResponseDTO ***********" + mapper.writerWithDefaultPrettyPrinter().writeValueAsString(responseDTO));

            // имитация задержки ответа сервиса
            Thread.sleep(ThreadLocalRandom.current().nextLong(1000, 2000));

            return responseDTO;

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}
