package com.learn.eample_18.service;

import java.util.logging.Logger;

import org.springframework.stereotype.Service;

import com.learn.eample_18.model.Contact;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ContactService {


    public boolean saveMessageDetails(Contact contact){
        boolean isSaved = true;

        log.info("Contact details saved: " + contact.toString());
        return isSaved;

    }

}
