package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class na implements ld {
    private final ma.b a;
    private final String b;
    private final boolean c;
    private final Map d;

    public na(String r2, boolean r3, ma.b r4) {
        if (r3 == true) goto L5;
    L8:
        boolean r0 = true;
    L9:
        a1.a(r0);
        this.a = r4;
        this.b = r2;
        this.c = r3;
        this.d = new HashMap();
        return;
    L5:
        if (TextUtils.isEmpty(r2) == false) goto L8;
        r0 = false;
        goto L9
    }

    private static String a(ma.e r3, int r4) {
        int r0 = r3.d;
        if (r0 == 307) goto L7;
        if (r0 == 308) goto L7;
    L16:
        return null;
    L7:
        if (r4 >= 5) goto L16;
        Map r5 = r3.g;
        if (r5 == null) goto L16;
        List r6 = (List) r5.get("Location");
        if (r6 == null) goto L16;
        if (r6.isEmpty() == true) goto L16;
        return (String) r6.get(0);
    }

    private static byte[] a(ma.b r8, String r9, byte[] r10, Map r11) {
        cl r0 = new cl(r8.a());
        j5 r2 = new j5.b().b(r9).a(r11).b(2).a(r10).a(1).a();
        int r12 = 0;
        j5 r13 = r2;
    L24:
        i5 r14 = new i5(r0, r13);     // Catch: Exception -> L18
        byte[] r15 = yp.a(r14);     // Catch: Throwable -> L7 ma.e -> L9
    L5:
        yp.a(r14);     // Catch: Exception -> L18
        return r15;
    L9:
        e = move-exception;
        String r1 = a(e, r12);     // Catch: Throwable -> L7
        if (r1 == null) goto L15;
        r12 = r12 + 1;     // Catch: Throwable -> L7
        r13 = r13.a().b(r1).a();     // Catch: Throwable -> L7
        yp.a(r14);     // Catch: Exception -> L18
        goto L24
    L15:
        throw e;     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        yp.a(r14);     // Catch: Exception -> L18
        throw th;     // Catch: Exception -> L18
    L18:
        e = move-exception;
        throw new md(r2, (Uri) a1.a(r0.h()), r0.e(), r0.g(), e);
    }

    public void a(String r3, String r4) {
        a1.a(r3);
        a1.a(r4);
        Map r0 = this.d;
        monitor-enter(r0);
        this.d.put(r3, r4);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.applovin.impl.ld
    public byte[] a(UUID r8, x7.a r9) {
        String r0 = r9.b();
        if (this.c == false) goto L5;
    L6:
        r0 = this.b;
    L8:
        if (TextUtils.isEmpty(r0) == true) goto L28;
        HashMap r1 = new HashMap();
        UUID r2 = r2.e;
        if (r2.equals(r8) == false) goto L13;
        String r3 = "text/xml";
    L16:
        r1.put("Content-Type", r3);
        if (r2.equals(r8) == false) goto L19;
        r1.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
    L19:
        Map r10 = this.d;
        monitor-enter(r10);
        r1.putAll(this.d);     // Catch: Throwable -> L25
        monitor-exit(r10);     // Catch: Throwable -> L25
        return a(this.a, r0, r9.a(), r1);
    L25:
        th = move-exception;
        throw th;
    L13:
        if (r2.c.equals(r8) == false) goto L15;
        r3 = "application/json";
        goto L16
    L15:
        r3 = "application/octet-stream";
        goto L16
    L28:
        j5.b r11 = new j5.b();
        Uri r4 = Uri.EMPTY;
        throw new md(r11.a(r4).a(), r4, cb.h(), 0, new IllegalStateException("No license URL"));
    L5:
        if (TextUtils.isEmpty(r0) == false) goto L8;
        goto L6
    }

    @Override // com.applovin.impl.ld
    public byte[] a(UUID r3, x7.d r4) {
        return a(this.a, r4.b() + "&signedRequest=" + yp.a(r4.a()), null, Collections.emptyMap());
    }
}
