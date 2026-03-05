package model;

/**
 * Customer model - combines Pahana-Education customer (accountNo, name, address, telephone)
 * with bookshop customer features (accountNumber string, age, email, phone).
 */
public class Customer {
    private int id;
    private int accountNo;           // numeric account used in billing
    private String accountNumber;    // string format e.g. ACC-0001
    private String name;
    private int age;
    private String address;
    private String telephone;
    private String email;

    public Customer() {}

    /** Pahana-Education style constructor */
    public Customer(int accountNo, String name, String address, String telephone) {
        this.accountNo = accountNo;
        this.accountNumber = "ACC-" + String.format("%04d", accountNo);
        this.name = name;
        this.address = address;
        this.telephone = telephone;
    }

    /** Full constructor */
    public Customer(int id, int accountNo, String accountNumber, String name, int age,
                    String address, String telephone, String email) {
        this.id = id;
        this.accountNo = accountNo;
        this.accountNumber = accountNumber;
        this.name = name;
        this.age = age;
        this.address = address;
        this.telephone = telephone;
        this.email = email;
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getAccountNo() { return accountNo; }
    public void setAccountNo(int accountNo) {
        this.accountNo = accountNo;
        if (this.accountNumber == null) {
            this.accountNumber = "ACC-" + String.format("%04d", accountNo);
        }
    }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
