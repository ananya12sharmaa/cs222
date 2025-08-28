package edu.bsu.cs222;

public class FindLeapYear {
    /*the year should be either (divisible by 4 and then not divisible by 100)
    or (be divisible by 400)
    */
    public boolean isLeapYear(int year) {
    if (year % 4 == 0 && year % 100 !=0 || (year % 400 == 0))
        return true;
    return false;

    }

}
