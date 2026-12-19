package com.inmobi.media;

import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class d5 {

    @NotNull
    public static final d5 a = null;

    static {
        a = new d5();
    }

    public d5() {
    }

    @NotNull
    public final Map<String, String> a() {
        HashMap r0 = new HashMap();
        r0.put("mk-version", wc.a());     // Catch: Exception -> L18
        Boolean r1 = be.a.c();     // Catch: Exception -> L18
        if (r1 != null) goto L6;
    L10:
        r0.put("ts", String.valueOf(Calendar.getInstance().getTimeInMillis()));     // Catch: Exception -> L18
        Calendar r2 = Calendar.getInstance();     // Catch: Exception -> L18
        r0.put("tz", String.valueOf(r2.get(15) + r2.get(16)));     // Catch: Exception -> L18
        xc.a.getClass();     // Catch: Exception -> L18
        HashMap r3 = new HashMap();     // Catch: Exception -> L18
        if (xc.e == false) goto L16;
        String r4 = xc.d;     // Catch: Exception -> L18
        if (r4 == null) goto L16;
        r3.put("u-s-id", r4);     // Catch: Exception -> L18
    L16:
        r0.putAll(r3);     // Catch: Exception -> L18
    L20:
        return r0;
    L6:
        if (r1.booleanValue() == false) goto L8;
        String r5 = "1";
    L9:
        r0.put("u-id-adt", r5);     // Catch: Exception -> L18
        goto L10
    L8:
        r5 = "0";
    L18:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("d5", "TAG");
        Intrinsics.o("SDK encountered unexpected error in getting UID info; ", e.getMessage());
        goto L20
    }
}
