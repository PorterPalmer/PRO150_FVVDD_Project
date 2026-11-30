package edu.neumont.pro100.models.classes;

public class Question {

    public String question;
    public String answer;

    public Question(String question, String answer) {
        setQuestion(question);
        setAnswer(answer);
    }

    public String getQuestion() {

        return question;

    }

    private void setQuestion(String question) {

        if (question.isBlank()) {

            throw new IllegalArgumentException("Argument 'question' cannot be blank, or contain only whitespace.");

        } else {

            this.question = question;

        }
    }

    public String getAnswer() {

        return answer;

    }

    private void setAnswer(String answer) {

        if (answer.isBlank()) {

            throw new IllegalArgumentException("Argument 'answer' cannot be blank, or contain only whitespace.");

        } else {

            this.answer = answer;

        }
    }

    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();

        sb.append("|| Question: ").append(getQuestion()).append(" ||\n");
        sb.append("|| Answer: ").append(getAnswer()).append(" ||\n");

        return sb.toString();
    }

}
