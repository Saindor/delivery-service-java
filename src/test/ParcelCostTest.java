package test;


import main.FragileParcel;
import main.PerishableParcel;
import main.StandardParcel;
import org.junit.Test;

import static junit.framework.TestCase.assertEquals;

public class ParcelCostTest{

    @Test
    public void standardParcelCostCalculatedCorrectly(){
        StandardParcel parcel = new StandardParcel("Книги",3,"Ташкент",1);

        int cost = parcel.calculateDeliveryCost();

        assertEquals(6,cost);
    }

    @Test
    public void fragileParcelCostCalculatedCorrectly(){
        FragileParcel parcel = new FragileParcel("Ваза",5,"Москва",5);

        int cost = parcel.calculateDeliveryCost();

        assertEquals(20, cost);
    }

    @Test
    public void perishableParcelCostCalculatedCorrectly(){
        PerishableParcel parcel = new PerishableParcel("Замороженый Мясной пирог",2,"Франкфурт",4,3);

        int cost = parcel.calculateDeliveryCost();

        assertEquals(6, cost);
    }

}