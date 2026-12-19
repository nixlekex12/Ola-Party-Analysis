package com.applovin.impl.sdk;

import com.applovin.impl.be;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class u {
    private final t a;
    private final Map b;
    private final Object c;

    public static class a {
        private final String a;
        private final String b;
        private final String c;
        private String d;
        private String e;

        public a(String r1, String r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        static /* synthetic */ String a(a r0, String r1) {
            r0.d = r1;
            return r1;
        }

        static /* synthetic */ String b(a r0, String r1) {
            r0.e = r1;
            return r1;
        }

        public String a() {
            return this.b;
        }

        protected boolean a(Object r1) {
            return r1 instanceof a;
        }

        public String b() {
            return this.a;
        }

        public String c() {
            return this.c;
        }

        public String d() {
            return this.d;
        }

        public String e() {
            return this.e;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof a) == true) goto L8;
            return false;
        L8:
            a r6 = (a) r5;
            if (r6.a(this) == true) goto L11;
            return false;
        L11:
            String r1 = b();
            String r3 = r6.b();
            if (r1 != null) goto L16;
            if (r3 != null) goto L17;
        L18:
            String r2 = a();
            String r4 = r6.a();
            if (r2 != null) goto L23;
            if (r4 != null) goto L24;
        L25:
            String r7 = c();
            String r8 = r6.c();
            if (r7 != null) goto L30;
            if (r8 != null) goto L31;
        L32:
            String r9 = d();
            String r10 = r6.d();
            if (r9 != null) goto L37;
            if (r10 != null) goto L38;
        L39:
            String r11 = e();
            String r12 = r6.e();
            if (r11 != null) goto L44;
            if (r12 != null) goto L45;
        L46:
            return true;
        L45:
            return false;
        L44:
            if (r11.equals(r12) == true) goto L46;
        L38:
            return false;
        L37:
            if (r9.equals(r10) == true) goto L39;
        L31:
            return false;
        L30:
            if (r7.equals(r8) == true) goto L32;
        L24:
            return false;
        L23:
            if (r2.equals(r4) == true) goto L25;
        L17:
            return false;
        L16:
            if (r1.equals(r3) == true) goto L18;
            goto L17
        }

        public int hashCode() {
            String r0 = b();
            int r1 = 43;
            if (r0 != null) goto L5;
            int r2 = 43;
        L6:
            String r3 = a();
            int r4 = (r2 + 59) * 59;
            if (r3 != null) goto L9;
            int r5 = 43;
        L10:
            int r6 = r4 + r5;
            String r7 = c();
            int r8 = r6 * 59;
            if (r7 != null) goto L13;
            int r9 = 43;
        L14:
            int r10 = r8 + r9;
            String r11 = d();
            int r12 = r10 * 59;
            if (r11 != null) goto L17;
            int r13 = 43;
        L18:
            int r14 = r12 + r13;
            String r15 = e();
            int r16 = r14 * 59;
            if (r15 == null) goto L23;
            r1 = r15.hashCode();
        L23:
            return r16 + r1;
        L17:
            r13 = r11.hashCode();
            goto L18
        L13:
            r9 = r7.hashCode();
            goto L14
        L9:
            r5 = r3.hashCode();
            goto L10
        L5:
            r2 = r0.hashCode();
            goto L6
        }

        public String toString() {
            return "MediationWaterfallWinnerTracker.WinningAd(bCode=" + b() + ", adapterName=" + a() + ", networkName=" + c() + ", secondWinnerAdapterName=" + d() + ", secondWinnerNetworkName=" + e() + ")";
        }
    }

    u(k r3) {
        this.b = new HashMap(4);
        this.c = new Object();
        this.a = r3.L();
    }

    public a a(String r3) {
        Object r0 = this.c;
        monitor-enter(r0);
        a r4 = (a) this.b.get(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public void a(be r7) {
        Object r0 = this.c;
        monitor-enter(r0);
        String r1 = r7.getAdUnitId();     // Catch: Throwable -> L22
        a r2 = (a) this.b.get(r1);     // Catch: Throwable -> L22
        if (r2 != null) goto L12;
        if (t.a() == false) goto L9;
        this.a.a("MediationWaterfallWinnerTracker", "No previous winner to clear.");     // Catch: Throwable -> L22
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L22
        return;
    L12:
        if (r7.A().equals(r2.b()) == false) goto L18;
        if (t.a() == false) goto L16;
        this.a.a("MediationWaterfallWinnerTracker", "Clearing previous winning ad: " + r2);     // Catch: Throwable -> L22
    L16:
        this.b.remove(r1);     // Catch: Throwable -> L22
    L20:
        monitor-exit(r0);     // Catch: Throwable -> L22
        return;
    L18:
        if (t.a() == false) goto L20;
        this.a.a("MediationWaterfallWinnerTracker", "Previous winner not cleared for ad: " + r7 + " , since it could have already been updated with a new ad: " + r2);     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        throw th;
    }

    public void a(be r6, be r7) {
        Object r0 = this.c;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (t.a() == false) goto L7;
        this.a.a("MediationWaterfallWinnerTracker", "Tracking winning ad: " + r6);     // Catch: Throwable -> L13
    L7:
        a r1 = new a(r6.A(), r6.c(), r6.getNetworkName());     // Catch: Throwable -> L13
        if (r7 == null) goto L10;
        a.a(r1, r7.c());     // Catch: Throwable -> L13
        a.b(r1, r7.getNetworkName());     // Catch: Throwable -> L13
    L10:
        this.b.put(r6.getAdUnitId(), r1);     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
    }

    public void b(be r2) {
        a(r2, null);
    }
}
