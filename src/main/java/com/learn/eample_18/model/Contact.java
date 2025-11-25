package com.learn.eample_18.model;

import lombok.Data;

@Data
public class Contact {
    //Contact Model Class with fields: name, email, mobileNum, subject, message
    //POJO class with getters and setters

    private String name;
    private String email;
    private String mobileNum;
    private String subject;
    private String message;

}
