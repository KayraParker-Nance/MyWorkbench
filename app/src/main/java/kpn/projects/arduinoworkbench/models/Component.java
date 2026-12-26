package kpn.projects.arduinoworkbench.models;

public class Component {
    long id;
    boolean used;
    ComponentType type;

    public Component(long id, boolean used, ComponentType type) {
        this.id = id;
        this.used = used;
        this.type = type;
    }

    public Component(long id, ComponentType type) {
        this.id = id;
        this.used = false;
        this.type = type;
    }
}
