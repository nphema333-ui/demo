package com.testCases;
import com.screenshots.ScreenshotListener;

import java.io.IOException;
import java.io.InputStreamReader;
import java.security.GeneralSecurityException;
import java.time.Duration;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;
import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.extensions.java6.auth.oauth2.AuthorizationCodeInstalledApp;
import com.google.api.client.extensions.jetty.auth.oauth2.LocalServerReceiver;
import com.google.api.client.googleapis.auth.oauth2.GoogleAuthorizationCodeFlow;
import com.google.api.client.googleapis.auth.oauth2.GoogleClientSecrets;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.client.util.store.FileDataStoreFactory;
import com.google.api.services.gmail.Gmail;
import com.google.api.services.gmail.GmailScopes;
import com.google.api.services.gmail.model.ListMessagesResponse;
import com.google.api.services.gmail.model.Message;
import com.google.api.services.gmail.model.MessagePartHeader;
import com.pageObjects.ContactPage;
import com.pageObjects.HomePage;
@Listeners(ScreenshotListener.class)
public class TC003_ContactTest {

    public WebDriver driver;
    private Faker faker;

    @BeforeClass
    public void setup() {
        faker = new Faker();

        ChromeOptions options = new ChromeOptions();
        options.setCapability("unhandledPromptBehavior", "dismiss and notify");
        driver = new ChromeDriver(options);
        
        if (driver != null) {
            System.out.println("WebDriver is initialized successfully.");
        } else {
            System.out.println("WebDriver is null.");
        }
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.demoblaze.com/");
        driver.manage().window().maximize();
    }

    @AfterClass
    public void teardown() {
        driver.quit();
    }

    @Test
    public void verify_Contact() throws IOException, GeneralSecurityException, InterruptedException {
        
        
        //String randomEmail = faker.internet().emailAddress();
    	String randomEmail = "pavijnv2002@gmail.com";
        String randomName = faker.name().fullName(); 
        String randomMessage = faker.lorem().sentence(); 

       
        System.out.println("Generated Email: " + randomEmail);
        System.out.println("Generated Name: " + randomName);
        System.out.println("Generated Message: " + randomMessage);
        
        HomePage hp = new HomePage(driver);
        hp.clickContact();

        ContactPage cp = new ContactPage(driver);	
        cp.setContactEmail(randomEmail); 
        cp.setContactName(randomName);   
        cp.setMessage(randomMessage);    
        cp.clickSendMessage();
        
        final NetHttpTransport HTTP_TRANSPORT = GoogleNetHttpTransport.newTrustedTransport();
        Gmail service = new Gmail.Builder(HTTP_TRANSPORT, GsonFactory.getDefaultInstance(), getCredentials(HTTP_TRANSPORT))
                .setApplicationName("Demoblaze Contact Test")
                .build();
        
        Thread.sleep(5000);
        checkForConfirmationEmail(service);
        
    }
    private Credential getCredentials(final NetHttpTransport HTTP_TRANSPORT) throws IOException {
      
        InputStreamReader in = new InputStreamReader(getClass().getResourceAsStream("/credentials.json"));
        GoogleClientSecrets clientSecrets = GoogleClientSecrets.load(GsonFactory.getDefaultInstance(), in);

        GoogleAuthorizationCodeFlow flow = new GoogleAuthorizationCodeFlow.Builder(
                HTTP_TRANSPORT, GsonFactory.getDefaultInstance(), clientSecrets, Collections.singletonList(GmailScopes.GMAIL_READONLY))
                .setDataStoreFactory(new FileDataStoreFactory(new java.io.File("tokens")))
                .setAccessType("offline")
                .build();

        LocalServerReceiver receiver = new LocalServerReceiver.Builder().setPort(8888).build();
        return new AuthorizationCodeInstalledApp(flow, receiver).authorize("user");
    }
    
    
    
    private void checkForConfirmationEmail(Gmail service) throws IOException {
        String user = "me";
        String query = "subject:\"Email Confirmation\" is:unread in:inbox";

        ListMessagesResponse messagesResponse = service.users().messages().list(user)
                .setQ(query)
                .setMaxResults(10L)
                .execute();

        List<Message> messages = messagesResponse.getMessages();

        if (messages == null || messages.isEmpty()) {
            System.out.println("No confirmation email found.");
        } else {
            System.out.println("Confirmation email received:");
            for (Message message : messages) {
                Message fullMessage = service.users().messages().get(user, message.getId())
                        .setFormat("full")
                        .execute();

                String subject = "Email Confirmation";
                String from = "1982jayamala";

                for (MessagePartHeader header : fullMessage.getPayload().getHeaders()) {
                    if (header.getName().equalsIgnoreCase("Subject")) {
                        subject = header.getValue();
                    } else if (header.getName().equalsIgnoreCase("From")) {
                        from = header.getValue();
                    }
                }

                System.out.printf("From: %s\nSubject: %s\n", from, subject);
            }
        }
    }
}
