package com.casaroast.app;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Central brew guide catalog shared by the Brew Guide screen and Favorites.
 */
public final class BrewCatalog {
    public static final String EXTRA_BREW_METHOD_ID = "brew_method_id";

    private static BrewCatalog instance;

    private final List<BrewMethod> methods;

    private BrewCatalog() {
        methods = new ArrayList<>();

        List<BrewMethod.Step> pourOverSteps = new ArrayList<>();
        pourOverSteps.add(new BrewMethod.Step("Step 1 – Rinse the Filter", "Rinse with hot water, then discard the rinse water."));
        pourOverSteps.add(new BrewMethod.Step("Step 2 – Bloom the Grounds", "Add medium-fine grounds. Wet with 3× their weight in water; wait 30 sec."));
        pourOverSteps.add(new BrewMethod.Step("Step 3 – Pour and Let It Drain", "Pour the remaining water in slow circles. Let the coffee drain completely."));
        methods.add(new BrewMethod("pour_over", "Pour Over", "3–4 min", 16.0, "1:16",
                "92–96°C", "Medium", R.drawable.ic_brew_pour, pourOverSteps));

        List<BrewMethod.Step> espressoSteps = new ArrayList<>();
        espressoSteps.add(new BrewMethod.Step("Step 1 – Grind Coffee", "Grind coffee beans to a fine consistency."));
        espressoSteps.add(new BrewMethod.Step("Step 2 – Dose the Coffee", "Measure 17g of ground coffee into the portafilter."));
        espressoSteps.add(new BrewMethod.Step("Step 3 – Distribute and Tamp", "Distribute coffee evenly and tamp with consistent pressure."));
        espressoSteps.add(new BrewMethod.Step("Step 4 – Lock the Portafilter", "Secure the portafilter into the espresso machine."));
        espressoSteps.add(new BrewMethod.Step("Step 5 – Extract Espresso", "Start extraction and aim for approximately a 1:2 coffee-to-beverage ratio."));
        methods.add(new BrewMethod("espresso", "Espresso", "25–30 sec", 2.0, "1:2",
                "90–96°C", "Fine", R.drawable.ic_brew_espresso, espressoSteps));

        List<BrewMethod.Step> frenchSteps = new ArrayList<>();
        frenchSteps.add(new BrewMethod.Step("Step 1 – Add Coffee", "Add coarse-ground coffee into the French Press."));
        frenchSteps.add(new BrewMethod.Step("Step 2 – Pour Hot Water", "Pour hot water evenly over the coffee grounds."));
        frenchSteps.add(new BrewMethod.Step("Step 3 – Stir and Bloom", "Stir gently and allow the coffee to bloom."));
        frenchSteps.add(new BrewMethod.Step("Step 4 – Steep", "Place the lid on the French Press and steep for 4–5 minutes."));
        frenchSteps.add(new BrewMethod.Step("Step 5 – Press and Serve", "Slowly press the plunger down and serve immediately."));
        methods.add(new BrewMethod("french_press", "French Press", "4–5 min", 15.0, "1:15",
                "93–96°C", "Coarse", R.drawable.ic_brew_french, frenchSteps));

        List<BrewMethod.Step> aeroSteps = new ArrayList<>();
        aeroSteps.add(new BrewMethod.Step("Step 1 – Prepare the Filter", "Place the paper filter into the AeroPress cap and rinse it."));
        aeroSteps.add(new BrewMethod.Step("Step 2 – Add Coffee", "Add medium-fine ground coffee into the chamber."));
        aeroSteps.add(new BrewMethod.Step("Step 3 – Pour Water", "Pour hot water over the coffee grounds."));
        aeroSteps.add(new BrewMethod.Step("Step 4 – Stir and Steep", "Stir gently and allow the coffee to steep."));
        aeroSteps.add(new BrewMethod.Step("Step 5 – Press", "Attach the cap and slowly press the coffee into your cup."));
        methods.add(new BrewMethod("aeropress", "AeroPress", "2–3 min", 15.0, "1:15",
                "85–92°C", "Medium-Fine", R.drawable.ic_brew_aeropress, aeroSteps));
    }

    public static synchronized BrewCatalog getInstance() {
        if (instance == null) {
            instance = new BrewCatalog();
        }
        return instance;
    }

    public List<BrewMethod> getMethods() {
        return Collections.unmodifiableList(methods);
    }

    public BrewMethod findById(String methodId) {
        if (methodId == null) return null;
        for (BrewMethod method : methods) {
            if (method.getId().equals(methodId)) {
                return method;
            }
        }
        return null;
    }

    public List<BrewMethod> getFavoriteMethods(BrewFavoriteManager favoriteManager) {
        List<BrewMethod> favorites = new ArrayList<>();
        if (favoriteManager == null) return favorites;
        for (BrewMethod method : methods) {
            if (favoriteManager.isFavorite(method.getId())) {
                favorites.add(method);
            }
        }
        return favorites;
    }
}
