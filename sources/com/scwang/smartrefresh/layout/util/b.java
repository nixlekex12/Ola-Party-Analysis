package com.scwang.smartrefresh.layout.util;

import android.content.res.Resources;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    public float a;

    public b() {
        this.a = Resources.getSystem().getDisplayMetrics().density;
    }

    public static int b(float r1) {
        return (int) ((r1 * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static float c(int r1) {
        return r1 / Resources.getSystem().getDisplayMetrics().density;
    }

    public int a(float r2) {
        return (int) ((r2 * this.a) + 0.5f);
    }
}
