package home.Admin;

import com.google.api.core.ApiFuture;

// import javafx.beans.property.SimpleStringProperty;
// import javafx.beans.property.StringProperty;

// import java.util.ArrayList;
// import java.util.List;

// public class User {
//     private final StringProperty id;
//     private final StringProperty name;
//     private final StringProperty email;
//     private final StringProperty role;
//     private final StringProperty status;

//     public User(String id, String name, String email, String role, String status) {
//         this.id = new SimpleStringProperty(id);
//         this.name = new SimpleStringProperty(name);
//         this.email = new SimpleStringProperty(email);
//         this.role = new SimpleStringProperty(role);
//         this.status = new SimpleStringProperty(status);
//     }

//     public StringProperty idProperty() {
//         return id;
//     }

//     public StringProperty nameProperty() {
//         return name;
//     }

//     public StringProperty emailProperty() {
//         return email;
//     }

//     public StringProperty roleProperty() {
//         return role;
//     }

//     public StringProperty statusProperty() {
//         return status;
//     }

//     // === Static dummy data (you'll replace with DB or API in real app) ===
//     private static final List<User> dummyUsers = List.of(
//             new User("1", "Dr. A", "doc1@example.com", "Doctor", "Active"),
//             new User("2", "Pharmacy X", "pharmacy@example.com", "Pharmacy", "Active"),
//             new User("3", "Ambulance Y", "amb@example.com", "Ambulance", "Deactivated"),
//             new User("4", "Patient One", "pat1@example.com", "Patient", "Active"),
//             new User("5", "Patient Two", "pat2@example.com", "Patient", "Deactivated"),
//             new User("6", "Dr. B", "doc2@example.com", "Doctor", "Active"));

//     public static int getDoctorCount() {
//         return (int) dummyUsers.stream().filter(u -> u.role.get().equalsIgnoreCase("Doctor")).count();
//     }

//     public static int getPharmacyCount() {
//         return (int) dummyUsers.stream().filter(u -> u.role.get().equalsIgnoreCase("Pharmacy")).count();
//     }

//     public static int getAmbulanceCount() {
//         return (int) dummyUsers.stream().filter(u -> u.role.get().equalsIgnoreCase("Ambulance")).count();
//     }

//     public static int getPatientCount() {
//         return (int) dummyUsers.stream().filter(u -> u.role.get().equalsIgnoreCase("Patient")).count();
//     }

//     public static int getActiveUsers() {
//         return (int) dummyUsers.stream().filter(u -> u.status.get().equalsIgnoreCase("Active")).count();
//     }

//     public static int getDeactivatedUsers() {
//         return (int) dummyUsers.stream().filter(u -> u.status.get().equalsIgnoreCase("Deactivated")).count();
//     }

//     public static List<Admin.UserTable> getAllCommonUsers() {
//         List<Admin.UserTable> tables = new ArrayList<>();
//         for (User user : dummyUsers) {
//             tables.add(new Admin.UserTable(
//                     user.id.get(),
//                     user.name.get(),
//                     user.email.get(),
//                     user.role.get(),
//                     user.status.get()));
//         }
//         return tables;
//     }

//     public static List<Admin.UserTable> getUsersByRole(String role) {
//         List<Admin.UserTable> filtered = new ArrayList<>();
//         for (User user : dummyUsers) {
//             if (user.role.get().equalsIgnoreCase(role)) {
//                 filtered.add(new Admin.UserTable(
//                         user.id.get(),
//                         user.name.get(),
//                         user.email.get(),
//                         user.role.get(),
//                         user.status.get()));
//             }
//         }
//         return filtered;
//     }
// }
import com.google.cloud.firestore.*;
import com.google.firebase.cloud.FirestoreClient;

import home.dao.FirebaseInitialize;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class User {

    private final StringProperty id;
    private final StringProperty name;
    private final StringProperty email;
    private final StringProperty role;
    private final StringProperty status;

    // Firestore collection name
    // private static final String COLLECTION_NAME = "patientRegistrationDetails";

    public User(String id, String name, String email, String role, String status) {
        this.id = new SimpleStringProperty(id);
        this.name = new SimpleStringProperty(name);
        this.email = new SimpleStringProperty(email);
        this.role = new SimpleStringProperty(role);
        this.status = new SimpleStringProperty(status);
    }

    public StringProperty idProperty() {
        return id;
    }

    public StringProperty nameProperty() {
        return name;
    }

    public StringProperty emailProperty() {
        return email;
    }

    public StringProperty roleProperty() {
        return role;
    }

    public StringProperty statusProperty() {
        return status;
    }

    // === Firebase Data Source ===
    public static List<User> dummyUsers;

    public static List<User> fetchAllUsers() {

        List<User> userList = new ArrayList<>();
        try {
            Firestore db = FirebaseInitialize.getFirestoreObject();
            String[] arr = new String[] { "patientRegistrationDetails", "pharmacyRegistrationDetails",
                    "DoctorRegistrationDetails", "AmbulanceRegistrationDetails" };
            for (int i = 0; i < 4; i++) {
                ApiFuture<QuerySnapshot> future = db.collection(arr[i]).get();
                List<QueryDocumentSnapshot> documents = future.get().getDocuments();

                for (QueryDocumentSnapshot doc : documents) {
                    String id = doc.getId();
                    String name = arr[i] == "AmbulanceRegistrationDetails" ? doc.getString("Name")
                            : doc.getString("name");
                    String email = doc.getString("email");
                    String role; // Since this collection is only patients
                    if (i == 0)
                        role = "Patient";
                    else if (i == 1)
                        role = "Pharmacy";
                    else if (i == 2)
                        role = "Doctor";
                    else
                        role = "Ambulance";
                    String status = "Active"; // You can use another field if "status" is stored

                    userList.add(new User(id, name, email, role, status));
                }

            }
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
        dummyUsers = userList;
        return userList;
    }

    public static int getActiveUsers() {
        return (int) fetchAllUsers().stream()
                .filter(u -> u.statusProperty().get().equalsIgnoreCase("Active"))
                .count();
    }

    public static int getDeactivatedUsers() {
        return (int) fetchAllUsers().stream()
                .filter(u -> u.statusProperty().get().equalsIgnoreCase("Deactivated"))
                .count();
    }

    public static List<Admin.UserTable> getAllCommonUsers() {
        List<User> users = fetchAllUsers();
        List<Admin.UserTable> tables = new ArrayList<>();

        for (User user : users) {
            tables.add(new Admin.UserTable(
                    user.id.get(),
                    user.name.get(),
                    user.email.get(),
                    user.role.get(),
                    user.status.get()));
        }

        return tables;
    }

    public static List<Admin.UserTable> getUsersByRole(String role) {
        List<Admin.UserTable> filtered = new ArrayList<>();
        for (User user : fetchAllUsers()) {
            if (user.role.get().equalsIgnoreCase(role)) {
                filtered.add(new Admin.UserTable(
                        user.id.get(),
                        user.name.get(),
                        user.email.get(),
                        user.role.get(),
                        user.status.get()));
            }
        }
        return filtered;
    }

    public static int getPatientCount() {
        if (dummyUsers == null)
            return (int) fetchAllUsers().stream().filter(u -> u.role.get().equalsIgnoreCase("Patient")).count();
        return (int) dummyUsers.stream().filter(u -> u.role.get().equalsIgnoreCase("Patient")).count();
    }

    public static int getDoctorCount() {
        if (dummyUsers == null)
            return (int) fetchAllUsers().stream().filter(u -> u.role.get().equalsIgnoreCase("Doctor")).count();
        return (int) dummyUsers.stream().filter(u -> u.role.get().equalsIgnoreCase("Doctor")).count();
    }

    public static int getPharmacyCount() {
        if (dummyUsers == null)
            return (int) fetchAllUsers().stream().filter(u -> u.role.get().equalsIgnoreCase("Pharmacy")).count();
        return (int) dummyUsers.stream().filter(u -> u.role.get().equalsIgnoreCase("Pharmacy")).count();
    }

    public static int getAmbulanceCount() {
        if (dummyUsers == null)
            return (int) fetchAllUsers().stream().filter(u -> u.role.get().equalsIgnoreCase("Ambulance")).count();
        return (int) dummyUsers.stream().filter(u -> u.role.get().equalsIgnoreCase("Ambulance")).count();
    }

}
