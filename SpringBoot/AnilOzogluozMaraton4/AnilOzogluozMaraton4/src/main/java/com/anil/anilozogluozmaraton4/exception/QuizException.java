package com.anil.anilozogluozmaraton4.exception;

public class QuizException extends RuntimeException {
    private ErrorType errorType;

    public QuizException(ErrorType errorType) {
        super(errorType.getMessage());
        this.errorType = errorType;
    }

    public ErrorType getErrorType() {
        return errorType;
    }
}