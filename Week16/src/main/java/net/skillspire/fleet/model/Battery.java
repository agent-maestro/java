package net.skillspire.fleet.model;

// From Week 12 Fleet Manager Part C.
class Battery {
    private int percent;

    int getPercent() {
        return percent;
    }

    void charge(int amount) {
        percent = percent + amount;
        if (percent > 100) {
            percent = 100;
        }
    }
}
