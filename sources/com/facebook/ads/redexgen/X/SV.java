package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class SV extends AnonymousClass56 implements MJ {
    public C1U A00;
    public RD A01;
    public RE A02;
    public RE A03;
    public final int A04;
    public final SparseBooleanArray A05;
    public final C3780Yn A06;
    public final BK A07;

    public SV(BK r1, SparseBooleanArray r2, RE r3, int r4, C3780Yn r5, C1U r6) {
        super(r1);
        this.A06 = r5;
        this.A07 = r1;
        this.A05 = r2;
        this.A02 = r3;
        this.A04 = r4;
        this.A00 = r6;
    }

    public static /* synthetic */ SparseBooleanArray A03(SV r0) {
        return r0.A05;
    }

    public static /* synthetic */ C1U A04(SV r0) {
        return r0.A00;
    }

    public static /* synthetic */ C3780Yn A07(SV r0) {
        return r0.A06;
    }

    public static /* synthetic */ RE A08(SV r0) {
        return r0.A02;
    }

    public static /* synthetic */ RE A09(SV r0) {
        return r0.A03;
    }

    private void A0A(J2 r10, C3439Lg r11, String r12, C3552Pp r13) {
        if (this.A05.get(r13.A02()) == false) goto L5;
        return;
    L5:
        RE r0 = this.A03;
        if (r0 == null) goto L8;
        r0.A0V();
        this.A03 = null;
    L8:
        this.A01 = new SX(this, r12, r13, r10, r13.A04(), r11);
        RE r1 = new RE(this.A07, 10, new WeakReference(this.A01), this.A06);
        this.A03 = r1;
        r1.A0Y(false);
        this.A03.A0W(100);
        this.A03.A0X(100);
        this.A07.setOnAssetsLoadedListener(new SW(this, r13));
    }

    public final void A0j(C3552Pp r7, J2 r8, C30856c r9, C3439Lg r10, String r11, int r12, int r13, int r14) {
        int leftMargin = r7.A02();
        this.A07.setTag(-1593835536, Integer.valueOf(leftMargin));
        this.A07.setupNativeCtaExtension(r7);
        ViewGroup.MarginLayoutParams r2 = new ViewGroup.MarginLayoutParams(r12, -2);
        if (leftMargin != 0) goto L14;
        int r1 = r14;
    L6:
        if (leftMargin < (this.A04 - 1)) goto L13;
    L7:
        r2.setMargins(r1, 0, r14, 0);
        String r5 = r7.A03().A0D().A07();
        String r4 = r7.A03().A0D().A08();
        this.A07.setIsVideo(!TextUtils.isEmpty(r4));
        if (this.A07.A18() == false) goto L12;
        this.A07.setVideoPlaceholderUrl(r5);
        this.A07.setVideoUrl(r9.A0S(r4));
    L10:
        this.A07.setLayoutParams(r2);
        this.A07.setCTAInfo(r7.A03().A0F(), r7.A04());
        this.A07.A19(r7.A04());
        A0A(r8, r10, r11, r7);
        return;
    L12:
        this.A07.setImageUrl(r5);
        goto L10
    L13:
        r14 = r13;
        goto L7
    L14:
        r1 = r13;
        goto L6
    }

    public final void A0k(RE r1) {
        this.A02 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.MJ
    public final void AFr() {
        this.A07.A13();
    }
}
