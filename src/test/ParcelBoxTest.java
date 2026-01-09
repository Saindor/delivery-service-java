package test;

import main.ParcelBox;
import main.StandardParcel;
import org.junit.Test;

import static junit.framework.TestCase.assertEquals;

public class ParcelBoxTest {

    @Test
    public void parcelAddedWhenWeightNotExceeded(){
        ParcelBox<StandardParcel> box = new ParcelBox<>(10);

        StandardParcel parcel = new StandardParcel("Книги",5,"Ташкент",1);

        box.addParcel(parcel);

        assertEquals(1,box.getAllParcels().size());
    }

    @Test
    public void parcelNotAddedWhenWeightExceeded(){
        ParcelBox<StandardParcel> box = new ParcelBox<>(5);

        StandardParcel parcel1 = new StandardParcel("Книги",5,"Москва",1);

        StandardParcel parcel2 = new StandardParcel("Журналы",3,"Москва",1);

        box.addParcel(parcel1);
        box.addParcel(parcel2);

        assertEquals(1,box.getAllParcels().size());
    }

    @Test
    public void parcelAddedWhenWeightEqualsLimit(){
        ParcelBox<StandardParcel> box = new ParcelBox<>(5);

        StandardParcel parcel = new StandardParcel("Журналы",5,"Ташкент",1);

        box.addParcel(parcel);

        assertEquals(1,box.getAllParcels().size());
    }
}
