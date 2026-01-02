package home.dao;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;

public class FirebaseAmbulance {
    public void AmbulanceRegistration(Map<String, Object> myList, String email) {
        System.out.println("harshad pise");
        System.out.println(email);
        Firestore db = FirebaseInitialize.getFirestoreObject();
        db.collection("AmbulanceRegistrationDetails").document(email).set(myList);
    };

    public Map<String, String> fetchAmbulanceProfileMap(String email) {

        System.out.println("getAmbulanceProfileData Email" + email);

        Firestore db = FirebaseInitialize.getFirestoreObject();
        DocumentSnapshot document = null;
        try {
            document = db.collection("AmbulanceRegistrationDetails").document(email).get().get();
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e) {
            e.printStackTrace();
        }
        Map<String, String> updatedAmbulanceProfileData = new HashMap<>();

        if (document.exists()) {
            updatedAmbulanceProfileData.put("Availability", document.getString("Availability"));
            updatedAmbulanceProfileData.put("Contact", document.getString("Contact"));
            updatedAmbulanceProfileData.put("HospitalName", document.getString("HospitalName"));
            updatedAmbulanceProfileData.put("ID", document.getString("ID"));
            updatedAmbulanceProfileData.put("Location", document.getString("Location"));
            updatedAmbulanceProfileData.put("Name", document.getString("Name"));
            updatedAmbulanceProfileData.put("Password", document.getString("Password"));
            updatedAmbulanceProfileData.put("Type", document.getString("Type"));
            updatedAmbulanceProfileData.put("vehicalNumber", document.getString("vehicalNumber"));
            updatedAmbulanceProfileData.put("imageUrl", document.getString("imageUrl"));

            System.out.println(updatedAmbulanceProfileData.put("email", document.getString("email")));

        } else {
            System.out.println("No such document!");
        }

        return updatedAmbulanceProfileData;

    }

    public void addAmbulanceEmergencyForm(Map<String, String> myList, String email) {
        System.out.println("In in addAmbulanceEmergencyForm" + email);
        Firestore db = FirebaseInitialize.getFirestoreObject();
        db.collection("AmbulanceEmergencyFormDetails").document(email).set(myList);

    };

}