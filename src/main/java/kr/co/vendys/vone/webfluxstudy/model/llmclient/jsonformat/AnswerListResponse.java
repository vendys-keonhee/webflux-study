package kr.co.vendys.vone.webfluxstudy.model.llmclient.jsonformat;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class AnswerListResponse {

    private List<String> answerList;

    @Override
    public String toString() {
        return String.join("\n\n", answerList);
    }
}
