public class Animal {
    private String name;
    private int age;
    private boolean isVaccinated;

    public Animal(String name, int age, boolean isVaccinated) {
        this.name = name;
        this.age = age;
        this.isVaccinated = isVaccinated;
    }

    public void showInfo() {
        System.out.println("Animal: " + name + ", Age: " + age + ", Vaccinated: " + isVaccinated);
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public boolean isVaccinated() { return isVaccinated; }
    public void setVaccinated(boolean vaccinated) { isVaccinated = vaccinated; }
}