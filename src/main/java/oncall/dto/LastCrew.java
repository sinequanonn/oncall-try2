package oncall.dto;

public class LastCrew {
    private String lastCrew;

    private LastCrew() {
        lastCrew = "";
    }

    public static LastCrew init() {
        return new LastCrew();
    }

    public void updateLastCrew(String lastCrew) {
        this.lastCrew = lastCrew;
    }

    public String getLastCrew() {
        return lastCrew;
    }
}
