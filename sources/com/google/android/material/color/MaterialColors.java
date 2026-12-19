package com.google.android.material.color;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.core.graphics.c;
import com.google.android.material.resources.MaterialAttributes;

/* JADX INFO: loaded from: classes3.dex */
public class MaterialColors {
    private MaterialColors() {
    }

    @ColorInt
    public static int compositeARGBWithAlpha(@ColorInt int r1, @IntRange int r2) {
        return c.f(r1, (Color.alpha(r1) * r2) / 255);
    }

    @ColorInt
    public static int getColor(@NonNull Context r0, @AttrRes int r1, @ColorInt int r2) {
        TypedValue r3 = MaterialAttributes.resolve(r0, r1);
        if (r3 != null) goto L5;
        return r2;
    L5:
        return r3.data;
    }

    @ColorInt
    public static int getColor(Context r0, @AttrRes int r1, String r2) {
        return MaterialAttributes.resolveOrThrow(r0, r1, r2);
    }

    @ColorInt
    public static int getColor(@NonNull View r0, @AttrRes int r1) {
        return MaterialAttributes.resolveOrThrow(r0, r1);
    }

    @ColorInt
    public static int getColor(@NonNull View r0, @AttrRes int r1, @ColorInt int r2) {
        return getColor(r0.getContext(), r1, r2);
    }

    @ColorInt
    public static int layer(@ColorInt int r0, @ColorInt int r1) {
        return c.c(r1, r0);
    }

    @ColorInt
    public static int layer(@ColorInt int r1, @ColorInt int r2, @FloatRange float r3) {
        return layer(r1, c.f(r2, Math.round(Color.alpha(r2) * r3)));
    }

    @ColorInt
    public static int layer(@NonNull View r1, @AttrRes int r2, @AttrRes int r3) {
        return layer(r1, r2, r3, 1.0f);
    }

    @ColorInt
    public static int layer(@NonNull View r0, @AttrRes int r1, @AttrRes int r2, @FloatRange float r3) {
        return layer(getColor(r0, r1), getColor(r0, r2), r3);
    }
}
