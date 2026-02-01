package com.project.course_service.exception;


public class CustomException extends RuntimeException {

    public CustomException(String mssg){
        super(mssg);
    }

    public CustomException(String mssg, Throwable cause){
        super(mssg, cause);
    }


}
