// package home.dao;

// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;

// import java.io.*;
// import java.net.HttpURLConnection;
// import java.net.URL;
// import java.net.URLEncoder;
// import java.text.SimpleDateFormat;
// import java.util.Date;

// public class FirebaseSDK {

//     private static final String BUCKET = "carenexus-60b2d.firebasestorage.app";
//     private static final String STORAGE_FOLDER = "Assets/DoctorProfileImages/";  // ✅ updated folder for profile images
//     private static final String LOCAL_TEMP = "downloaded_temp_image.png";

//     /**
//      * ✅ Upload image file to Firebase Storage using unique filename
//      */
//     public static void uploadImage(File file) {
//         if (file == null) {
//             System.out.println("⚠ File is null.");
//             return;
//         }
//         String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
// //String uniqueFileName = firebasePath + "_" + timestamp;

//         String firebasePath = STORAGE_FOLDER + "_"+timestamp; // ✅ Use unique name here

//         try {
//             String urlStr = "https://firebasestorage.googleapis.com/v0/b/" + BUCKET +
//                     "/o?uploadType=media&name=" + URLEncoder.encode(firebasePath, "UTF-8");

//             HttpURLConnection conn = (HttpURLConnection) new URL(urlStr).openConnection();
//             conn.setDoOutput(true);
//             conn.setRequestMethod("POST");
//             conn.setRequestProperty("Content-Type", "image/png");

//             try (OutputStream os = conn.getOutputStream();
//                  FileInputStream fis = new FileInputStream(file)) {
//                 byte[] buffer = new byte[4096];
//                 int bytesRead;
//                 while ((bytesRead = fis.read(buffer)) != -1) {
//                     os.write(buffer, 0, bytesRead);
//                 }
//             }

//             System.out.println("✅ Uploaded to Firebase: " + firebasePath + " | Response Code: " + conn.getResponseCode());
//             conn.disconnect();

//         } catch (Exception e) {
//             e.printStackTrace();
//         }
//     }

//     /**
//      * ✅ Download and display image from Firebase Storage using correct file name
//      */
//    public static String getImageUrl() {
//     // if (fileName == null || fileName.isEmpty()) {
//     //     System.out.println("⚠ File name is empty.");
//     //     return null;
//     // }

//     try {
//         String firebasePath = STORAGE_FOLDER ;
//         String encodedPath = URLEncoder.encode(firebasePath, "UTF-8");

//         String imageUrl = "https://firebasestorage.googleapis.com/v0/b/" + BUCKET +
//                 "/o/" + encodedPath + "?alt=media";

//         return imageUrl;
//     } catch (Exception e) {
//         e.printStackTrace();
//         return null;
//     }
// }

//     /**
//      * ✅ Delete image from Firebase Storage
//      */
//     public static void deleteImage(String fileName, ImageView targetImageView) {
//         if (fileName == null || fileName.isEmpty()) {
//             System.out.println("⚠ File name is empty.");
//             return;
//         }

//         try {
//             String firebasePath = STORAGE_FOLDER + fileName;
//             String encodedPath = firebasePath.replace("/", "%2F");

//             String urlStr = "https://firebasestorage.googleapis.com/v0/b/" + BUCKET + "/o/" + encodedPath;

//             HttpURLConnection conn = (HttpURLConnection) new URL(urlStr).openConnection();
//             conn.setRequestMethod("DELETE");

//             System.out.println("🗑 Delete Response Code: " + conn.getResponseCode());
//             conn.disconnect();

//             if (targetImageView != null)
//                 targetImageView.setImage(null);

//         } catch (Exception e) {
//             e.printStackTrace();
//         }
//     }
// }

// package home.dao;

// import java.io.*;
// import java.net.HttpURLConnection;
// import java.net.URL;
// import java.net.URLEncoder;
// import java.time.Instant;

// public class FirebaseSDK {

//     private static final String BUCKET = "carenexus-60b2d.firebasestorage.app";
//     private static final String STORAGE_FOLDER = "Assets/DoctorProfileImages/";

//     /**
//      * ✅ Uploads the image to Firebase with a unique timestamp-based name
//      * @param file Local file selected by user
//      * @return String uniqueFileName (so you can save/store the filename for future access)
//      */
//     public static String uploadImage(File file) {
//         if (file == null) {
//             System.out.println("⚠ File is null.");
//             return null;
//         }

//         // ⏱ Generate unique filename using timestamp + original file name
//         String timestamp = String.valueOf(Instant.now().toEpochMilli());
//         String uniqueFileName = "profile_" + timestamp + "_" + file.getName();
//         String firebasePath = STORAGE_FOLDER + uniqueFileName;

//         try {
//             String urlStr = "https://firebasestorage.googleapis.com/v0/b/" + BUCKET +
//                     "/o?uploadType=media&name=" + URLEncoder.encode(firebasePath, "UTF-8");

//             HttpURLConnection conn = (HttpURLConnection) new URL(urlStr).openConnection();
//             conn.setDoOutput(true);
//             conn.setRequestMethod("POST");
//             conn.setRequestProperty("Content-Type", "image/png");

//             try (OutputStream os = conn.getOutputStream();
//                  FileInputStream fis = new FileInputStream(file)) {
//                 byte[] buffer = new byte[4096];
//                 int bytesRead;
//                 while ((bytesRead = fis.read(buffer)) != -1) {
//                     os.write(buffer, 0, bytesRead);
//                 }
//             }

//             System.out.println("✅ Uploaded to Firebase: " + firebasePath + " | Response Code: " + conn.getResponseCode());
//             conn.disconnect();

//             return uniqueFileName; // return filename to use with getImage()
//         } catch (Exception e) {
//             e.printStackTrace();
//         }
//         return null;
//     }

//     /**
//      * ✅ Returns the public URL of the image stored in Firebase
//      * @param fileName Filename as stored in Firebase (from uploadImage return)
//      * @return String image URL
//      */
//     public static String getImage() {
//         // if (fileName == null || fileName.isEmpty()) {
//         //     System.out.println("⚠ File name is empty.");
//         //     return "";
//         // }

//         try {
//             String firebasePath = STORAGE_FOLDER + fileName;
//             String encodedPath = URLEncoder.encode(firebasePath, "UTF-8");

//             String urlStr = "https://firebasestorage.googleapis.com/v0/b/" + BUCKET +
//                     "/o/" + encodedPath + "?alt=media";

//             return urlStr;
//         } catch (Exception e) {
//             e.printStackTrace();
//         }
//         return "";
//     }

//     /**
//      * ✅ Optional: Delete image from Firebase (if needed)
//      */
//     public static void deleteImage(String fileName) {
//         if (fileName == null || fileName.isEmpty()) {
//             System.out.println("⚠ File name is empty.");
//             return;
//         }

//         try {
//             String firebasePath = STORAGE_FOLDER + fileName;
//             String encodedPath = firebasePath.replace("/", "%2F");

//             String urlStr = "https://firebasestorage.googleapis.com/v0/b/" + BUCKET + "/o/" + encodedPath;

//             HttpURLConnection conn = (HttpURLConnection) new URL(urlStr).openConnection();
//             conn.setRequestMethod("DELETE");

//             System.out.println("🗑 Delete Response Code: " + conn.getResponseCode());
//             conn.disconnect();
//         } catch (Exception e) {
//             e.printStackTrace();
//         }
//     }
// private static final String BUCKET = "carenexus-60b2d.firebasestorage.app";
// }

package home.dao;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.UUID;

public class FirebaseSDK {
    private static final String BUCKET = "carenexus-60b2d.firebasestorage.app";
    // private static final String BUCKET = "getmycollege.appspot.com";

    static String fileName = UUID.randomUUID().toString() + ".png";
    static String STORAGE_PATH = "images/" + fileName;

    private static final String LOCAL_TMP = "carenexus_1\\patient\\src\\main\\resources\\Assets\\FamilyDoctorImages\\Doctor6.png";

    // private ImageView imageView = new ImageView();

    public static void uploadImage(Stage stage) {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Select Image");
        File file = chooser.showOpenDialog(stage);

        if (file == null)
            return;

        try {
            String urlStr = "https://firebasestorage.googleapis.com/v0/b/" + BUCKET +
                    "/o?name=" + URLEncoder.encode(STORAGE_PATH, "UTF-8");
            HttpURLConnection conn = (HttpURLConnection) new URL(urlStr).openConnection();
            conn.setDoOutput(true);
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "image/png");

            try (OutputStream os = conn.getOutputStream();
                    FileInputStream fis = new FileInputStream(file)) {
                byte[] buffer = new byte[4096];
                int bytesRead;
                while ((bytesRead = fis.read(buffer)) != -1) {
                    os.write(buffer, 0, bytesRead);
                }
            }

            System.out.println("Upload response: " + conn.getResponseCode());
            // getImage();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static String getImage() {
        String encodedPath = STORAGE_PATH.replace("/", "%2F");
        String urlStr = "https://firebasestorage.googleapis.com/v0/b/" + BUCKET +
                "/o/" + encodedPath + "?alt=media";

        try (InputStream in = new URL(urlStr).openStream();
                FileOutputStream out = new FileOutputStream(LOCAL_TMP)) {

            byte[] buffer = new byte[4096];
            int n;
            while ((n = in.read(buffer)) != -1)
                out.write(buffer, 0, n);

            // imageView.setImage(new Image(new FileInputStream(LOCAL_TMP)));
            System.out.println("Image downloaded and previewed.");
            return urlStr;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return urlStr;
    }

    public static void deleteImage() {
        try {
            String endcodePath = STORAGE_PATH.replace("/", "%2F");
            String urlStr = "https://firebasestorage.googleapis.com/v0/b/" + BUCKET + "/o/" + endcodePath;
            HttpURLConnection conn = (HttpURLConnection) new URL(urlStr).openConnection();
            conn.setRequestMethod("DELETE");
            System.out.println("Delete response:" + conn.getResponseCode());
            conn.disconnect();
            // imageView.setImage(null);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

}