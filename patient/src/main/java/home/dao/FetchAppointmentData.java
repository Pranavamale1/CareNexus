package home.dao;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;

import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;

public class FetchAppointmentData {

    public Map<String, String> PatientAppointmentBookingDetailsFetch(String email) {

        System.out.println("AppointmentData Email" + email);
        Firestore db = FirebaseInitialize.getFirestoreObject();
        DocumentSnapshot document = null;
        try {
            document = db.collection("PatientAppointmentBookingDetails").document(email).get().get();
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e) {
            e.printStackTrace();
        }
        Map<String, String> updatedAppointmentData = new HashMap<>();

        if (document.exists()) {
            updatedAppointmentData.put("name", document.getString("name"));
            updatedAppointmentData.put("age", document.getString("age"));
            updatedAppointmentData.put("contact", document.getString("contact"));
            updatedAppointmentData.put("date", document.getString("date"));
            updatedAppointmentData.put("email", document.getString("email"));
            updatedAppointmentData.put("gender", document.getString("gender"));
            updatedAppointmentData.put("problem", document.getString("problem"));
            updatedAppointmentData.put("time", document.getString("time"));

            System.out.println(updatedAppointmentData.put("email", document.getString("email")));

            System.out.println("----------------------------------ALO REEEEEEEEEEEEEEEEE ---------------------------");
            System.out.println(updatedAppointmentData);

        } else {
            System.out.println("No such document!");
        }

        return updatedAppointmentData;

    }

}
