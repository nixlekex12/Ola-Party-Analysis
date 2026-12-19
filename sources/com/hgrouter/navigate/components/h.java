package com.hgrouter.navigate.components;

import android.app.Activity;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes3.dex */
public class h {
    private static boolean a(Class r1) {
        if (r1 != null) goto L4;
    L8:
        return false;
    L4:
        if (Activity.class.isAssignableFrom(r1) == false) goto L8;
        if (Modifier.isAbstract(r1.getModifiers()) == true) goto L8;
        return true;
    }

    public static com.hgrouter.navigate.core.f b(Object r0, boolean r1, com.hgrouter.navigate.core.g... r2) {
        com.hgrouter.navigate.core.f r3 = c(r0);
        if (r3 == null) goto L7;
        if (r1 == true) goto L6;
        r3.a(com.hgrouter.navigate.common.d.a);
    L6:
        r3.b(r2);
    L7:
        return r3;
    }

    private static com.hgrouter.navigate.core.f c(Object r1) {
        if ((r1 instanceof com.hgrouter.navigate.core.f) == false) goto L7;
        return (com.hgrouter.navigate.core.f) r1;
    L7:
        if ((r1 instanceof String) == false) goto L11;
        return new com.hgrouter.navigate.activity.b((String) r1);
    L11:
        if ((r1 instanceof Class) == false) goto L16;
        Class r2 = (Class) r1;
        if (a(r2) == true) goto L15;
        return null;
    L15:
        return new com.hgrouter.navigate.activity.c(r2);
    L16:
        return null;
    }
}
