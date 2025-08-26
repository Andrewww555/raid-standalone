package org.example.homework.raid;

public final class Settings {
    private static volatile Settings INSTANCE;
    private double defaultOptionalPenaltyHours = 1.0;
    private Settings() {}
    public static Settings getInstance() {
        Settings local = INSTANCE;
        if (local == null) {
            synchronized (Settings.class) {
                local = INSTANCE;
                if (local == null) { local = new Settings(); INSTANCE = local; }
            }
        }
        return local;
    }
    public double getDefaultOptionalPenaltyHours() { return defaultOptionalPenaltyHours; }
    public void setDefaultOptionalPenaltyHours(double hours) {
        if (hours < 0.0) throw new IllegalArgumentException("Penalty must be non-negative");
        this.defaultOptionalPenaltyHours = hours;
    }
}


