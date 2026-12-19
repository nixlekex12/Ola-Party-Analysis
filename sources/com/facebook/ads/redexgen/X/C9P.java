package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.adapters.datamodels.AdInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9P, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9P extends UL {
    public static byte[] A0F;
    public static String[] A0G;
    public static final int A0H = 0;
    public static final int A0I = 0;
    public static final int A0J = 0;
    public static final int A0K = 0;
    public static final int A0L = 0;
    public int A00;
    public int A01;
    public LinearLayout A02;
    public AbstractC3883b5 A03;
    public C30856c A04;
    public C30243r A05;
    public O2 A06;
    public C3616Sb A07;
    public RD A08;
    public RE A09;
    public String A0A;
    public List<C3552Pp> A0B;
    public boolean A0C;
    public final C3780Yn A0D;
    public final C3439Lg A0E;

    public static String A09(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A0F, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A0G;
        String r1 = r2[0];
        String r9 = r2[6];
        if (r1.charAt(22) != r9.charAt(22)) goto L6;
        String[] r10 = A0G;
        r10[5] = "I427OJiZERIl1pgFYs7VIJxgJMuHqTWY";
        r10[4] = "m1VK8a3APoHjuOOKlTc7gi9yCeUy6Tbh";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 74);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A0B() {
        A0F = new byte[]{118, 115, 72, 115, 118, 99, 118, 72, 117, 98, 121, 115, 123, 114, 117, 98, 112, 102, 117, 99, 98, 99, 81, 110, 99, 98, 104, 70, 99, 67, 102, 115, 102, 69, 114, 105, 99, 107, 98};
    }

    static {
        A0G = new String[]{"hEO5MspmmQwWZDjfO9hYkGtE8t8ljCUN", "895GOd6GqHS2SDNwtQvAqIE", "zBXblOu1CdgXx49mdyV8flA", "GxqIbNjcrUQMSJiuMkyJv1mwkudVYaGP", "be3ZgXhlaup3yXbKLr41yKjcTusIQNjx", "HLi8FTj59ZkYUe8FmXrpO0CEflvtIm0o", "7bereGXxKpIS6kk2UNHV0kt11i4QSfeP", "LRvrjmvhZNKPrr4qRukG9JYrfPQqD7wd"};
        A0B();
        A0H = (int) (LD.A02 * 48.0f);
        A0I = (int) (LD.A02 * 8.0f);
        A0J = (int) (LD.A02 * 8.0f);
        A0L = (int) (LD.A02 * 56.0f);
        A0K = (int) (LD.A02 * 12.0f);
    }

    public C9P(C3780Yn r4, J2 r5, C30856c r6, MC r7, FS r8) {
        super(r4, r5, r7, r8);
        this.A0E = new C3439Lg();
        this.A0C = false;
        this.A07 = true;
        this.A06 = new Q7(r4, new U8(), this.A0A.A0T(), r7);
        this.A04 = r6;
        this.A0D = r4;
    }

    public C9P(C3780Yn r2, J2 r3, C30856c r4, MC r5, FU r6) {
        super(r2, r3, r5, r6);
        this.A0E = new C3439Lg();
        this.A0C = false;
        this.A04 = r4;
        this.A0D = r2;
    }

    private AbstractC3883b5 A00(Intent r4) {
        if (this.A07 == false) goto L7;
        return (AbstractC3883b5) r4.getSerializableExtra(A09(14, 25, 77));
    L7:
        return (AbstractC3883b5) r4.getSerializableExtra(A09(0, 14, 93));
    }

    public static /* synthetic */ AbstractC3883b5 A01(C9P r0) {
        return r0.A0A;
    }

    public static /* synthetic */ AbstractC3883b5 A02(C9P r0) {
        return r0.A0A;
    }

    public static /* synthetic */ AbstractC3883b5 A03(C9P r0) {
        return r0.A03;
    }

    public static /* synthetic */ C3780Yn A04(C9P r0) {
        return r0.A0D;
    }

    public static /* synthetic */ J2 A05(C9P r0) {
        return r0.A0C;
    }

    public static /* synthetic */ C3439Lg A06(C9P r0) {
        return r0.A0E;
    }

    public static /* synthetic */ O2 A07(C9P r0) {
        return r0.A06;
    }

    public static /* synthetic */ RE A08(C9P r0) {
        return r0.A09;
    }

    public static /* synthetic */ String A0A(C9P r0) {
        return r0.A0A;
    }

    private final void A0C() {
        LinearLayout r0 = this.A02;
        if (r0 == null) goto L5;
        r0.removeAllViews();
        this.A02 = null;
    L5:
        C30243r r1 = this.A05;
        if (r1 == null) goto L8;
        r1.removeAllViews();
        this.A05.A1Q();
        this.A05 = null;
    L8:
        O2 r2 = this.A06;
        if (r2 == null) goto L12;
        r2.removeAllViews();
        this.A06 = null;
        return;
    }

    private final void A0D(int r25, Bundle r26) {
        LinearLayout r2 = new LinearLayout(getContext());
        this.A02 = r2;
        if (r25 != 1) goto L28;
        r2.setGravity(17);
    L5:
        this.A02.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.A02.setOrientation(1);
        int r3 = LD.A03.widthPixels;
        int r4 = LD.A03.heightPixels;
        if (r25 != 1) goto L27;
        int extraSpacing = Math.min(r3 - (A0I * 4), r4 / 2);
        int r5 = (r3 - extraSpacing) / 8;
        int height = r5 * 4;
    L8:
        this.A08 = new SS(this);
        RE r6 = new RE(this, 1, new WeakReference(this.A08), this.A0D);
        this.A09 = r6;
        r6.A0W(this.A00);
        this.A09.A0X(this.A01);
        C30243r r7 = new C30243r(this.A0D);
        this.A05 = r7;
        r7.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        this.A07 = new C3616Sb(this.A05, r25, this.A0B, this.A09, r26);
        int extraSpacing2 = r5;
        int childSpacing = extraSpacing;
        this.A05.setAdapter(new ST(this.A0D, this.A0B, this.A03, this.A0C, this.A04, this.A09, this.A0E, getAudienceNetworkListener(), this.A0A, childSpacing, extraSpacing2, height, r25, this.A07, this.A0E));
        C30243r r1 = this.A05;
        r1.A1f(r1.getOnScrollListener());
        if (r25 != 1) goto L11;
        A0F(this.A07);
    L11:
        LinearLayout r8 = this.A02;
        C30243r r9 = this.A05;
        if (A0G[7].charAt(26) == 'a') goto L32;
        String[] r10 = A0G;
        r10[0] = "pS0yYjaDPNGuTrfnUmeGhxtdEtLadoEJ";
        r10[6] = "mwC7eMAbLdHre0yQkkMBVztsNAF33a9m";
        r8.addView(r9);
        O2 r11 = this.A06;
        if (r11 == null) goto L18;
        LinearLayout r12 = this.A02;
        String[] r13 = A0G;
        String r14 = r13[5];
        String r15 = r13[4];
        if (r14.charAt(16) == r15.charAt(16)) goto L30;
        A0G[3] = "7ZjVpxQcOo2BFfYt51qxyVC8jdlns0bj";
        r12.addView(r11);
        goto L18
    L30:
        throw new RuntimeException();
    L18:
        boolean r16 = C3369Ih.A1W(this.A0D);
        String[] r17 = A0G;
        String r18 = r17[0];
        String r19 = r17[6];
        if (r18.charAt(22) == r19.charAt(22)) goto L24;
        if (r16 == false) goto L22;
    L21:
        this.A0D.A0A().AGv(this.A05, this.A0A.A12(), false);
    L22:
        A0U(this.A02, false, r25);
        return;
    L24:
        A0G[3] = "nKvQ299cRrmi8SltfoUYXILZ1CbfqCSq";
        if (r16 == false) goto L22;
    L32:
        throw new RuntimeException();
    L27:
        extraSpacing = r4 - ((A0L + A0H) + (A0I * 4));
        r5 = A0I;
        height = r5 * 2;
        goto L8
    L28:
        r2.setGravity(48);
        goto L5
    }

    private void A0E(AbstractC3883b5 r7) {
        this.A03 = r7;
        this.A0A = r7.A12();
        this.A00 = this.A03.A0C();
        this.A01 = this.A03.A0D();
        List<C1G> r5 = this.A03.A14();
        List<AdInfo> adInfoList = new ArrayList(r5.size());
        this.A0B = adInfoList;
        int r4 = 0;
    L3:
        int r3 = r5.size();
        String[] r2 = A0G;
        String r1 = r2[5];
        String r6 = r2[4];
        int i = r1.charAt(16);
        if (i == r6.charAt(16)) goto L10;
        A0G[3] = "1AHb04hcylshFNuVFPVd0IA840Fx90m0";
        if (r4 >= r3) goto L8;
        C1G r8 = r5.get(r4);
        List<C3552Pp> r9 = this.A0B;
        int i2 = r5.size();
        r9.add(new C3552Pp(r4, i2, r8));
        r4 = r4 + 1;
        goto L3
    L8:
        return;
    L10:
        throw new RuntimeException();
    }

    private void A0F(C3616Sb r5) {
        new C3264Ec().A0G(this.A05);
        r5.A0Y(new SR(this));
        this.A06 = new O2(this.A0D, this.A05.A01(), this.A0B.size());
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(-1, A0J);
        r2.setMargins(0, A0K, 0, 0);
        this.A06.setLayoutParams(r2);
    }

    public static /* synthetic */ void A0G(C9P r0, C3439Lg r1) {
        r0.setImpressionRecordingFlag(r1);
    }

    public static /* synthetic */ boolean A0H(C9P r0) {
        return r0.A0Y();
    }

    public static /* synthetic */ boolean A0I(C9P r0) {
        return r0.A0Z();
    }

    @Override // com.facebook.ads.redexgen.X.UL
    public final boolean A0a() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void A9Q(Intent r3, Bundle r4, C5V r5) {
        AbstractC3883b5 dataBundle = A00(r3);
        A0V(r5);
        A0E(dataBundle);
        A0D(r5.A0J().getResources().getConfiguration().orientation, r4);
        r5.A0N(new SQ(this, r5));
        AbstractC3883b5 dataBundle2 = this.A0A;
        int unskippableSec = dataBundle2.A0x().A0D().A03();
        if (this.A07 == false) goto L5;
        AbstractC3883b5 dataBundle3 = this.A0A;
        unskippableSec = dataBundle3.A0x().A0D().A02();
    L5:
        if (unskippableSec <= 0) goto L8;
        A0T(unskippableSec);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.UL, com.facebook.ads.redexgen.X.MD
    public final void ACW(boolean r2) {
        super.ACW(r2);
        C3616Sb r0 = this.A07;
        if (r0 == null) goto L6;
        r0.A0Q();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.UL, com.facebook.ads.redexgen.X.MD
    public final void ACu(boolean r2) {
        super.ACu(r2);
        this.A07.A0R();
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void AFT(Bundle r2) {
        C3616Sb r0 = this.A07;
        if (r0 == null) goto L6;
        r0.A0W(r2);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.UL
    public int getCloseButtonStyle() {
        return 0;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration r3) {
        Bundle r1 = new Bundle();
        AFT(r1);
        A0C();
        A0D(r3.orientation, r1);
        super.onConfigurationChanged(r3);
    }

    @Override // com.facebook.ads.redexgen.X.UL, com.facebook.ads.redexgen.X.MD
    public final void onDestroy() {
        super.onDestroy();
        if (C3369Ih.A1W(this.A0D) == false) goto L6;
        this.A0D.A0A().AGk(this.A05);
    L6:
        if (TextUtils.isEmpty(this.A0A) == true) goto L8;
        this.A0C.A9X(this.A0A, new C3493Ni().A03(this.A09).A02(this.A0E).A05());
    L8:
        A0C();
        this.A09.A0V();
        this.A09 = null;
        this.A08 = null;
        this.A0B = null;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent r3) {
        this.A0E.A06(this.A0D, r3, this, this);
        return super.onInterceptTouchEvent(r3);
    }
}
