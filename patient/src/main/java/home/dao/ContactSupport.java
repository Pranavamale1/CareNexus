package home.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;

import home.modal.SupportModal;

public class ContactSupport {

    public void addcontactSupportData(Map<String, String> myList, String userEmail) {
        System.out.println("inside method");
        System.out.println(myList);
        Firestore db = FirebaseInitialize.getFirestoreObject();
        System.out.println("support Data : " + userEmail);
        db.collection("Reviews").document(userEmail).set(myList);

    }

    public List<SupportModal> getSupportMessages() {
        List<SupportModal> messages = new ArrayList<>();

        try {
            Firestore db = FirebaseInitialize.getFirestoreObject();

            // Replace with your support collection name
            ApiFuture<QuerySnapshot> future = db.collection("Reviews").get();
            List<QueryDocumentSnapshot> documents = future.get().getDocuments();

            for (QueryDocumentSnapshot doc : documents) {
                SupportModal message = doc.toObject(SupportModal.class);
                messages.add(message);
            }

        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }

        System.out.println("Support Messages: " + messages);

        return messages;
    }

}