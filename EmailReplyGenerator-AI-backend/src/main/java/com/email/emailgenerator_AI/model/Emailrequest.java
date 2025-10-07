package com.email.emailgenerator_AI.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Emailrequest {
    private String emailContent;
    private String tone;
}
