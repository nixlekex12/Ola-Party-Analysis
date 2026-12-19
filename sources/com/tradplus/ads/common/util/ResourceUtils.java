package com.tradplus.ads.common.util;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class ResourceUtils {
    public ResourceUtils() {
    }

    public static int getDrawableByName(Context r2, String r3) {
        return r2.getResources().getIdentifier(r3, "drawable", r2.getPackageName());
    }

    public static int getLayoutIdByName(Context r2, String r3) {
        return r2.getResources().getIdentifier(r3, "layout", r2.getPackageName());
    }

    public static int getStringByName(Context r2, String r3) {
        return r2.getResources().getIdentifier(r3, "string", r2.getPackageName());
    }

    public static int getStyleIdByName(Context r2, String r3) {
        return r2.getResources().getIdentifier(r3, "style", r2.getPackageName());
    }

    public static int getViewIdByName(Context r2, String r3) {
        return r2.getResources().getIdentifier(r3, "id", r2.getPackageName());
    }
}
