package org.example.simulation;

import org.example.console.Main;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ColonyStatistics extends Main {
    private static class Record {
        final LocalDateTime timestamp;
        final int count;

        Record(LocalDateTime timestamp, int count) {
            this.timestamp = timestamp;
            this.count = count;
        }
    }

    private final List<Record> history = new ArrayList<>();

    public void logState(int count) {
        history.add(new Record(LocalDateTime.now(), count));
    }

    public List<String> getHistory() {
        List<String> result = new ArrayList<>();
        for (int i = 0; i < history.size(); i++) {
            Record r = history.get(i);
            result.add("Step " + (i + 1) + ": " + r.count + " bacteria (" + r.timestamp + ")");
        }
        return result;
    }

    public boolean isEmpty() {
        return history.isEmpty();
    }
}
