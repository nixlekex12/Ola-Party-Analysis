package com.applovin.impl;

import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public class jd extends ed {
    public final int c;
    public final boolean d;

    public jd(Throwable r1, fd r2, Surface r3) {
        super(r1, r2);
        this.c = System.identityHashCode(r3);
        if (r3 != null) goto L5;
    L8:
        boolean r4 = true;
    L9:
        this.d = r4;
        return;
    L5:
        if (r3.isValid() == true) goto L8;
        r4 = false;
        goto L9
    }
}
