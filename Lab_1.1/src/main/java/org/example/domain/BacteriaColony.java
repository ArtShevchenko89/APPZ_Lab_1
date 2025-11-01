package org.example.domain;

import java.util.ArrayList;
import java.util.List;

public class BacteriaColony implements BacteriaComponent {
    private final String name;
    private final List<BacteriaComponent> members = new ArrayList<>();

    public BacteriaColony(String name) {
        this.name = name;
    }

    public void add(BacteriaComponent component) {
        members.add(component);
    }

    public void remove(BacteriaComponent component) {
        members.remove(component);
    }

    @Override
    public void reproduce() {
        for (BacteriaComponent c : members) {
            c.reproduce();
        }
    }

    @Override
    public int getCount() {
        int total = 0;
        for (BacteriaComponent c : members) {
            total += c.getCount();
        }
        return total;
    }

    @Override
    public String getName() {
        return name;
    }
}
