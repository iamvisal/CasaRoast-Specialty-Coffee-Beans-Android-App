package com.casaroast.app;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Persists favorite brew guides by their stable method id.
 */
public class BrewFavoriteManager {
    private static final String PREF_NAME = "brew_favorites_pref";

    private final SharedPreferences prefs;

    public BrewFavoriteManager(Context context) {
        prefs = context.getApplicationContext()
                .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public boolean isFavorite(String methodId) {
        if (methodId == null) return false;
        return prefs.getBoolean(methodId, false);
    }

    public void setFavorite(String methodId, boolean favorite) {
        if (methodId == null) return;
        prefs.edit().putBoolean(methodId, favorite).apply();
    }

    public Set<String> getFavoriteMethodIds() {
        Set<String> favorites = new HashSet<>();
        for (Map.Entry<String, ?> entry : prefs.getAll().entrySet()) {
            Object value = entry.getValue();
            if (value instanceof Boolean && (Boolean) value) {
                favorites.add(entry.getKey());
            }
        }
        return favorites;
    }

    public int getFavoriteCount() {
        return getFavoriteMethodIds().size();
    }

    public void clearAllFavorites() {
        prefs.edit().clear().apply();
    }
}
