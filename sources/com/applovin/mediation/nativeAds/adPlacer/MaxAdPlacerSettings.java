package com.applovin.mediation.nativeAds.adPlacer;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.impl.sdk.t;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
public class MaxAdPlacerSettings {
    private final String a;
    private String b;
    private final Set c;
    private int d;
    private int e;
    private int f;

    public MaxAdPlacerSettings(String r2) {
        this.c = new TreeSet();
        this.d = 0;
        this.e = 256;
        this.f = 4;
        this.a = r2;
    }

    public void addFixedPosition(int r2) {
        this.c.add(Integer.valueOf(r2));
    }

    public String getAdUnitId() {
        return this.a;
    }

    public Set<Integer> getFixedPositions() {
        return this.c;
    }

    public int getMaxAdCount() {
        return this.e;
    }

    public int getMaxPreloadedAdCount() {
        return this.f;
    }

    @Nullable
    public String getPlacement() {
        return this.b;
    }

    public int getRepeatingInterval() {
        return this.d;
    }

    public boolean hasValidPositioning() {
        if (this.c.isEmpty() == true) goto L5;
    L8:
        return true;
    L5:
        if (isRepeatingEnabled() == true) goto L8;
        return false;
    }

    public boolean isRepeatingEnabled() {
        if (this.d < 2) goto L5;
        return true;
    L5:
        return false;
    }

    public void resetFixedPositions() {
        this.c.clear();
    }

    public void setMaxAdCount(int r1) {
        this.e = r1;
    }

    public void setMaxPreloadedAdCount(int r1) {
        this.f = r1;
    }

    public void setPlacement(@Nullable String r1) {
        this.b = r1;
    }

    public void setRepeatingInterval(int r5) {
        if (r5 < 2) goto L5;
        this.d = r5;
        t.g("MaxAdPlacerSettings", "Repeating interval set to " + r5);
        return;
    L5:
        this.d = 0;
        t.j("MaxAdPlacerSettings", "Repeating interval has been disabled, since it has been set to " + r5 + ", which is less than minimum value of 2");
    }

    @NonNull
    public String toString() {
        return "MaxAdPlacerSettings{adUnitId='" + this.a + "', fixedPositions=" + this.c + ", repeatingInterval=" + this.d + ", maxAdCount=" + this.e + ", maxPreloadedAdCount=" + this.f + '}';
    }
}
