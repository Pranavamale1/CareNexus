package home.modal.Doctors;

public class DoctorModal {
    public String contact;
    public String email;
    public String password;
    public String name;
    public String department;
    public String experience;
    public String genderBox;
    public String qualification;
    public String specilization;
    public String imageUrl;
    public String userName;
    public String confirmPassword;

    public DoctorModal() {
    } // Required for Firebase

    public DoctorModal(String contact, String email, String password, String name, String department,
            String experience, String genderBox, String qualification, String specilization, String imageUrl,
            String userName,
            String confirmPassword) {
        this.contact = contact;
        this.email = email;
        this.password = password;
        this.name = name;
        this.department = department;
        this.experience = experience;
        this.genderBox = genderBox;
        this.qualification = qualification;
        this.specilization = specilization;
        this.imageUrl = imageUrl;
        this.userName = userName;
        this.confirmPassword = confirmPassword;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getExperience() {
        return experience;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }

    public String getGenderBox() {
        return genderBox;
    }

    public void setGenderBox(String genderBox) {
        this.genderBox = genderBox;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public String getSpecification() {
        return specilization;
    }

    public void setSpecification(String specilization) {
        this.specilization = specilization;
    }

    @Override
    public String toString() {
        return "DoctorModal{" +
                "Name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", contact='" + contact + '\'' +
                ", department='" + department + '\'' +
                ", experience='" + experience + '\'' +
                ", genderBox='" + genderBox + '\'' +
                ", qualification='" + qualification + '\'' +
                ", specilization='" + specilization + '\'' +
                ", imageUrl='" + imageUrl + '\'' +
                ", userName='" + userName + '\'' +
                ", confirmPassword='" + confirmPassword + '\'' +
                '}';
    }

}