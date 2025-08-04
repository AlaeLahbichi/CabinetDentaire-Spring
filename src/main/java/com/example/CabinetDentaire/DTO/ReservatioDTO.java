package com.example.CabinetDentaire.DTO;

import java.time.LocalDate;

public class ReservatioDTO {

    private String patientName ; 
    private String patientPhone ; 
    private String patientEmail ; 
    private String visitType ; 
    private LocalDate appointmentDate ;  
    private String consultationReason ; 
    private String appointmentTime ; 
    private int user_id ;
    
    public String getPatientName() {
        return patientName;
    }
    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }
    public String getPatientPhone() {
        return patientPhone;
    }
    public void setPatientPhone(String patientPhone) {
        this.patientPhone = patientPhone;
    }
    public String getPatientEmail() {
        return patientEmail;
    }
    public void setPatientEmail(String patientEmail) {
        this.patientEmail = patientEmail;
    }
    public String getVisitType() {
        return visitType;
    }
    public void setVisitType(String visitType) {
        this.visitType = visitType;
    }
    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }
    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }
    public String getConsultationReason() {
        return consultationReason;
    }
    public void setConsultationReason(String consultationReason) {
        this.consultationReason = consultationReason;
    }
    public String getAppointmentTime() {
        return appointmentTime;
    }
    public void setAppointmentTime(String appointmentTime) {
        this.appointmentTime = appointmentTime;
    }
    public int getUser_id() {
        return user_id;
    }
    public void setUser_id(int user_id) {
        this.user_id = user_id;
    } 

    
}
