package home.dao;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.WriteResult;
import com.google.firebase.cloud.FirestoreClient;

public class FirebaseAdmin {

    public static void deleteDocument(String collectionName, String documentId) {
        Firestore db = FirebaseInitialize.getFirestoreObject();

        // Reference to the document
        DocumentReference docRef = db.collection(collectionName).document(documentId);

        // Delete the document
        ApiFuture<WriteResult> writeResult = docRef.delete();

        try {
            System.out.println("✅ Document deleted at: " + writeResult.get().getUpdateTime());
        } catch (Exception e) {
            System.err.println("❌ Error deleting document: " + e.getMessage());
        }
    }
}
