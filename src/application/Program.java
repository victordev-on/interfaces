package application;

import model.entities.CarRental;
import model.entities.Vehicle;
import model.exception.MyExecption;
import model.services.BrasilTaxService;
import model.services.RentalService;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the rental details:");
            System.out.println("Car model: ");
            String model = sc.nextLine();
            System.out.println("WithDrawal (dd/MM/yyyy HH:mm)");
            LocalDateTime start = LocalDateTime.parse(sc.nextLine(), fmt);
            System.out.println("Return (dd/MM/yyyy HH:mm)");
            LocalDateTime finish = LocalDateTime.parse(sc.nextLine(), fmt);
            CarRental cr = new CarRental(start, finish, new Vehicle(model));


            System.out.print("Enter the hourly rate ");
            double pricePerHour = sc.nextDouble();
            sc.nextLine();
            System.out.print("Enter the price per day ");
            double pricePerDay = sc.nextDouble();
            sc.nextLine();

            RentalService service = new RentalService(pricePerHour, pricePerDay, new BrasilTaxService());
            service.processInvoice(cr);

            System.out.print("INVOICE: ");
            System.out.println("Basic payment:" + cr.getInvoice().getBasicPayment());
            System.out.println("Tax: " + cr.getInvoice().getTax());
            System.out.println("Full payment: " + cr.getInvoice().getTotalPayment());
            sc.close();
        } catch (DateTimeParseException e) {
            System.out.println("You typed something incompatible with the date and time format");
        }


    }
}
