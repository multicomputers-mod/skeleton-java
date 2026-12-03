package org.multicomputers.skeleton.hardware;

public class Component {
    public String name;
    public String UUID;

    public Component(String name) {
        this.name = name;
        this.UUID = java.util.UUID.randomUUID().toString();
    }
}
