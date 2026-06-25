package org.jotech.springaiintro.services;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.jotech.springaiintro.model.Answer;
import org.jotech.springaiintro.model.GetCapitalRequest;
import org.jotech.springaiintro.model.GetCapitalResponse;
import org.jotech.springaiintro.model.Question;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Objects;

@Service
public class OpenAIServiceImpl implements OpenAIService {

    private final ChatModel chatModel;

    public OpenAIServiceImpl(ChatModel chatModel) {
        this.chatModel = chatModel;
    }


    @Override
    public Answer getAnswer(Question question) {

        System.out.println("I was called");

        PromptTemplate promptTemplate = new PromptTemplate(question.question());
        Prompt prompt = promptTemplate.create();

        ChatResponse response = chatModel.call(prompt);

        return new Answer(response.getResult().getOutput().getText());
    }

    @Value("classpath:templates/get-capital-prompt.st")
    private Resource getCapitalPrompt;

    @Value("classpath:templates/get-capital-with-info-prompt.st")
    private Resource getCapitalPromptWithInfo;

    @Autowired
    private ObjectMapper objectMapper;


//    @Override
//    public Answer getCapital(GetCapitalRequest getCapitalRequest) {
//
//        //PromptTemplate promptTemplate = new PromptTemplate("What is the Captial of " + getCapitalRequest.stateOrCountry() + "?");
//
//        BeanOutputConverter<GetCapitalResponse>  converter = new BeanOutputConverter<>(GetCapitalResponse.class);
//        String format = converter.getFormat();
//        System.out.println("format: \n" + format);
//
//
//        PromptTemplate promptTemplate = new PromptTemplate(getCapitalPrompt);
//        Prompt prompt = promptTemplate.create(Map.of("stateOrCountry",getCapitalRequest.stateOrCountry()
//        ,"format",format));
//        ChatResponse chatResponse = chatModel.call(prompt);
//
//      //  return  new Answer(chatResponse.getResult().getOutput().getText());
//
//        System.out.println(chatResponse.getResult().getOutput().getText());
//
//        String responseString;
//
//        try{
//
//            JsonNode jsonNode = objectMapper.readTree(chatResponse.getResult().getOutput().getText());
//            responseString = jsonNode.get("answer").asText();
//
//        } catch (JsonProcessingException e) {
//            throw new RuntimeException(e);
//        }
//
//        return  new Answer(responseString);
//
//    }

    @Override
    public GetCapitalResponse getCapital(GetCapitalRequest getCapitalRequest) {

        //PromptTemplate promptTemplate = new PromptTemplate("What is the Captial of " + getCapitalRequest.stateOrCountry() + "?");

        BeanOutputConverter<GetCapitalResponse>  converter = new BeanOutputConverter<>(GetCapitalResponse.class);
        String format = converter.getFormat();
        System.out.println("format: \n" + format);


        PromptTemplate promptTemplate = new PromptTemplate(getCapitalPrompt);
        Prompt prompt = promptTemplate.create(Map.of("stateOrCountry",getCapitalRequest.stateOrCountry()
                ,"format",format));
        ChatResponse chatResponse = chatModel.call(prompt);

        System.out.println(chatResponse.getResult().getOutput().getText());


        return  converter.convert(Objects.requireNonNull(chatResponse.getResult().getOutput().getText()));

    }


    @Override
    public Answer getCapitalWithInfo(GetCapitalRequest getCapitalRequest) {
        PromptTemplate promptTemplate = new PromptTemplate(getCapitalPromptWithInfo);
        Prompt prompt = promptTemplate.create(Map.of("stateOrCountry",getCapitalRequest.stateOrCountry()));
        ChatResponse chatResponse = chatModel.call(prompt);

        return new Answer(chatResponse.getResult().getOutput().getText());
    }

    @Override
    public String getAnswer(String question) {

        PromptTemplate promptTemplate = new PromptTemplate(question);
        Prompt prompt = promptTemplate.create();

        ChatResponse response = chatModel.call(prompt);

        return response.getResult().getOutput().getText();
    }


}
