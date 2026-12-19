package com.applovin.impl;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class te {
    private static final HashMap b = null;
    private static final HashMap c = null;
    private static final HashMap d = null;
    private final com.applovin.impl.sdk.k a;

    static {
        b = new HashMap();
        c = new HashMap();
        d = new HashMap();
    }

    public te(com.applovin.impl.sdk.k r1) {
        this.a = r1;
    }

    private static /* synthetic */ Long a(Long r4) {
        long r0 = 1;
        if (r4 == null) goto L7;
        r0 = 1 + r4.longValue();
    L7:
        return Long.valueOf(r0);
    }

    private static /* synthetic */ Long a(Long r0, Long r1) {
        return r0;
    }

    private HashMap a(se.a r2) {
        if (r2 != se.a.a) goto L7;
        return b;
    L7:
        if (r2 != se.a.b) goto L11;
        return c;
    L11:
        return d;
    }

    private boolean a(re r3, se r4, re.a r5) {
        if (r3 != null) goto L8;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.a.L().b("MediationStatsManager", "Failed to update stat, no stat provided");
    L7:
        return false;
    L8:
        if (r4 != null) goto L13;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L12;
        this.a.L().b("MediationStatsManager", "Failed to update stat, no dimension key provided");
    L12:
        return false;
    L13:
        if (r5 != null) goto L18;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L17;
        this.a.L().b("MediationStatsManager", "Failed to update stat, no stat updater provided");
    L17:
        return false;
    L18:
        return true;
    }

    public static /* synthetic */ Long b(Long r0, Long r1) {
        return a(r0, r1);
    }

    private void b(re r3, se r4, re.a r5) {
        if (a(r3, r4, r5) == true) goto L5;
        return;
    L5:
        String r0 = r4.b();
        HashMap r6 = a(r4.a());
        monitor-enter(r6);
    L14:
        th = move-exception;
        throw th;
    L8:
        if (r6.containsKey(r0) == false) goto L10;
        HashMap r1 = (HashMap) r6.get(r0);     // Catch: Throwable -> L14
    L11:
        r1.put(r3, r5.a(r1.get(r3)));     // Catch: Throwable -> L14
        monitor-exit(r6);     // Catch: Throwable -> L14
        return;
    L10:
        HashMap r2 = new HashMap();     // Catch: Throwable -> L14
        r6.put(r0, r2);     // Catch: Throwable -> L14
        r1 = r2;
        goto L11
    }

    public static /* synthetic */ Long c(Long r0) {
        return a(r0);
    }

    public Map a(re r5, se.a r6) {
        HashMap r7 = a(r6);
        HashMap r0 = new HashMap();
        monitor-enter(r7);
        Iterator r1 = r7.keySet().iterator();     // Catch: Throwable -> L10
    L6:
        if (r1.hasNext() == false) goto L8;
        String r2 = (String) r1.next();     // Catch: Throwable -> L10
        r0.put(r2, ((HashMap) r7.get(r2)).get(r5));     // Catch: Throwable -> L10
        goto L6
    L8:
        monitor-exit(r7);     // Catch: Throwable -> L10
        return r0;
    L10:
        th = move-exception;
        throw th;
    }

    public void a(re r2, se r3) {
        b(r2, r3, new t70());
    }

    public void a(re r2, se r3, final Long r4) {
        b(r2, r3, new s70(r4));
    }
}
