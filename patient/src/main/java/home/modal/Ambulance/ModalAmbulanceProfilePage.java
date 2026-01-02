package home.modal.Ambulance;

import java.util.Map;

import home.dao.FirebaseAmbulance;

public class ModalAmbulanceProfilePage {
    String Name, ID, Location, Contact, Password, Type, HospitalName, vahicalNumber, Availability;

    // public ModalAmbulanceProfilePage() {
    //     try {
    //         FirebaseAmbulance fa = new FirebaseAmbulance();
    //         Map<String, Object> modalAmublanceprofile = fa.fetchAmbulanceProfileMap();
    //         this.Name = (String) modalAmublanceprofile.getOrDefault("Name", "");
    //         this.ID = (String) modalAmublanceprofile.getOrDefault("ID", "");
    //         this.Contact = (String) modalAmublanceprofile.getOrDefault("Contact", "");
    //         this.HospitalName = (String) modalAmublanceprofile.getOrDefault("HospitalName", "");
    //         this.vahicalNumber = (String) modalAmublanceprofile.getOrDefault("vehicalNumber", "");
    //         this.Type = (String) modalAmublanceprofile.getOrDefault("Type", "");
    //         this.Location = (String) modalAmublanceprofile.getOrDefault("Location", "");
    //         this.Availability = (String) modalAmublanceprofile.getOrDefault("Availability", "");
    //         this.Password = (String) modalAmublanceprofile.getOrDefault("Password", "");
    //     } catch (Exception e) {

    //     }
    //     System.out.println(Name);
    //     System.out.println(ID);
    //     System.out.println(Contact);
    //     System.out.println(HospitalName);
    //     System.out.println(vahicalNumber);
    //     System.out.println(Type);
    //     System.out.println(Location);
    //     System.out.println(Availability);
    //     System.out.println(Password);

    // }

    // public String getName() {
    //     return Name;
    // }

    // public String getID() {
    //     return ID;
    // }

    // public String getLocation() {
    //     return Location;
    // }

    // public String getContact() {
    //     return Contact;
    // }

    public String getPassword() {
        return Password;
    }

    public String getType() {
        return Type;
    }

    public String getHospitalName() {
        return HospitalName;
    }

    public String getVahicalNumber() {
        return vahicalNumber;
    }

    public String getAvailability() {
        return Availability;
    }
}