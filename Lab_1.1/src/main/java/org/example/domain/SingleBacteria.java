package org.example.domain;

public class SingleBacteria implements BacteriaComponent {
    private final String name;
    private final double reproductionRate; // кількість нащадків за цикл
    private int count;

    public SingleBacteria(String name, double reproductionRate) {
        this.name = name;
        this.reproductionRate = reproductionRate;
        this.count = 1;
    }

    @Override
    public void reproduce() {
        count += (int)(count * reproductionRate);
    }

    @Override
    public int getCount() {
        return count;
    }

    @Override
    public String getName() {
        return name;
    }
}
