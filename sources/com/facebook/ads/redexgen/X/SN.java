package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class SN extends AnonymousClass56 implements MJ {
    public static String[] A0B;
    public C1U A00;
    public RD A01;
    public RE A02;
    public RE A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final SparseBooleanArray A08;
    public final C3780Yn A09;
    public final B4 A0A;

    static {
        A0B = new String[]{"av2tITPhYKbVn20ukUfJR25ELbcgjHbj", "MLeLe181lhP7dC21QqjxU1VDKV9lNkzJ", "XUmY4VBJ2tlJWKlPJ7YkBdCsKtcC", "bK6oHsXedskfaWsjnVeS6YyvP0sRA20b", "BhCeFQN4dHt9z3MLE3p7bnIzhrf86Cw8", "mLW9T0fP2Q5Hob07hRXsv0QUH1fN4", "pNzPXZ5fcby2PvmlRsfUzns43oHDF5Mi", "3YktW7BrcDIc4Xw2f2zdWv5xFETbHIAE"};
    }

    public SN(B4 r1, SparseBooleanArray r2, RE r3, int r4, int r5, int r6, int r7, C3780Yn r8, C1U r9) {
        super(r1);
        this.A09 = r8;
        this.A0A = r1;
        this.A08 = r2;
        this.A02 = r3;
        this.A04 = r4;
        this.A05 = r5;
        this.A06 = r6;
        this.A07 = r7;
        this.A00 = r9;
    }

    public static /* synthetic */ SparseBooleanArray A03(SN r0) {
        return r0.A08;
    }

    public static /* synthetic */ C1U A04(SN r0) {
        return r0.A00;
    }

    public static /* synthetic */ C3780Yn A07(SN r0) {
        return r0.A09;
    }

    public static /* synthetic */ RE A08(SN r0) {
        return r0.A02;
    }

    public static /* synthetic */ RE A09(SN r0) {
        return r0.A03;
    }

    private void A0A(J2 r10, C3439Lg r11, String r12, C3552Pp r13) {
        if (this.A08.get(r13.A02()) == false) goto L5;
        return;
    L5:
        RE r0 = this.A03;
        if (r0 == null) goto L12;
        r0.A0V();
        if (A0B[4].charAt(16) != 'E') goto L10;
        A0B[4] = "iteeE4SnfkkyQnEAEqI0za4snrHpWaXy";
        this.A03 = null;
        goto L12
    L10:
        throw new RuntimeException();
    L12:
        this.A01 = new SP(this, r12, r13, r10, r13.A04(), r11);
        RE r1 = new RE(this.A0A, 10, new WeakReference(this.A01), this.A09);
        this.A03 = r1;
        r1.A0Y(false);
        this.A03.A0W(100);
        this.A03.A0X(100);
        this.A0A.setOnAssetsLoadedListener(new SO(this, r13));
    }

    public final void A0j(C3552Pp r6, J2 r7, C30856c r8, C3439Lg r9, String r10) {
        int r4 = r6.A02();
        this.A0A.setTag(-1593835536, Integer.valueOf(r4));
        ViewGroup.MarginLayoutParams r2 = new ViewGroup.MarginLayoutParams(this.A04, -2);
        if (r4 != 0) goto L15;
        int rightMargin = this.A05;
    L5:
        int position = this.A07;
        if (r4 < (position - 1)) goto L14;
        int r1 = this.A05;
    L8:
        r2.setMargins(rightMargin, 0, r1, 0);
        String imageUrl = r6.A03().A0D().A07();
        String r3 = r6.A03().A0D().A08();
        this.A0A.setIsVideo(!TextUtils.isEmpty(r3));
        if (this.A0A.A18() == false) goto L13;
        this.A0A.setVideoPlaceholderUrl(imageUrl);
        this.A0A.setVideoUrl(r8.A0S(r3));
    L11:
        this.A0A.setLayoutParams(r2);
        this.A0A.setAdTitleAndDescription(r6.A03().A0E().A06(), r6.A03().A0E().A01());
        this.A0A.setCTAInfo(r6.A03().A0F(), r6.A04());
        this.A0A.A1A(r6.A04());
        A0A(r7, r9, r10, r6);
        return;
    L13:
        this.A0A.setImageUrl(imageUrl);
        goto L11
    L14:
        r1 = this.A06;
        goto L8
    L15:
        rightMargin = this.A06;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.MJ
    public final void AFr() {
        this.A0A.A13();
    }
}
