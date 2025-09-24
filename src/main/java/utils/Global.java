package utils;

public class Global {
    private static Global instance;
    private String password;
    private String name;
    private String mobileNumber;
    private String email;


    // Private constructor to prevent new instances
    public Global() {

    }
    // Singleton pattern
    public static Global getInstance() {
        if (instance == null) {
            instance = new Global();
        }
        return instance;
    }
    public void setPassword() {
        this.password = RandomSource.fakerPassword();
    }
    public void setName() {
        this.name = RandomSource.fakerName();
    }
    public void setEmail() {
        this.email = RandomSource.fakerEmail();
    }

    public  void setMobileNumber() {
        this.mobileNumber = RandomSource.fakerMobileNumber();
    }
    public void setPassword(String password) {
        this.password = RandomSource.fakerPassword();
    }
    public String getPassword() {

        return password;
    }
    public String getName() {

        return name;
    }
    public String getEmail() {

        return email;
    }
    public  String getMobileNumber() {

        return mobileNumber;
    }
}