import java.util.*;
 public class main {
    public static void main(String[] args) {

        Engine engine = new Engine("Petrol", 150);
        Car car = new Car("Toyota", engine);

        car.displayCarDetails();


        
    

        
     
        
    //problem-1 
        /*Student s1 = new Student();

        s1.setId(101);
        s1.setName("Rahul");
        s1.setMarks(85);

        System.out.println("Student ID: " + s1.getId());
        System.out.println("Student Name: " + s1.getName());
        System.out.println("Marks: " + s1.getMarks());
        System.out.println("Grade: " + s1.calculateGrade());*/


//problem-2
      /*    BankAccount account = new BankAccount();

        account.deposit(5000);
        account.withdraw(2000);ArrayList<Product> cart = new ArrayList<>();

        
        cart.add(new Product("Laptop", 50000));
        cart.add(new Product("Mouse", 500));
        cart.add(new Product("Keyboard", 1500));

        double totalBill = 0;

        System.out.println("Products in Cart:");
        for (Product p : cart) {
            System.out.println(p.name + " - ₹" + p.price);
            totalBill += p.price;
        account.withdraw(4000);   

        System.out.println("Current Balance: " + account.getBalance());
*/
//problem-3
/*Rectangle rect = new Rectangle(10, 5);
        double area = rect.calculateArea();
        System.out.println("Length: 10");
        System.out.println("Width: 5");
        System.out.println("Area of Rectangle: " + area);*/
//problem-4
 /*Developer dev = new Developer("Rahul", 50000);
        Manager mgr = new Manager("Anita", 70000);

        System.out.println("Developer Details:");
        dev.displayDetails();

        System.out.println("\nManager Details:");
        mgr.displayDetails();*/
 //problem-5
       /*  Calculator calc = new Calculator();
        System.out.println("Addition of 2 integers: " + calc.add(10, 20));
        System.out.println("Addition of 2 doubles: " + calc.add(5.5, 4.5));
        System.out.println("Addition of 3 integers: " + calc.add(1, 2, 3));*/
     //problem-6    
  /*  Animal a1 = new Dog();   // parent reference, dog object
        Animal a2 = new Cat();   // parent reference, cat object

        a1.makeSound();   // calls Dog's method
        a2.makeSound();   // calls Cat's method*/
    //problem-7
        /*  Shape s1 = new Circle(5);
        Shape s2 = new Square(4);

        System.out.println("Area of Circle: " + s1.calculateArea());
        System.out.println("Area of Square: " + s2.calculateArea());8*/     
//problem-8
       /*  ArrayList<Product> cart = new ArrayList<>();
        cart.add(new Product("Laptop", 50000));
        cart.add(new Product("Mouse", 500));
        cart.add(new Product("Keyboard", 1500));
  double totalBill = 0;

        System.out.println("Products in Cart:");
        for (Product p : cart) {
            System.out.println(p.name + " - ₹" + p.price);
            totalBill += p.price;
        }

        System.out.println("\nTotal Bill: ₹" + totalBill);*/
   // problem-9

       /*  Book b1 = new Book("Java Programming");

        b1.issueBook();   // issue first time
        b1.issueBook();   // try issuing again

        b1.returnBook();  // return book
        b1.returnBook();  // try returning again*/
      
    }
}
