package com.huawei.agconnect.config.impl;

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class k extends j {
    private final Map<String, String> a;
    private final Object b;
    private g c;
    private boolean d;
    private final String e;

    k(Context r4, String r5) {
        super(r4, r5);
        this.a = new HashMap();
        this.b = new Object();
        this.d = true;
        this.e = r5;
        String r6 = a("/AD91D45E3E72DB6989DDCB13287E75061FABCB933D886E6C6ABEF0939B577138");     // Catch: Throwable -> L11
        String r7 = a("/B314B3BF013DF5AC4134E880AF3D2B7C9FFBE8F0305EAC1C898145E2BCF1F21C");     // Catch: Throwable -> L11
        String r0 = a("/C767BD8FDF53E53D059BE95B09E2A71056F5F180AECC62836B287ACA5793421B");     // Catch: Throwable -> L11
        String r1 = a("/DCB3E6D4C2CF80F30D89CDBC412C964DA8381BB84668769391FBCC3E329AD0FD");     // Catch: Throwable -> L11
        if (r6 == null) goto L9;
        if (r7 == null) goto L9;
        if (r0 == null) goto L9;
        if (r1 == null) goto L9;
        this.c = new f(r6, r7, r0, r1);     // Catch: Throwable -> L11
    L13:
        return;
    L9:
        this.d = false;     // Catch: Throwable -> L11
    L11:
        Log.e("SecurityResourcesReader", "Exception when reading the 'K&I' for 'Config'.");
        this.c = null;
    }

    private String a(String r2) {
        return super.a(r2, null);
    }

    @Override // com.huawei.agconnect.config.impl.j, com.huawei.agconnect.config.impl.d
    public String a(String r4, String r5) {
        if (this.d == true) goto L9;
        String r6 = a(r4);
        if (r6 != null) goto L7;
        return r5;
    L7:
        return r6;
    L9:
        if (this.c != null) goto L12;
        Log.e("SecurityResourcesReader", "KEY is null return def directly");
        return r5;
    L12:
        Object r0 = this.b;
        monitor-enter(r0);
        String r1 = this.a.get(r4);     // Catch: Throwable -> L25
        if (r1 == null) goto L18;
        monitor-exit(r0);     // Catch: Throwable -> L25
        return r1;
    L18:
        String r2 = a(r4);     // Catch: Throwable -> L25
        if (r2 != null) goto L22;
        monitor-exit(r0);     // Catch: Throwable -> L25
        return r5;
    L22:
        String r7 = this.c.a(r2, r5);     // Catch: Throwable -> L25
        this.a.put(r4, r7);     // Catch: Throwable -> L25
        monitor-exit(r0);     // Catch: Throwable -> L25
        return r7;
    L25:
        th = move-exception;
        throw th;
    }

    public String toString() {
        return "SecurityResourcesReader{mKey=, encrypt=" + this.d + '}';
    }
}
