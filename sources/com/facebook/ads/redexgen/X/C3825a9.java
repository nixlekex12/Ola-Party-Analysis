package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3825a9 implements InterfaceC29872g {
    public C3825a9() {
    }

    private C29882h A00(InterfaceC29862f r2) {
        return (C29882h) r2.A6J();
    }

    public final void A01(InterfaceC29862f r6) {
        if (r6.A8G() == true) goto L6;
        r6.AGE(0, 0, 0, 0);
        return;
    L6:
        float r4 = A7M(r6);
        float r2 = A7m(r6);
        float elevation = C29902j.A00(r4, r2, r6.A7l());
        int vPadding = (int) Math.ceil(elevation);
        float elevation2 = C29902j.A01(r4, r2, r6.A7l());
        int r0 = (int) Math.ceil(elevation2);
        r6.AGE(vPadding, r0, vPadding, r0);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29872g
    public final ColorStateList A66(InterfaceC29862f r2) {
        return A00(r2).A05();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29872g
    public final float A6t(InterfaceC29862f r2) {
        return r2.A6K().getElevation();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29872g
    public final float A7M(InterfaceC29862f r2) {
        return A00(r2).A03();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29872g
    public final float A7R(InterfaceC29862f r3) {
        return A7m(r3) * 2.0f;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29872g
    public final float A7S(InterfaceC29862f r3) {
        return A7m(r3) * 2.0f;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29872g
    public final float A7m(InterfaceC29862f r2) {
        return A00(r2).A04();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29872g
    public final void A8r() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29872g
    public final void A8s(InterfaceC29862f r3, Context r4, ColorStateList r5, float r6, float r7, float r8) {
        C29882h background = new C29882h(r5, r6);
        r3.AFu(background);
        View view = r3.A6K();
        view.setClipToOutline(true);
        view.setElevation(r7);
        AG6(r3, r8);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29872g
    public final void AB7(InterfaceC29862f r2) {
        AG6(r2, A7M(r2));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29872g
    public final void ACk(InterfaceC29862f r2) {
        AG6(r2, A7M(r2));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29872g
    public final void AFt(InterfaceC29862f r2, ColorStateList r3) {
        A00(r2).A08(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29872g
    public final void AFz(InterfaceC29862f r2, float r3) {
        r2.A6K().setElevation(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29872g
    public final void AG6(InterfaceC29862f r4, float r5) {
        A00(r4).A07(r5, r4.A8G(), r4.A7l());
        A01(r4);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29872g
    public final void AGC(InterfaceC29862f r2, float r3) {
        A00(r2).A06(r3);
    }
}
