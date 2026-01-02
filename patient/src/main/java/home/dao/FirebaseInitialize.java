package home.dao;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;

import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;

public class FirebaseInitialize {
    public static Firestore db = null;
    static {
        initializeFirebase();
    }
    static FileInputStream serviceAccount;
    static FirebaseOptions options;

    public static void initializeFirebase() {
        try {
            serviceAccount = new FileInputStream(
                    "carenexus_1\\patient\\src\\main\\resources\\carenexus-60b2d-firebase-adminsdk-fbsvc-ca11fd01bb.json");
        } catch (FileNotFoundException e) {
            System.out.println("In first try");
            e.printStackTrace();
        }

        try {
            options = FirebaseOptions.builder().setCredentials(GoogleCredentials.fromStream(serviceAccount))
                    .build();
        } catch (IOException e) {
            System.out.println("In second try");
            e.printStackTrace();
        }
        FirebaseApp.initializeApp(options);

        getFirestoreObject();

    }

    public static Firestore getFirestoreObject() {
        if (db != null)
            return db;
        Firestore db = FirestoreClient.getFirestore();
        FirebaseInitialize.db = db;
        return db;

    }

}
