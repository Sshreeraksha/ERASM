package com.erasm.erasm.dto;


public class RegistrationResponse {


    private Long registrationId;

    private String userName;

    private String userEmail;

    private String eventName;

    private String registrationDate;



    public RegistrationResponse() {

    }



    public RegistrationResponse(Long registrationId, String userName, 
                                String userEmail, String eventName, 
                                String registrationDate) {

        this.registrationId = registrationId;
        this.userName = userName;
        this.userEmail = userEmail;
        this.eventName = eventName;
        this.registrationDate = registrationDate;

    }



    public Long getRegistrationId() {
        return registrationId;
    }


    public void setRegistrationId(Long registrationId) {
        this.registrationId = registrationId;
    }



    public String getUserName() {
        return userName;
    }


    public void setUserName(String userName) {
        this.userName = userName;
    }



    public String getUserEmail() {
        return userEmail;
    }


    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }



    public String getEventName() {
        return eventName;
    }


    public void setEventName(String eventName) {
        this.eventName = eventName;
    }



    public String getRegistrationDate() {
        return registrationDate;
    }


    public void setRegistrationDate(String registrationDate) {
        this.registrationDate = registrationDate;
    }


}