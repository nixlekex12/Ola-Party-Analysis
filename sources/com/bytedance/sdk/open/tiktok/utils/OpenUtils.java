package com.bytedance.sdk.open.tiktok.utils;

import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public class OpenUtils {
    public OpenUtils() {
    }

    public static String[] arrayUnique(String[] r2) {
        if (r2 != null) goto L10;
    L9:
        return r2;
    L10:
    L7:
        e = move-exception;
        e.printStackTrace();
        goto L9
    L4:
        if (r2.length <= 0) goto L9;
        return (String[]) new HashSet(new ArrayList(Arrays.asList(r2))).toArray(new String[0]);
    }

    public static void setViewVisibility(View r1, int r2) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (r1.getVisibility() != r2) goto L6;
        return;
    L6:
        if (visibilityValid(r2) == false) goto L12;
        r1.setVisibility(r2);
        return;
    }

    private static boolean visibilityValid(int r1) {
        if (r1 != 0) goto L4;
    L9:
        return true;
    L4:
        if (r1 == 8) goto L9;
        if (r1 == 4) goto L9;
        return false;
    }
}
