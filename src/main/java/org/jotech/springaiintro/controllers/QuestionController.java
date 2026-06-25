package org.jotech.springaiintro.controllers;

import org.jotech.springaiintro.model.Answer;
import org.jotech.springaiintro.model.GetCapitalRequest;
import org.jotech.springaiintro.model.GetCapitalResponse;
import org.jotech.springaiintro.model.Question;
import org.jotech.springaiintro.services.OpenAIService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class QuestionController {

   private final  OpenAIService openAIService;

    public QuestionController(OpenAIService openAIService) {
        this.openAIService = openAIService;
    }

    @PostMapping("/ask")
    public Answer askQuestion(@RequestBody  Question question){

        return openAIService.getAnswer(question);
    }


//    @PostMapping("/capital")
//    public Answer getCapital(@RequestBody  GetCapitalRequest getCapitalRequest){
//
//        return openAIService.getCapital(getCapitalRequest);
//
//    }

    @PostMapping("/capital")
    public GetCapitalResponse getCapital(@RequestBody  GetCapitalRequest getCapitalRequest){

        return openAIService.getCapital(getCapitalRequest);

    }

    @PostMapping("/capitalwithinfo")
    public  Answer getCapitalWithInfo(@RequestBody  GetCapitalRequest getCapitalRequest){

        return openAIService.getCapitalWithInfo(getCapitalRequest);

    }
}
