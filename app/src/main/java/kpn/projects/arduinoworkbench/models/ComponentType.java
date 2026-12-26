package kpn.projects.arduinoworkbench.models;

public class ComponentType {
    String picture;
    String name;

    public ComponentType(String picture, String name) {
        this.picture = picture;
        this.name = name;
    }

    public ComponentType(String name) {
        this.name = name;
    }

    public String getPicture() {
        return picture;
    }

    public void setPicture(String picture) {
        this.picture = picture;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
