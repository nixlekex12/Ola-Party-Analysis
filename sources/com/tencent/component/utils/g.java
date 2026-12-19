package com.tencent.component.utils;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class g {
    public static float a(String r1, float r2) {
        if (TextUtils.isEmpty(r1) == false) goto L8;
    L6:
        return r2;
    L8:
        return Float.parseFloat(r1);
    }

    public static int b(String r1, int r2) {
        if (TextUtils.isEmpty(r1) == false) goto L8;
    L6:
        return r2;
    L8:
        return Integer.parseInt(r1);
    }
}
