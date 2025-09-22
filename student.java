import java.util.Scanner;

class studentinfo {
    int sid[]=new int [10];
    String sname[]=new String[20];
    long sphone[]=new long[10];
    double sresult[]=new double[10];
    int i=-1;
    Scanner sc=new Scanner(System.in);
    public void inputData(){
        ++i;
        System.out.println("Enter Students Name: ");
        sname[i]=sc.next();
        System.out.println("Enter Students ID: ");
        sid[i]=sc.nextInt();
        System.out.println("Enter Students Phone no.: ");
        sphone[i]=sc.nextLong();
        System.out.println("Enter Students Result: ");
        sresult[i]=sc.nextDouble();
    }
    public void Display(){
        System.out.println("ID\tName\t\tPhone\t\tResult");
        System.out.println("------------------------------------------------------");
        for (int j=0;j<=i;j++){
            System.out.println(sid[j]+"\t"+sname[j]+"\t\t"+sphone[j]+"\t"+sresult[j]);
        }
    }
    public void Update(){
        System.out.println("Enter Students id: ");
        int id=sc.nextInt();
        for (int k=0;k<=i;k++){
            if(id==sid[k]){
                while (true) {
                    System.out.println("1. To Change Name");
                    System.out.println("2. To Change Phone no.");
                    System.out.println("3. To Change Result");
                    System.out.println("0. If Update is Done");
               int a=sc.nextInt();
               switch (a) {
                case 1:
                    System.out.println("Enter Students Name: ");
                    sname[k]=sc.next();
                    break;
                case 2:
                   System.out.println("Enter Students Phone no.: ");
                   sphone[k]=sc.nextLong();
                    break;
                case 3:
                   System.out.println("Enter Students Result: ");
                   sresult[k]=sc.nextDouble();
                    break;
                case 0:
                   
                return;
               }
               System.out.println("The Information has been Updated");
            }
        }
    }
}
    public void Delete(){
        System.out.println("Enter Students id: ");
        int id=sc.nextInt();
        for (int l=0;l<=i;l++){
            if(id==sid[l]){
                for (int m = l; m < i; m++) {
                sid[m] = sid[m + 1];
                sname[m] = sname[m + 1];
                sphone[m] = sphone[m + 1];
                sresult[m] = sresult[m + 1];
            }
            i--;
            System.out.println("The Student Information is Deleted");
            }
    }
}
public class student {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        studentinfo obj=new studentinfo();
        while (true) {
        System.out.println("1. Input Data");
        System.out.println("2. Display Records");
        System.out.println("3. Update Records");
        System.out.println("4. Delete Records");
        System.out.println("0. Exit");
        System.out.println("Select any choice: ");
        int n=sc.nextInt();
        switch (n) {
            case 1:
                System.out.println("Input Data");
                obj.inputData();
                break;
            case 2:
                System.out.println("Display");
                obj.Display();
                break;
            case 3:
                System.out.println("Update");
                obj.Update();
                break;
            case 4:
                System.out.println("Delete");
                obj.Delete();
                break;
            case 0:
                System.out.println("Thank For Using. ");
                System.exit(0);
                break;
            default:
                System.out.println("NOTE:-\nThere only minimum Amount of opinion in it.\nThank you");
        }
        }   
    }
}
}