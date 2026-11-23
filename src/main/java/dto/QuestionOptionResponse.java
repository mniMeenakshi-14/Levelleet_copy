package com.levelleet.levelleet_backend.dto;

public class QuestionOptionResponse {

    private Long optionId;
    private Long questionId;
    private String optionText;
    private Integer optionOrder;

    public QuestionOptionResponse(
            Long optionId,
            Long questionId,
            String optionText,
            Integer optionOrder) {

        this.optionId = optionId;
        this.questionId = questionId;
        this.optionText = optionText;
        this.optionOrder = optionOrder;
    }

    public Long getOptionId() {
        return optionId;
    }

    public Long getQuestionId() {
        return questionId;
    }

    public String getOptionText() {
        return optionText;
    }

    public Integer getOptionOrder() {
        return optionOrder;
    }
}
