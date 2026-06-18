package Builder;

public class GradyearException extends RuntimeException {
    int year;
    public GradyearException(String message) {
        super(message);
    }
    public GradyearException(int year) {
        this.year=year;
    }
    public String getYear(){
        return "year cannot be greater then 2026";
    }
}
