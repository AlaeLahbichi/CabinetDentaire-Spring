package com.example.CabinetDentaire.DTO;

public class AvisDTO {

    private String texte ;
    private String note ; 
    private String email ;

    public AvisDTO(String texte, String note, String email) {
        this.texte = texte;
        this.note = note;
        this.email = email;
    }
    
    public String getTexte() {
        return texte;
    }
    public void setTexte(String texte) {
        this.texte = texte;
    }
    public String getNote() {
        return note;
    }
    public void setNote(String note) {
        this.note = note;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    
}
