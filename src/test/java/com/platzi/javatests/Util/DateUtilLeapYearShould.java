package com.platzi.javatests.Util;

import com.platzi.javatests.Util.DateUtil;
import org.junit.Test;

import static org.hamcrest.CoreMatchers.*;
import static org.junit.Assert.*;

public class DateUtilLeapYearShould {

    /*
     Todos los años divisibles entre 400 SÍ son años bisiestos (1600, 2000, 2400).
     Todos los años divisibles entre 100 pero no entre 400 NO son años bisiestos (1700, 1800, 1900).
     Todos los años divisibles entre 4 pero no entre 100 SÍ son años bisiestos (1996, 2004, 2008).
     Todos los años que no son divisibles entre 4 NO son años bisiestos (2017, 2018, 2019).
     */

    @Test
    public void return_true_when_year_is_divisible_by_400(){

        assertThat( DateUtil.isLeapYear(1600), is(true));
        assertThat( DateUtil.isLeapYear(2000), is(true));
        assertThat( DateUtil.isLeapYear(2400), is(true));
    }

    @Test
    public void return_false_when_year_is_divisible_by_100_but_not_by_400(){
        assertThat( DateUtil.isLeapYear(1700), is(false));
        assertThat( DateUtil.isLeapYear(1800), is(false));
        assertThat( DateUtil.isLeapYear(1900), is(false));
    }

    @Test
    public void return_true_when_year_is_divisible_by_4_but_not_by_100(){
        assertThat( DateUtil.isLeapYear(1996), is(true));
        assertThat( DateUtil.isLeapYear(2004), is(true));
        assertThat( DateUtil.isLeapYear(2008), is(true));
    }

    @Test
    public void return_false_when_year_is_not_divisible_by_4(){
        assertThat( DateUtil.isLeapYear(2017), is(false));
        assertThat( DateUtil.isLeapYear(2018), is(false));
        assertThat( DateUtil.isLeapYear(2019), is(false));
    }


}