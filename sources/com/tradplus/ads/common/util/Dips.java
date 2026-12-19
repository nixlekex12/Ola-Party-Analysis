package com.tradplus.ads.common.util;

import android.content.Context;
import android.util.TypedValue;
import com.tradplus.ads.common.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public class Dips {
    public Dips() {
    }

    public static float asFloatPixels(float r1, Context r2) {
        return TypedValue.applyDimension(1, r1, r2.getResources().getDisplayMetrics());
    }

    public static int asIntPixels(float r0, Context r1) {
        return (int) (asFloatPixels(r0, r1) + 0.5f);
    }

    public static float dipsToFloatPixels(float r0, Context r1) {
        return r0 * getDensity(r1);
    }

    public static int dipsToIntPixels(float r0, Context r1) {
        return (int) (dipsToFloatPixels(r0, r1) + 0.5f);
    }

    private static float getDensity(Context r0) {
        return r0.getResources().getDisplayMetrics().density;
    }

    public static float pixelsToFloatDips(float r0, Context r1) {
        return r0 / getDensity(r1);
    }

    public static int pixelsToIntDips(float r0, Context r1) {
        return (int) (pixelsToFloatDips(r0, r1) + 0.5f);
    }

    public static int screenHeightAsIntDips(Context r1) {
        Preconditions.checkNotNull(r1);
        return pixelsToIntDips(r1.getResources().getDisplayMetrics().heightPixels, r1);
    }

    public static int screenWidthAsIntDips(Context r1) {
        Preconditions.checkNotNull(r1);
        return pixelsToIntDips(r1.getResources().getDisplayMetrics().widthPixels, r1);
    }
}
