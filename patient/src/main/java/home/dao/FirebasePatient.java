// package home.dao;

// import java.util.ArrayList;
// import java.util.HashMap;
// import java.util.List;
// import java.util.Map;
// import java.util.concurrent.ExecutionException;

// import com.google.api.core.ApiFuture;
// import com.google.cloud.firestore.CollectionReference;
// import com.google.cloud.firestore.DocumentReference;
// import com.google.cloud.firestore.DocumentSnapshot;
// import com.google.cloud.firestore.Firestore;
// import com.google.cloud.firestore.QueryDocumentSnapshot;
// import com.google.cloud.firestore.QuerySnapshot;

// import home.modal.Doctors.DoctorModal;
// import home.modal.patient.PatientModal;
// import home.modal.patient.PatientOrganDonation;
// import home.modal.patient.RequestOrganDonation;

// public class FirebasePatient {

//     String UserRegistrationEmail;

//     public void addRequestOrganData(Map<String, String> myList, String userEmail) {
//         System.out.println("inside method");
//         System.out.println(myList);
//         Firestore db = FirebaseInitialize.getFirestoreObject();
//         System.out.println("Reuest organ : " + userEmail);
//         db.collection("Patient").document(userEmail).set(myList);

//     }

//     public List<Map<String, Object>> patientRequestOrganDataFetch() throws Exception {
//         Firestore db = FirebaseInitialize.getFirestoreObject();
//         List<Map<String, Object>> myList = new ArrayList<>();
//         Map<String, Object> patientrequestOrganUpdatedData = new HashMap<>();

//         // ApiFuture<DocumentSnapshot> future = db
//         // .collection("Patient")
//         // .document("s@gmail.com")
//         // .get();

//         // DocumentSnapshot document = future.get(); // blocks until complete

//         List<QueryDocumentSnapshot> document = db.collection("").get().get().getDocuments();
//         System.out.println("sapdla re error ");

//         // List<QueryDocumentSnapshot>
//         // documents=db.collection("Patient").get().get().getDocuments();

//         // for(QueryDocumentSnapshot document: documents){

//         for (QueryDocumentSnapshot documents : document) {

//             patientrequestOrganUpdatedData.put("Address", documents.getString("Address"));
//             patientrequestOrganUpdatedData.put("City", documents.getString("City"));
//             patientrequestOrganUpdatedData.put("Name", documents.getString("Name"));
//             patientrequestOrganUpdatedData.put("state", documents.getString("state"));
//             patientrequestOrganUpdatedData.put("bloodGroup", documents.getString("bloodGroup"));
//             patientrequestOrganUpdatedData.put("emergencyAddress", documents.getString("emergencyAddress"));
//             patientrequestOrganUpdatedData.put("emergencyName", documents.getString("emergencyName"));
//             patientrequestOrganUpdatedData.put("emergencyNumber", documents.getString("emergencyNumber"));
//             patientrequestOrganUpdatedData.put("gender", documents.getString("gender"));
//             patientrequestOrganUpdatedData.put("idCard", documents.getString("idCard"));
//             patientrequestOrganUpdatedData.put("idCardNumber", documents.getString("idCardNumber"));
//             patientrequestOrganUpdatedData.put("organ", documents.getString("organ"));

//             myList.add(patientrequestOrganUpdatedData);

//         }

//         System.out.println("");
//         System.out.println(patientrequestOrganUpdatedData);

//         // System.out.println(myList);
//         return myList;
//     }

//     // public List<Map<String,Object>> getRequestOrganData(){

//     // List<Map<String,Object>> RequestOrganData = new ArrayList<>();
//     // Map<String,Object> RequestOrganDataMap = new HashMap<>();

//     // Firestore db=FirebaseInitialize.getFirestoreObject();

//     // List<QueryDocumentSnapshot> documents = null;
//     // try {
//     // ApiFuture<WriteResult> docRef=
//     // = db.collection("Patient").get().get().getDocuments();
//     // } catch (InterruptedException e) {
//     // e.printStackTrace();
//     // } catch (ExecutionException e) {
//     // e.printStackTrace();
//     // }
//     // for(int i=0; i<documents.size(); i++){
//     // RequestOrganDataMap.put("Name", ((DocumentSnapshot)
//     // documents).getString("Name"));
//     // RequestOrganDataMap.put("age", ((DocumentSnapshot)
//     // documents).getString("age"));
//     // RequestOrganDataMap.put("bloodGroup", ((DocumentSnapshot)
//     // documents).getString("bloodGroup"));
//     // RequestOrganDataMap.put("note", ((DocumentSnapshot)
//     // documents).getString("note"));
//     // RequestOrganDataMap.put("organ", ((DocumentSnapshot)
//     // documents).getString("organ"));
//     // RequestOrganData.add(RequestOrganDataMap);
//     // //new RequestOrganModal(((DocumentSnapshot) documents).getString("Name"),
//     // ((DocumentSnapshot) documents).getString("age"), ((DocumentSnapshot)
//     // documents).getString("bloodGroup")), null,((DocumentSnapshot)
//     // documents).getString("note"), ((DocumentSnapshot)
//     // documents).getString("organ"));
//     // }
//     // System.out.println(RequestOrganData);
//     // return RequestOrganData;
//     // }

//     // public Map<String,Object> patientDonateOrganDataFetch() throws Exception {
//     // Firestore db = FirebaseInitialize.getFirestoreObject();
//     // Map<String,Object> updatedData = new HashMap<>();

//     // ApiFuture<DocumentSnapshot> future = db
//     // .collection("Patient")
//     // .document("s@gmail.com")
//     // .get();

//     // String name = "NA";
//     // String age = "NA";
//     // String bloodGroup = "NA";
//     // String note = "NA";
//     // String organ = "NA";

//     // DocumentSnapshot document = future.get(); // blocks until complete
//     // if (document.exists()) {
//     // updatedData.put("Name", document.getString("Name"));
//     // updatedData.put("address", document.getString("address"));
//     // updatedData.put("Email", document.getString("Email"));
//     // updatedData.put("Gender", document.getString("Gender"));
//     // updatedData.put("Phone", document.getString("Phone"));
//     // updatedData.put("age", document.getString("age"));
//     // } else {
//     // System.out.println("No such document!");
//     // }
//     // return updatedData;
//     // }

//     public void addDonateOrgan(Map<String, String> myList, String userEmail) {

//         System.out.println("add Donate Organ Request " + userEmail);
//         Firestore db = FirebaseInitialize.getFirestoreObject();
//         db.collection("DonateOrganrequest").document(userEmail).set(myList);

//     }

//     // public Map<String, String> patientDonateOrganDataFetch(String email) {

//     // System.out.println("getPatientProfileData Email" + email);
//     // Firestore db = FirebaseInitialize.getFirestoreObject();
//     // DocumentSnapshot document = null;
//     // try {
//     // document = db.collection("DonateOrganrequest").document(email).get().get();
//     // } catch (InterruptedException e) {
//     // e.printStackTrace();
//     // } catch (ExecutionException e) {
//     // e.printStackTrace();
//     // }
//     // Map<String, String> updatedPatientDonateOrganeData = new HashMap<>();

//     // if (document.exists()) {
//     // updatedPatientDonateOrganeData.put("age", document.getString("age"));
//     // updatedPatientDonateOrganeData.put("bloodGroup",
//     // document.getString("bloodGroup"));
//     // updatedPatientDonateOrganeData.put("name", document.getString("name"));
//     // updatedPatientDonateOrganeData.put("note ", document.getString("note "));
//     // updatedPatientDonateOrganeData.put("organ", document.getString("organ"));
//     // System.out.println(updatedPatientDonateOrganeData.put("email",
//     // document.getString("email")));

//     // } else {
//     // System.out.println("No such document!");
//     // }

//     // return updatedPatientDonateOrganeData;

//     // }

//     public List<PatientOrganDonation> patientDonateOrganDataFetch() throws Exception {
//        List<PatientOrganDonation> doctors = new ArrayList<>();

//         try {
//             Firestore db = FirebaseInitialize.getFirestoreObject();

//             // Replace "doctors" with your actual collection name
//             ApiFuture<QuerySnapshot> future = db.collection("DonateOrganrequest").get();
//             List<QueryDocumentSnapshot> documents = future.get().getDocuments();

//             for (QueryDocumentSnapshot doc : documents) {
//                 PatientOrganDonation doctor = doc.toObject(PatientOrganDonation.class);
//                 doctors.add(doctor);
//             }

//         } catch (InterruptedException | ExecutionException e) {
//             e.printStackTrace();
//         }

//         System.out.println("Doctors List :" + doctors);

//         return doctors;
//         // DocumentSnapshot document = future.get(); // blocks until complete

//     }

//     public void addPatientRegistrationDetails(Map<String, String> myList, String UserRegistrationEmail) {
//         this.UserRegistrationEmail = UserRegistrationEmail;
//         System.out.println("check email" + UserRegistrationEmail);
//         Firestore db = FirebaseInitialize.getFirestoreObject();
//         db.collection("patientRegistrationDetails").document(UserRegistrationEmail).set(myList);

//     }

//     public List<Map<String, Object>> patientRegistrationDataFetch() throws Exception {
//         Firestore db = FirebaseInitialize.getFirestoreObject();
//         List<Map<String, Object>> myList = new ArrayList<>();
//         Map<String, Object> patientRegistrationUpdatedData = new HashMap<>();
//         ApiFuture<QuerySnapshot> future = db.collection("patientRegistrationDetails")
//                 .whereEqualTo("email", UserRegistrationEmail)
//                 .get();
//         System.out.println("Patient cha email bagh : " + UserRegistrationEmail);
//         List<QueryDocumentSnapshot> documents = future.get().getDocuments();

//         for (QueryDocumentSnapshot document : documents) {
//             if (document.exists()) {
//                 patientRegistrationUpdatedData.put("email", document.getString("email"));
//                 patientRegistrationUpdatedData.put("gender", document.getString("gender"));
//                 patientRegistrationUpdatedData.put("name", document.getString("name"));
//                 patientRegistrationUpdatedData.put("address ", document.getString("address "));
//                 patientRegistrationUpdatedData.put("age", document.getString("age"));
//                 patientRegistrationUpdatedData.put("blood", document.getString("blood"));
//                 patientRegistrationUpdatedData.put("contact", document.getString("contact"));
//                 patientRegistrationUpdatedData.put("password", document.getString("password"));

//             } else {
//                 System.out.println("No such document!");
//             }
//         }

//         System.out.println(patientRegistrationUpdatedData);
//         myList.add(patientRegistrationUpdatedData);
//         return myList;
//     }

//     public Map<String, String> getPatientProfileData(String email) {

//         System.out.println("getPatientProfileData Email" + email);
//         Firestore db = FirebaseInitialize.getFirestoreObject();
//         DocumentSnapshot document = null;
//         try {
//             document = db.collection("patientRegistrationDetails").document(email).get().get();
//         } catch (InterruptedException e) {
//             e.printStackTrace();
//         } catch (ExecutionException e) {
//             e.printStackTrace();
//         }
//         Map<String, String> updatedPatientProfileData = new HashMap<>();

//         if (document.exists()) {
//             updatedPatientProfileData.put("email", document.getString("email"));
//             updatedPatientProfileData.put("gender", document.getString("gender"));
//             updatedPatientProfileData.put("name", document.getString("name"));
//             updatedPatientProfileData.put("address ", document.getString("address "));
//             updatedPatientProfileData.put("age", document.getString("age"));
//             updatedPatientProfileData.put("blood", document.getString("blood"));
//             updatedPatientProfileData.put("contact", document.getString("contact"));
//             updatedPatientProfileData.put("password", document.getString("password"));

//             System.out.println(updatedPatientProfileData.put("email", document.getString("email")));

//         } else {
//             System.out.println("No such document!");
//         }

//         return updatedPatientProfileData;

//     }

//     public void addPatientVitalRecords(Map<String, Object> myList) {

//         Firestore db = FirebaseInitialize.getFirestoreObject();
//         db.collection("PatientVitalRecords").document("patient@123").set(myList);
//     }

//     public void addPatientFamilyDoctorData(Map<String, Object> myList) {

//         Firestore db = FirebaseInitialize.getFirestoreObject();
//         db.collection("PatientFamilyDoctor").document("ptient@123").set(myList);
//     }

//     public List<PatientModal> getUpcomingPatients() {
//         List<PatientModal> doctors = new ArrayList<>();

//         try {
//             Firestore db = FirebaseInitialize.getFirestoreObject();

//             // Replace "doctors" with your actual collection name
//             ApiFuture<QuerySnapshot> future = db.collection("patientRegistrationDetails").get();
//             List<QueryDocumentSnapshot> documents = future.get().getDocuments();

//             for (QueryDocumentSnapshot doc : documents) {
//                 PatientModal doctor = doc.toObject(PatientModal.class);
//                 doctors.add(doctor);
//             }

//         } catch (InterruptedException | ExecutionException e) {
//             e.printStackTrace();
//         }

//         System.out.println("Doctors List :" + doctors);

//         return doctors;
//     }

//     public void addPatientAppointmentBookingDetails(Map<String, String> myList, String PatientRegistrationEmail) {
//         System.out.println("inside method");
//         System.out.println(myList);
//         Firestore db = FirebaseInitialize.getFirestoreObject();
//         db.collection("PatientAppointmentBookingDetails").document(PatientRegistrationEmail).set(myList);

//     }

//     // public List<String> getPatientProfileData(){

//     // }

//      public List<RequestOrganDonation> RequestOrganDataFetch() throws Exception {
//        List<RequestOrganDonation> doctors = new ArrayList<>();

//         try {
//             Firestore db = FirebaseInitialize.getFirestoreObject();

//             // Replace "doctors" with your actual collection name
//             ApiFuture<QuerySnapshot> future = db.collection("Patient").get();
//             List<QueryDocumentSnapshot> documents = future.get().getDocuments();

//             for (QueryDocumentSnapshot doc : documents) {
//                 RequestOrganDonation doctor = doc.toObject(RequestOrganDonation.class);
//                 doctors.add(doctor);
//             }

//         } catch (InterruptedException | ExecutionException e) {
//             e.printStackTrace();
//         }

//         System.out.println("Doctors List :" + doctors);

//         return doctors;
//         // DocumentSnapshot document = future.get(); // blocks until complete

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

import home.modal.patient.PatientModal;
import home.modal.patient.PatientOrganDonation;
import home.modal.patient.RequestOrganDonation;

public class FirebasePatient {

    String UserRegistrationEmail;

    public void addRequestOrganData(Map<String, String> myList, String userEmail) {
        System.out.println("inside method");
        System.out.println(myList);
        Firestore db = FirebaseInitialize.getFirestoreObject();
        System.out.println("Reuest organ : " + userEmail);
        db.collection("Patient").document(userEmail).set(myList);

    }

    public List<Map<String, Object>> patientRequestOrganDataFetch() throws Exception {
        Firestore db = FirebaseInitialize.getFirestoreObject();
        List<Map<String, Object>> myList = new ArrayList<>();
        Map<String, Object> patientrequestOrganUpdatedData = new HashMap<>();

        // ApiFuture<DocumentSnapshot> future = db
        // .collection("Patient")
        // .document("s@gmail.com")
        // .get();

        // DocumentSnapshot document = future.get(); // blocks until complete

        List<QueryDocumentSnapshot> document = db.collection("").get().get().getDocuments();
        System.out.println("sapdla re error ");

        // List<QueryDocumentSnapshot>
        // documents=db.collection("Patient").get().get().getDocuments();

        // for(QueryDocumentSnapshot document: documents){

        for (QueryDocumentSnapshot documents : document) {

            patientrequestOrganUpdatedData.put("Address", documents.getString("Address"));
            patientrequestOrganUpdatedData.put("City", documents.getString("City"));
            patientrequestOrganUpdatedData.put("Name", documents.getString("Name"));
            patientrequestOrganUpdatedData.put("state", documents.getString("state"));
            patientrequestOrganUpdatedData.put("bloodGroup", documents.getString("bloodGroup"));
            patientrequestOrganUpdatedData.put("emergencyAddress", documents.getString("emergencyAddress"));
            patientrequestOrganUpdatedData.put("emergencyName", documents.getString("emergencyName"));
            patientrequestOrganUpdatedData.put("emergencyNumber", documents.getString("emergencyNumber"));
            patientrequestOrganUpdatedData.put("gender", documents.getString("gender"));
            patientrequestOrganUpdatedData.put("idCard", documents.getString("idCard"));
            patientrequestOrganUpdatedData.put("idCardNumber", documents.getString("idCardNumber"));
            patientrequestOrganUpdatedData.put("organ", documents.getString("organ"));

            myList.add(patientrequestOrganUpdatedData);

        }

        System.out.println("");
        System.out.println(patientrequestOrganUpdatedData);

        // System.out.println(myList);
        return myList;
    }

    // public List<Map<String,Object>> getRequestOrganData(){

    // List<Map<String,Object>> RequestOrganData = new ArrayList<>();
    // Map<String,Object> RequestOrganDataMap = new HashMap<>();

    // Firestore db=FirebaseInitialize.getFirestoreObject();

    // List<QueryDocumentSnapshot> documents = null;
    // try {
    // ApiFuture<WriteResult> docRef=
    // = db.collection("Patient").get().get().getDocuments();
    // } catch (InterruptedException e) {
    // e.printStackTrace();
    // } catch (ExecutionException e) {
    // e.printStackTrace();
    // }
    // for(int i=0; i<documents.size(); i++){
    // RequestOrganDataMap.put("Name", ((DocumentSnapshot)
    // documents).getString("Name"));
    // RequestOrganDataMap.put("age", ((DocumentSnapshot)
    // documents).getString("age"));
    // RequestOrganDataMap.put("bloodGroup", ((DocumentSnapshot)
    // documents).getString("bloodGroup"));
    // RequestOrganDataMap.put("note", ((DocumentSnapshot)
    // documents).getString("note"));
    // RequestOrganDataMap.put("organ", ((DocumentSnapshot)
    // documents).getString("organ"));
    // RequestOrganData.add(RequestOrganDataMap);
    // //new RequestOrganModal(((DocumentSnapshot) documents).getString("Name"),
    // ((DocumentSnapshot) documents).getString("age"), ((DocumentSnapshot)
    // documents).getString("bloodGroup")), null,((DocumentSnapshot)
    // documents).getString("note"), ((DocumentSnapshot)
    // documents).getString("organ"));
    // }
    // System.out.println(RequestOrganData);
    // return RequestOrganData;
    // }

    // public Map<String,Object> patientDonateOrganDataFetch() throws Exception {
    // Firestore db = FirebaseInitialize.getFirestoreObject();
    // Map<String,Object> updatedData = new HashMap<>();

    // ApiFuture<DocumentSnapshot> future = db
    // .collection("Patient")
    // .document("s@gmail.com")
    // .get();

    // String name = "NA";
    // String age = "NA";
    // String bloodGroup = "NA";
    // String note = "NA";
    // String organ = "NA";

    // DocumentSnapshot document = future.get(); // blocks until complete
    // if (document.exists()) {
    // updatedData.put("Name", document.getString("Name"));
    // updatedData.put("address", document.getString("address"));
    // updatedData.put("Email", document.getString("Email"));
    // updatedData.put("Gender", document.getString("Gender"));
    // updatedData.put("Phone", document.getString("Phone"));
    // updatedData.put("age", document.getString("age"));
    // } else {
    // System.out.println("No such document!");
    // }
    // return updatedData;
    // }

    public void addDonateOrgan(Map<String, String> myList, String userEmail) {

        System.out.println("add Donate Organ Request " + userEmail);
        Firestore db = FirebaseInitialize.getFirestoreObject();
        db.collection("DonateOrganrequest").document(userEmail).set(myList);

    }

    // public Map<String, String> patientDonateOrganDataFetch(String email) {

    // System.out.println("getPatientProfileData Email" + email);
    // Firestore db = FirebaseInitialize.getFirestoreObject();
    // DocumentSnapshot document = null;
    // try {
    // document = db.collection("DonateOrganrequest").document(email).get().get();
    // } catch (InterruptedException e) {
    // e.printStackTrace();
    // } catch (ExecutionException e) {
    // e.printStackTrace();
    // }
    // Map<String, String> updatedPatientDonateOrganeData = new HashMap<>();

    // if (document.exists()) {
    // updatedPatientDonateOrganeData.put("age", document.getString("age"));
    // updatedPatientDonateOrganeData.put("bloodGroup",
    // document.getString("bloodGroup"));
    // updatedPatientDonateOrganeData.put("name", document.getString("name"));
    // updatedPatientDonateOrganeData.put("note ", document.getString("note "));
    // updatedPatientDonateOrganeData.put("organ", document.getString("organ"));
    // System.out.println(updatedPatientDonateOrganeData.put("email",
    // document.getString("email")));

    // } else {
    // System.out.println("No such document!");
    // }

    // return updatedPatientDonateOrganeData;

    // }

    public List<PatientOrganDonation> patientDonateOrganDataFetch() throws Exception {
        List<PatientOrganDonation> doctors = new ArrayList<>();

        try {
            Firestore db = FirebaseInitialize.getFirestoreObject();

            // Replace "doctors" with your actual collection name
            ApiFuture<QuerySnapshot> future = db.collection("DonateOrganrequest").get();
            List<QueryDocumentSnapshot> documents = future.get().getDocuments();

            for (QueryDocumentSnapshot doc : documents) {
                PatientOrganDonation doctor = doc.toObject(PatientOrganDonation.class);
                doctors.add(doctor);
            }

        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }

        System.out.println("Doctors List :" + doctors);

        return doctors;
        // DocumentSnapshot document = future.get(); // blocks until complete

    }

    public void addPatientRegistrationDetails(Map<String, String> myList, String UserRegistrationEmail) {
        this.UserRegistrationEmail = UserRegistrationEmail;
        System.out.println("check email" + UserRegistrationEmail);
        Firestore db = FirebaseInitialize.getFirestoreObject();
        db.collection("patientRegistrationDetails").document(UserRegistrationEmail).set(myList);

    }

    public List<Map<String, Object>> patientRegistrationDataFetch() throws Exception {

        Firestore db = FirebaseInitialize.getFirestoreObject();
        List<Map<String, Object>> myList = new ArrayList<>();
        Map<String, Object> patientRegistrationUpdatedData = new HashMap<>();
        ApiFuture<QuerySnapshot> future = db.collection("patientRegistrationDetails")
                .whereEqualTo("email", UserRegistrationEmail)
                .get();
        System.out.println("Patient cha email bagh : " + UserRegistrationEmail);
        List<QueryDocumentSnapshot> documents = future.get().getDocuments();

        for (QueryDocumentSnapshot document : documents) {
            if (document.exists()) {
                String imageUrl = document.getString("imageUrl");
                patientRegistrationUpdatedData.put("email", document.getString("email"));
                patientRegistrationUpdatedData.put("gender", document.getString("gender"));
                patientRegistrationUpdatedData.put("name", document.getString("name"));
                patientRegistrationUpdatedData.put("address ", document.getString("address "));
                patientRegistrationUpdatedData.put("age", document.getString("age"));
                patientRegistrationUpdatedData.put("blood", document.getString("blood"));
                patientRegistrationUpdatedData.put("contact", document.getString("contact"));
                patientRegistrationUpdatedData.put("password", document.getString("password"));
                patientRegistrationUpdatedData.put("imageUrl", imageUrl);

            } else {
                System.out.println("No such document!");
            }
        }

        System.out.println(patientRegistrationUpdatedData);
        myList.add(patientRegistrationUpdatedData);
        return myList;
    }

    public Map<String, String> getPatientProfileData(String email) {

        System.out.println("getPatientProfileData Email" + email);
        Firestore db = FirebaseInitialize.getFirestoreObject();
        DocumentSnapshot document = null;
        try {
            document = db.collection("patientRegistrationDetails").document(email).get().get();
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e) {
            e.printStackTrace();
        }
        Map<String, String> updatedPatientProfileData = new HashMap<>();

        if (document.exists()) {
            updatedPatientProfileData.put("email", document.getString("email"));
            updatedPatientProfileData.put("gender", document.getString("gender"));
            updatedPatientProfileData.put("name", document.getString("name"));
            updatedPatientProfileData.put("address ", document.getString("address "));
            updatedPatientProfileData.put("age", document.getString("age"));
            updatedPatientProfileData.put("blood", document.getString("blood"));
            updatedPatientProfileData.put("contact", document.getString("contact"));
            updatedPatientProfileData.put("password", document.getString("password"));
            updatedPatientProfileData.put("imageUrl", document.getString("imageUrl"));
            // Home.temp=new ImageView(new Image(document.getString("imageUrl")));

            System.out.println(updatedPatientProfileData.put("email", document.getString("email")));

        } else {
            System.out.println("No such document!");
        }

        return updatedPatientProfileData;

    }

    public void addPatientVitalRecords(Map<String, Object> myList) {

        Firestore db = FirebaseInitialize.getFirestoreObject();
        db.collection("PatientVitalRecords").document("patient@123").set(myList);
    }

    public void addPatientFamilyDoctorData(Map<String, Object> myList) {

        Firestore db = FirebaseInitialize.getFirestoreObject();
        db.collection("PatientFamilyDoctor").document("ptient@123").set(myList);
    }

    public List<PatientModal> getUpcomingPatients() {
        List<PatientModal> doctors = new ArrayList<>();

        try {
            Firestore db = FirebaseInitialize.getFirestoreObject();

            // Replace "doctors" with your actual collection name
            ApiFuture<QuerySnapshot> future = db.collection("patientRegistrationDetails").get();
            List<QueryDocumentSnapshot> documents = future.get().getDocuments();

            for (QueryDocumentSnapshot doc : documents) {
                PatientModal doctor = doc.toObject(PatientModal.class);
                doctors.add(doctor);
            }

        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }

        System.out.println("Doctors List :" + doctors);

        return doctors;
    }

    public void addPatientAppointmentBookingDetails(Map<String, String> myList, String PatientRegistrationEmail) {
        System.out.println("inside method");
        System.out.println(myList);
        Firestore db = FirebaseInitialize.getFirestoreObject();
        db.collection("PatientAppointmentBookingDetails").document(PatientRegistrationEmail).set(myList);

    }

    // public List<String> getPatientProfileData(){

    // }

    public List<RequestOrganDonation> RequestOrganDataFetch() throws Exception {
        List<RequestOrganDonation> doctors = new ArrayList<>();

        try {
            Firestore db = FirebaseInitialize.getFirestoreObject();

            // Replace "doctors" with your actual collection name
            ApiFuture<QuerySnapshot> future = db.collection("Patient").get();
            List<QueryDocumentSnapshot> documents = future.get().getDocuments();

            for (QueryDocumentSnapshot doc : documents) {
                RequestOrganDonation doctor = doc.toObject(RequestOrganDonation.class);
                doctors.add(doctor);
            }

        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }

        System.out.println("Doctors List :" + doctors);

        return doctors;
        // DocumentSnapshot document = future.get(); // blocks until complete

    }

}