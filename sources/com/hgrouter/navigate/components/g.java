package com.hgrouter.navigate.components;

import android.content.Intent;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class g {
    public static boolean a;

    static {
    }

    public static int a(@NonNull com.hgrouter.navigate.core.h r1) {
        return b(r1, 2);
    }

    public static int b(@NonNull com.hgrouter.navigate.core.h r1, int r2) {
        return r1.f("com.hgrouter.navigate.from", r2);
    }

    public static void c(Intent r2, com.hgrouter.navigate.core.h r3) {
        if (r2 == null) goto L8;
        if (r3 == null) goto L9;
        Integer r4 = (Integer) r3.c(Integer.class, "com.hgrouter.navigate.from");
        if (r4 == null) goto L10;
        d(r2, r4.intValue());
        return;
    L10:
        return;
    L9:
        return;
    }

    public static void d(Intent r1, int r2) {
        if (r1 == null) goto L5;
        r1.putExtra("com.hgrouter.navigate.from", r2);
        return;
    }

    public static boolean e(com.hgrouter.navigate.core.h r2, boolean r3) {
        if (a == true) goto L10;
        if (r3 == false) goto L6;
        return true;
    L6:
        if (a(r2) != 1) goto L12;
        return false;
    L12:
        return true;
    L10:
        return true;
    }
}
