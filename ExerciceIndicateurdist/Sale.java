package ExerciceIndicateurdist;

import java.io.Serializable;
import java.util.Date;

public class Sale implements Serializable {
    private String saleId;
    private String product;
    private String region;
    private double amount;
    private Date date;

    public Sale(String saleId, String product, String region, double amount, Date date) {
        this.saleId = saleId;
        this.product = product;
        this.region = region;
        this.amount = amount;
        this.date = date;
    }

    public String getSaleId() { return saleId; }
    public String getProduct() { return product; }
    public String getRegion() { return region; }
    public double getAmount() { return amount; }
    public Date getDate() { return date; }

    @Override
    public String toString() {
        return String.format("ID: %s , Produit: %s , Région: %s , Montant: %.2f , Date: %s", 
                saleId, product, region, amount, date);
    }
}