package com.yy.framework.core.ui;

import android.view.View;

/* JADX INFO: loaded from: classes5.dex */
final class y {
    public static void a(View r4) {
        View.class.getMethod("buildLayer", new Class[0]).invoke(r4, new Object[0]);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.a.d("HardwareUtils", e);
    }

    public static void b(View r2, int r3) {
        if (r3 == 0) goto L10;
        int r0 = 1;
        if (r3 == 1) goto L7;
        r0 = 2;
        if (r3 == 2) goto L7;
        throw new RuntimeException("unsupported layer type");     // Catch: Exception -> L16
    L7:
        Integer r4 = Integer.valueOf(r0);     // Catch: Exception -> L16
    L12:
        if ((-1) != r4.intValue()) goto L14;
        return;
    L14:
        r2.setLayerType(r4.intValue(), null);     // Catch: Exception -> L16
        return;
    L10:
        r4 = 0;     // Catch: Exception -> L16
    L16:
        e = move-exception;
        com.yy.base.a.d("HardwareUtils", e);
    }
}
