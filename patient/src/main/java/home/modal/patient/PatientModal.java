package home.modal.patient;

// <-- Replace with your actual package name

public class PatientModal {
    public String name;
    public String age;
    public String address;
    public String blood;
    public String email;
    public String contact;
    public String gender;
    public String imageUrl;
    public String password;

    public PatientModal() {
        // No-arg constructor (required for frameworks like Firebase, JavaFX binding
        // etc.)
    }

    public PatientModal(String name, String age, String address, String blood,
            String email, String contact, String gender, String password, String imageUrl) {
        this.name = name;
        this.age = age;
        this.address = address;
        this.blood = blood;
        this.email = email;
        this.contact = contact;
        this.gender = gender;
        this.password = password;
        this.imageUrl = imageUrl;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public String getage() {
        return age;
    }

    public String getaddress() {
        return address;
    }

    public String getblood() {
        return blood;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {

        return password;
    }
    // public void setEmail(String email) {
    // this.email = email;
    // }

    public String getcontact() {
        return contact;
    }

    // public void setPhone(String phone) {
    // this.phone = phone;
    // }

    public String getgender() {
        return gender;
    }

    // public void setPayment(String payment) {
    // this.payment = payment;
    // }

    public String getImageUrl() {
        return imageUrl;
    }

}
