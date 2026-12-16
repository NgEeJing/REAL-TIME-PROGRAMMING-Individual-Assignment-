import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;

public class UniversityRegistrationSystem {

    public static void main(String[] args) {
        System.out.println("=================================================================");
        System.out.println("   UNIVERSITY COURSE REGISTRATION SYSTEM (CONCURRENT EDITION)    ");
        System.out.println("=================================================================\n");

        // Sample course catalog used across tasks
        String[] offeredCourses = {
            "STIWK3014", "STIW3054", "STIJ3074", "STID3024", "STIA2024"
        };

        // =================================================================
        // TASK 1: Concurrent List (CopyOnWriteArrayList)
        // Methods: add(), size(), contains(), get()
        // =================================================================
        System.out.println("--- TASK 1: Concurrent List (CopyOnWriteArrayList) ---");
        CopyOnWriteArrayList<String> registrationList = new CopyOnWriteArrayList<>();

        // Add 55 course registration records (at least 50 required)
        for (int i = 1; i <= 55; i++) {
            String course = offeredCourses[i % offeredCourses.length];
            registrationList.add(course);
        }

        // Display all registration records
        System.out.println("All Registration Records: " + registrationList);

        // Display the total number of registration requests using size()
        System.out.println("Total Registration Requests: " + registrationList.size());

        // Check whether a specific course exists in the list using contains()
        String searchCourse = "STIWK3014";
        System.out.println("Contains course '" + searchCourse + "'? " + registrationList.contains(searchCourse));

        // Retrieve and display the registration record at index position 10 using get()
        System.out.println("Registration Record at Index 10: " + registrationList.get(10));
        System.out.println();


        // =================================================================
        // TASK 2: Concurrent Set (ConcurrentHashMap.newKeySet())
        // Methods: add(), contains(), remove(), size()
        // =================================================================
        System.out.println("--- TASK 2: Concurrent Set ---");
        Set<String> uniqueCourseCodes = ConcurrentHashMap.newKeySet();

        // Add course codes into the Set using add()
        for (String code : offeredCourses) {
            uniqueCourseCodes.add(code);
        }

        // Attempt to add duplicate course codes
        boolean addedDuplicate1 = uniqueCourseCodes.add("STIWK3014");
        boolean addedDuplicate2 = uniqueCourseCodes.add("STIW3054");
        System.out.println("Attempted to add duplicate 'STIWK3014': " + addedDuplicate1);
        System.out.println("Attempted to add duplicate 'STIW3054': " + addedDuplicate2);

        // Display all unique course codes and total count using size()
        System.out.println("Unique Course Codes (" + uniqueCourseCodes.size() + "): " + uniqueCourseCodes);

        // Check whether a course code exists using contains()
        String checkCode = "STIJ3074";
        System.out.println("Does course code '" + checkCode + "' exist? " + uniqueCourseCodes.contains(checkCode));

        // Remove one course code using remove()
        String removeCode = "STIA2024";
        uniqueCourseCodes.remove(removeCode);
        System.out.println("After removing '" + removeCode + "' (" + uniqueCourseCodes.size() + "): " + uniqueCourseCodes);
        System.out.println();


        // =================================================================
        // TASK 3: Concurrent Map (ConcurrentHashMap)
        // Methods: put(), get(), replace(), containsKey(), remove()
        // =================================================================
        System.out.println("--- TASK 3: Concurrent Map (ConcurrentHashMap) ---");
        ConcurrentHashMap<String, String> studentRegistrations = new ConcurrentHashMap<>();

        // Add 55 student-course records using put() (at least 50 required)
        for (int i = 1; i <= 55; i++) {
            String studentId = String.format("28%04d", i); // e.g., 280001 to 280055
            // Weighted distribution so one course is clearly most popular
            String course;
            if (i % 3 == 0) {
                course = "STIWK3014";
            } else if (i % 4 == 0) {
                course = "STIW3054";
            } else if (i % 5 == 0) {
                course = "STIJ3074";
            } else {
                course = "STID3024";
            }
            studentRegistrations.put(studentId, course);
        }

        // Retrieve the course registered by a specific student using get()
        String targetStudent = "280010";
        System.out.println("Course registered by Student " + targetStudent + ": " + studentRegistrations.get(targetStudent));

        // Update the course of a student using replace()
        studentRegistrations.replace(targetStudent, "STIA2024");
        System.out.println("Updated course for Student " + targetStudent + ": " + studentRegistrations.get(targetStudent));

        // Check whether a student ID exists using containsKey()
        String checkStudent = "280025";
        System.out.println("Does Student ID " + checkStudent + " exist? " + studentRegistrations.containsKey(checkStudent));

        // Remove a student registration using remove()
        String removeStudent = "280055";
        studentRegistrations.remove(removeStudent);
        System.out.println("Removed Student ID " + removeStudent + ". Exists now? " + studentRegistrations.containsKey(removeStudent));

        // Display all registrations
        System.out.println("All Active Student Registrations (Total: " + studentRegistrations.size() + "):");
        studentRegistrations.forEach((id, course) -> System.out.print("[" + id + " -> " + course + "] "));
        System.out.println("\n");


        // =================================================================
        // TASK 4: Concurrent Queue (ConcurrentLinkedQueue)
        // Methods: offer(), peek(), poll(), isEmpty()
        // =================================================================
        System.out.println("--- TASK 4: Concurrent Queue (ConcurrentLinkedQueue) ---");
        ConcurrentLinkedQueue<String> requestQueue = new ConcurrentLinkedQueue<>();

        // Add registration requests into the queue using offer()
        requestQueue.offer("REQ-01: Student 280001 -> ADD STIWK3014");
        requestQueue.offer("REQ-02: Student 280002 -> ADD STIW3054");
        requestQueue.offer("REQ-03: Student 280003 -> DROP STID3024");
        requestQueue.offer("REQ-04: Student 280004 -> ADD STIJ3074");
        requestQueue.offer("REQ-05: Student 280005 -> UPDATE STIA2024");

        // Display the first request waiting to be processed using peek()
        System.out.println("First Request Waiting (peek): " + requestQueue.peek());

        // Process and remove requests one by one using poll() until isEmpty()
        System.out.println("Processing Queue Requests:");
        while (!requestQueue.isEmpty()) {
            String processedRequest = requestQueue.poll();
            System.out.println("  Processed -> " + processedRequest);
        }
        System.out.println("Queue empty status: " + requestQueue.isEmpty());
        System.out.println();


        // =================================================================
        // TASK 5: Parallel Stream Analysis
        // Methods: parallelStream(), forEach(), filter(), count()
        // =================================================================
        System.out.println("--- TASK 5: Parallel Stream Analysis ---");

        // Map to safely store course enrollment counts computed in parallel
        ConcurrentHashMap<String, Long> courseCounts = new ConcurrentHashMap<>();
        List<String> coursesToAnalyze = List.of(offeredCourses);

        // Count students registered for each course & display thread names using parallelStream()
        coursesToAnalyze.parallelStream().forEach(course -> {
            long count = studentRegistrations.values()
                    .parallelStream()
                    .filter(registeredCourse -> registeredCourse.equals(course))
                    .count();

            courseCounts.put(course, count);
            System.out.println("Course: " + course + " | Registered Students: " + count
                    + " | Processed by Thread: " + Thread.currentThread().getName());
        });

        // Identify the most popular course
        String mostPopularCourse = null;
        long maxStudents = -1;
        for (Map.Entry<String, Long> entry : courseCounts.entrySet()) {
            if (entry.getValue() > maxStudents) {
                maxStudents = entry.getValue();
                mostPopularCourse = entry.getKey();
            }
        }

        System.out.println("\nMost Popular Course: " + mostPopularCourse + " (" + maxStudents + " students)");
    }
}