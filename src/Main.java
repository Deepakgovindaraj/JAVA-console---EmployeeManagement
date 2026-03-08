
import java.sql.*;
import java.util.*;


class options{
  Connection con;
    options(Connection con){
        this.con = con;
    }
    void disp() {
        System.out.println("Enter options");
        System.out.println("1. display");
        System.out.println("2. Create");
        System.out.println("3. search and update");
        System.out.println("4. Delete");
        System.out.println("5. Search start and end");
        System.out.println("6. Drop DB");
        System.out.println("7. Truncate DB");
        System.out.println("8. Exit");
    }
        void choose() throws SQLException {
        Scanner sc = new Scanner(System.in);
            while (true) {
                disp();
                int choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        display();
                        break;
                    case 2:
                        create();
                        break;
                    case 3:
                        searchUpdate();
                        break;
                    case 4:
                        delete();
                        break;
                    case 5:
                        moreoptions();
                        break;
                    case 6:
                        drop();
                        break;
                    case 7:
                         truncate();
                         break;
                    case 8:
                        System.out.println("Exited Successfully ✅");
                        System.exit(0);
                    default:
                        System.out.println("Enter valid options");
            }
        }
    }
    void drop() throws SQLException{
        Scanner sc = new Scanner(System.in);
        String confirm = "CONFIRM";
        System.out.println("Type CONFIRM to DROP");
        String input = sc.nextLine();
        if(input.equals(confirm)) {
            String q = "Drop database employee";
            PreparedStatement ps = con.prepareStatement(q);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("SUCCESSFULLY DROPPED");
                display();
            } else {
                System.out.println("DROP FAILED");
            }
        }
        else{
            System.out.println("TYPO MISMATCHED");
        }
    }
    void truncate() throws SQLException{
        Scanner sc = new Scanner(System.in);
        System.out.println("Type CONFIRM to DROP");
        String input = sc.nextLine();
        boolean executed = false;
        if(input.equals("CONFIRM")){
            executed = true;
            String q = "truncate table employee";
            PreparedStatement ps = con.prepareStatement(q);
            ps.executeUpdate();
        }
        else{
            System.out.println("TYPO MISMATCHED");
        }
        if(executed){
            System.out.println("SUCCESSFUL TRUNCATE");
            display();
        }
        else{
            System.out.println("TRUNCATE FAILED");
        }
        System.out.println();
    }
    void moreoptions() throws SQLException{
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("1. search by starting letter");
            System.out.println("2. search by ending letter");
            System.out.println("3. Back");
            System.out.println("Enter the choice");
            int choice  = sc.nextInt();
            switch (choice){
                case 1:
                    searchSt();
                    break;
                case 2:
                    searchEnd();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Enter the valid options");
            }
        }
    }
    void searchSt() throws SQLException{
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the starting letter");
        String str = sc.nextLine();
        String q = "select * from employee where name like ?";
        PreparedStatement ps = con.prepareStatement(q);
        ps.setString(1,str+"%");
        ResultSet rs = ps.executeQuery();
        System.out.printf("%-5s %-15s %-5s %-10s %-15s\n",
                "ID", "NAME", "AGE", "SALARY", "DESIGNATION");
        System.out.println("-----------------------------------------------");
        boolean found = false;
        while(rs.next()){
            found = true;
            int id = rs.getInt("id");
            String name = rs.getString("name");
            int age = rs.getInt("age");
            int sal = rs.getInt("salary");
            String designation = rs.getString("designation");

            System.out.printf("%-5d %-15s %-5d %-10d %-15s\n",
                    id, name, age, sal, designation);
        }
        System.out.println();
        if(!found){
            System.out.println("No names starting with "+str);
        }
        System.out.println();
    }
    void searchEnd() throws SQLException{
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Ending letter");
        String str = sc.nextLine();
        String q = "select * from employee where name like ?";
        PreparedStatement ps = con.prepareStatement(q);
        ps.setString(1,"%"+str);
        ResultSet rs = ps.executeQuery();
        boolean found = false;
        System.out.printf("%-5s %-15s %-5s %-10s %-15s\n",
                "ID", "NAME", "AGE", "SALARY", "DESIGNATION");
        System.out.println("-----------------------------------------------");
        while(rs.next()){
            found = true;
            int id = rs.getInt("id");
            String name = rs.getString("name");
            int age = rs.getInt("age");
            int sal = rs.getInt("salary");
            String designation = rs.getString("designation");

            System.out.printf("%-5d %-15s %-5d %-10d %-15s\n",
                    id, name, age, sal, designation);
        }
        System.out.println();
        if(!found){
            System.out.println("No names ending with "+str);
        }
        System.out.println();
    }
    void create() throws SQLException{
        display();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter ID to insert");
        int idd = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Employee Name");
        String name = sc.nextLine();
        System.out.println("Enter age to insert");
        int age = sc.nextInt();
        System.out.println("Enter Salary to insert");
        int sal = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Designation to insert");
        String designation = sc.nextLine();
        String q = "insert into employee values (?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(q);
        ps.setInt(1,idd);
        ps.setString(2,name);
        ps.setInt(3,age);
        ps.setInt(4,sal);
        ps.setString(5,designation);
        int rows = ps.executeUpdate();
        if(rows>0){
            System.out.println("Inserted Successfully");
            display();
        }
        else{
            System.out.println("Insertion Failed");
        }
    }
    void display() throws SQLException{
        System.out.println("Displaying ✅");

            String q = "Select * from employee";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(q);

            System.out.printf("%-5s %-15s %-5s %-10s %-15s\n",
                    "ID", "NAME", "AGE", "SALARY", "DESIGNATION");
            System.out.println("-----------------------------------------------");
            while (rs.next()){
                int id = rs.getInt("id");
                int age = rs.getInt("age");
                String name = rs.getString("name");
                int salary = rs.getInt("salary");
                String designation = rs.getString("Designation");

                System.out.printf("%-5d %-15s %-5d %-10d %-15s\n",
                        id, name, age, salary, designation);

            }
        System.out.println();
    }
    void searchUpdate() throws SQLException {

        Scanner sc = new Scanner(System.in);
        while(true) {
            System.out.println("1. Search");
            System.out.println("2. Update");
            System.out.println("3. Back");
            System.out.println();
            System.out.println("Choose options");
            int choice = sc.nextInt();
            switch(choice){
                case 1:
                    search();
                    break;
                case 2:
                    update();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("enter valid option");

            }
        }
    }
    void search() throws SQLException{

        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.println("1. ID");
            System.out.println("2. NAME");
            System.out.println("3. AGE");
            System.out.println("4. SALARY");
            System.out.println("5. DESIGNATION");
            System.out.println("6. BACK");
            System.out.println();
            System.out.println("CHOOSE ABOVE OPTIONS");
            int choice = sc.nextInt();

            switch(choice){
                case 1:
                    searchId();
                    break;
                case 2:
                    searchName();
                    break;
                case 3:
                    searchAge();
                    break;
                case 4:
                    searchSalary();
                    break;
                case 5:
                    searchDesignation();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Enter valid option");
            }
        }

    }
    //UPDATES
    void update() throws SQLException{

        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.println("1. ID");
            System.out.println("2. NAME");
            System.out.println("3. AGE");
            System.out.println("4. SALARY");
            System.out.println("5. DESIGNATION");
            System.out.println("6. BACK");
            System.out.println();
            System.out.println("CHOOSE ABOVE OPTIONS");
            int choice = sc.nextInt();

            switch(choice){
                case 1:
                    searchId();
                    break;
                case 2:
                    updateName();
                    break;
                case 3:
                    updateAge();
                    break;
                case 4:
                    updateSalary();
                    break;
                case 5:
                    updateDesignation();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Enter valid option");
            }
        }
    }
    //DELETE
    void delete() throws SQLException{

        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.println("1. SEE DB");
            System.out.println("2. BACK");
            System.out.println();
            System.out.println("CHOOSE ABOVE OPTIONS");
            int choice = sc.nextInt();

            switch(choice){

                case 1:
                    deleteName();
                    break;
                case 2:
                    return;
                default:
                    System.out.println("Enter valid option");
            }
        }
    }
    void searchId() throws SQLException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter ID to search");
        int idInput = sc.nextInt();
        String q = "select * from employee where id = ?";
        PreparedStatement st = con.prepareStatement(q);
        st.setInt(1,idInput);
        ResultSet rs = st.executeQuery();
        System.out.printf("%-5s %-15s %-5s %-10s %-15s\n",
                "ID", "NAME", "AGE", "SALARY", "DESIGNATION");
        System.out.println("-----------------------------------------------");
        boolean found = false;
        while (rs.next()){
            found = true;
            int id = rs.getInt("id");
            String name = rs.getString("name");
            int age = rs.getInt("age");
            int salary = rs.getInt("salary");
            String designation = rs.getString("Designation");

            System.out.printf("%-5d %-15s %-5d %-10d %-15s\n",
                    id, name, age, salary, designation);
        }
        if(!found) System.out.println("NO RECORD FOUND");
    }
    void searchName() throws SQLException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter name to search");

        String str = sc.nextLine();
        String q = "select * from employee where name = ?";
        PreparedStatement st = con.prepareStatement(q);
        st.setString(1,str);
        ResultSet rs = st.executeQuery();

        System.out.printf("%-5s %-15s %-5s %-10s %-15s\n",
                "ID", "NAME", "AGE", "SALARY", "DESIGNATION");
        System.out.println("-----------------------------------------------");
        boolean found = false;

        while (rs.next()){
            found = true;
            int id = rs.getInt("id");
            String name = rs.getString("name");
            int age = rs.getInt("age");
            int salary = rs.getInt("salary");
            String designation = rs.getString("Designation");

            System.out.printf("%-5d %-15s %-5d %-10d %-15s\n",
                    id, name, age, salary, designation);
        }
        if(!found) System.out.println("NO RECORD FOUND");
    }
    void searchAge() throws SQLException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter AGE to search");
        int ageInput = sc.nextInt();
        String q = "select * from employee where age = ?";
        PreparedStatement st = con.prepareStatement(q);
        st.setInt(1,ageInput);
        ResultSet rs = st.executeQuery();
        System.out.printf("%-5s %-15s %-5s %-10s %-15s\n",
                "ID", "NAME", "AGE", "SALARY", "DESIGNATION");
        System.out.println("-----------------------------------------------");
        while (rs.next()){
            int id = rs.getInt("id");
            String name = rs.getString("name");
            int age = rs.getInt("age");
            int salary = rs.getInt("salary");
            String designation = rs.getString("Designation");

            System.out.printf("%-5d %-15s %-5d %-10d %-15s\n",
                    id, name, age, salary, designation);

        }
    }
    void searchSalary() throws SQLException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter SALARY to search");
        int salInput = sc.nextInt();
        String q = "select * from employee where salary = ?";
        PreparedStatement st = con.prepareStatement(q);
        st.setInt(1,salInput);
        ResultSet rs = st.executeQuery();
        System.out.printf("%-5s %-15s %-5s %-10s %-15s\n",
                "ID", "NAME", "AGE", "SALARY", "DESIGNATION");
        System.out.println("-----------------------------------------------");
        while (rs.next()){
            int id = rs.getInt("id");
            String name = rs.getString("name");
            int age = rs.getInt("age");
            int salary = rs.getInt("salary");
            String designation = rs.getString("Designation");

            System.out.printf("%-5d %-15s %-5d %-10d %-15s\n",
                    id, name, age, salary, designation);
        }
    }
    void searchDesignation() throws SQLException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter DESIGNATION to search");
        String desInput = sc.nextLine();
        String q = "select * from employee where designation = ?";
        PreparedStatement st = con.prepareStatement(q);
        st.setString(1,desInput);
        ResultSet rs = st.executeQuery();

        System.out.printf("%-5s %-15s %-5s %-10s %-15s\n",
                "ID", "NAME", "AGE", "SALARY", "DESIGNATION");
        System.out.println("-----------------------------------------------");

        while (rs.next()){
            int id = rs.getInt("id");
            String name = rs.getString("name");
            int age = rs.getInt("age");
            int salary = rs.getInt("salary");
            String designation = rs.getString("designation");

            System.out.printf("%-5d %-15s %-5d %-10d %-15s\n",
                    id, name, age, salary, designation);
        }
    }
    void updateName() throws SQLException{
        display();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter ID ");
        int idd = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter new name ");
        String neww = sc.nextLine();
        String q = "update employee set name = ? where id = ?";
        PreparedStatement ps = con.prepareStatement(q);

        ps.setString(1,neww);
        ps.setInt(2,idd);
        int rows = ps.executeUpdate();

        if(rows>0){
            System.out.println("UPDATED SUCCESSFULLY");
            display();
            System.out.println();
        }
        else{
            System.out.println("NO RECORD FOUND");

        }
    }
    void updateAge() throws SQLException{
        display();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter ID ");
        int idd = sc.nextInt();
        System.out.println("Enter new age ");
        int neww = sc.nextInt();
        String q = "update employee set age = ? where id = ?";
        PreparedStatement ps = con.prepareStatement(q);

        ps.setInt(1,neww);
        ps.setInt(2,idd);
        int rows = ps.executeUpdate();

        if(rows>0){
            System.out.println("UPDATED SUCCESSFULLY");
            display();
            System.out.println();
        }
        else{
            System.out.println("NO RECORD FOUND");

        }
    }
    void updateSalary() throws SQLException{
        display();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter ID ");
        int idd = sc.nextInt();
        System.out.println("Enter new SALARY ");
        int neww = sc.nextInt();
        String q = "update employee set salary = ? where id = ?";
        PreparedStatement ps = con.prepareStatement(q);

        ps.setInt(1,neww);
        ps.setInt(2,idd);
        int rows = ps.executeUpdate();

        if(rows>0){
            System.out.println("UPDATED SUCCESSFULLY");
            display();
            System.out.println();
        }
        else{
            System.out.println("NO RECORD FOUND");

        }
    }
    void updateDesignation() throws SQLException{
        display();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter ID ");
        int idd = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter new designation ");
        String neww = sc.nextLine();
        String q = "update employee set designation = ? where id = ?";
        PreparedStatement ps = con.prepareStatement(q);

        ps.setString(1,neww);
        ps.setInt(2,idd);
        int rows = ps.executeUpdate();

        if(rows>0){
            System.out.println("UPDATED SUCCESSFULLY");
            display();
            System.out.println();
        }
        else{
            System.out.println("NO RECORD FOUND");

        }
    }
    void deleteName() throws SQLException{
        display();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the ID to Delete");
        int idd = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Employee Name to Delete");
        String name = sc.nextLine();
        String q = "delete from employee where id = ? AND name = ?";
        PreparedStatement ps = con.prepareStatement(q);
        ps.setInt(1,idd);
        ps.setString(2,name);
        int rows = ps.executeUpdate();
        if(rows>0){
            System.out.println("UPDATED SUCCESSFULLY");
            display();
            System.out.println();
        }
        else{
            System.out.println("NO RECORD FOUND");

        }
    }
}
public class Main{
    public static void main(String[] args) throws SQLException {
        dbCon ob = new dbCon();
       Connection con = ob.conect();

        options obj = new options(con);
        obj.choose();
    }
}