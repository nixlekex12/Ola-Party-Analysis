package com.google.gson.internal.reflect;

import com.google.gson.internal.d;
import java.lang.reflect.AccessibleObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    private static final b a = null;

    static {
        if (d.c() >= 9) goto L5;
        b r0 = new a();
    L6:
        a = r0;
        return;
    L5:
        r0 = new c();
        goto L6
    }

    public b() {
    }

    public static b a() {
        return a;
    }

    public abstract void b(AccessibleObject r1);
}
