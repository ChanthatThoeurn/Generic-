package Generic;

public class Student extends Person{
    private double score;

    public Student(String name, String male, String height, double score) {
        super(name, male, height);
        this.score = score;
    }

    public Student(double score) {
        this.score = score;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }
}
