package com.example.demo.controller;

import com.example.demo.model.dto.CardDetails;
import com.mysql.cj.util.StringUtils;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


import java.util.function.Predicate;



@RestController
@RequiredArgsConstructor
@RequestMapping("/CardDetails")
public class CardDetailsController {


    private static final Logger logger = LoggerFactory.getLogger(CardDetailsController.class);

    @PostMapping("/store")
    public ResponseEntity<?> store(@RequestBody CardDetails cardDetails) {

        logger.info("CardDetails : {}", cardDetails);

        return ResponseEntity.ok("Stored successfully");
    }



//    @GetMapping("/fetch")



}
