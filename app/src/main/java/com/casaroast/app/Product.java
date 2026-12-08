package com.casaroast.app;

public class Product {
    private String name;
    private String subtitle;
    private String price;
    private int imageResId;
    private boolean isFavorite;

    public Product(String name, String subtitle, String price, int imageResId, boolean isFavorite) {
        this.name = name;
        this.subtitle = subtitle;
        this.price = price;
        this.imageResId = imageResId;
        this.isFavorite = isFavorite;
    }

    public String getName() { return name; }
    public String getSubtitle() { return subtitle; }
    public String getPrice() { return price; }
    public int getImageResId() { return imageResId; }
    public boolean isFavorite() { return isFavorite; }
    public void setFavorite(boolean favorite) { isFavorite = favorite; }
}