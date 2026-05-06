package ht.mbds.buissereth.tp2webbuissereth.jsf;

import ht.mbds.buissereth.tp2webbuissereth.llm.LlmClient;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;

@Named
@ViewScoped
public class Bb implements Serializable {

    private String question;
    private String reponse;
    private String systemRole;
    private StringBuilder conversationFull;
    private boolean conversationStarted;
    private Map<String, String> rolesSysteme;

    @Inject
    private LlmClient llmClient;

    @PostConstruct
    public void init() {
        this.nouveauChat();

        this.rolesSysteme = new LinkedHashMap<>();
        this.rolesSysteme.put("Assistant standard", "Tu es un assistant utile et poli.");
        this.rolesSysteme.put("Expert Java", "Tu es un expert en Java et Jakarta EE.");
        this.rolesSysteme.put("Poète", "Tu es un poète qui répond en rimes.");
    }

    public String nouveauChat() {
        this.question = "";
        this.reponse = "";
        this.systemRole = "Tu es un assistant utile et poli.";
        this.conversationFull = new StringBuilder();
        this.conversationStarted = false;
        // Si ton LlmClient a une méthode pour vider la mémoire, appelle-la ici
        return null;
    }

    public void envoyer() {
        if (question == null || question.trim().isEmpty()) return;

        if (!conversationStarted) {
            llmClient.setSystemRole(systemRole);
            conversationStarted = true;
        }

        // 1. Ajouter la question à l'historique
        conversationFull.append("MOI: ").append(question).append("\n\n");

        try {
            // 2. Récupérer la réponse
            this.reponse = llmClient.envoyer(question);

            // 3. Ajouter la réponse à l'historique
            conversationFull.append("IA: ").append(reponse).append("\n");
            conversationFull.append("-----------------------------------\n\n");
        } catch (Exception e) {
            this.reponse = "Erreur : " + e.getMessage();
        }

        this.question = ""; // Vider le champ question après envoi
    }

    public boolean isRoleSystemeChangeable() {
        return !conversationStarted;
    }

    // Ton XHTML utilise #{bb.roleSysteme} (sans le 's' à la fin pour la valeur sélectionnée)
    public String getRoleSysteme() {
        return systemRole;
    }

    public void setRoleSysteme(String roleSysteme) {
        this.systemRole = roleSysteme;
    }

    public String getConversation() {
        return conversationFull.toString();
    }

    // --- Getters et Setters standards ---

    public String getQuestion() { return question; }
    public void setQuestion(String question) { this.question = question; }

    public String getReponse() { return reponse; }
    public void setReponse(String reponse) { this.reponse = reponse; }

    public Map<String, String> getRolesSysteme() { return rolesSysteme; }
}