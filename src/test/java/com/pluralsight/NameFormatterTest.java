package com.pluralsight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NameFormatterTest {


    @Test
    public void format_shouldReturnFormattedLastName_thenFirstName(){

        assertEquals("Jamal Ahmad", NameFormatter.format("Ahmad","Jamal"));
    }

    @Test
    public void format_shouldReturnTheFullFormattedName(){

        assertEquals("Essapour, Jr Sayed Mudaber, Phd", NameFormatter.format("Jr", "Sayed", "Mudaber", "Essapour", "Phd"));
    }


//    @Test
//    public void format_shouldtakeanylengthofFullNameAndReturnThemInGoodFormat(){
//
//        assertEquals();
//    }




}