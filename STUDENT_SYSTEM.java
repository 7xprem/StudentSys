import java.util.*;
import java.util.stream.Collectors;

// Custom Exception
class StudentException extends Exception {
  public StudentException(String msg) { super(msg); }
}

// Interface for modularity
interface StudentOps {
  void execute();
}

class Student {
  int id;
  String name, course;

  Student(int id, String course, String name) {
    this.id = id;
    this.course = course;
    this.name = name;
  }

  @Override
  public String toString() {
    return String.format("[ NAME:- %-10s ID: %-4d COURSE:- %-10s ]", name, id, course);
  }
}

public class STUDENT_SYSTEM {
  static List<Student> list = new LinkedList<>();
  static Scanner sc = new Scanner(System.in);

  public static void main(String[] args) {
    // Dummy Data Initialization
    list.addAll(Arrays.asList(new Student(1, "BCA", "Prem"), new Student(2, "B.COM", "Bhagwat"),
        new Student(3, "BCA", "Pratham"), new Student(4, "B.TECH", "Aniket")));

    Map<Integer, StudentOps> menu = new HashMap<>();
    menu.put(1, STUDENT_SYSTEM::accept);
    menu.put(2, () -> displayThreaded(false));
    menu.put(3, STUDENT_SYSTEM::update);
    menu.put(4, STUDENT_SYSTEM::search);
    menu.put(5, STUDENT_SYSTEM::sort);
    menu.put(6, STUDENT_SYSTEM::delete);
    menu.put(7, () -> displayThreaded(true));
    menu.put(8, () -> System.out.println("Total: " + list.size()));

    int ch;
    do {
      System.out.println("\n1.Accept 2.Display 3.Update 4.Search 5.Sort 6.Delete 7.Reverse 8.Count 0.Exit");
      System.out.print("Enter: ");
      ch = sc.nextInt();
      try {
        if (menu.containsKey(ch)) menu.get(ch).execute();
        else if (ch != 0) throw new StudentException("Invalid Choice!");
      } catch (Exception e) {
        System.err.println("Error: " + e.getMessage());
      }
    } while (ch != 0);
  }

  static void accept() {
    System.out.print("ID: "); int id = sc.nextInt();
    sc.nextLine();
    System.out.print("Course: "); String c = sc.nextLine();
    System.out.print("Name: "); String n = sc.nextLine();
    list.add(new Student(id, c, n));
  }

  // Multi-threading for display
  static void displayThreaded(boolean reverse) {
    Thread t = new Thread(() -> {
      List<Student> out = new ArrayList<>(list);
      if (reverse) Collections.reverse(out);
      out.forEach(System.out::println);
      System.out.println("Count: " + out.size());
    });
    t.start();
    try { t.join(); } catch (InterruptedException e) { e.printStackTrace(); }
  }

  static void update() {
    System.out.print("ID to update: ");
    int id = sc.nextInt();
    list.stream().filter(s -> s.id == id).findFirst().ifPresentOrElse(s -> {
      System.out.print("New ID, Course, Name: ");
      s.id = sc.nextInt(); sc.nextLine();
      s.course = sc.nextLine(); s.name = sc.nextLine();
    }, () -> System.out.println("Not Found"));
  }

  static void search() {
    System.out.print("Search by (A:ID, B:Course, C:Name): ");
    String opt = sc.next().toUpperCase();
    sc.nextLine();
    System.out.print("Enter Value: ");
    String val = sc.nextLine();

    List<Student> res = list.stream().filter(s ->
        (opt.equals("A") && String.valueOf(s.id).equals(val)) ||
            (opt.equals("B") && s.course.equalsIgnoreCase(val)) ||
            (opt.equals("C") && s.name.equalsIgnoreCase(val))
    ).collect(Collectors.toList());

    if (res.isEmpty()) System.out.println("No records found.");
    else res.forEach(System.out::println);
  }

  static void sort() {
    System.out.print("Sort by (A:ID, B:Course, C:Name): ");
    String opt = sc.next().toUpperCase();
    if (opt.equals("A")) list.sort(Comparator.comparingInt(s -> s.id));
    else if (opt.equals("B")) list.sort(Comparator.comparing(s -> s.course));
    else list.sort(Comparator.comparing(s -> s.name));
    displayThreaded(false);
  }

  static void delete() {
    System.out.print("A:Specific B:All: ");
    if (sc.next().toUpperCase().equals("B")) list.clear();
    else {
      System.out.print("Enter ID: ");
      int id = sc.nextInt();
      list.removeIf(s -> s.id == id);
    }
  }
}