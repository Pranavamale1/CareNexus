package home.modal.patient;

public class PatientOrganDonation {
    private String name;
    private String age;
    private String bloodGroup;
    private String organ;
    private String note;
    private String email;

    public PatientOrganDonation() {
        // Default constructor required for Firebase
    }

    public PatientOrganDonation(String name, String age, String bloodGroup, String organ, String note, String email) {
        this.name = name;
        this.age = age;
        this.bloodGroup = bloodGroup;
        this.organ = organ;
        this.note = note;
        this.email = email;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getAge() {
        return age;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getOrgan() {
        return organ;
    }

    public String getNote() {
        return note;
    }

    public String getEmail() {
        return email;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public void setOrgan(String organ) {
        this.organ = organ;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "PatientOrganDonation{" +
                "name='" + name + '\'' +
                ", age='" + age + '\'' +
                ", bloodGroup='" + bloodGroup + '\'' +
                ", organ='" + organ + '\'' +
                ", note='" + note + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
