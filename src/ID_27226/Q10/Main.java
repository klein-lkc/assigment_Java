package ID_27226.Q10;


import java.time.LocalDate;
import java.util.Scanner;

        public class Main {
            public static void main(String[] args) throws shoppingException {
                Scanner lkc = new Scanner(System.in);

                System.out.println("If you enter an incorrect value, you will have to start over from the beginning, so be careful what you enter.");
                System.out.println("best wishes\n");

                System.out.println("Enter entity id:");
                int id = lkc.nextInt();
                LocalDate createdDate = LocalDate.now();
                LocalDate updatedDate = LocalDate.now();
                lkc.nextLine();

                System.out.println("Store name:");
                String storeName = lkc.nextLine();
                System.out.println("Store address:");
                String storeAddress = lkc.nextLine();
                System.out.println("Store email:");
                String storeEmail = lkc.nextLine();

                System.out.println("Category name:");
                String categoryName = lkc.nextLine();
                System.out.println("Category code:");
                String categoryCode = lkc.nextLine();

                System.out.println("Product name:");
                String productName = lkc.nextLine();
                System.out.println("Product code:");
                String productCode = lkc.nextLine();
                System.out.println("Product price:");
                double price = lkc.nextDouble();
                lkc.nextLine();
                System.out.println("Customer name:");
                String customerName = lkc.nextLine();
                System.out.println("Customer contact:");
                String customerContact = lkc.nextLine();
                System.out.println("Customer address line:");
                String customerAddress = lkc.nextLine();


                LocalDate orderDate = LocalDate.now();
                System.out.println("Order ID:");
                String orderId = lkc.nextLine();

                System.out.println("Payment method:");
                String paymentMethod = lkc.nextLine();
                System.out.println("Payment status:");
                String paymentStatus = lkc.nextLine();

                System.out.println("Shipping address:");
                String shippingAddress = lkc.nextLine();

                System.out.println("Shipping cost:");
                double shippingCost = lkc.nextDouble();

                double totalAmount = shippingCost * price;

                OrderRecord record = new OrderRecord(id,createdDate,updatedDate,storeName,storeAddress,storeEmail,categoryName,categoryCode,productName,
                        productCode,price,customerName,customerContact,customerAddress,orderDate,orderId,paymentMethod,paymentStatus,shippingAddress,shippingCost,totalAmount);

                totalAmount = record.calculateTotalAmount();


                System.out.println("OUTPUT Q10 | ID 27226\n");
                System.out.println("-----------------Online Shopping System ---------------------");
                System.out.println("--------------------------------------------------");
                System.out.println("Order Summary");
                System.out.println("Store: " + storeName);
                System.out.println("Product: " + productName + " | Price: " + price);
                System.out.println("Customer: " + customerName + " | Contact: " + customerContact);
                System.out.println("Order ID: " + orderId + " | Date: " + orderDate);
                System.out.println("Shipping cost: " + shippingCost);
                System.out.println("Total amount: " + totalAmount);
                System.out.println("Payment: " + paymentMethod + " | Status: " + paymentStatus);
                System.out.println("--------------------------------------------------");


            }
        }



