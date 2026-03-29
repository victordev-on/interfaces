package model.services;

import model.entities.CarRental;
import model.entities.Invoice;

import java.time.Duration;

public class RentalService {
    private Double pricePerHour;
    private Double pricePerDay;

     private BrasilTaxService brasilTaxService;
    public RentalService() {}

    public RentalService(Double pricePerHour, Double pricePerDay, BrasilTaxService brasilTaxService) {
        this.pricePerHour = pricePerHour;
        this.pricePerDay = pricePerDay;
        this.brasilTaxService = brasilTaxService;
    }

    public Double getPricePerHour() {
        return pricePerHour;
    }

    public void setPricePerHour(Double pricePerHour) {
        this.pricePerHour = pricePerHour;
    }

    public Double getPricePerDay() {
        return pricePerDay;
    }

    public void setPricePerDay(Double pricePerDay) {
        this.pricePerDay = pricePerDay;
    }

    public void processInvoice(CarRental carRental){
       double minutes = Duration.between(carRental.getStart(),carRental.getFinish()).toMinutes();
       double hours = minutes / 60;
       double basicPayment;
       if (hours <= 12.0){
           basicPayment = pricePerHour * Math.ceil(hours);
       }else {
           basicPayment = pricePerDay * Math.ceil(hours / 24);
       }
       double taxService = brasilTaxService.tax(basicPayment);
       carRental.setInvoice(new Invoice(basicPayment,taxService));
    }
}
