package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5c, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C30595c {
    public C30595c() {
    }

    public static C0S A00(Context r1, InterfaceC31097h r2) {
        return A01(r1, r2, null);
    }

    public static C0S A01(Context r0, InterfaceC31097h r1, String r2) {
        C3779Ym sdkContext = A09(r0);
        C0W r3 = r1.A77(sdkContext);
        if (r3 == null) goto L9;
        if (r2 == null) goto L10;
        return r3.AAJ(r2);
    L10:
        return r3.AAI();
    L9:
        return new C3915bb();
    }

    public static C3780Yn A02(Activity r3) {
        return new C3780Yn(r3, A0A(), A00(r3, A0A()));
    }

    public static C3780Yn A03(Context r3) {
        return new C3780Yn(r3, A0A(), new C3915bb());
    }

    public static C3780Yn A04(Context r3) {
        if (C3369Ih.A0r(r3) == false) goto L7;
        return new C3780Yn(r3, A0A(), A00(r3, A0A()));
    L7:
        return A03(r3);
    }

    public static C3780Yn A05(Context r3, String r4) {
        return new C3780Yn(r3, A0A(), A01(r3, A0A(), r4));
    }

    public static C3780Yn A06(Context r3, String r4) {
        return new C3780Yn(r3, A0A(), A01(r3, A0A(), r4));
    }

    public static C3780Yn A07(Context r3, String r4) {
        return new C3780Yn(r3, A0A(), A01(r3, A0A(), r4));
    }

    public static EQ A08(Context r3) {
        return new EQ(r3, A0A(), A0A().A77(A09(r3)));
    }

    public static C3779Ym A09(Context r2) {
        return new C3779Ym(r2, A0A());
    }

    public static synchronized YL A0A() {
        monitor-enter(C30595c.class);
        YL r0 = YL.A02();     // Catch: Throwable -> L7
        monitor-exit(C30595c.class);
        return r0;
    L7:
        th = move-exception;
        throw th;
    }
}
