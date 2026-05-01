package at.clup.models;

public class Trainer extends Person {
    private static int totalTrainers = 0;
    private String qualifications;

    public Trainer(String name, String surname, String birthday, String telefon, String address, String qualifications) {
        super(name, surname, birthday, telefon, address);
        this.qualifications = qualifications;
        totalTrainers ++;
    }

    public Trainer(String personId, String name, String surname, String birthday, String telefon, String address, String qualifications) {
        super(personId, name, surname, birthday, telefon, address);
        this.qualifications = qualifications;
    }

    public static int getTotalTrainers() {
        return totalTrainers;
    }


    public String getQualifications() {
        return qualifications;
    }

    public void setQualifications(String qualifications) {
        this.qualifications = qualifications;
    }

    @Override
    public String toString() {
        return String.format(
                "%s%nQualifikation: %s",
                super.toString(), qualifications
        );
    }
}
