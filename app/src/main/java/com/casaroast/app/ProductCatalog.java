package com.casaroast.app;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Central product catalog shared by Shop, Product Detail and Favorites.
 * Keeping the sample data here prevents duplicate product records from drifting
 * apart between screens.
 */
public final class ProductCatalog {
    private static ProductCatalog instance;

    private final List<CoffeeProduct> products;

    private ProductCatalog() {
        products = new ArrayList<>();
        products.add(new CoffeeProduct(
                "yirgacheffe_kochere",
                "Yirgacheffe Kochere",
                "Ethiopia",
                "Light",
                4.9,
                128,
                "$14.50",
                R.drawable.img_product_yirgacheffe,
                "2,000 - 2,200m",
                "Washed",
                "Jasmine, Bergamot, Lemon Blossom"));

        products.add(new CoffeeProduct(
                "colombia_supremo",
                "Colombia Supremo",
                "Colombia",
                "Medium",
                4.8,
                96,
                "$13.00",
                R.drawable.img_product_colombia,
                "1,500 - 1,800m",
                "Washed",
                "Caramel, Milk Chocolate, Green Apple"));

        products.add(new CoffeeProduct(
                "brazil_santos",
                "Brazil Santos",
                "Brazil",
                "Medium",
                4.7,
                112,
                "$12.00",
                R.drawable.img_product_brazil,
                "1,000 - 1,300m",
                "Natural",
                "Roasted Nuts, Cocoa, Subtle Sweetness"));

        products.add(new CoffeeProduct(
                "sumatra_mandheling",
                "Sumatra Mandheling",
                "Indonesia",
                "Dark",
                4.9,
                84,
                "$15.00",
                R.drawable.img_product_sumatra,
                "1,200 - 1,600m",
                "Wet-Hulled",
                "Dark Chocolate, Earthy, Cedar"));

        products.add(new CoffeeProduct(
                "kenya_aa",
                "Kenya AA",
                "Kenya",
                "Light",
                5.0,
                142,
                "$16.50",
                R.drawable.img_product_kenya,
                "1,700 - 2,100m",
                "Washed",
                "Blackcurrant, Grapefruit, Winey"));

        products.add(new CoffeeProduct(
                "guatemala_antigua",
                "Guatemala Antigua",
                "Guatemala",
                "Medium",
                4.8,
                105,
                "$14.00",
                R.drawable.img_product_guatemala,
                "1,500 - 1,700m",
                "Washed",
                "Cocoa, Spice, Subtle Floral"));
    }

    public static synchronized ProductCatalog getInstance() {
        if (instance == null) {
            instance = new ProductCatalog();
        }
        return instance;
    }

    public List<CoffeeProduct> getProducts() {
        return Collections.unmodifiableList(products);
    }

    public CoffeeProduct findById(String productId) {
        if (productId == null) return null;
        for (CoffeeProduct product : products) {
            if (product.getId().equals(productId)) {
                return product;
            }
        }
        return null;
    }

    public CoffeeProduct findByName(String name) {
        if (name == null) return null;
        for (CoffeeProduct product : products) {
            if (product.getName().equalsIgnoreCase(name)) {
                return product;
            }
        }
        return null;
    }

    public List<CoffeeProduct> getFavoriteProducts(FavoriteManager favoriteManager) {
        List<CoffeeProduct> favorites = new ArrayList<>();
        if (favoriteManager == null) return favorites;
        for (CoffeeProduct product : products) {
            if (favoriteManager.isProductFavorite(product.getId())) {
                favorites.add(product);
            }
        }
        return favorites;
    }
}
