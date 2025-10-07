package com.email.emailgenerator_AI.controller;

import com.email.emailgenerator_AI.model.Emailrequest;
import com.email.emailgenerator_AI.service.emailservice;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/email")
@AllArgsConstructor
@CrossOrigin(origins = "*")
public class emailcontroller {

    private final emailservice emailservice;
    @PostMapping("/generate")
    public ResponseEntity<String>GenerateEmail(@RequestBody Emailrequest emailrequest){
        String response= emailservice.generateemailreply(emailrequest);
        return  ResponseEntity.ok(response);
    }

}
