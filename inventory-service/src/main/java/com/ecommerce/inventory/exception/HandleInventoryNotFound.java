package com.ecommerce.inventory.exception;

public class HandleInventoryNotFound extends RuntimeException{
    public HandleInventoryNotFound(String msg) {
        super(msg);
    }
}
