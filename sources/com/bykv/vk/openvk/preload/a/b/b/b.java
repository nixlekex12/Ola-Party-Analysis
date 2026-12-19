package com.bykv.vk.openvk.preload.a.b.b;

import com.bykv.vk.openvk.preload.a.b.e;
import java.lang.reflect.AccessibleObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    private static final b a = null;

    static {
        if (e.a() >= 9) goto L5;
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

    public abstract void a(AccessibleObject r1);
}
