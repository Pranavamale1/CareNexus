package home.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;

public class FirebasePharmacy {
    String Email;

    public void addPharmacyRegistrationDetails(Map<String, Object> myList, String Email) {
        this.Email = Email;
        System.out.println(myList);
        Firestore db = FirebaseInitialize.getFirestoreObject();
        db.collection("pharmacyRegistrationDetails").document(Email).set(myList);
    }

    List<Map<String, Object>> pharmacyProfileListOfMap = new ArrayList<>();
    int i;

    // Map<String,Object> PharmacyProfilePageMap=new HashMap<>();
    // public Map<String, Object> fetchPharmacyProfileMap() throws Exception {
    // Map<String, Object> PharmacyProfilePageMap = new HashMap<>();
    // Firestore db = FirebaseInitialize.getFirestoreObject();
    // List<QueryDocumentSnapshot> documents =
    // db.collection("pharmacyRegistrationDetails").get().get().getDocuments();
    // for (i = 0; i < documents.size(); i++) {
    // QueryDocumentSnapshot document = documents.get(i);
    // PharmacyProfilePageMap.put("name", document.getString("name"));
    // PharmacyProfilePageMap.put("email", document.getString("email"));
    // PharmacyProfilePageMap.put("contact", document.getString("contact"));
    // PharmacyProfilePageMap.put("pharmacyName",
    // document.getString("pharmacyName"));
    // PharmacyProfilePageMap.put("experience", document.getString("experience"));
    // PharmacyProfilePageMap.put("licence", document.getString("licence"));
    // PharmacyProfilePageMap.put("qualification",
    // document.getString("qualification"));
    // PharmacyProfilePageMap.put("password", document.getString("password"));
    // pharmacyProfileListOfMap.add(PharmacyProfilePageMap);

    // }
    // return PharmacyProfilePageMap;
    // }

    public Map<String, String> fetchPharmacyProfileMap(String email) {

        System.out.println("getPharmacyProfileData Email" + email);
        Firestore db = FirebaseInitialize.getFirestoreObject();
        DocumentSnapshot document = null;
        try {
            document = db.collection("pharmacyRegistrationDetails").document(email).get().get();
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e) {
            e.printStackTrace();
        }
        Map<String, String> updatedPharmacyProfileData = new HashMap<>();

        if (document.exists()) {
            updatedPharmacyProfileData.put("contact", document.getString("contact"));
            updatedPharmacyProfileData.put("email", document.getString("email"));
            updatedPharmacyProfileData.put("experience", document.getString("experience"));
            updatedPharmacyProfileData.put("licence ", document.getString("licence"));
            updatedPharmacyProfileData.put("name", document.getString("name"));
            updatedPharmacyProfileData.put("password", document.getString("password"));
            updatedPharmacyProfileData.put("pharmacyName", document.getString("pharmacyName"));
            updatedPharmacyProfileData.put("qualification", document.getString("qualification"));
            updatedPharmacyProfileData.put("imageUrl", document.getString("imageUrl"));

            System.out.println(updatedPharmacyProfileData.put("email", document.getString("email")));

        } else {
            System.out.println("No such document!");
        }

        return updatedPharmacyProfileData;

    }

}