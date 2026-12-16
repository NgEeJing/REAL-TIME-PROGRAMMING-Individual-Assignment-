import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

public class UniversityCourseRegistrationSystem {

    public static void main(String[] args) {

        String[] courses = {"STIWK3014", "STIW3054", "STIJ3074", "STID3024", "STIA2024"};

        // ==================== Task 1: Concurrent List ====================
        System.out.println("--- Task 1: Concurrent List ---");
        CopyOnWriteArrayList<String> regList = new CopyOnWriteArrayList<>();

        // Add 55 registration records
        for (int i = 0; i < 55; i++) {
            regList.add(courses[i % courses.length]);
        }

        System.out.println("All registration records: " + regList);
        System.out.println("Total requests: " + regList.size());
        System.out.println("Contains STIWK3014: " + regList.contains("STIWK3014"));
        System.out.println("Record at index 10: " + regList.get(10));
        System.out.println();


        // ==================== Task 2: Concurrent Set ====================
        System.out.println("--- Task 2: Concurrent Set ---");
        CopyOnWriteArraySet<String> courseSet = new CopyOnWriteArraySet<>();

        for (String c : courses) {
            courseSet.add(c);
        }

        // Try adding duplicate course codes
        System.out.println("Add duplicate STIWK3014: " + courseSet.add("STIWK3014"));
        System.out.println("Add duplicate STIW3054: " + courseSet.add("STIW3054"));

        System.out.println("Unique courses (" + courseSet.size() + "): " + courseSet);
        System.out.println("Contains STIJ3074: " + courseSet.contains("STIJ3074"));

        courseSet.remove("STIA2024");
        System.out.println("After removing STIA2024 (" + courseSet.size() + "): " + courseSet);
        System.out.println();


        // ==================== Task 3: Concurrent Map ====================
        System.out.println("--- Task 3: Concurrent Map ---");
        ConcurrentHashMap<String, String> studentMap = new ConcurrentHashMap<>();

        // Add 55 student-course records (matric 291001 - 291055)
        for (int i = 1; i <= 55; i++) {
            String matric = String.valueOf(291000 + i);
            String selectedCourse;

            if (i % 3 == 0) {
                selectedCourse = "STIWK3014";
            } else if (i % 4 == 0) {
                selectedCourse = "STIW3054";
            } else if (i % 5 == 0) {
                selectedCourse = "STIJ3074";
            } else {
                selectedCourse = "STID3024";
            }
            studentMap.put(matric, selectedCourse);
        }

        // Retrieve, update, check, and remove
        System.out.println("Student 291008 registered course: " + studentMap.get("291008"));

        studentMap.replace("291008", "STIA2024");
        System.out.println("Updated course for 291008: " + studentMap.get("291008"));

        System.out.println("Has student 291020: " + studentMap.containsKey("291020"));

        studentMap.remove("291055");
        System.out.println("After removing 291055, total records: " + studentMap.size());
        System.out.println("All registrations: " + studentMap);
        System.out.println();


        // ==================== Task 4: Concurrent Queue ====================
        System.out.println("--- Task 4: Concurrent Queue ---");
        ConcurrentLinkedQueue<String> requestQueue = new ConcurrentLinkedQueue<>();

        requestQueue.offer("291001 - ADD STIWK3014");
        requestQueue.offer("291002 - ADD STIW3054");
        requestQueue.offer("291003 - DROP STID3024");
        requestQueue.offer("291004 - ADD STIJ3074");
        requestQueue.offer("291005 - UPDATE STIA2024");

        System.out.println("First waiting request: " + requestQueue.peek());

        while (!requestQueue.isEmpty()) {
            String currentReq = requestQueue.poll();
            System.out.println("Processing: " + currentReq);
        }
        System.out.println("Is queue empty now? " + requestQueue.isEmpty());
        System.out.println();


        // ==================== Task 5: Parallel Stream Analysis ====================
        System.out.println("--- Task 5: Parallel Stream Analysis ---");
        List<String> courseList = Arrays.asList(courses);
        ConcurrentHashMap<String, Long> countResult = new ConcurrentHashMap<>();

        courseList.parallelStream().forEach(course -> {
            long total = studentMap.values()
                    .parallelStream()
                    .filter(c -> c.equals(course))
                    .count();

            countResult.put(course, total);
            System.out.println(course + " -> " + total + " students (Thread: " + Thread.currentThread().getName() + ")");
        });

        // Find the most popular course
        String popularCourse = "";
        long highest = 0;

        for (Map.Entry<String, Long> entry : countResult.entrySet()) {
            if (entry.getValue() > highest) {
                highest = entry.getValue();
                popularCourse = entry.getKey();
            }
        }

        System.out.println("Most popular course: " + popularCourse + " (" + highest + " students)");
    }
}