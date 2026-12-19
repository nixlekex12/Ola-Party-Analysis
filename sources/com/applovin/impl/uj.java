package com.applovin.impl;

import android.os.SystemClock;
import com.applovin.mediation.MaxAdFormat;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class uj {
    private final com.applovin.impl.sdk.k a;
    private final Map b;
    private final Object c;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[b.values().length];
            a = r0;
            r0[b.a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            a[b.b.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            a[b.c.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    public static final enum b extends Enum {
        public static final b a = null;
        public static final b b = null;
        public static final b c = null;
        private static final /* synthetic */ b[] d = null;

        static {
            a = new b("AD_FORMAT", 0);
            b = new b("AD_UNIT_ID", 1);
            c = new b("ALL", 2);
            d = a();
        }

        private b(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ b[] a() {
            return new b[]{a, b, c};
        }

        public static b valueOf(String r1) {
            return (b) Enum.valueOf(b.class, r1);
        }

        public static b[] values() {
            return (b[]) d.clone();
        }
    }

    private static class c {
        private final vj a;
        private final long b;
        private final long c;

        private c(vj r1, long r2) {
            this.a = r1;
            this.b = r2;
            this.c = SystemClock.elapsedRealtime();
        }

        /* synthetic */ c(vj r1, long r2, a r4) {
            this(r1, r2);
        }

        static /* synthetic */ boolean a(c r0) {
            return r0.d();
        }

        static /* synthetic */ vj b(c r0) {
            return r0.a;
        }

        private boolean d() {
            if ((SystemClock.elapsedRealtime() - this.c) <= this.b) goto L5;
            return true;
        L5:
            return false;
        }

        public long a() {
            return this.c;
        }

        protected boolean a(Object r1) {
            return r1 instanceof c;
        }

        public long b() {
            return this.b;
        }

        public vj c() {
            return this.a;
        }

        public boolean equals(Object r8) {
            if (r8 != this) goto L6;
            return true;
        L6:
            if ((r8 instanceof c) == true) goto L8;
            return false;
        L8:
            c r9 = (c) r8;
            if (r9.a(this) == true) goto L12;
            return false;
        L12:
            if (b() == r9.b()) goto L15;
            return false;
        L15:
            if (a() == r9.a()) goto L17;
            return false;
        L17:
            vj r1 = c();
            vj r10 = r9.c();
            if (r1 != null) goto L22;
            if (r10 != null) goto L23;
        L24:
            return true;
        L23:
            return false;
        L22:
            if (r1.equals(r10) == true) goto L24;
            goto L23
        }

        public int hashCode() {
            long r0 = b();
            int r1 = ((int) (r0 ^ (r0 >>> 32))) + 59;
            long r3 = a();
            int r2 = (r1 * 59) + ((int) ((r3 >>> 32) ^ r3));
            vj r4 = c();
            int r5 = r2 * 59;
            if (r4 != null) goto L5;
            int r6 = 43;
        L7:
            return r5 + r6;
        L5:
            r6 = r4.hashCode();
            goto L7
        }

        public String toString() {
            return "SignalCacheManager.SignalWrapper(signal=" + c() + ", expirationTimeMillis=" + b() + ", cacheTimestampMillis=" + a() + ")";
        }
    }

    public uj(com.applovin.impl.sdk.k r2) {
        this.b = new HashMap();
        this.c = new Object();
        this.a = r2;
    }

    private String a(wj r4, String r5, MaxAdFormat r6) {
        String r0 = r4.c();
        int r7 = a.a[r4.s().ordinal()];
        if (r7 != 1) goto L5;
        StringBuilder r8 = new StringBuilder();
        r8.append(r0);
        r8.append("_");
        r5 = r6.getLabel();
    L8:
        r8.append(r5);
        return r8.toString();
    L5:
        if (r7 == 2) goto L7;
        return r0;
    L7:
        r8 = new StringBuilder();
        r8.append(r0);
        r8.append("_");
        goto L8
    }

    public void a(vj r6, wj r7, String r8, MaxAdFormat r9) {
        if (r6 != null) goto L4;
        return;
    L4:
        long r0 = r7.t();
        if (r0 > 0) goto L7;
        return;
    L7:
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L10;
        this.a.L().a("SignalCacheManager", "Caching signal for: " + r7);
    L10:
        String r10 = a(r7, r8, r9);
        c r11 = new c(r6, r0, null);
        Object r12 = this.c;
        monitor-enter(r12);
        this.b.put(r10, r11);     // Catch: Throwable -> L15
        monitor-exit(r12);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    }

    public vj b(wj r5, String r6, MaxAdFormat r7) {
        String r8 = a(r5, r6, r7);
        Object r9 = this.c;
        monitor-enter(r9);
        c r0 = (c) this.b.get(r8);     // Catch: Throwable -> L19
        if (r0 != null) goto L9;
        monitor-exit(r9);     // Catch: Throwable -> L19
        return null;
    L9:
        if (c.a(r0) == false) goto L13;
        this.b.remove(r8);     // Catch: Throwable -> L19
        monitor-exit(r9);     // Catch: Throwable -> L19
        return null;
    L13:
        this.a.L();     // Catch: Throwable -> L19
        if (com.applovin.impl.sdk.t.a() == false) goto L16;
        this.a.L().a("SignalCacheManager", "Returning cached signal for: " + r5);     // Catch: Throwable -> L19
    L16:
        vj r10 = c.b(r0);     // Catch: Throwable -> L19
        monitor-exit(r9);     // Catch: Throwable -> L19
        return r10;
    L19:
        th = move-exception;
        throw th;
    }
}
