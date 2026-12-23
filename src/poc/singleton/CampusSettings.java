package poc.singleton;

/**
 * Singleton pattern - main actor.
 *
 * Guarantees that only ONE CampusSettings object exists in the whole program.
 * Every part of the app that needs the settings asks {@link #getInstance()}
 * instead of creating a new object with "new".
 *
 * Variant: Initialization-on-demand holder (static inner class).
 *  - Lazy: the instance is created only on the first call to getInstance().
 *  - Thread-safe: the JVM guarantees class initialization happens once.
 *  - No synchronization cost on every call.
 */
public final class CampusSettings {

    /** Holds the single instance; loaded only when getInstance() is first called. */
    private static class Holder {
        private static final CampusSettings INSTANCE = new CampusSettings();
    }

    private String schoolName;
    private String semester;
    private String appVersion;

    /** Private constructor: outside code can never call "new CampusSettings()". */
    private CampusSettings() {
        this.schoolName = "Shaanxi University of Technology";
        this.semester = "2026-2027-1";
        this.appVersion = "1.0";
    }

    /** The only way to get the instance. */
    public static CampusSettings getInstance() {
        return Holder.INSTANCE;
    }

    public String getSchoolName() {
        return schoolName;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public String getAppVersion() {
        return appVersion;
    }

    public void setAppVersion(String appVersion) {
        this.appVersion = appVersion;
    }

    @Override
    public String toString() {
        return "CampusSettings{school='" + schoolName + "', semester='" + semester
                + "', appVersion='" + appVersion + "'}";
    }
}