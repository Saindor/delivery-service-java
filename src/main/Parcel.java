package main;

public abstract class Parcel {

    protected String description;
    protected int weight;
    protected String deliveryAddress;
    protected int sendDay;

    protected Parcel(String description, int weight, String deliveryAddress, int sendDay) {
        this.description = description;
        this.weight = weight;
        this.deliveryAddress = deliveryAddress;
        this.sendDay = sendDay;
    }

    protected void basicPackage(){
        System.out.println("Посылка \"" + description + "\" упакована");
    }

    public void deliver(){
        System.out.println("Посылка \"" + description + "\" доставлена по адресу " + deliveryAddress);
    }

    public int calculateDeliveryCost(){
        return weight * getBaseCost();
    }

    protected abstract int getBaseCost();

    public abstract void packageItem();

    public String getDescription(){
        return description;
    }

    public int getWeight(){
        return weight;
    }
}
