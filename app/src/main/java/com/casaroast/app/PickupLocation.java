package com.casaroast.app;

import java.io.Serializable;

public class PickupLocation implements Serializable {
    private final String storeName;
    private final String address;

    public PickupLocation(String storeName, String address) {
        this.storeName = storeName;
        this.address = address;
    }

    public String getStoreName() { return storeName; }
    public String getAddress() { return address; }
}