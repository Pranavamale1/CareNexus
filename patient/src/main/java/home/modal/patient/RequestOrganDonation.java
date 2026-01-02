package home.modal.patient;

public class RequestOrganDonation {

    private String name;
    private String gender;
    private String bloodGroup;
    private String organ;
    private String address;
    private String city;
    private String state;
    private String idCard;
    private String idCardNumber;
    private String emergencyName;
    private String emergencyNumber;
    private String emergencyAddress;

    public RequestOrganDonation() {
        // Default constructor required for Firebase
    }

    public RequestOrganDonation(String name, String gender, String bloodGroup, String organ,
                                 String address, String city, String state,
                                 String idCard, String idCardNumber,
                                 String emergencyName, String emergencyNumber, String emergencyAddress) {
        this.name = name;
        this.gender = gender;
        this.bloodGroup = bloodGroup;
        this.organ = organ;
        this.address = address;
        this.city = city;
        this.state = state;
        this.idCard = idCard;
        this.idCardNumber = idCardNumber;
        this.emergencyName = emergencyName;
        this.emergencyNumber = emergencyNumber;
        this.emergencyAddress = emergencyAddress;
    }

    // Getters and Setters

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public String getOrgan() {
        return organ;
    }

    public void setOrgan(String organ) {
        this.organ = organ;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getIdCard() {
        return idCard;
    }

    public void setIdCard(String idCard) {
        this.idCard = idCard;
    }

    public String getIdCardNumber() {
        return idCardNumber;
    }

    public void setIdCardNumber(String idCardNumber) {
        this.idCardNumber = idCardNumber;
    }

    public String getEmergencyName() {
        return emergencyName;
    }

    public void setEmergencyName(String emergencyName) {
        this.emergencyName = emergencyName;
    }

    public String getEmergencyNumber() {
        return emergencyNumber;
    }

    public void setEmergencyNumber(String emergencyNumber) {
        this.emergencyNumber = emergencyNumber;
    }

    public String getEmergencyAddress() {
        return emergencyAddress;
    }

    public void setEmergencyAddress(String emergencyAddress) {
        this.emergencyAddress = emergencyAddress;
    }
}

