package com.iab.omid.library.bytedance2.internal;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class f {

    @SuppressLint({"StaticFieldLeak"})
    private static f b;
    private Context a;

    static {
        b = new f();
    }

    private f() {
    }

    public static f b() {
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
