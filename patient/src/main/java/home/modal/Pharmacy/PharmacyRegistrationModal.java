package home.modal.Pharmacy;

import java.util.Map;
import home.dao.FirebasePharmacy;

public class PharmacyRegistrationModal {
    String Name, Contact, Email, PharmacyName, experience, licence, qualification, Password;

    // public PharmacyRegistrationModal() {
    //     try {

    //         FirebasePharmacy fp = new FirebasePharmacy();
    //         Map<String, Object> modalFirebasePharmacy = fp.fetchPharmacyProfileMap();
    //         this.Name = (String) modalFirebasePharmacy.getOrDefault("name", "NA");
    //         this.Email = (String) modalFirebasePharmacy.getOrDefault("email", "NA");
    //         this.Contact = (String) modalFirebasePharmacy.getOrDefault("contact", "NA");
    //         this.PharmacyName = (String) modalFirebasePharmacy.getOrDefault("pharmacyName", "NA");
    //         this.experience = (String) modalFirebasePharmacy.getOrDefault("experience", "NA");
    //         this.licence = (String) modalFirebasePharmacy.getOrDefault("licence", "NA");
    //         this.qualification = (String) modalFirebasePharmacy.getOrDefault("qualification", "NA");
    //         this.Password = (String) modalFirebasePharmacy.getOrDefault("password", "NA");

    //     } catch (Exception e) {
    //         System.out.println("Exception handled...!");
    //     }

    //     System.out.println(Name);
    //     System.out.println(Email);
    //     System.out.println(Contact);
    //     System.out.println(PharmacyName);
    //     System.out.println(experience);
    //     System.out.println(licence);

    // }

    // public String getName() {
    //     return Name;
    // }

    // public String getContact() {
    //     return Contact;
    // }

    // public String getEmail() {
    //     return Email;
    // }

    // public String getPharmacyName() {
    //     return PharmacyName;
    // }

    // public String getExperience() {
    //     return experience;
    // }

    // public String getLicence() {
    //     return licence;
    // }

    // public String getQualification() {
    //     return qualification;
    // }

    // public String getPassword() {
    //     return Password;
    // }
}