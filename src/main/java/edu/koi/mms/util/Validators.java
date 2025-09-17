package edu.koi.mms.util;

import edu.koi.mms.service.DomainException;

public class Validators {
    public static void requireId(String id){
        if (id==null || id.isBlank()) throw new DomainException("ID required");
    }
    public static void requireName(String name){
        if (name==null || name.isBlank()) throw new DomainException("Name required");
    }
    public static void requireEmail(String email){
        if (email==null || !email.contains("@")) throw new DomainException("Valid email required");
    }
    public static void requireNonNegative(double val, String field){
        if (val<0) throw new DomainException(field+" must be non-negative");
    }
}