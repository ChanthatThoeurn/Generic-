package Generic;

public class Person {
    private String name;
    private String male;
    private String height;
    public Person(){}

    public Person(String name, String male, String height) {
        this.name = name;
        this.male = male;
        this.height = height;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getHeight() {
        return height;
    }

    public void setHeight(String height) {
        this.height = height;
    }

    public String getMale() {
        return male;
    }

    public void setMale(String male) {
        this.male = male;
    }
}

