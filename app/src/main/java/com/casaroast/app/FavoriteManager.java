package com.casaroast.app;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * Single source of truth for saved coffee products.
 *
 * Favorites are persisted as stable product ids (never adapter positions) in
 * SharedPreferences so they survive activity recreation and app restarts.
 */
public class FavoriteManager {
    private static final String PREF_NAME = "casaroast_favorites_pref";
    private static final String KEY_FAV_PRODUCT_IDS = "fav_product_ids";
    private static final String KEY_LEGACY_FAV_PRODUCT_NAMES = "fav_product_names";

    private static FavoriteManager instance;

    private final SharedPreferences prefs;

    private FavoriteManager(Context context) {
        prefs = context.getApplicationContext()
                .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        migrateLegacyNamesIfNeeded();
    }

    public static synchronized void init(Context context) {
        getInstance(context);
    }

    public static synchronized FavoriteManager getInstance(Context context) {
        if (instance == null) {
            instance = new FavoriteManager(context.getApplicationContext());
        }
        return instance;
    }

    public static synchronized FavoriteManager getInstance() {
        return instance;
    }

    public Set<String> getFavoriteProductIds() {
        Set<String> stored = prefs.getStringSet(KEY_FAV_PRODUCT_IDS, Collections.emptySet());
        return new HashSet<>(stored);
    }

    public boolean isProductFavorite(String productId) {
        if (productId == null) return false;
        return getFavoriteProductIds().contains(productId);
    }

    public boolean isProductFavorite(CoffeeProduct product) {
        return product != null && isProductFavorite(product.getId());
    }

    public boolean toggleProductFavorite(String productId) {
        if (productId == null || productId.isEmpty()) return false;
        Set<String> favorites = getFavoriteProductIds();
        boolean nowFavorite;
        if (favorites.contains(productId)) {
            favorites.remove(productId);
            nowFavorite = false;
        } else {
            favorites.add(productId);
            nowFavorite = true;
        }
        prefs.edit().putStringSet(KEY_FAV_PRODUCT_IDS, favorites).apply();
        return nowFavorite;
    }

    public void setProductFavorite(String productId, boolean favorite) {
        if (productId == null || productId.isEmpty()) return;
        Set<String> favorites = getFavoriteProductIds();
        boolean changed = favorite ? favorites.add(productId) : favorites.remove(productId);
        if (changed) {
            prefs.edit().putStringSet(KEY_FAV_PRODUCT_IDS, favorites).apply();
        }
    }

    public int getFavoriteProductCount() {
        return getFavoriteProductIds().size();
    }

    public void clearAllProductFavorites() {
        prefs.edit().remove(KEY_FAV_PRODUCT_IDS).remove(KEY_LEGACY_FAV_PRODUCT_NAMES).apply();
    }

    private void migrateLegacyNamesIfNeeded() {
        Set<String> legacyNames = prefs.getStringSet(KEY_LEGACY_FAV_PRODUCT_NAMES, null);
        if (legacyNames == null || legacyNames.isEmpty()) {
            return;
        }

        Set<String> favorites = getFavoriteProductIds();
        for (String legacyName : legacyNames) {
            favorites.add(CoffeeProduct.idFromName(legacyName));
        }

        prefs.edit()
                .putStringSet(KEY_FAV_PRODUCT_IDS, favorites)
                .remove(KEY_LEGACY_FAV_PRODUCT_NAMES)
                .apply();
    }
}
