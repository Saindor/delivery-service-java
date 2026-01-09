package test;

import main.PerishableParcel;
import org.junit.Test;

import static junit.framework.TestCase.assertFalse;
import static junit.framework.TestCase.assertTrue;

public class PerishableParcelTest {

    @Test
    public void parcelIsNotExpired(){
        PerishableParcel parcel = new PerishableParcel("Мясо",4,"Бухара",1,2);

        boolean expired = parcel.isExpired(2);

        assertFalse(expired);
    }

    @Test
    public void parcelIsExpired(){
       PerishableParcel parcel = new PerishableParcel("Рыба мороженная",5,"Самарканд",1,3);

       boolean expired = parcel.isExpired(6);

       assertTrue(expired);
    }

    @Test
    public void parcelIsNotExpiredOnBoundary(){
        PerishableParcel parcel = new PerishableParcel("Пирог куриный",2,"Санкт-Петербург",1,4);

        boolean expired = parcel.isExpired(5);

        assertFalse(expired);
    }
}
