package com.google.android.libraries.places.internal;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.ColorInt;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhn {
    @ColorInt
    public static int zza(@ColorInt int r0, @ColorInt int r1, @ColorInt int r2) {
        if (zzc(r0, r1, r2) == false) goto L5;
        return r2;
    L5:
        return r1;
    }

    public static void zzb(ImageView r3, @ColorInt int r4) {
        Drawable r5 = r3.getDrawable();
        int r0 = Color.rgb(Color.red(r4), Color.green(r4), Color.blue(r4));
        Drawable r6 = r5.mutate();
        r6.setColorFilter(r0, PorterDuff.Mode.SRC_ATOP);
        r6.setAlpha(Color.alpha(r4));
    }

    public static boolean zzc(@ColorInt int r6, @ColorInt int r7, @ColorInt int r8) {
        double r0 = zzf(r6);
        double r9 = zze(zzf(r7), r0);
        if (r9 <= 3.0d) goto L6;
        return false;
    L6:
        if (r9 > zze(zzf(r8), r0)) goto L9;
        return true;
    L9:
        return false;
    }

    private static double zzd(double r3) {
        if (r3 > 0.03928d) goto L6;
        return r3 / 12.92d;
    L6:
        return Math.pow((r3 + 0.055d) / 1.055d, 2.4d);
    }

    private static double zze(double r4, double r6) {
        return Math.round(((Math.max(r4, r6) + 0.05d) / (Math.min(r4, r6) + 0.05d)) * 100.0d) / 100.0d;
    }

    private static double zzf(@ColorInt int r8) {
        double r0 = zzd(((double) Color.red(r8)) / 255.0d) * 0.2126d;
        double r4 = zzd(((double) Color.green(r8)) / 255.0d) * 0.7152d;
        double r1 = r0 + r4;
        return r1 + (zzd(((double) Color.blue(r8)) / 255.0d) * 0.0722d);
    }
}
