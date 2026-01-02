package home.modal.Doctors;

import java.util.Map;
import home.dao.FirebaseDoctor;

// public class ModalDoctorProfilePage {

//     String Name, Contact, Email, Password, department, experience, genderbox, qualification, specification;

//     public ModalDoctorProfilePage() {
//         try {
//             FirebaseDoctor firebaseDoctor = new FirebaseDoctor();
//             Map<String, Object> DoctorprofileMap = firebaseDoctor.fetchDoctorProfileData(userEmail);

//             // Example: initializing from the map
//             this.Name = (String) DoctorprofileMap.getOrDefault("name", "");
//             this.Email = (String) DoctorprofileMap.getOrDefault("email", "");
//             this.Contact = (String) DoctorprofileMap.getOrDefault("contact", "");
//             this.Password = (String) DoctorprofileMap.getOrDefault("password", "");
//             this.department = (String) DoctorprofileMap.getOrDefault("experience", "");
//             this.experience = (String) DoctorprofileMap.getOrDefault("genderbox", "");
//             this.qualification = (String) DoctorprofileMap.getOrDefault("qualification", "");
//             this.specification = (String) DoctorprofileMap.getOrDefault("specilization", "");

//             System.out.println(Name);
//             System.out.println(Email);
//             System.out.println(Contact);
//             System.out.println(Password);
//             System.out.println(department);
//             System.out.println(experience);
//             System.out.println(qualification);
//             System.out.println(specification);
//             // etc...

//         } catch (Exception e) {
//             e.printStackTrace();
//         }
//     }

//     public String getName() {
//         return Name;
//     }

//     public String getEmail() {
//         return Email;
//     }

//     public String getContact() {
//         return Contact;
//     }

//     public String getPassword() {
//         return Password;
//     }

//     public String getDepartment() {
//         return department;
//     }

//     public String getExperience() {
//         return experience;
//     }

//     public String getGenderbox() {
//         return genderbox;
//     }

//     public String getQualification() {
//         return qualification;
//     }

//     public String getSpecification() {
//         return specification;
//     }
// }