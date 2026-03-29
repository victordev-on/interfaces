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
            System.out.println("Entre com os dados do aluguel");
            System.out.println("Modelo do carro: ");
            String model = sc.nextLine();
            System.out.println("Retirada (dd/MM/yyyy HH:mm)");
            LocalDateTime start = LocalDateTime.parse(sc.nextLine(), fmt);
            System.out.println("Retorno (dd/MM/yyyy HH:mm)");
            LocalDateTime finish = LocalDateTime.parse(sc.nextLine(), fmt);
            CarRental cr = new CarRental(start,finish, new Vehicle(model));


            System.out.print("Entre com preço por hora: ");
            double pricePerHour = sc.nextDouble();
            sc.nextLine();
            System.out.print("Entre com preço por dia: ");
            double pricePerDay= sc.nextDouble();
            sc.nextLine();

            RentalService service = new RentalService(pricePerHour,pricePerDay,new BrasilTaxService());
            service.processInvoice(cr);

            System.out.print("FATURA: ");
            System.out.println("Pagamento basico:" + cr.getInvoice().getBasicPayment());
            System.out.println("imposto: " + cr.getInvoice().getTax());
            System.out.println("Pagamento total: " + cr.getInvoice().getTotalPayment());
            sc.close();
        } catch (DateTimeParseException e) {
          System.out.println("Voce digitou algo incompativel com o formato da Data....");
        }



    }
}
