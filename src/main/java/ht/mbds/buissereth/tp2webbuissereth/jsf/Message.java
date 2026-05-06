package ht.mbds.buissereth.tp2webbuissereth.jsf;

import java.io.Serializable;

public class Message implements Serializable {
    private String role;
    private String texte;

    public Message() {}

    public Message(String role, String texte) {
        this.role = role;
        this.texte = texte;
    }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getTexte() { return texte; }
    public void setTexte(String texte) { this.texte = texte; }
}
