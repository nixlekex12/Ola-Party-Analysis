package com.applovin.exoplayer2.ui;

import android.graphics.Color;
import com.applovin.impl.yp;

/* JADX INFO: loaded from: classes.dex */
abstract class c {
    public static String a(int r7) {
        return yp.a("rgba(%d,%d,%d,%.3f)", new Object[]{Integer.valueOf(Color.red(r7)), Integer.valueOf(Color.green(r7)), Integer.valueOf(Color.blue(r7)), Double.valueOf(((double) Color.alpha(r7)) / 255.0d)});
    }

    public static String a(String r2) {
        return "." + r2 + ",." + r2 + " *";
    }
}
