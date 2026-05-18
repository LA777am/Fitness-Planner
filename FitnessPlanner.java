import java.util.HashMap;
import java.util.Scanner;

class User {
    String username, name, medicalHistory, dietPreference, goal, intensity;
    int age;
    double weight, height, bmi;

    User(String username, String name, int age, double weight, double height, String medicalHistory) {
        this.username = username;
        this.name = name;
        this.age = age;
        this.weight = weight;
        this.height = height;
        this.medicalHistory = medicalHistory;
        this.bmi = calculateBMI();
    }

    double calculateBMI() {
        return weight / (height * height);
    }

    String getBMICategory() {
        if (bmi < 18.5) return "Underweight";
        else if (bmi >= 18.5 && bmi < 24.9) return "Normal weight";
        else if (bmi >= 25 && bmi < 29.9) return "Overweight";
        else return "Obese";
    }

    void setGoal(String goal) { this.goal = goal; }
    void setIntensity(String intensity) { this.intensity = intensity; }
    void setDietPreference(String dietPreference) { this.dietPreference = dietPreference; }

    void displayUserInfo() {
        System.out.println("\nUser Details:");
        System.out.println("Username: " + username);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Weight: " + weight + " kg");
        System.out.println("Height: " + height + " meters");
        System.out.println("Medical History: " + medicalHistory);
        System.out.println("BMI: " + bmi);
        System.out.println("Category: " + getBMICategory());
        System.out.println("Goal: " + goal);
        System.out.println("Workout Intensity: " + intensity);
        System.out.println("Diet Preference: " + dietPreference);
    }

    void updateDetails(Scanner scanner) {
        System.out.println("\nUpdate Details:");
        System.out.println("Enter new weight (kg):");
        weight = scanner.nextDouble();
        System.out.println("Enter new height (m):");
        height = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Enter new medical history:");
        medicalHistory = scanner.nextLine();
        bmi = calculateBMI();
        System.out.println("Details updated successfully!");
    }
}

interface DietPlan { void displayDietPlan(); }

class VegDiet implements DietPlan {
    String goal;
    VegDiet(String goal) { this.goal = goal; }
    public void displayDietPlan() {
        System.out.println("\nVeg Diet Plan for " + goal + ":\n");
        System.out.println("Breakfast:");
        System.out.println("- A Bowl full of Nuts and 2 Ripe Bananas");
        System.out.println("- Muesli With Milk & Peanut Butter");
        System.out.println("\nLunch:");
        System.out.println("- Stir Fried Mix Vegetable Curry");
        System.out.println("- 100 gm Greek Yogurt with Bread");
        System.out.println("- A Bowl of Salad");
        System.out.println("- Soya Granules");
        System.out.println("\nDinner:");
        System.out.println("- Lentil-Paneer Curry with Chapati or Avocado Sandwich");
        System.out.println("- 200 gm Rice");
    }
}

class NonVegDiet implements DietPlan {
    String goal;
    NonVegDiet(String goal) { this.goal = goal; }
    public void displayDietPlan() {
        System.out.println("\nNon-Veg Diet Plan for " + goal + ":\n");
        System.out.println("Breakfast:");
        System.out.println("- Turkey and Veggie Sandwich");
        System.out.println("- Bowl of Muesli or Protein Oats");
        System.out.println("- Protein Smoothie with Almond Milk & Spinach");
        System.out.println("\nLunch:");
        System.out.println("- Grilled Chicken Salad");
        System.out.println("- Steamed Broccoli and Veggies Rice with Grilled Salmon");
        System.out.println("- Bowl of Quinoa with Tuna");
        System.out.println("\nDinner:");
        System.out.println("- Stir Fried Shrimp and Veggies with Rice");
        System.out.println("- Grilled Chicken Thighs with Sautéed Salmon");
        System.out.println("- Turkey Meatballs with Quinoa");
    }
}

interface WorkoutPlan { void displayWorkout(); }

class MuscleGainWorkout implements WorkoutPlan {
    public void displayWorkout() {
        System.out.println("\nMuscle Gain Workout:\n");
        System.out.println("Chest:");
        System.out.println("- Dumbbell Press (2-3 sets, 12 reps)");
        System.out.println("- Cable Flies (2 sets)");
        System.out.println("- Inclined Bench Press");
        System.out.println("\nShoulders:");
        System.out.println("- Dumbbell Lateral Raises (3-4 sets, 12-14 reps)");
        System.out.println("- Shoulder Press (3-4 sets, 12 reps)");
        System.out.println("\nBack:");
        System.out.println("- Assisted Pull-ups (20-30 reps)");
        System.out.println("- Lat Pull Downs (2-3 sets, 12-15 reps)");
    }
}

class FatLossWorkout implements WorkoutPlan {
    public void displayWorkout() {
        System.out.println("\nFat Loss Workout:\n");
        System.out.println("- Walking Sessions");
        System.out.println("- Sprints");
        System.out.println("- Jogging");
        System.out.println("- Cycling");
        System.out.println("- Burpees");
        System.out.println("- Zumba Sessions");
    }
}

public class FitnessPlanner {
    private static HashMap<String, User> users = new HashMap<>();
    private static User loggedInUser = null;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== Fitness Planner Menu =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. View Fitness Plan");
            System.out.println("4. Update Details");
            System.out.println("5. Logout");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> registerUser(scanner);
                case 2 -> loginUser(scanner);
                case 3 -> {
                    if (loggedInUser != null) showFitnessPlan(scanner);
                    else System.out.println("Please log in first.");
                }
                case 4 -> {
                    if (loggedInUser != null) loggedInUser.updateDetails(scanner);
                    else System.out.println("Please log in first.");
                }
                case 5 -> logoutUser();
                case 6 -> {
                    System.out.println("Exiting... Thank you for using Fitness Planner!");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void registerUser(Scanner scanner) {
        System.out.println("\nEnter a username:");
        String username = scanner.nextLine();
        System.out.println("Enter your name:");
        String name = scanner.nextLine();
        System.out.println("Enter your age:");
        int age = scanner.nextInt();
        System.out.println("Enter your weight (kg):");
        double weight = scanner.nextDouble();
        System.out.println("Enter your height (m):");
        double height = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Enter any medical history:");
        String medicalHistory = scanner.nextLine();
        users.put(username, new User(username, name, age, weight, height, medicalHistory));
        System.out.println("Registration successful! Please log in.");
    }

    private static void loginUser(Scanner scanner) {
        System.out.println("\nEnter username:");
        String username = scanner.nextLine();
        if (users.containsKey(username)) {
            loggedInUser = users.get(username);
            System.out.println("Login successful!");
        } else {
            System.out.println("User not found. Please register first.");
        }
    }

    private static void logoutUser() {
        loggedInUser = null;
        System.out.println("Logged out successfully.");
    }
}