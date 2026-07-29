package com.example.employee_management_system.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailSender;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.stereotype.Service;

@Service
public class MailService {
    @Autowired
    private MailSender mailSender;

    public void sendWelcomeMail(String toemail, String employeeName, String designation, String department){
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toemail);
        message.setSubject("Welcome to Employee Management System");
        message.setText(
                "Hello "+ employeeName +",\n\n"+
                        "Welcome to our company.\n\n"+
                        "Designation "+designation+"\n"+
                        "Department "+department+"\n"+
                        "We wish you a very welcome to our company"+
                        "Regards, \n HR team"
        );
        mailSender.send(message);
    }

}
