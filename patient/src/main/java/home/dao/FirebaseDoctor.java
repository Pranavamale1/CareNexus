// package home.dao;

// import java.util.Map;

// import com.google.cloud.firestore.Firestore;

// public class FirebaseDoctor {

//     public void addDoctorRegistrationData(Map<String,String> myList){ 
//         System.out.println("inside method");
//         System.out.println(myList);
//         Firestore db=FirebaseInitialize.getFirestoreObject();
//         db.collection("Doctor").document("doctor@gmail.com").set(myList);

//     }
// }

package home.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;

import home.modal.Doctors.DoctorModal;

public class FirebaseDoctor {
    public void DoctorRegisterPage(Map<String, Object> myList, String email) {
        System.out.println("method get called");
        System.out.println("-----------Sign up data updated successfully");
        Firestore db = FirebaseInitialize.getFirestoreObject();
        db.collection("DoctorRegistrationDetails").document(email).update(myList);
    };

    public void addSignUpData(Map<String, String> signUpMap) {
        Firestore db = FirebaseInitialize.getFirestoreObject();
        System.out.println("-----------Sign up data updated successfully");
        db.collection("DoctorRegistrationDetails").document(signUpMap.get("email")).set(signUpMap);
    }

    public void addPrescriptionData(Map<String, String> presMap, String patientName) {
        System.out.println("Doctor Prescription.....!");
        System.out.println(presMap);
        Firestore db = FirebaseInitialize.getFirestoreObject();
        db.collection("addPrescriptionData").document(presMap.get("patientName")).set(presMap);

    }

    // Map<String,Object> DoctorProfileMap=new HashMap<>();
    // public Map<String, Object> fetchDoctorProfileData() throws Exception {

    // System.out.println("fetch method called ");
    // Map<String, Object> DoctorProfileMap = new HashMap<>();
    // Firestore db = FirebaseInitialize.getFirestoreObject();
    // List<QueryDocumentSnapshot> documents =
    // db.collection("DoctorRegistrationDetails").get().get().getDocuments();
    // for (int i = 0; i < documents.size(); i++) {
    // QueryDocumentSnapshot document = documents.get(i);
    // DoctorProfileMap.put("name", document.getString("name"));
    // DoctorProfileMap.put("contact", document.getString("contact"));
    // DoctorProfileMap.put("email", document.getString("email"));
    // DoctorProfileMap.put("password", document.getString("password"));
    // DoctorProfileMap.put("department", document.getString("department"));
    // DoctorProfileMap.put("experience", document.getString("experience"));
    // DoctorProfileMap.put("genderbox", document.getString("genderbox"));
    // DoctorProfileMap.put("qualification", document.getString("qualification"));
    // DoctorProfileMap.put("specilization", document.getString("specilization"));
    // }
    // return DoctorProfileMap;
    // }

    public List<DoctorModal> getUpcomingDoctors() {
        List<DoctorModal> doctors = new ArrayList<>();

        try {
            Firestore db = FirebaseInitialize.getFirestoreObject();

            // Replace "doctors" with your actual collection name
            ApiFuture<QuerySnapshot> future = db.collection("DoctorRegistrationDetails").get();
            List<QueryDocumentSnapshot> documents = future.get().getDocuments();

            for (QueryDocumentSnapshot doc : documents) {
                DoctorModal doctor = doc.toObject(DoctorModal.class);
                doctors.add(doctor);
            }

        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }

        System.out.println("Doctors List :" + doctors);

        return doctors;
    }

    public Map<String, String> fetchDoctorProfileData(String email) {

        System.out.println("getDoctorProfileData Email" + email);
        Firestore db = FirebaseInitialize.getFirestoreObject();
        DocumentSnapshot document = null;
        try {
            document = db.collection("DoctorRegistrationDetails").document(email).get().get();
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e) {
            e.printStackTrace();
        }
        Map<String, String> updatedDoctorProfileData = new HashMap<>();

        if (document.exists()) {
            updatedDoctorProfileData.put("name", document.getString("name"));
            updatedDoctorProfileData.put("department", document.getString("department"));
            updatedDoctorProfileData.put("email", document.getString("email"));
            updatedDoctorProfileData.put("experience", document.getString("experience"));
            updatedDoctorProfileData.put("genderbox", document.getString("genderbox"));
            updatedDoctorProfileData.put("qualification", document.getString("qualification"));
            updatedDoctorProfileData.put("contact", document.getString("contact"));
            updatedDoctorProfileData.put("specilization", document.getString("specilization"));
            updatedDoctorProfileData.put("imageUrl", document.getString("imageUrl"));
            updatedDoctorProfileData.put("userName", document.getString("userName"));
            updatedDoctorProfileData.put("confirmPassword", document.getString("confirmPassword"));

            updatedDoctorProfileData.put("password", document.getString("password"));

            System.out.println(updatedDoctorProfileData.put("email", document.getString("email")));

            System.out.println("----------------------------------ALO REEEEEEEEEEEEEEEEE ---------------------------");
            System.out.println(updatedDoctorProfileData);

        } else {
            System.out.println("No such document!");
        }

        return updatedDoctorProfileData;

    }
}