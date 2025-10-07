package com.email.emailgenerator_AI.service;

import com.email.emailgenerator_AI.model.Emailrequest;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Service
public class emailservice {

    private final WebClient webClient;
    @Value("${gemini.api.url}")
    private String geminiApiUrl;
    @Value("${gemini.api.key}")
    private String GeminiApiKey;

    public emailservice( WebClient.Builder webClientbuilder) {
        this.webClient = webClientbuilder.baseUrl("https://generativelanguage.googleapis.com/v1beta").build();
    }

    public String generateemailreply(Emailrequest emailrequest){



        //get a response
         String prompt=buildprompt(emailrequest);  //build the prompt

        // craft the request
        Map<String,Object> requestBody =Map.of(
                "contents", new Object[]{
                        Map.of("parts",new Object[]{
                                Map.of("text",prompt)
                        })
                }
        );
        // post request and get response
        String response= webClient.post()
                .uri(uriBuilder -> uriBuilder
                        .path(geminiApiUrl)
                        .queryParam("key",GeminiApiKey)
                        .build())
                .header("Content-Type","application/json")
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(String.class)
                .block();

        // extract response and return
        return extractResponseContent(response);


    }

    private String extractResponseContent(String response) {
        try {
            ObjectMapper mapper=new ObjectMapper();
            JsonNode rootNode=mapper.readTree(response);
            return rootNode.path("candidates")
                    .get(0)
                    .path("content")
                    .path("parts")
                    .get(0)
                    .path("text")
                    .asText();
        } catch (Exception e){
            return "Error processing request: " + e.getMessage();
        }
    }
    private String buildprompt(Emailrequest emailrequest) {
        StringBuilder prompt=new StringBuilder();
        prompt.append("generate a professional email reply for the following email content . please don't give a subject line ");
        if(emailrequest.getTone()!=null && !emailrequest.getTone().isEmpty()){
            prompt.append("Use a ").append(emailrequest.getTone()).append(" tone.");
        }
        prompt.append("\n Original email:  \n").append(emailrequest.getEmailContent());

        return prompt.toString();
    }
}
