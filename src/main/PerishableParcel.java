package main;

public class PerishableParcel extends Parcel{

    private int timeToLive;

    public PerishableParcel(String description, int weight, String deliveryAddress, int sendDay, int timeToLive) {
        super(description, weight, deliveryAddress, sendDay);
        this.timeToLive = timeToLive;
    }

    @Override
    protected int getBaseCost(){
        return 3;
    }

    @Override
    public void packageItem(){
        basicPackage();
    }

    public boolean isExpired(int currentDay){
        return  sendDay + timeToLive < currentDay;
    }
}
