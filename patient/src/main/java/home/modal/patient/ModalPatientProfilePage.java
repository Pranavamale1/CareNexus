package home.modal.patient;

import java.util.List;
import java.util.Map;



import home.dao.FirebasePatient;

public class ModalPatientProfilePage {

    String Email, Gender, Name, address, age, blood, contact, password;

    public ModalPatientProfilePage() {

        try {
            FirebasePatient obj = new FirebasePatient();
            List<Map<String, Object>> patientList = obj.patientRegistrationDataFetch();

            if (patientList != null && !patientList.isEmpty()) {
                // Get the first (or desired) record
                Map<String, Object> patientMap = patientList.get(0);

                // Extract values (replace keys with your actual Firestore field names)
                this.Email = (String) patientMap.getOrDefault("email", "NA");
                this.Gender = (String) patientMap.getOrDefault("gender", "NA");
                this.Name = (String) patientMap.getOrDefault("name", "NA");
                this.address = (String) patientMap.getOrDefault("address ", "NA");
                this.age = (String) patientMap.getOrDefault("age", "NA");
                this.blood = (String) patientMap.getOrDefault("blood", "NA");
                this.contact = (String) patientMap.getOrDefault("contact", "NA");
                this.password = (String) patientMap.getOrDefault("password", "NA");
            }
        } catch (Exception e) {
            e.printStackTrace(); // or handle error gracefully
        }
    }

    // Getters for all fields
    public String getEmail() {
        return Email;
    }

    public String getGender() {
        return Gender;
    }

    public String getName() {
        return Name;
    }

    public String getAddress() {
        return address;
    }

    public String getAge() {
        return age;
    }

    public String getBlood() {
        return blood;
    }

    public String getContact() {
        return contact;
    }

    public String getPassword() {
        return password;
    }
}
