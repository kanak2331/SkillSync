package com.ai.Resume.analyser.mail;


import sendinblue.ApiClient;
import sendinblue.ApiException;
import sendinblue.Configuration;
import sibApi.TransactionalEmailsApi;
import sibModel.SendSmtpEmail;
import sibModel.SendSmtpEmailSender;
import sibModel.SendSmtpEmailTo;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import java.util.Collections;

@Service
public class mailService {

   @Value("${apiKey}")
   private String apiKey;
    @Autowired
    private TemplateEngine templateEngine;

    public void sentVerifyOtp(String username,String email,String otp) throws MessagingException {

        String toEmail=email.substring(0,1)+"*********"+email.substring(email.indexOf("@"),email.length());
        Context context = new Context();
        context.setVariable("username",username);
        context.setVariable("email",toEmail);
        context.setVariable("otp",otp);

        String mgs = templateEngine.process("verify-otp",context);

        ApiClient apiClient = Configuration.getDefaultApiClient();
        apiClient.setApiKey(apiKey);

        TransactionalEmailsApi transactionalEmailsApi = new TransactionalEmailsApi(apiClient);

        SendSmtpEmail sendSmtpEmail = new SendSmtpEmail();
        sendSmtpEmail.setSender(new SendSmtpEmailSender().name("SkillSync").email("kanakk241@gmail.com"));
        sendSmtpEmail.setTo(Collections.singletonList(new SendSmtpEmailTo().name(username).email(email)));
        sendSmtpEmail.setSubject("SkillSync - Email verification OTP");
        sendSmtpEmail.setHtmlContent(mgs);

        try{
            transactionalEmailsApi.sendTransacEmail(sendSmtpEmail);
        } catch (ApiException e) {
            throw new RuntimeException(e);
        }



    }

    public void sentResetOtp(String username,String email,String otp) throws MessagingException {

        String toEmail=email.substring(0,1)+"*********"+email.substring(email.indexOf("@"),email.length());
        Context context = new Context();
        context.setVariable("username",username);
        context.setVariable("email",toEmail);
        context.setVariable("otp",otp);

        String mgs = templateEngine.process("reset-otp",context);

        ApiClient apiClient = Configuration.getDefaultApiClient();
        apiClient.setApiKey(apiKey);

        TransactionalEmailsApi transactionalEmailsApi = new TransactionalEmailsApi(apiClient);

        SendSmtpEmail sendSmtpEmail = new SendSmtpEmail();
        sendSmtpEmail.setSender(new SendSmtpEmailSender().name("SkillSync").email("kanakk241@gmail.com"));
        sendSmtpEmail.setTo(Collections.singletonList(new SendSmtpEmailTo().name(username).email(email)));
        sendSmtpEmail.setSubject("SkillSync - Reset password OTP");
        sendSmtpEmail.setHtmlContent(mgs);

        try{
            transactionalEmailsApi.sendTransacEmail(sendSmtpEmail);
        } catch (ApiException e) {
            throw new RuntimeException(e);
        }



    }


}
