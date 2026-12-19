package com.yy.base.utils;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import androidx.annotation.ColorInt;

/* JADX INFO: loaded from: classes5.dex */
public class p {
    public static Drawable a(int r1) throws Resources.NotFoundException {
        return com.yy.base.b.a().getResources().getDrawable(r1);
    L4:
        e = move-exception;
        throw e;
    }

    public static GradientDrawable b(int r1) {
        GradientDrawable r0 = new GradientDrawable();
        r0.setCornerRadius(w0.d(r1));
        return r0;
    }

    public static GradientDrawable c(int r0, @ColorInt int r1) {
        GradientDrawable r2 = b(r0);
        r2.setColor(r1);
        return r2;
    }

    public static GradientDrawable d(int r1, int[] r2, GradientDrawable.Orientation r3) {
        GradientDrawable r0 = new GradientDrawable();
        r0.setCornerRadius(w0.d(r1));
        r0.setColors(r2);
        r0.setGradientType(0);
        r0.setOrientation(r3);
        return r0;
    }
}
