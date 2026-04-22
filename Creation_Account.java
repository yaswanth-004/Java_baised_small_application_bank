public class Creation_Account
{
    private String name;
    private String email;
    private int age;
    private String gender;
    private int phoneNumber;
    private double balance;
 Creation_Account(int age,String name,String email,String gender,int phoneNumber,double balance)
    {
        this.age=age;
        this.name=name;
        this.email=email;
        this.gender=gender;
        this.phoneNumber=phoneNumber;
        this.balance=balance;

    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }
    public double getBalance() {
        return balance;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setPhoneNumber(int phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

}