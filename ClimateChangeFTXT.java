package com.kan;

import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Scanner;

/**
 * Educational activity information
 */
@SuppressWarnings("all")
public class Group17 {

    /**
     * Program running status
      */
    private static boolean APPLICATION_STATUS = true;
    /**
     * Program reset status
     */
    private static boolean APPLICATION_REST = false;
    /**
     * user information
     */
    private static Map<String, Users> USERS_MAP = new HashMap<>();
    /**
     * Education Information
     */
    private static Map<Long, Educational> EDUCATIONAL_MAP = new HashMap<>();
    /**
     * Event Information
     */
    private static Map<Long, Activities> ACTIVITIES_MAP = new HashMap<>();
    /**
     * Warning information
     */
    private static Map<Long, Warning> WARNINGHASH_MAP = new HashMap<>();
    /**
     * Console Input Components
     */
    private static final Scanner scanner = new Scanner(System.in);

    /*
     * Initialize the administrator account
     */
    static {
        USERS_MAP.put("admin", new Users("admin", "123456", "管理员", "admin"));
    }


    /**
     * Main Program
     */
    public static void main(String[] args) throws Exception {
        run();
    }

    private static void run () throws Exception {
        System.out.println("*********************************************************");
        System.out.println("******************* Public Education Activities Management System *******************");
        System.out.println("*********************************************************");
        System.out.println("1.Log in");
        System.out.println("2.register");
        System.out.println("3.Sign out");
        System.out.println("Please select an operation: ");
        do {
            String item = scanner.next();
            if (Objects.equals(item, "1")) {
                login();
            } else if (Objects.equals(item, "2")) {
                register();
            } else if (Objects.equals(item, "3")) {
                APPLICATION_STATUS = false;
            } else {
                System.out.println("The input is incorrect, please re-enter");
                Thread.sleep(200);
            }
        } while (APPLICATION_STATUS);
        //Check if a reset is needed
        if (APPLICATION_REST) {
            APPLICATION_REST = false;
            run();
        }
    }

    /**
     * User main panel
     */
    public static void user_text () throws Exception {
        boolean test_status = true;
        do {
            System.out.println("*********************************************************");
            System.out.println("******************* Public Education Activities Management System *******************");
            System.out.println("*********************************************************");
            System.out.println("1.View educational information");
            System.out.println("2.View warning information");
            System.out.println("3.View event information");
            System.out.println("4.Return to login");
            System.out.println("Please select an operation: ");
            String item = scanner.next();
            switch (item) {
                case "1":
                    doUserEducational();
                    break;
                case "2":
                    doUserWarning();
                    break;
                case "3":
                    doUserActivities();
                    break;
                case "4":
                    test_status = false;
                    APPLICATION_STATUS = false;
                    APPLICATION_REST = true;
                    break;
                default:
                    System.out.println("The input is incorrect, please re-enter");
                    Thread.sleep(200);
                    break;
            }
        } while (test_status);
    }

    /**
     * User activity information
     */
    private static void doUserActivities () throws Exception {
        boolean bool = true;
        do {
            System.out.println();
            System.out.println("****** Event Information List ******");
            for (Long key : ACTIVITIES_MAP.keySet()) {
                System.out.println(ACTIVITIES_MAP.get(key).getId() + ": " + ACTIVITIES_MAP.get(key).getTitle());
            }
            System.out.println("Please enter the information number (enter exit to return to the home page): ");
            String detail_id = scanner.next();
            if (Objects.equals(detail_id, "exit")) {
                bool = false;
                Thread.sleep(200);
                System.out.println();
                return;
            }
            try {
                if (Objects.nonNull(ACTIVITIES_MAP.get(Long.parseLong(detail_id)))) {
                    Activities educational = ACTIVITIES_MAP.get(Long.parseLong(detail_id));
                    System.out.println("title: " + educational.getTitle());
                    System.out.println("content: " + educational.getContext());
                    System.out.println("Enter any key to return to the home page");
                    scanner.next();
                    Thread.sleep(200);
                } else {
                    System.out.println("The number does not match, please re-enter");
                    Thread.sleep(200);
                }
            } catch (Exception e) {
                System.out.println("The number does not match, please re-enter");
                Thread.sleep(200);
            }
        } while (bool);
    }

    /**
     * User warning information
     */
    private static void doUserWarning () throws Exception {
        boolean bool = true;
        do {
            System.out.println();
            System.out.println("****** Warning information list ******");
            for (Long key : WARNINGHASH_MAP.keySet()) {
                System.out.println(WARNINGHASH_MAP.get(key).getId() + ": " + WARNINGHASH_MAP.get(key).getTitle());
            }
            System.out.println("Please enter the information number (enter exit to return to the home page): ");
            String detail_id = scanner.next();
            if (Objects.equals(detail_id, "exit")) {
                bool = false;
                Thread.sleep(200);
                System.out.println();
                return;
            }
            try {
                if (Objects.nonNull(WARNINGHASH_MAP.get(Long.parseLong(detail_id)))) {
                    Warning educational = WARNINGHASH_MAP.get(Long.parseLong(detail_id));
                    System.out.println("title: " + educational.getTitle());
                    System.out.println("content: " + educational.getContext());
                    System.out.println("Enter any key to return to the home page");
                    scanner.next();
                    Thread.sleep(200);
                } else {
                    System.out.println("The number does not match, please re-enter");
                    Thread.sleep(200);
                }
            } catch (Exception e) {
                System.out.println("The number does not match, please re-enter");
                Thread.sleep(200);
            }
        } while (bool);
    }

    /**
     * User education information
     */
    private static void doUserEducational () throws Exception {
        boolean bool = true;
        do {
            System.out.println();
            System.out.println("****** Education Information List ******");
            for (Long key : EDUCATIONAL_MAP.keySet()) {
                System.out.println(EDUCATIONAL_MAP.get(key).getId() + ": " + EDUCATIONAL_MAP.get(key).getTitle());
            }
            System.out.println("Please enter the information number (enter exit to return to the home page): ");
            String detail_id = scanner.next();
            if (Objects.equals(detail_id, "exit")) {
                bool = false;
                Thread.sleep(200);
                System.out.println();
                return;
            }
            try {
                if (Objects.nonNull(EDUCATIONAL_MAP.get(Long.parseLong(detail_id)))) {
                    Educational educational = EDUCATIONAL_MAP.get(Long.parseLong(detail_id));
                    System.out.println("title: " + educational.getTitle());
                    System.out.println("content: " + educational.getContext());
                    System.out.println("Enter any key to return to the home page");
                    scanner.next();
                    Thread.sleep(200);
                } else {
                    System.out.println("The number does not match, please re-enter");
                    Thread.sleep(200);
                }
            } catch (Exception e) {
                System.out.println("The number does not match, please re-enter");
                Thread.sleep(200);
            }
        } while (bool);
    }

    /**
     * Administrator panel program
     */
    public static void admin_test () throws Exception {
        boolean test_status = true;
        do {
            System.out.println("*********************************************************");
            System.out.println("******************* Public Education Activities Management System *******************");
            System.out.println("*********************************************************");
            System.out.println("1.Education Information Management");
            System.out.println("2.Early warning information management");
            System.out.println("3.Event Information Management");
            System.out.println("4.User View");
            System.out.println("5.Return to login");
            System.out.println("Please select an operation: ");
            String item = scanner.next();
            switch (item) {
                case "1":
                    doEducational();
                    break;
                case "2":
                    doWarning();
                    break;
                case "3":
                    doActivities();
                    break;
                case "4":
                    System.out.println();
                    System.out.println("****** User information list ******");
                    for (String key : USERS_MAP.keySet()) {
                        System.out.println(USERS_MAP.get(key).getUsername() + ": " + USERS_MAP.get(key).getName());
                    }
                    System.out.println("Enter any key to return to the home page");
                    scanner.next();
                    Thread.sleep(200);
                    break;
                case "5":
                    test_status = false;
                    APPLICATION_STATUS = false;
                    APPLICATION_REST = true;
                    break;
                default:
                    System.out.println("The input is incorrect, please re-enter");
                    Thread.sleep(200);
                    break;
            }
        } while (test_status);
    }

    /**
     * Event Information
     */
    private static void doActivities () throws Exception {
        boolean bool = true;
        do {
            System.out.println();
            System.out.println("****** Event Information List ******");
            for (Long key : ACTIVITIES_MAP.keySet()) {
                System.out.println(ACTIVITIES_MAP.get(key).getId() + ": " + ACTIVITIES_MAP.get(key).getTitle());
            }
            System.out.println("1.Added event information");
            System.out.println("2.Modify event information");
            System.out.println("3.Delete event information");
            System.out.println("4.View event information");
            System.out.println("5.return to home page");
            System.out.println("Please select an operation: ");
            String item = scanner.next();
            switch (item) {
                case "1":
                    System.out.println("Please enter the title of the event information: ");
                    String title = scanner.next();
                    System.out.println("Please enter the event information: ");
                    String context = scanner.next();
                    System.out.println("Please enter the event start time: ");
                    String start = scanner.next();
                    System.out.println("Please enter the end time of the event: ");
                    String end = scanner.next();
                    long time = System.currentTimeMillis();
                    ACTIVITIES_MAP.put(time, new Activities(time, title, context, start, end));
                    System.out.println("Successful operation");
                    Thread.sleep(200);
                    break;
                case "2":
                    System.out.println("Please enter the event information number: ");
                    String id = scanner.next();
                    System.out.println("Please enter the title of the event information: ");
                    String update_title = scanner.next();
                    System.out.println("Please enter the event information: ");
                    String update_context = scanner.next();
                    System.out.println("Please enter the event start time: ");
                    String update_start = scanner.next();
                    System.out.println("Please enter the end time of the event: ");
                    String update_end = scanner.next();
                    try {
                        if (Objects.nonNull(ACTIVITIES_MAP.get(Long.parseLong(id)))) {
                            ACTIVITIES_MAP.put(Long.parseLong(id),
                                    new Activities(Long.parseLong(id), update_title, update_context, update_start, update_end));
                            System.out.println("Successful operation");
                            Thread.sleep(200);
                        } else {
                            System.out.println("The number does not match, please re-enter");
                            Thread.sleep(200);
                        }
                    } catch (Exception e) {
                        System.out.println("The number does not match, please re-enter");
                        Thread.sleep(200);
                    }
                    break;
                case "3":
                    System.out.println("Please enter the event information number: ");
                    String delete_id = scanner.next();
                    try {
                        if (Objects.nonNull(ACTIVITIES_MAP.get(Long.parseLong(delete_id)))) {
                            ACTIVITIES_MAP.remove(Long.parseLong(delete_id));
                            System.out.println("Successful operation");
                            Thread.sleep(200);
                        } else {
                            System.out.println("The number does not match, please re-enter");
                            Thread.sleep(200);
                        }
                    } catch (Exception e) {
                        System.out.println("The number does not match, please re-enter");
                        Thread.sleep(200);
                    }
                    break;
                case "4":
                    System.out.println("Please enter the event information number: ");
                    String detail_id = scanner.next();
                    try {
                        if (Objects.nonNull(ACTIVITIES_MAP.get(Long.parseLong(detail_id)))) {
                            Activities educational = ACTIVITIES_MAP.get(Long.parseLong(detail_id));
                            System.out.println("title: " + educational.getTitle());
                            System.out.println("content: " + educational.getContext());
                            System.out.println("Starting time: " + educational.getStart());
                            System.out.println("End Time: " + educational.getEnd());
                            System.out.println("Enter any key to return to the home page");
                            scanner.next();
                            Thread.sleep(200);
                        } else {
                            System.out.println("The number does not match, please re-enter");
                            Thread.sleep(200);
                        }
                    } catch (Exception e) {
                        System.out.println("The number does not match, please re-enter");
                        Thread.sleep(200);
                    }
                    break;
                case "5":
                    bool = false;
                    break;
                default:
                    System.out.println("The input is incorrect, please re-enter");
                    Thread.sleep(200);
                    break;
            }
        } while (bool);
    }

    /**
     * Warning information
     */
    private static void doWarning () throws Exception {
        boolean bool = true;
        do {
            System.out.println();
            System.out.println("****** Warning information list ******");
            for (Long key : WARNINGHASH_MAP.keySet()) {
                System.out.println(WARNINGHASH_MAP.get(key).getId() + ": " + WARNINGHASH_MAP.get(key).getTitle());
            }
            System.out.println("1.New warning information");
            System.out.println("2.Modify warning information");
            System.out.println("3.Delete warning information");
            System.out.println("4.View warning information");
            System.out.println("5.return to home page");
            System.out.println("Please select an operation: ");
            String item = scanner.next();
            switch (item) {
                case "1":
                    System.out.println("Please enter the title of the warning information: ");
                    String title = scanner.next();
                    System.out.println("Please enter the warning information content: ");
                    String context = scanner.next();
                    long time = System.currentTimeMillis();
                    WARNINGHASH_MAP.put(time, new Warning(time, title, context));
                    System.out.println("Successful operation");
                    Thread.sleep(200);
                    break;
                case "2":
                    System.out.println("Please enter the warning information number: ");
                    String id = scanner.next();
                    System.out.println("Please enter the title of the warning information: ");
                    String update_title = scanner.next();
                    System.out.println("Please enter the warning information content: ");
                    String update_context = scanner.next();
                    try {
                        if (Objects.nonNull(WARNINGHASH_MAP.get(Long.parseLong(id)))) {
                            WARNINGHASH_MAP.put(Long.parseLong(id),
                                    new Warning(Long.parseLong(id), update_title, update_context));
                            System.out.println("Successful operation");
                            Thread.sleep(200);
                        } else {
                            System.out.println("The number does not match, please re-enter");
                            Thread.sleep(200);
                        }
                    } catch (Exception e) {
                        System.out.println("The number does not match, please re-enter");
                        Thread.sleep(200);
                    }
                    break;
                case "3":
                    System.out.println("Please enter the warning information number: ");
                    String delete_id = scanner.next();
                    try {
                        if (Objects.nonNull(WARNINGHASH_MAP.get(Long.parseLong(delete_id)))) {
                            WARNINGHASH_MAP.remove(Long.parseLong(delete_id));
                            System.out.println("Successful operation");
                            Thread.sleep(200);
                        } else {
                            System.out.println("The number does not match, please re-enter");
                            Thread.sleep(200);
                        }
                    } catch (Exception e) {
                        System.out.println("The number does not match, please re-enter");
                        Thread.sleep(200);
                    }
                    break;
                case "4":
                    System.out.println("Please enter the warning information number: ");
                    String detail_id = scanner.next();
                    try {
                        if (Objects.nonNull(WARNINGHASH_MAP.get(Long.parseLong(detail_id)))) {
                            Warning educational = WARNINGHASH_MAP.get(Long.parseLong(detail_id));
                            System.out.println("title: " + educational.getTitle());
                            System.out.println("content: " + educational.getContext());
                            System.out.println("Enter any key to return to the home page");
                            scanner.next();
                            Thread.sleep(200);
                        } else {
                            System.out.println("The number does not match, please re-enter");
                            Thread.sleep(200);
                        }
                    } catch (Exception e) {
                        System.out.println("The number does not match, please re-enter");
                        Thread.sleep(200);
                    }
                    break;
                case "5":
                    bool = false;
                    break;
                default:
                    System.out.println("The input is incorrect, please re-enter");
                    Thread.sleep(200);
                    break;
            }
        } while (bool);
    }

    /**
     * Education Information
     */
    private static void doEducational () throws Exception {
        boolean bool = true;
        do {
            System.out.println();
            System.out.println("****** Education Information List ******");
            for (Long key : EDUCATIONAL_MAP.keySet()) {
                System.out.println(EDUCATIONAL_MAP.get(key).getId() + ": " + EDUCATIONAL_MAP.get(key).getTitle());
            }
            System.out.println("1.New educational information");
            System.out.println("2.Modify education information");
            System.out.println("3.Delete educational information");
            System.out.println("4.View educational information");
            System.out.println("5.return to home page");
            System.out.println("Please select an operation: ");
            String item = scanner.next();
            switch (item) {
                case "1":
                    System.out.println("Please enter the title of the education information: ");
                    String title = scanner.next();
                    System.out.println("Please enter educational information: ");
                    String context = scanner.next();
                    long time = System.currentTimeMillis();
                    EDUCATIONAL_MAP.put(time, new Educational(time, title, context));
                    System.out.println("Successful operation");
                    Thread.sleep(200);
                    break;
                case "2":
                    System.out.println("Please enter your education information number: ");
                    String id = scanner.next();
                    System.out.println("Please enter the title of the education information: ");
                    String update_title = scanner.next();
                    System.out.println("Please enter educational information: ");
                    String update_context = scanner.next();
                    try {
                        if (Objects.nonNull(EDUCATIONAL_MAP.get(Long.parseLong(id)))) {
                            EDUCATIONAL_MAP.put(Long.parseLong(id),
                                    new Educational(Long.parseLong(id), update_title, update_context));
                            System.out.println("Successful operation");
                            Thread.sleep(200);
                        } else {
                            System.out.println("The number does not match, please re-enter");
                            Thread.sleep(200);
                        }
                    } catch (Exception e) {
                        System.out.println("The number does not match, please re-enter");
                        Thread.sleep(200);
                    }
                    break;
                case "3":
                    System.out.println("Please enter your education information number: ");
                    String delete_id = scanner.next();
                    try {
                        if (Objects.nonNull(EDUCATIONAL_MAP.get(Long.parseLong(delete_id)))) {
                            EDUCATIONAL_MAP.remove(Long.parseLong(delete_id));
                            System.out.println("Successful operation");
                            Thread.sleep(200);
                        } else {
                            System.out.println("The number does not match, please re-enter");
                            Thread.sleep(200);
                        }
                    } catch (Exception e) {
                        System.out.println("The number does not match, please re-enter");
                        Thread.sleep(200);
                    }
                    break;
                case "4":
                    System.out.println("Please enter your education information number: ");
                    String detail_id = scanner.next();
                    try {
                        if (Objects.nonNull(EDUCATIONAL_MAP.get(Long.parseLong(detail_id)))) {
                            Educational educational = EDUCATIONAL_MAP.get(Long.parseLong(detail_id));
                            System.out.println("title: " + educational.getTitle());
                            System.out.println("content: " + educational.getContext());
                            System.out.println("Enter any key to return to the home page");
                            scanner.next();
                            Thread.sleep(200);
                        } else {
                            System.out.println("The number does not match, please re-enter");
                            Thread.sleep(200);
                        }
                    } catch (Exception e) {
                        System.out.println("The number does not match, please re-enter");
                        Thread.sleep(200);
                    }
                    break;
                case "5":
                    bool = false;
                    break;
                default:
                    System.out.println("The input is incorrect, please re-enter");
                    Thread.sleep(200);
                    break;
            }
        } while (bool);
    }

    /**
     * user login
     */
    private static void login () throws Exception {
        System.out.println("Please input Username: ");
        String username = scanner.next();
        System.out.println("Please enter your password: ");
        String password = scanner.next();
        Users users = USERS_MAP.get(username);
        if (Objects.isNull(users)) {
            System.out.println("No such user found, return to login");
            APPLICATION_STATUS = false;
            APPLICATION_REST = true;
            System.out.println();
            System.out.println();
        } else {
            if (Objects.equals(users.getPassword(), password)) {
                System.out.println("Login successful, welcome: " + users.getName());
                System.out.println();
                System.out.println();
                if (Objects.equals(users.getRole(), "admin")) {
                    admin_test();
                } else if (Objects.equals(users.getRole(), "user")) {
                    user_text();
                }
            } else {
                System.out.println("Wrong account password, return to login");
                APPLICATION_STATUS = false;
                APPLICATION_REST = true;
                System.out.println();
                System.out.println();
            }
        }
    }

    /**
     * User Registration
     */
    private static void register () throws Exception {
        System.out.println("Please enter your user account: ");
        boolean check = true;
        String username = "";
        do {
            username = scanner.next().trim();
            if (isEmpty(username)) {
                System.out.println("The account number cannot be empty, please re-enter");
            }
        } while (isEmpty(username));

        System.out.println("Please enter your password: ");
        String password = "";
        do {
            password = scanner.next().trim();
            if (isEmpty(password)) {
                System.out.println("The account number cannot be empty, please re-enter");
            }
        } while (isEmpty(password));

        System.out.println("Please enter your user name: ");
        String name = "";
        do {
            name = scanner.next().trim();
            if (isEmpty(name)) {
                System.out.println("The account number cannot be empty, please re-enter");
            }
        } while (isEmpty(name));
        //New users
        Users users = new Users(username, password, name, "user");
        USERS_MAP.put(username, users);
        //stop  
        APPLICATION_STATUS = false;
        //Reset
        APPLICATION_REST = true;
        //remind
        System.out.println("Registration successful, return to the login page");
        Thread.sleep(200);
        System.out.println();
        System.out.println();
    }

    /**
     * Warning information
     */
    static class Warning {
        /*'serial number'*/
        private Long id;
        /*'Warning content title'*/
        private String title;
        /*'Warning content'*/
        private String context;

        public Warning() {
        }

        public Warning(Long id, String title, String context) {
            this.id = id;
            this.title = title;
            this.context = context;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getContext() {
            return context;
        }

        public void setContext(String context) {
            this.context = context;
        }
    }

    /**
     * Education Information
     */
    static class Educational {
        /*'serial number'*/
        private Long id;
        /*'Educational content title'*/
        private String title;
        /*'Educational Content'*/
        private String context;

        public Educational() {
        }

        public Educational(Long id, String title, String context) {
            this.id = id;
            this.title = title;
            this.context = context;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getContext() {
            return context;
        }

        public void setContext(String context) {
            this.context = context;
        }
    }

    /**
     * Event Information
     */
    static class Activities {
        /*'serial number'*/
        private Long id;
        /*'Activity title'*/
        private String title;
        /*'Activities'*/
        private String context;
        /*'Event registration starts time'*/
        private String start;
        /*'Event registration end time'*/
        private String end;

        public Activities() {
        }

        public Activities(Long id, String title, String context, String start, String end) {
            this.id = id;
            this.title = title;
            this.context = context;
            this.start = start;
            this.end = end;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getContext() {
            return context;
        }

        public void setContext(String context) {
            this.context = context;
        }

        public String getStart() {
            return start;
        }

        public void setStart(String start) {
            this.start = start;
        }

        public String getEnd() {
            return end;
        }

        public void setEnd(String end) {
            this.end = end;
        }
    }

    /**
     * User Information
     */
    static class Users {
        /*account*/
        private String username;
        /*password*/
        private String password;
        /*Name*/
        private String name;
        /*Role*/
        private String role;

        public Users() {
        }

        public Users(String username, String password, String name, String role) {
            this.username = username;
            this.password = password;
            this.name = name;
            this.role = role;
        }

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getRole() {
            return role;
        }

        public void setRole(String role) {
            this.role = role;
        }
    }

    /**
     * Check if the string is not empty
     */
    public static boolean isNotEmpty(CharSequence cs) {
        return !isEmpty(cs);
    }

    /**
     * Check if a string is empty
     */
    public static boolean isEmpty(CharSequence cs) {
        return cs == null || cs.length() == 0;
    }

    /**
     * Checks if a set of strings is not empty
     */
    public static boolean isNoneEmpty(CharSequence... css) {
        return !isAnyEmpty(css);
    }

    /**
     * Checks if a set of strings is not empty
     */
    public static boolean isAnyEmpty(CharSequence... css) {
        if (ArrayUtilsIsEmpty(css)) {
            return false;
        } else {
            for (CharSequence cs : css) {
                if (isEmpty(cs)) {
                    return true;
                }
            }
            return false;
        }
    }

    /**
     * Check if an array is empty
     */
    public static boolean ArrayUtilsIsEmpty(Object[] array) {
        return getLength(array) == 0;
    }

    /**
     * Get the length of an array object
     */
    public static int getLength(Object array) {
        return array == null ? 0 : Array.getLength(array);
    }
}


