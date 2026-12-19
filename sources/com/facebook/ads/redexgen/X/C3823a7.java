package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3823a7 implements InterfaceC29872g {
    public final RectF A00;

    public C3823a7() {
        this.A00 = new RectF();
    }

    private C29902j A00(Context r7, ColorStateList r8, float r9, float r10, float r11) {
        return new C29902j(r7.getResources(), r8, r9, r10, r11);
    }

    private C29902j A01(InterfaceC29862f r2) {
        return (C29902j) r2.A6J();
    }

    public final void A02(InterfaceC29862f r6) {
        Rect r4 = new Rect();
        A01(r6).A0K(r4);
        r6.AG7((int) Math.ceil(A7S(r6)), (int) Math.ceil(A7R(r6)));
        r6.AGE(r4.left, r4.top, r4.right, r4.bottom);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29872g
    public final ColorStateList A66(InterfaceC29862f r2) {
        return A01(r2).A0F();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29872g
    public final float A6t(InterfaceC29862f r2) {
        return A01(r2).A0E();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29872g
    public final float A7M(InterfaceC29862f r2) {
        return A01(r2).A0B();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29872g
    public final float A7R(InterfaceC29862f r2) {
        return A01(r2).A0C();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29872g
    public final float A7S(InterfaceC29862f r2) {
        return A01(r2).A0D();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29872g
    public final float A7m(InterfaceC29862f r2) {
        return A01(r2).A0A();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29872g
    public void A8r() {
        C29902j.A0G = new C3824a8(this);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29872g
    public final void A8s(InterfaceC29862f r7, Context r8, ColorStateList r9, float r10, float r11, float r12) {
        C29902j r1 = A00(r8, r9, r10, r11, r12);
        r1.A0L(r7.A7l());
        r7.AFu(r1);
        A02(r7);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29872g
    public final void AB7(InterfaceC29862f r1) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29872g
    public final void ACk(InterfaceC29862f r3) {
        A01(r3).A0L(r3.A7l());
        A02(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29872g
    public final void AFt(InterfaceC29862f r2, ColorStateList r3) {
        A01(r2).A0J(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29872g
    public final void AFz(InterfaceC29862f r2, float r3) {
        A01(r2).A0I(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29872g
    public final void AG6(InterfaceC29862f r2, float r3) {
        A01(r2).A0H(r3);
        A02(r2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29872g
    public final void AGC(InterfaceC29862f r2, float r3) {
        A01(r2).A0G(r3);
        A02(r2);
    }
}
