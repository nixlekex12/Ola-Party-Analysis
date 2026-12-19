package com.iab.omid.library.tradplus.internal;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class g {

    @SuppressLint({"StaticFieldLeak"})
    private static g b;
    private Context a;

    static {
        b = new g();
    }

    private g() {
    }

    public static g b() {
        return b;
    }

    public Context a() {
        return this.a;
    }

    public void a(Context r1) {
        if (r1 == null) goto L4;
        Context r2 = r1.getApplicationContext();
    L5:
        this.a = r2;
        return;
    L4:
        r2 = null;
        goto L5
    }
}
