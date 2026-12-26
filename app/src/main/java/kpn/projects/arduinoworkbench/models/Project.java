package kpn.projects.arduinoworkbench.models;

import java.util.List;
import java.util.Map;

public class Project {
    String picture;
    String name;
    List<Component> components;
    Map<ComponentType, Integer> neededComponents;

    public Project(String picture, String name, Map<ComponentType, Integer> neededComponents) {
        this.picture = picture;
        this.name = name;
        this.neededComponents = neededComponents;

        //TODO: populate components
    }
}
