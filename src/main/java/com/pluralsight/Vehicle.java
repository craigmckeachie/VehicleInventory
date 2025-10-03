package com.pluralsight;


//    vehicleId - a long (ex: 101121)
//    makeModel - a string (ex: Ford Explorer)
//    color - a string (ex: Red)
//    odometerReading - an int (ex: 32775)
//    price - a float (ex: 12250.00) (no Lamborghinis here!)
public class Vehicle {
    //field members
    private long vehicleId;
    private String makeModel;
    private String color;
    private int odometerReading;
    private float price;

    //constructors
    public Vehicle(long vehicleId, String makeModel, String color, int odometerReading, float price) {
        this.vehicleId = vehicleId;
        this.makeModel = makeModel;
        this.color = color;
        this.odometerReading = odometerReading;
        this.price = price;
    }

    //getters and setters
    public long getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(long vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getMakeModel() {
        return makeModel;
    }

    public void setMakeModel(String makeModel) {
        this.makeModel = makeModel;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getOdometerReading() {
        return odometerReading;
    }

    public void setOdometerReading(int odometerReading) {
        this.odometerReading = odometerReading;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    @Override
    public String toString() {
        String vehicleAsString = String.format("%d,%s,%s,%d,%.2f", vehicleId, makeModel, color,odometerReading, price);
        return vehicleAsString;
    }
}
