package com.levelleet.levelleet_backend.dto;

public class AnswerSummaryResponse {

    private Long totalAttempted;
    private Long correctAnswers;
    private Long incorrectAnswers;
    private Integer totalPoints;
    private Double accuracyPercentage;

    public AnswerSummaryResponse() {
    }

    public AnswerSummaryResponse(
            Long totalAttempted,
            Long correctAnswers,
            Long incorrectAnswers,
            Integer totalPoints,
            Double accuracyPercentage) {

        this.totalAttempted = totalAttempted;
        this.correctAnswers = correctAnswers;
        this.incorrectAnswers = incorrectAnswers;
        this.totalPoints = totalPoints;
        this.accuracyPercentage = accuracyPercentage;
    }

    public Long getTotalAttempted() {
        return totalAttempted;
    }

    public void setTotalAttempted(Long totalAttempted) {
        this.totalAttempted = totalAttempted;
    }

    public Long getCorrectAnswers() {
        return correctAnswers;
    }

    public void setCorrectAnswers(Long correctAnswers) {
        this.correctAnswers = correctAnswers;
    }

    public Long getIncorrectAnswers() {
        return incorrectAnswers;
    }

    public void setIncorrectAnswers(Long incorrectAnswers) {
        this.incorrectAnswers = incorrectAnswers;
    }

    public Integer getTotalPoints() {
        return totalPoints;
    }

    public void setTotalPoints(Integer totalPoints) {
        this.totalPoints = totalPoints;
    }

    public Double getAccuracyPercentage() {
        return accuracyPercentage;
    }

    public void setAccuracyPercentage(Double accuracyPercentage) {
        this.accuracyPercentage = accuracyPercentage;
    }
}
