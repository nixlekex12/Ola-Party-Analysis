package com.google.android.material.elevation;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.core.graphics.c;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialAttributes;
import com.live.party.R;

/* JADX INFO: loaded from: classes3.dex */
public class ElevationOverlayProvider {
    private final int colorSurface;
    private final float displayDensity;
    private final int elevationOverlayColor;
    private final boolean elevationOverlayEnabled;

    public ElevationOverlayProvider(@NonNull Context r3) {
        this.elevationOverlayEnabled = MaterialAttributes.resolveBoolean(r3, R.attr.elevationOverlayEnabled, false);
        this.elevationOverlayColor = MaterialColors.getColor(r3, R.attr.elevationOverlayColor, 0);
        this.colorSurface = MaterialColors.getColor(r3, R.attr.colorSurface, 0);
        this.displayDensity = r3.getResources().getDisplayMetrics().density;
    }

    private boolean isThemeSurfaceColor(@ColorInt int r2) {
        if (c.f(r2, 255) != this.colorSurface) goto L5;
        return true;
    L5:
        return false;
    }

    public int calculateOverlayAlpha(float r2) {
        return Math.round(calculateOverlayAlphaFraction(r2) * 255.0f);
    }

    public float calculateOverlayAlphaFraction(float r4) {
        float r0 = this.displayDensity;
        if (r0 > 0.0f) goto L5;
    L9:
        return 0.0f;
    L5:
        if (r4 <= 0.0f) goto L9;
        return Math.min(((((float) Math.log1p(r4 / r0)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    @ColorInt
    public int compositeOverlay(@ColorInt int r3, float r4) {
        float r5 = calculateOverlayAlphaFraction(r4);
        int r0 = Color.alpha(r3);
        return c.f(MaterialColors.layer(c.f(r3, 255), this.elevationOverlayColor, r5), r0);
    }

    @ColorInt
    public int compositeOverlay(@ColorInt int r1, float r2, @NonNull View r3) {
        return compositeOverlay(r1, r2 + getParentAbsoluteElevation(r3));
    }

    @ColorInt
    public int compositeOverlayIfNeeded(@ColorInt int r2, float r3) {
        if (this.elevationOverlayEnabled == true) goto L5;
        return r2;
    L5:
        if (isThemeSurfaceColor(r2) == true) goto L7;
        return r2;
    L7:
        return compositeOverlay(r2, r3);
    }

    @ColorInt
    public int compositeOverlayIfNeeded(@ColorInt int r1, float r2, @NonNull View r3) {
        return compositeOverlayIfNeeded(r1, r2 + getParentAbsoluteElevation(r3));
    }

    @ColorInt
    public int compositeOverlayWithThemeSurfaceColorIfNeeded(float r2) {
        return compositeOverlayIfNeeded(this.colorSurface, r2);
    }

    @ColorInt
    public int compositeOverlayWithThemeSurfaceColorIfNeeded(float r1, @NonNull View r2) {
        return compositeOverlayWithThemeSurfaceColorIfNeeded(r1 + getParentAbsoluteElevation(r2));
    }

    public float getParentAbsoluteElevation(@NonNull View r1) {
        return ViewUtils.getParentAbsoluteElevation(r1);
    }

    @ColorInt
    public int getThemeElevationOverlayColor() {
        return this.elevationOverlayColor;
    }

    @ColorInt
    public int getThemeSurfaceColor() {
        return this.colorSurface;
    }

    public boolean isThemeElevationOverlayEnabled() {
        return this.elevationOverlayEnabled;
    }
}
