package main;

public class FragileParcel extends Parcel implements Trackable {

    public FragileParcel(String description, int weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }

    @Override
    protected int getBaseCost(){
        return 4;
    }

    @Override
    public void packageItem(){
        System.out.println("Посылка \"" + description + "\" обёрнута в защитную плёнку");
        basicPackage();
    }

    @Override
    public void reportStatus(String newLocation){
        System.out.println("Хрупкая посылка \"" + description + "\" изменила местоположение на " + newLocation);
    }
}
