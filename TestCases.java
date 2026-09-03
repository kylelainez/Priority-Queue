public class TestCases {
    public static void main(String[] args) {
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