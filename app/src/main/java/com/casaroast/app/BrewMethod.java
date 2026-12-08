package com.casaroast.app;

import java.io.Serializable;
import java.util.List;

public class BrewMethod implements Serializable {
    private final String id;
    private final String name;
    private final String brewingTime;
    private final double ratio;
    private final String ratioText;
    private final String waterTemp;
    private final String grindSize;
    private final int iconResId;
    private final List<Step> steps;

    public static class Step implements Serializable {
        private final String title;
        private final String description;

        public Step(String title, String description) {
            this.title = title;
            this.description = description;
        }

        public String getTitle() { return title; }
        public String getDescription() { return description; }
    }

    public BrewMethod(String id, String name, String brewingTime, double ratio, String ratioText, String waterTemp, String grindSize, int iconResId, List<Step> steps) {
        this.id = id;
        this.name = name;
        this.brewingTime = brewingTime;
        this.ratio = ratio;
        this.ratioText = ratioText;
        this.waterTemp = waterTemp;
        this.grindSize = grindSize;
        this.iconResId = iconResId;
        this.steps = steps;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getBrewingTime() { return brewingTime; }
    public double getRatio() { return ratio; }
    public String getRatioText() { return ratioText; }
    public String getWaterTemp() { return waterTemp; }
    public String getGrindSize() { return grindSize; }
    public int getIconResId() { return iconResId; }
    public List<Step> getSteps() { return steps; }
}