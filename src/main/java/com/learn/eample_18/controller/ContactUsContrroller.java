package com.learn.eample_18.controller;

import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.bind.annotation.RequestMethod;

import com.learn.eample_18.model.Contact;
import com.learn.eample_18.service.ContactService;

@Controller
public class ContactUsContrroller {
    private static Logger log = Logger.getLogger(ContactUsContrroller.class.getName());
    //logger is used to log messages for a specific system or application component.
    //ContactUsContrroller.class.getName() gets the name of the class to associate log messages with it.
    //getLogger is a static method that retrieves a logger instance for the specified name.
    
    private final ContactService contactService;
    //contactService is a service class that handles business logic related to contact messages.
    @Autowired
    //@Autowired is used for automatic dependency injection.
    public ContactUsContrroller(ContactService contactService) {
      // Constructor to initialize ContactService

        this.contactService = contactService;
        // Assign the injected ContactService to the class field
    }

    @RequestMapping("/contact")
    public String displayContactUsPage() {
        return "contact.html";
    }

//       @RequestMapping(value = "/saveMsg", method = RequestMethod.POST)
//       //@PostMapping("/saveMsg") == @RequestMapping(value = "/saveMsg", method=org.springframework.web.bind.annotation.RequestMethod.POST)
//     public ModelAndView saveMessage(@RequestParam String name,
//                               @RequestParam String email,
//                               @RequestParam String mobileNum,
//                               @RequestParam String subject,
//                               @RequestParam String message) {
//         // ModelAndView is a class that holds both the model data and the view name.
//         // @RequestParam is used to bind HTTP request parameters to method parameters.
//         // @RequestParam(name="name") String name  ==> if the parameter name is different from the form field name
//         // Here, you can process the form data as needed (e.g., save to database, send email, etc.)
//        log.info("Received message from: " + name);
//        log.info("Mobile Number: " + mobileNum);
//        log.info("Email: " + email);
//        log.info("Subject: " + subject);
//        log.info("Message: " + message);

//         // Redirect to a thank you page or back to the contact page
//         return new ModelAndView("redirect:/contact");

// }

@RequestMapping(value = "/saveMsg", method = RequestMethod.POST)  
public ModelAndView saveMessages(Contact contact) {
    // ModelAndView is a class that holds both the model data and the view name.
    // Here, you can process the form data as needed (e.g., save to database, send email, etc.)
    
    contactService.saveMessageDetails(contact);

    // Redirect to a thank you page or back to the contact page
    return new ModelAndView("redirect:/contact"); 

}

}
