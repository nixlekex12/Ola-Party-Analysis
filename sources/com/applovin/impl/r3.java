package com.applovin.impl;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public abstract class r3 {
    public static int a(int r1, Context r2) {
        if (x3.g() == false) goto L7;
        return androidx.core.content.c.a(r2, r1);
    L7:
        return r2.getResources().getColor(r1);
    }
}
