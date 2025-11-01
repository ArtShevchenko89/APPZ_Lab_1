package org.example.simulation;

import org.example.domain.BacteriaColony;
import org.example.domain.BacteriaComponent;

public class ColonyFacade {
    private final BacteriaColony rootColony;
    private final ColonyStatistics statistics;

    public ColonyFacade(String colonyName) {
        rootColony = new BacteriaColony(colonyName);
        statistics = new ColonyStatistics();
        statistics.logState(rootColony.getCount());
    }

    public void addBacterium(BacteriaComponent bacterium) {
        rootColony.add(bacterium);
        statistics.logState(rootColony.getCount());
    }

    public void reproduceAll() {
        rootColony.reproduce();
        statistics.logState(rootColony.getCount());
    }

    public int getTotalCount() {
        return rootColony.getCount();
    }

    public String getColonyName() {
        return rootColony.getName();
    }

    public String getStatus() {
        return "Colony \"" + rootColony.getName() + "\" has " + rootColony.getCount() + " bacteria.";
    }

    public ColonyStatistics getStatistics() {
        return statistics;
    }
}
