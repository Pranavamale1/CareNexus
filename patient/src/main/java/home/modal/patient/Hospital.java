package home.modal.patient;

import java.util.List;

public class Hospital {
    private String name;
    private String location;
    private List<String> schemes;

    public Hospital(String name, String location, List<String> schemes) {
        this.name = name;
        this.location = location;
        this.schemes = schemes;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public List<String> getSchemes() {
        return schemes;
    }
}
