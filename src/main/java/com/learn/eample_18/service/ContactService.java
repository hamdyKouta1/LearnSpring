package com.learn.eample_18.service;

import java.util.logging.Logger;

import org.springframework.stereotype.Service;

import com.learn.eample_18.model.Contact;

@Service
public class ContactService {

Logger log = Logger.getLogger(ContactService.class.getName());
    public boolean saveMessageDetails(Contact contact){
        boolean isSaved = true;

        log.info("Contact details saved: " + contact.toString());
        return isSaved;

    }

}
