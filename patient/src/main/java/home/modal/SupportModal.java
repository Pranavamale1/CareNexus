package home.modal;

public class SupportModal {
    private String email;
    private String issue;
    private String message;

    public SupportModal() {}  // Empty constructor needed for Firestore

    // Getters and setters
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getIssue() { return issue; }
    public void setIssue(String issue) { this.issue = issue; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    @Override
    public String toString() {
        return "SupportModal{" +
                "email='" + email + '\'' +
                ", issue='" + issue + '\'' +
                ", message='" + message + '\'' +
                '}';
    }
}