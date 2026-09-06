public class TestCases {
    public static void main(String[] args) {
        // Uncomment line below to run the comprehensive test cases
        comprehensiveTest();

        // Uncomment line below to run the random test cases and print queue
        // randomTest(); 
    }

    public static void comprehensiveTest() {
        PriorityQueue queue = new PriorityQueue();
        final int totalCases = 10;
        int casePassed = 0;

        // ----------------- Boundary test cases -----------------
        // Test case 1: Adding a student with GPA more than 4.0
        try {
            queue.add(new Student("John Doe", "123456789", "john.doe@sdsu.edu", 4.75, 90));
        } catch (IllegalArgumentException e) {
                System.out.println("--------------------------------");
                System.out.println("Test case 1 passed: " + e.getMessage());
                System.out.println("--------------------------------");
                casePassed++;
        }
        queue.printQueue(); // Queue should be empty if test case 1 failed

        // Test case 2: Adding a student with GPA less than 0.0
        try {
            queue.add(new Student("Jane Doe", "987654321", "jane.doe@sdsu.edu", -0.25, 85));
        } catch (IllegalArgumentException e) {
                System.out.println("--------------------------------");
                System.out.println("Test case 2 passed: " + e.getMessage());
                System.out.println("--------------------------------");
                casePassed++;
        }
        queue.printQueue(); // Queue should be empty if test case 2 failed

        // Test case 3: Adding a student with units more than 150
        try {
             queue.add(new Student("Doe John", "123456789", "doe.john@sdsu.edu", 2.0, 200));
        } catch (IllegalArgumentException e) {
            System.out.println("--------------------------------");
            System.out.println("Test case 3 passed: " + e.getMessage());
            System.out.println("--------------------------------");
            casePassed++;
        }
        queue.printQueue(); // Queue should be empty if test case 3 failed

        // Test case 4: Adding a student with units less than 0
        try {
           queue.add(new Student("Doe Jane", "987654321", "doe.jane@sdsu.edu", 2.0, -10));
        } catch (IllegalArgumentException e) {
            System.out.println("--------------------------------");
            System.out.println("Test case 4 passed: " + e.getMessage());
            System.out.println("--------------------------------");
            casePassed++;
        }
        queue.printQueue(); // Queue should be empty if test case 4 failed
        // ----------------- Boundary test cases -----------------
        System.out.println("\n--------------------------------\n");

        // ----------------- Queue test cases -----------------
        // Adding random Students to the queue
        queue.add(new Student("Alex Smith", "823456701", "alex.smith@sdsu.edu", 3.42, 76));
        queue.add(new Student("Maria Garcia", "819274635", "maria.garcia@sdsu.edu", 0.0, 0)); // Absolute min priority
        queue.add(new Student("James Johnson", "834615927", "james.johnson@sdsu.edu", 2.78, 54));
        queue.add(new Student("Sofia Lee", "805729416", "sofia.lee@sdsu.edu", 4.00, 150)); // Absolute max priority
        queue.add(new Student("Michael Brown", "847302591", "michael.brown@sdsu.edu", 1.96, 31));
        queue.add(new Student("Daniel Brown", "847302591", "daniel.brown@sdsu.edu", 1.96, 31));
        queue.add(new Student("Emily Martinez", "812946730", "emily.martinez@sdsu.edu", 3.67, 98));
        queue.add(new Student("David Wilson", "856173204", "david.wilson@sdsu.edu", 2.31, 47));
        System.out.println("--------------------------------");
        // Printing the queue
        queue.printQueue();

        Student poppedStudent = queue.pop();
        if (poppedStudent.getName().equals("Sofia Lee")) { 
            System.out.println("--------------------------------");
            System.out.println("Test case 5 passed: Popped student is Sofia Lee with highest priority.");
            System.out.println("--------------------------------");
            casePassed++;
        } else {
            System.out.println("Test case 5 failed: Popped student is " + poppedStudent.getName() + " instead of Sofia Lee.");
        }

        poppedStudent = queue.pop();

        if (poppedStudent.getRedId().equals("812946730")) { 
            System.out.println("--------------------------------");
            System.out.println("Test case 6 passed: Popped student is Emily Martinez with second highest priority.");
            System.out.println("--------------------------------");
            casePassed++;
        } else {
            System.out.println("Test case 6 failed: Popped student is " + poppedStudent.getName() + " instead of Alex Smith.");
        }

        poppedStudent = queue.pop();

        if (poppedStudent.getName().equals("Alex Smith")) { 
            System.out.println("--------------------------------");
            System.out.println("Test case 7 passed: Popped student is Alex Smith with third highest priority.");
            System.out.println("--------------------------------");
            casePassed++;
        } else {
            System.out.println("Test case 7 failed: Popped student is " + poppedStudent.getName() + " instead of Alex Smith.");
        }

        // Priority Calculation Test cases
        poppedStudent = queue.pop();
        if (Math.round(poppedStudent.getPriority() * 100.0) / 100.0  == 0.46) {   
            System.out.println("--------------------------------");
            System.out.println("Test case 8 passed: Popped student is James Johnson with fourth highest priority.");
            System.out.println("--------------------------------");
            casePassed++;
        } else {
            System.out.println("Test case 8 failed: Popped student is " + poppedStudent.getName() + " instead of James Johnson.");
        }

        poppedStudent = queue.pop();
        if (Math.round(poppedStudent.getPriority() * 100.0) / 100.0  == 0.39) {   
            System.out.println("--------------------------------");
            System.out.println("Test case 9 passed: Popped student is David Wilson with fifth highest priority.");
            System.out.println("--------------------------------");
            casePassed++;
        } else {
            System.out.println("Test case 9 failed: Popped student is " + poppedStudent.getName() + " instead of David Wilson.");
        }

        while (queue.size() != 0) {
            poppedStudent = queue.pop();
        }

        if (poppedStudent.getName().equals("Maria Garcia")) { 
            System.out.println("--------------------------------");
            System.out.println("Test case 10 passed: Popped student is Maria Garcia with lowest priority.");
            System.out.println("--------------------------------");
            casePassed++;
        } else {
            System.out.println("Test case 10 failed: Popped student is " + poppedStudent.getName() + " instead of Maria Garcia.");
        }


        if (casePassed == totalCases) {
            System.out.println("All test cases passed successfully!");
        } else {
            System.out.println((totalCases - casePassed) + " test cases failed.");
        }
       
    }
    public static void randomTest() {
        PriorityQueue queue = new PriorityQueue();
         // 20 Random samples of students to test the priority queue functionality
        queue.add(new Student("Alex Smith", "823456701", "alex.smith@sdsu.edu", 3.42, 76));
        queue.add(new Student("Maria Garcia", "819274635", "maria.garcia@sdsu.edu", 3.91, 112));
        queue.add(new Student("James Johnson", "834615927", "james.johnson@sdsu.edu", 2.78, 54));
        queue.add(new Student("Sofia Lee", "805729416", "sofia.lee@sdsu.edu", 4.00, 135));
        queue.add(new Student("Michael Brown", "847302591", "michael.brown@sdsu.edu", 1.96, 31));
        queue.add(new Student("Daniel Brown", "847302591", "daniel.brown@sdsu.edu", 1.96, 31));
        queue.add(new Student("Emily Martinez", "812946730", "emily.martinez@sdsu.edu", 3.67, 98));
        queue.add(new Student("David Wilson", "856173204", "david.wilson@sdsu.edu", 2.31, 47));
        queue.add(new Student("Olivia Lopez", "826405193", "olivia.lopez@sdsu.edu", 3.85, 121));
        queue.add(new Student("Carlos Davis", "839517642", "carlos.davis@sdsu.edu", 2.94, 63));
        queue.add(new Student("Mia Taylor", "801638475", "mia.taylor@sdsu.edu", 3.18, 89));
        queue.add(new Student("Benjamin Anderson", "845920316", "benjamin.anderson@sdsu.edu", 0.00, 0));
        queue.add(new Student("Emma Thomas", "817364529", "emma.thomas@sdsu.edu", 3.73, 104));
        queue.add(new Student("Liam Hernandez", "852741903", "liam.hernandez@sdsu.edu", 2.56, 42));
        queue.add(new Student("Ava Moore", "809315764", "ava.moore@sdsu.edu", 3.99, 149));
        queue.add(new Student("Ethan Jackson", "831670248", "ethan.jackson@sdsu.edu", 1.47, 19));
        queue.add(new Student("Isabella Martin", "864203751", "isabella.martin@sdsu.edu", 3.25, 81));
        queue.add(new Student("Lucas Perez", "821597436", "lucas.perez@sdsu.edu", 2.08, 38));
        queue.add(new Student("Amelia Thompson", "858436120", "amelia.thompson@sdsu.edu", 3.54, 96));
        queue.add(new Student("Mateo White", "814759362", "mateo.white@sdsu.edu", 2.87, 67));
        queue.add(new Student("Harper Clark", "843126598", "harper.clark@sdsu.edu", 4.00, 150));
        queue.printQueue();
    }
}