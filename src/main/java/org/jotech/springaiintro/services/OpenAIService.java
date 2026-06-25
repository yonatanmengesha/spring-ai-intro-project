package org.jotech.springaiintro.services;

import org.jotech.springaiintro.model.Answer;
import org.jotech.springaiintro.model.GetCapitalRequest;
import org.jotech.springaiintro.model.GetCapitalResponse;
import org.jotech.springaiintro.model.Question;

public interface OpenAIService {

    String getAnswer(String question);
    Answer getAnswer(Question question);

  //  Answer getCapital(GetCapitalRequest getCapitalRequest);

    GetCapitalResponse getCapital(GetCapitalRequest getCapitalRequest);
    Answer getCapitalWithInfo(GetCapitalRequest getCapitalRequest);
}
