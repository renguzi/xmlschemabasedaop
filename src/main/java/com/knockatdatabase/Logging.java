package com.knockatdatabase;

public class Logging {

    public void beforeAdvice() {
        System.out.println("Going to set Student Profil");
    }

    public void afterAdvice() {
        System.out.println("Student profile has been setup");
    }

    public void afterReturningAdvice(Object returnValue) {
        System.out.println("Student profile has been returned");
        System.out.println("returned" + returnValue);
    }

    public void afterThrowingAdvice(IllegalArgumentException ex) {
        System.out.println("There has been an exception..."+ex.toString());
    }

}
