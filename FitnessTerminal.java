import java.util.ArrayList;
import java.util.Scanner;

class User {
    String name, email, phone, password;

    User(String name, String email, String phone, String password) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.password = password;
    }
}

class Solution {
    String topic, rahul, priya, arjun;

    Solution(String topic, String rahul, String priya, String arjun) {
        this.topic = topic;
        this.rahul = rahul;
        this.priya = priya;
        this.arjun = arjun;
    }
}

public class FitnessTerminal {

    static ArrayList<User> users = new ArrayList<>();
    static ArrayList<Solution> solutions = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        initializeSolutions();
        System.out.println("=== Welcome to Expert Driven Fitness Awareness ===");

        while (true) {
            System.out.println("\n1. Register\n2. Login\n3. Exit");
            System.out.print("Choose an option: ");
            int choice = Integer.parseInt(sc.nextLine());

            if (choice == 1) registerUser();
            else if (choice == 2) loginUser();
            else {
                System.out.println("Exiting... Stay Fit!");
                break;
            }
        }
    }

    static void registerUser() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || password.isEmpty()) {
            System.out.println("Please fill all fields!");
            return;
        }

        users.add(new User(name, email, phone, password));
        System.out.println("Registration Successful!");
    }

    static void loginUser() {
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        for (User u : users) {
            if (u.email.equals(email) && u.password.equals(password)) {
                System.out.println("Login Successful! Welcome " + u.name);
                showExperts();
                return;
            }
        }

        System.out.println("Invalid login. Try again.");
    }

    static void showExperts() {
        System.out.println("\nFitness Experts:");
        System.out.println("1. Dr Rahul Sharma (Fitness Specialist)");
        System.out.println("2. Priya Verma (Nutrition Expert)");
        System.out.println("3. Arjun Patel (Gym Trainer)");
        System.out.print("Choose an expert (1-3): ");
        int choice = Integer.parseInt(sc.nextLine());

        String selectedExpert = "";
        if (choice == 1) selectedExpert = "rahul";
        else if (choice == 2) selectedExpert = "priya";
        else if (choice == 3) selectedExpert = "arjun";
        else {
            System.out.println("Invalid choice");
            return;
        }

        askExpert(selectedExpert);
    }

    static void askExpert(String expert) {
        System.out.print("\nAsk your fitness question: ");
        String question = sc.nextLine().toLowerCase();

        for (Solution s : solutions) {
            if (question.contains(s.topic)) {
                if (expert.equals("rahul")) System.out.println("\nExpert Advice: " + s.rahul);
                else if (expert.equals("priya")) System.out.println("\nExpert Advice: " + s.priya);
                else System.out.println("\nExpert Advice: " + s.arjun);
                return;
            }
        }

        System.out.println("\nExpert Advice: Maintain regular exercise and balanced diet for overall fitness.");
    }

    static void initializeSolutions() {
        solutions.add(new Solution("weight",
                "Regular cardio exercises like jogging and cycling help burn calories and support weight loss.",
                "A balanced diet rich in fruits, vegetables and lean proteins supports healthy weight management.",
                "Gym workouts such as treadmill running and HIIT training are effective for fat burning."));

        solutions.add(new Solution("muscle",
                "Strength training exercises such as push-ups and squats help build muscle mass.",
                "Protein rich foods like eggs, milk and lentils help muscle recovery and growth.",
                "Compound gym exercises like bench press and deadlifts help increase muscle strength."));

        solutions.add(new Solution("diet",
                "Balanced meals containing carbohydrates, proteins and healthy fats support fitness.",
                "Natural foods like fruits, vegetables and whole grains improve nutrition.",
                "Proper diet before and after workouts improves performance."));

        solutions.add(new Solution("stamina",
                "Running and cycling regularly improves cardiovascular stamina.",
                "Foods rich in carbohydrates provide long lasting energy.",
                "HIIT workouts help increase endurance and stamina."));

        solutions.add(new Solution("belly",
                "Core workouts like planks and crunches help reduce belly fat.",
                "Avoid sugary drinks and junk food to control belly fat.",
                "Cardio combined with strength training helps reduce abdominal fat."));

        solutions.add(new Solution("stress",
                "Regular exercise helps release endorphins which reduce stress.",
                "Balanced nutrition helps maintain mental wellbeing.",
                "Yoga and breathing exercises help relax the body."));

        solutions.add(new Solution("flexibility",
                "Stretching exercises improve muscle flexibility.",
                "Hydration and proper nutrition support muscle health.",
                "Dynamic stretching improves joint mobility."));

        solutions.add(new Solution("beginner",
                "Beginners should start with light exercises like walking and push-ups.",
                "Healthy meals provide energy for beginner workouts.",
                "Learning proper technique prevents injuries."));
    }
}