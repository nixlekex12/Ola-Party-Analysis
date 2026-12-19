package com.applovin.impl;

import android.os.Handler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class t4 {
    private final com.applovin.impl.sdk.t a;
    private final Handler b;
    private final Set c;
    private final AtomicInteger d;

    static /* synthetic */ class a {
    }

    public interface b {
        void a();

        boolean b();
    }

    private static class c {
        private final String a;
        private final b b;
        private final long c;

        private c(String r1, long r2, b r4) {
            this.a = r1;
            this.c = r2;
            this.b = r4;
        }

        /* synthetic */ c(String r1, long r2, b r4, a r5) {
            this(r1, r2, r4);
        }

        private b a() {
            return this.b;
        }

        static /* synthetic */ String a(c r0) {
            return r0.c();
        }

        private long b() {
            return this.c;
        }

        static /* synthetic */ long b(c r2) {
            return r2.b();
        }

        static /* synthetic */ b c(c r0) {
            return r0.a();
        }

        private String c() {
            return this.a;
        }

        public boolean equals(Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof c) == true) goto L8;
            return false;
        L8:
            String r1 = this.a;
            String r5 = ((c) r4).a;
            if (r1 != null) goto L15;
            if (r5 == null) goto L16;
            return false;
        L16:
            return true;
        L15:
            return r1.equalsIgnoreCase(r5);
        }

        public int hashCode() {
            String r0 = this.a;
            if (r0 != null) goto L7;
            return 0;
        L7:
            return r0.hashCode();
        }

        public String toString() {
            return "CountdownProxy{identifier='" + this.a + "', countdownStepMillis=" + this.c + '}';
        }
    }

    public t4(Handler r2, com.applovin.impl.sdk.k r3) {
        this.c = new HashSet();
        this.d = new AtomicInteger();
        if (r2 == null) goto L10;
        if (r3 == null) goto L8;
        this.b = r2;
        this.a = r3.L();
        return;
    L8:
        throw new IllegalArgumentException("No sdk specified.");
    L10:
        throw new IllegalArgumentException("No handler specified.");
    }

    private void a(final c r3, final int r4) {
        this.b.postDelayed(new c70(this, r3, r4), c.b(r3));
    }

    public static /* synthetic */ void a(t4 r0, c r1, int r2) {
        r0.b(r1, r2);
    }

    private /* synthetic */ void b(c r5, int r6) {
        b r0 = c.c(r5);
        if (r0.b() == false) goto L18;
        if (this.d.get() != r6) goto L15;
        r0.a();     // Catch: Throwable -> L8
        a(r5, r6);
        return;
    L8:
        th = move-exception;
        if (com.applovin.impl.sdk.t.a() == false) goto L12;
        this.a.a("CountdownManager", "Encountered error on countdown step for: " + c.a(r5), th);
    L12:
        a();
        return;
    L15:
        if (com.applovin.impl.sdk.t.a() == false) goto L24;
        this.a.k("CountdownManager", "Killing duplicate countdown from previous generation: " + c.a(r5));
        return;
    L24:
        return;
    L18:
        if (com.applovin.impl.sdk.t.a() == false) goto L26;
        this.a.a("CountdownManager", "Ending countdown for " + c.a(r5));
        return;
    }

    public void a() {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.a.a("CountdownManager", "Removing all countdowns...");
    L5:
        c();
        this.c.clear();
    }

    public void a(String r10, long r11, b r13) {
        if (r11 <= 0) goto L14;
        if (this.b == null) goto L12;
        if (com.applovin.impl.sdk.t.a() == false) goto L9;
        this.a.a("CountdownManager", "Adding countdown: " + r10);
    L9:
        this.c.add(new c(r10, r11, r13, null));
        return;
    L12:
        throw new IllegalArgumentException("No handler specified.");
    L14:
        throw new IllegalArgumentException("Invalid step specified.");
    }

    public void b() {
        HashSet r0 = new HashSet(this.c);
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.a.a("CountdownManager", "Starting " + r0.size() + " countdowns...");
    L5:
        int r1 = this.d.incrementAndGet();
        Iterator r2 = r0.iterator();
    L7:
        if (r2.hasNext() == false) goto L12;
        c r3 = (c) r2.next();
        if (com.applovin.impl.sdk.t.a() == false) goto L11;
        this.a.a("CountdownManager", "Starting countdown: " + c.a(r3) + " for generation " + r1 + "...");
    L11:
        a(r3, r1);
        goto L7
    }

    public void c() {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.a.a("CountdownManager", "Stopping countdowns...");
    L5:
        this.d.incrementAndGet();
        this.b.removeCallbacksAndMessages(null);
    }
}
