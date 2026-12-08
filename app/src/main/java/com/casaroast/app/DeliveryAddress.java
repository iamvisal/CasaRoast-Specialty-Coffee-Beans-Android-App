package com.casaroast.app;

import java.io.Serializable;

public class DeliveryAddress implements Serializable {
    private final String fullName;
    private final String phone;
    private final String province;
    private final String district;
    private final String commune;
    private final String streetAddress;
    private final String instructions;

    public DeliveryAddress(String fullName, String phone, String province, String district, String commune, String streetAddress, String instructions) {
        this.fullName = fullName;
        this.phone = phone;
        this.province = province;
        this.district = district;
        this.commune = commune;
        this.streetAddress = streetAddress;
        this.instructions = instructions;
    }

    public String getFullName() { return fullName; }
    public String getPhone() { return phone; }
    public String getFullAddress() {
        return streetAddress + ", " + commune + ", " + district + ", " + province;
    }
}