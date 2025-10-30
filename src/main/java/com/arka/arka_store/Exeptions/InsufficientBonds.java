package com.arka.arka_store.Exeptions;

public class InsufficientBonds extends RuntimeException {
    public InsufficientBonds(String message) {
        super(message);
    }
}
