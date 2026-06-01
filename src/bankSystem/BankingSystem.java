package bankSystem;

import java.util.ArrayList;
import java.util.Scanner;

class Bank {

    private static int accountCounter = 10024100;

    private int accountNumber;
    private String name;
    private int age;
    private String contact;
    private String gender;
    private String accountType;

    Scanner sc = new Scanner(System.in);

    public Bank() {

        this.accountNumber = generateAccountNumber();
    }

    public void accountType() {

        System.out.println("1. Saving Account");
        System.out.println("2. Current Account");

        System.out.println("Select your account type");
        int type = sc.nextInt();

        if (type == 1) {

            accountType = "Saving";
            savingAccount();

        } else if (type == 2) {

            accountType = "Current";
            currentAccount();

        } else {

            System.out.println("Select valid account type");
        }
    }

    public void currentAccount() {

        System.out.println("Enter your name");
        name = sc.next();

        System.out.println("Enter your age");
        age = sc.nextInt();

        System.out.println("Enter your contact");
        contact = sc.next();

        System.out.println("Enter your gender");
        gender = sc.next();

        details();
    }

    public void savingAccount() {

        System.out.println("Enter your name");
        name = sc.next();

        System.out.println("Enter your age");
        age = sc.nextInt();

        System.out.println("Enter your contact");
        contact = sc.next();

        System.out.println("Enter your gender");
        gender = sc.next();

        details();
    }

    public void details() {

        System.out.println("Account Created Successfully");
        System.out.println(this);
    }

    public int generateAccountNumber() {

        accountCounter++;

        return accountCounter;
    }

    @Override
    public String toString() {

        return "Bank [accountNumber=" + accountNumber
                + ", name=" + name
                + ", age=" + age
                + ", contact=" + contact
                + ", gender=" + gender
                + ", accountType=" + accountType + "]";
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
}

class Management {

    Scanner sc = new Scanner(System.in);

    ArrayList<Bank> bankList;

    public Management() {

        bankList = new ArrayList<>();
    }

    public void addUser(Bank ba) {

        bankList.add(ba);

        System.out.println("User Added Successfully");
    }

    public void updateUser() {

        System.out.println("Enter account number to update");
        int account = sc.nextInt();

        Bank updateU = null;

        for (Bank bank : bankList) {

            if (bank.getAccountNumber() == account) {

                updateU = bank;
                break;
            }
        }

        if (updateU != null) {

            System.out.println("Enter your name");
            String name = sc.next();

            System.out.println("Enter your age");
            int age = sc.nextInt();

            System.out.println("Enter your contact");
            String contact = sc.next();

            System.out.println("Enter your gender");
            String gender = sc.next();

            updateU.setName(name);
            updateU.setAge(age);
            updateU.setContact(contact);
            updateU.setGender(gender);

            System.out.println("User Updated Successfully");

        } else {

            System.out.println("Account not found");
        }
    }

    public void display() {

        if (bankList.isEmpty()) {

            System.out.println("No users found");
            return;
        }

        for (Bank bank : bankList) {

            System.out.println(bank);
        }
    }
}

public class BankingSystem {

    public static void main(String[] args) {

        Bank bank = new Bank();
        Management mang = new Management();

        bank.accountType();
        mang.addUser(bank);

        System.out.println("\n------ USER DETAILS ------");
        mang.display();

        mang.updateUser();

        System.out.println("\n------ UPDATED DETAILS ------");
        mang.display();
    }
}