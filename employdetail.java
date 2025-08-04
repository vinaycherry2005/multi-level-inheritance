class TeamLead {
    void id() {
        System.out.println("Team Leader ID");
    }
}
class Employ extends TeamLead {
    void details() {
        System.out.println("Employ Details");
    }
}
class EmployContact extends Employ {
    void contact() {
        System.out.println("Employ Contact");
    }
}
public class employdetail {
    public static void main(String[] args) {
        EmployContact e = new EmployContact();
        e.id();        
        e.details();   
        e.contact();   
    }
}
