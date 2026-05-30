import java.util.*;
class exe extends Exception{
  exe(String msg){super(msg);}
}


public class STUDENT {
  int student_id;
  double marks;
  String student_course;
  String student_name;

  LinkedList<STUDENT> student_list = new LinkedList<>();
  Scanner sc = new Scanner(System.in);

  STUDENT(int student_id, String student_course, String student_name) {
    this.student_id = student_id;
    this.student_course = student_course;
    this.student_name = student_name;
  }

  void DUMMY_DATA() {
    student_list.add(new STUDENT(1, "BCA", "Prem"));
    student_list.add(new STUDENT(2, "B.COM", "Bhagwat"));
    student_list.add(new STUDENT(3, "BCA", "Pratham"));
    student_list.add(new STUDENT(4, "B.TECH", "Aniket"));
  }

  void accept() {
    System.out.println("Enter Details--");

    System.out.print("Number of student wanna enter:");
    int NumberOfStudent = sc.nextInt();

    for (int i = 0; i < NumberOfStudent; i++) {

      System.out.print("Enter ID:");
      int ID = sc.nextInt();

      System.out.print("Enter the Course: ");
      String course = sc.nextLine();

      sc.nextLine(); // FIX
      System.out.print("Enter Name:");
      String name = sc.nextLine(); // FIX

      student_list.add(new STUDENT(ID, course, name));
    }

    System.out.println("Details Added Successfully");
    System.out.println("Total Students:-" + student_list.size() + "\n");
  }

  void DISPLAY() {
    int i = 0;
    for (STUDENT s : student_list) {
      System.out.println("[ " + (i + 1) + ") " + "NAME:- " + s.student_name + "   " +
          "ID:" + s.student_id + "   " +
          "COURSE:- " + s.student_course + " " + "]");
      i++;
    }
    System.out.println("Total Students:-" + student_list.size() + "\n");
  }

  void DISPLAY_FROM_LAST() {
    for (int i = student_list.size() - 1; i >= 0; i--) {
      System.out.println("[ " + (i + 1) + ") " + "NAME:- " + student_list.get(i).student_name + "   " +
          "ID:" + student_list.get(i).student_id + "   " +
          "COURSE:- " + student_list.get(i).student_course + " " + "]");
    }
    System.out.println("Total Students:-" + student_list.size() + "\n");
  }

  void ADD_STUDENT(){
    System.out.println("Adding Student-- ");
    System.out.print("Enter ID: ");
    int ID = sc.nextInt();

    sc.nextLine(); // FIX
    System.out.print("Enter Course: ");
    String course = sc.nextLine(); // FIX

    System.out.print("Enter Name: ");
    String name = sc.nextLine();

    student_list.add(new STUDENT(ID, course, name));
    System.out.println("Total Students:-" + student_list.size() + "\n");
  }

  void DELETE_STUDENT() {
    System.out.print("Enter ID: ");
    int key = sc.nextInt();

    boolean found = false;

    for (int i = 0; i < student_list.size(); i++) {
      if (student_list.get(i).student_id == key) {
        student_list.remove(i);
        System.out.println("Student Removed \n");
        found = true;
        break;
      }
    }

    if (!found) {
      System.out.println("student not found");
    }

    System.out.print("Total Students:" + student_list.size());
  }

  void SEARCH_STUDENT_BY_ID() {
    System.out.print("Enter ID to Search: ");
    int key = sc.nextInt();

    boolean found = false;

    for (int i = 0; i < student_list.size(); i++) {
      if (key == student_list.get(i).student_id) {
        System.out.println("[ " + (i + 1) + ") " + "NAME:- " + student_list.get(i).student_name + "   " +
            "ID:" + student_list.get(i).student_id + "   " +
            "COURSE:- " + student_list.get(i).student_course + " " + "]");
        found = true;
        break;
      }
    }

    if (!found) {
      System.out.print("id not found");
    }
  }

  void SEARCH_STUDENT_BY_COURSE() {
    System.out.print("Enter the Name of Course you want to Search:");
    sc.nextLine(); // FIX
    String key = sc.nextLine();

    boolean found = false;

    for (int i = 0; i < student_list.size(); i++) {
      if (key.equals(student_list.get(i).student_course)) {
        System.out.println("[ " + (i + 1) + ") " +
            "NAME:- " + student_list.get(i).student_name + "   " +
            "ID:" + student_list.get(i).student_id + "   " +
            "COURSE:- " + student_list.get(i).student_course + " " + "]");
        found = true; // FIX
      }
    }

    if (!found) {
      System.out.println("Not in the Database or Spelling Mistake");
    }
  }

  void SEARCH_STUDENT_BY_NAME() {
    System.out.print("Enter the Name of Student you want to Search:");
    sc.nextLine(); // FIX
    String key = sc.nextLine();

    boolean found = false;

    for (int i = 0; i < student_list.size(); i++) {
      if (key.equals(student_list.get(i).student_name)) {
        System.out.println("[ " + (i + 1) + ") " +
            "NAME:- " + student_list.get(i).student_name + "   " +
            "ID:" + student_list.get(i).student_id + "   " +
            "COURSE:- " + student_list.get(i).student_course + " " + "]");
        found = true; // FIX
      }
    }

    if (!found) {
      throw new RuntimeException("Not in the Database or spelling Mistake");
    }
  }

  void UPDATE_STUDENT() {
    System.out.print("Student ID :");
    int key = sc.nextInt();

    boolean update = false;

    for (STUDENT s : student_list) {
      if (key == s.student_id) {

        System.out.println("UPDATIN'.....");

// 1. Input ID
        System.out.print("ID: ");
        s.student_id = sc.nextInt();
        sc.nextLine(); // Consume the leftover newline

// 2. Input Course (Notice the space and pipe before the label)
        System.out.print("Course: ");
        s.student_course = sc.nextLine();

// 3. Input Name
        System.out.print("Name: ");
        s.student_name = sc.nextLine();

        System.out.println("Details were Updated successfully!\n");
        update = true;
        break;
      }
    }

    if (!update)
      System.out.println("ID not found");
  }

  void COUNT_TOTAL_STUDENTS() {
    System.out.print("Total Students: " + student_list.size()); // FIX
  }

  void SORT_BY_NAME() {
    student_list.sort((a, b) -> a.student_name.compareToIgnoreCase(b.student_name));
    DISPLAY();
  }

  void SORT_BY_ID() {
    student_list.sort((a, b) -> Integer.compare(a.student_id, b.student_id));
    DISPLAY();
  }

  void SORT_BY_COURSE() {
    student_list.sort((a, b) -> a.student_course.compareToIgnoreCase(b.student_course));
    DISPLAY();
  }

  void DELETE_ALL_STUDENTS() {
    student_list.clear();
  }

  public static void main(String[] args) throws RuntimeException, exe {
    STUDENT obj = new STUDENT(0, "null", "null");
    Scanner sc = new Scanner(System.in);
    obj.DUMMY_DATA();
    int ch;
    System.out.println("1 ACCEPT THE STUDENT DETAILS");
    System.out.println("2 DISPLAY STUDENT DETAILS");System.out.println("3 UPDATE THE STUDENT DETAILS");
    System.out.println("4 To SEARCH THE STUDETN DETAILS");System.out.println("5 SORT THE STUDETN DETAILS");
    System.out.println("6 To DELETE OPRATIONS");System.out.println("7 DISP STUDETNT FROM REVERSE MANNER ");
    System.out.println("8 To COUNT TOTAL STUDENT");
    do{
      System.out.print("Enter: ");
      ch = sc.nextInt();

      switch (ch) {
        case 0->{
          System.out.println("Existing....");
        }
        case 1 -> {obj.accept();}
        case 2 -> obj.DISPLAY();
        case 3 -> obj.UPDATE_STUDENT();
        case 4 -> { sc.nextLine();
          System.out.println(" SEARCH BY OPTIONS:- ");System.out.println("A By ID |");System.out.println(" B By COURSE |");System.out.println(" C By NAME");
          System.out.print(" Enter Option: ");

          String c = sc.nextLine();
          c = c.toUpperCase();
          switch (c) {
            case "A" ->{
              obj.SEARCH_STUDENT_BY_ID();
              System.out.println();
            }
            case "B" -> {
              obj.SEARCH_STUDENT_BY_COURSE();
              System.out.println();
            }
            case "C" -> {
              obj.SEARCH_STUDENT_BY_NAME();
              System.out.println();
            }
            default ->{
              throw new RuntimeException("Invalid choice");
            }}}
        case 5 -> { sc.nextLine();
          System.out.print(" SORT BY OPTIONS:- \n");System.out.print("A By ID |");System.out.print(" B By COURSE |");System.out.println(" C By NAME");
          System.out.print(" Enter Option: ");
          String c = sc.nextLine();
          c = c.toUpperCase();
          switch (c) {
            case "A" -> obj.SORT_BY_ID();case "B" -> obj.SORT_BY_COURSE();case "C" -> obj.SORT_BY_NAME();
            default -> throw new RuntimeException("Invalid choice");
          }
        }
        case 6 -> {
          sc.nextLine();
          System.out.println("A FOR DELETE ONE SPECIFIC STUDENT");
          System.out.println("B FOR DELETE ALL STUDENT");
          System.out.print(" ENTER YOUR CHOICE: ");
          String c = sc.nextLine().toUpperCase();

          if (c.equals("B")) {
            System.out.println("ARE YOU SURE YOU WANNA DELETE ALL STUDENT DATA? (y/n)");
            String consent = sc.nextLine().toLowerCase();

            if (consent.equals("y")) {
              obj.DELETE_ALL_STUDENTS();
            }
          } else if (c.equals("A")) {
            obj.DELETE_STUDENT();
          } else {
            System.out.println("ENTER VALID CHOICE BACHUAA");
          }
        }
        case 7 -> obj.DISPLAY_FROM_LAST();
        case 8 -> obj.COUNT_TOTAL_STUDENTS();

        default -> System.out.println("Invalid choice");
      }
      System.out.println("1.Accept 2.Display 3.Update 4.Search 5.sort nd,see 6.Delete 7.See In Rev 8.Count \n0.Exit");
    }while (ch!=0);
  }}
