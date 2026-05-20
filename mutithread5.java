class Employee extends Thread {
    String id;
    String ename;
    String cname;
    String rollno;
    String dept;

    Employee(String id, String ename,String cname,String rollno, String dept) {
        this.id = id;
        this.ename = ename;
        this.rollno = rollno;
        this.dept = dept;
        this.cname = cname;
    }
    public void run() {
        System.out.println("Employee Details");
        try {
            Thread.sleep(500);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println(cname);
        try {
            Thread.sleep(500);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println(id + " " + ename);
        try {
            Thread.sleep(500);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println(rollno + " " + dept);
    }
}
class company extends Thread {
    String cname;
    String address;
    String branch;

    company(String cname,String branch,String address) {
        this.branch = branch;
        this.cname = cname;
        this.address=address;
    }

    public void run() {
        System.out.println("Company Details");
        try {
            Thread.sleep(500);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println(branch);
        try {
            Thread.sleep(500);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println(cname);
        try {
            Thread.sleep(500);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println(address);
    }
}
public class mutithread5 {
    static void main(String[] args) {
        company obj1=new company("TCS","SD","Banglore");
        obj1.start();
        Employee obj2=new Employee("123AZ","Chandu","Infosys","123MM","IT");
        obj2.start();
        company obj3=new company("Wipro","Frontend","Deli");
        obj3.start();
    }
}
