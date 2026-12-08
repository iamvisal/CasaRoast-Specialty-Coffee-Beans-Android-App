package com.casaroast.app;

import java.io.Serializable;
import java.util.Locale;

public class CoffeeProduct implements Serializable {
    private final String id;
    private final String name;
    private final String origin;
    private final String roastLevel;
    private final double rating;
    private final int reviewCount;
    private final String price;
    private final int imageResId;
    private final String altitude;
    private final String processingMethod;
    private final String tastingNotes;

    public CoffeeProduct(String name, String origin, String roastLevel, double rating, int reviewCount,
                         String price, int imageResId, String altitude, String processingMethod,
                         String tastingNotes) {
        this(idFromName(name), name, origin, roastLevel, rating, reviewCount, price, imageResId,
                altitude, processingMethod, tastingNotes);
    }

    public CoffeeProduct(String id, String name, String origin, String roastLevel, double rating,
                         int reviewCount, String price, int imageResId, String altitude,
                         String processingMethod, String tastingNotes) {
        this.id = id;
        this.name = name;
        this.origin = origin;
        this.roastLevel = roastLevel;
        this.rating = rating;
        this.reviewCount = reviewCount;
        this.price = price;
        this.imageResId = imageResId;
        this.altitude = altitude;
        this.processingMethod = processingMethod;
        this.tastingNotes = tastingNotes;
    }

    /**
     * Stable identifier used for favorites. Existing product names are slugified so
     * old locally saved favorites keep working, while catalog entries can supply
     * an explicit id.
     */
    public static String idFromName(String name) {
        if (name == null) {
            return "";
        }
        return name.toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]+", "_")
                .replaceAll("^_+|_+$", "");
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getOrigin() { return origin; }
    public String getRoastLevel() { return roastLevel; }
    public double getRating() { return rating; }
    public int getReviewCount() { return reviewCount; }
    public String getPrice() { return price; }
    public int getImageResId() { return imageResId; }
    public String getAltitude() { return altitude; }
    public String getProcessingMethod() { return processingMethod; }
    public String getTastingNotes() { return tastingNotes; }
}
