package Review3;
//didn't understand how to delete using expiry date and was wrong using low stock ,it
// should not be zero

import java.util.*;
class Product{
    int id;
    String name;
    double price;
    int count;

    public Product(int id, String name, double price , int count){

        this.id=id;
        this.name=name;
        this.price=price;
        this.count=count;
    }
    void display(){
        System.out.println("Product id" + id );
        System.out.println("Product name" + name );
        System.out.println("Product price" + price );
        System.out.println("Product  count" + count );
    }
}
public class q1{
    public static void main(String [] args){
        ArrayList<Product> list =new ArrayList<>();
        Scanner sc=new Scanner(System.in);
        while(true){
            System.out.println("1:ADD THE PRODUCT");
            System.out.println("2:SORT PRODUCTS");
            System.out.println("3:FIND THE PRODUCT");
            System.out.println("4:Exit");

            System.out.println("Enter choice:");
            int choice=sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("ADD ID");
                    int id=sc.nextInt();
                    System.out.println("ADD Name");
                    String name=sc.nextLine();
                    System.out.println("ADD count");
                    int count=sc.nextInt();
                    System.out.println("ADD price");
                    double price=sc.nextDouble();
                    list.add(new Product(id,name,price,count));
                    break;

                case 2:
                    list.sort((p1,p2) -> Double.compare(p1.price,p2.price));
                    for(Product p:list){
                        p.display();
                    }
                    break;
                case 3:
                    System.out.println("Find item");
                    boolean find =false;
                    for(Product p:list){
                        if(p.count<=0){
                            System.out.println("Found item");
                            p.display();
                            find=true;
                            break;
                        }
                        else{
                            System.out.println("No element found");
                        }
                    }
                    break;
                case 4:
                    System.out.println("EXIT");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");

            }

        }
    }

}


//                case 5:
//
//                    sc.nextLine();
//
//                    System.out.print("Enter Expiry Date to Delete: ");
//                    String exp = sc.nextLine();
//
//                    boolean deleted = list.removeIf(p -> p.expiryDate.equals(exp));
//
//                    if (deleted) {
//                        System.out.println("Expired Product Deleted!");
//                    } else {
//                        System.out.println("No Product Found!");
//                    }
//
//                    break;
//


