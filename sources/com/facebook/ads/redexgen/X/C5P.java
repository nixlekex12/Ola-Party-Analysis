package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.facebook.ads.AdListener;
import com.facebook.ads.AdSize;
import com.facebook.ads.AdView;
import com.facebook.ads.ExtraHints;
import com.facebook.ads.internal.api.AdViewApi;
import com.facebook.ads.internal.api.AdViewParentApi;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5P, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C5P implements AdViewApi {
    public static byte[] A0D;
    public static String[] A0E;
    public long A00;
    public View A01;
    public AdListener A02;
    public FR A03;
    public C3491Ng A04;
    public String A05;
    public String A06;
    public final DisplayMetrics A07;
    public final AdView A08;
    public final AdViewParentApi A09;
    public final EQ A0A;
    public final EnumC3388Je A0B;
    public final String A0C;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0D, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 64);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        byte[] r3 = {-76, -78, -75, -30, -71, -74, -70, -77, 120, 124, 126, -85, -86, 123, -90, 120, -13, 35, -17, -13, 35, 37, -14, -12, -17, 14, 27, 27, 18, 31, -51, 14, 17, -51, 17, 18, 32, 33, 31, 28, 38, 18, 17, -14, 17, 30, 30, 21, 34, -48, 17, 20, -48, 28, 31, 17, 20, -48, 34, 21, 33, 37, 21, 35, 36, 21, 20, -118, -88, -75, -75, -74, -69, 103, -83, -80, -75, -85, 103, -88, 103, -69, -84, -76, -73, -77, -88, -69, -84, 103, -69, -81, -88, -69, 103, -77, -74, -88, -85, 103, -87, -80, -85, 103, 110, 108, -70, 110, -77, -74, -91, -69, -52, -73, -20, -19, -5, -4, -6, -9, 1, -40, -37, -51, -48, -83, -48};
        if (A0E[2].charAt(11) != 'D') goto L5;
        String[] r2 = A0E;
        r2[7] = "i0zr3oWhaZ1ZQYjulO9yltnfKtDweGPM";
        r2[6] = "f16HnFk6V4WfoRTY4RGQrwGHYb77b2mz";
        A0D = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A0E = new String[]{"of0bzA7MwNGTia9F31tAkieNA09H6OOQ", "TyTQj7xFBxvma6AaZ1TUwVS6lItsexiQ", "kN9yyhhGlFuDqh5wulKzoOOSsFZblOVu", "DXKKP4SSVuW5x9unPZpKCS00jdGSX4q", "ceBkREnsnDPWKQGMERGG6oDocc2kf8dJ", "ULZujO58Hn4sCnlurEwExiI5FfKtYml", "oBzM86F4GMvLYp6iWCqbmyfPVfF4ncm8", "8s2Qgj6JQYkd4IbFNTxV1lfTN5yJUxqm"};
        A02();
    }

    public C5P(Context r12, String r13, AdSize r14, AdViewParentApi r15, AdView r16) {
        this.A00 = -1;
        if (r14 == null) goto L9;
        if (r14 == AdSize.INTERSTITIAL) goto L9;
        this.A07 = r16.getContext().getResources().getDisplayMetrics();
        EnumC3388Je r4 = L3.A04(r14);
        this.A0B = r4;
        this.A0C = r13;
        this.A09 = r15;
        this.A08 = r16;
        EQ r2 = C30595c.A08(r12);
        this.A0A = r2;
        r2.A0P().A2s(AdPlacementType.BANNER.toString(), r13);
        C29751u r5 = new C29751u(r13, L3.A05(r4), AdPlacementType.BANNER, L3.A04(r14), 1, new C3851aZ());
        r5.A06(this.A05);
        r5.A07(this.A06);
        FR r1 = new FR(r2, r5);
        this.A03 = r1;
        r1.A0P(new ZQ(this));
        return;
    L9:
        throw new IllegalArgumentException(A01(108, 6, 18));
    }

    public C5P(Context r7, String r8, String r9, AdViewParentApi r10, AdView r11) throws C3387Jc {
        this(r7, r8, A00(r9), r10, r11);
        this.A0A.A0P().A3n();
    }

    public static AdSize A00(String r6) throws C3387Jc {
        EnumC3390Jg template = C3395Jl.A00(r6);
        if (template == null) goto L7;
        C3395Jl.A03(template);
        return L3.A01(template);
    L7:
        throw new C3387Jc(AdErrorType.BID_PAYLOAD_ERROR, String.format(Locale.US, A01(67, 41, 7), new Object[]{r6}));
    }

    private void A03(String r5) {
        this.A00 = System.currentTimeMillis();
        if (r5 != null) goto L9;
        this.A0A.A0P().A2p();
    L5:
        FR r3 = this.A03;
        String[] r2 = A0E;
        String r1 = r2[3];
        String r0 = r2[5];
        if (r1.length() != r0.length()) goto L8;
        String[] r4 = A0E;
        r4[3] = "8EJDtH9EjlwutgZO3WtzB3nx702AY4O";
        r4[5] = "dTiKD7UwUCw1SvcKYJrEphBgoR9CLtC";
        if (r3 == null) goto L13;
        r3.A0T(r5);
    L13:
        this.A0A.A0P().A2n();
        return;
    L8:
        throw new RuntimeException();
    L9:
        this.A0A.A0P().A2o();
        goto L5
    }

    public final long A04() {
        return this.A00;
    }

    public final DisplayMetrics A05() {
        return this.A07;
    }

    public final AdListener A06() {
        return this.A02;
    }

    public final AdView A07() {
        return this.A08;
    }

    public final FR A08() {
        return this.A03;
    }

    public final EQ A09() {
        return this.A0A;
    }

    public final EnumC3388Je A0A() {
        return this.A0B;
    }

    public final void A0B(RelativeLayout r5, View r6) {
        InterfaceC3920bg r1 = this.A0A.A0P();
        if (this.A06 == null) goto L11;
        boolean r0 = true;
    L5:
        r1.A40(r0);
        String r2 = this.A06;
        if (r2 == null) goto L12;
        C3560Px r3 = AbstractC3559Pw.A01(this.A0A, r2);
        if (r3 == null) goto L13;
        ViewGroup.LayoutParams r4 = r6.getLayoutParams();
        r5.addView(r3, new RelativeLayout.LayoutParams(r4.width, r4.height));
        return;
    L13:
        return;
    L12:
        return;
    L11:
        r0 = false;
        goto L5
    }

    public final void A0C(AdListener r3) {
        InterfaceC3920bg r1 = this.A0A.A0P();
        if (r3 == null) goto L7;
        boolean r0 = true;
    L5:
        r1.A2l(r0);
        this.A02 = r3;
        return;
    L7:
        r0 = false;
        goto L5
    }

    public final void A0D(C3491Ng r1) {
        this.A04 = r1;
    }

    @Override // com.facebook.ads.internal.api.AdViewApi
    public final AdView.AdViewLoadConfigBuilder buildLoadAdConfig() {
        return new JG(this);
    }

    @Override // com.facebook.ads.Ad
    public final void destroy() {
        String r4 = A01(24, 19, 109);
        String r3 = A01(0, 8, 65);
        AbstractC3399Jp.A05(A01(114, 7, 72), r4, r3);
        this.A0A.A0P().A2t();
        FR r1 = this.A03;
        if (r1 == null) goto L6;
        r1.A0V(true);
        this.A03 = null;
    L6:
        if (Build.VERSION.SDK_INT >= 18) goto L8;
    L18:
        this.A08.removeAllViews();
        this.A01 = null;
        this.A02 = null;
        return;
    L8:
        if (this.A04 == null) goto L18;
        if (C3369Ih.A11(this.A08.getContext()) == false) goto L18;
        C3491Ng r5 = this.A04;
        String[] r2 = A0E;
        String r6 = r2[3];
        String r0 = r2[5];
        if (r6.length() != r0.length()) goto L14;
        String[] r7 = A0E;
        r7[7] = "fmi4ltQko56R0Ot1hIU3uMuoiOam3SD1";
        r7[6] = "7H1g3sSDF1cZj7eOXlokIXc1uirRZwhG";
        r5.A07();
        View r8 = this.A01;
        if (r8 == null) goto L18;
        r8.getOverlay().remove(this.A04);
        goto L18
    L14:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.Ad
    public final String getPlacementId() {
        return this.A0C;
    }

    @Override // com.facebook.ads.Ad
    public final boolean isAdInvalidated() {
        FR r0 = this.A03;
        if (r0 != null) goto L5;
    L6:
        boolean r1 = true;
    L7:
        this.A0A.A0P().A4s(r1);
        return r1;
    L5:
        if (r0.A0W() == true) goto L6;
        r1 = false;
        goto L7
    }

    @Override // com.facebook.ads.Ad
    public final void loadAd() {
        String r4 = A01(43, 24, 112);
        String r3 = A01(16, 8, 127);
        AbstractC3399Jp.A05(A01(121, 6, 44), r4, r3);
        A03(null);
    }

    @Override // com.facebook.ads.internal.api.AdViewApi
    public final void loadAd(AdView.AdViewLoadConfig r6) {
        String r4 = A01(43, 24, 112);
        String r3 = A01(8, 8, 5);
        AbstractC3399Jp.A05(A01(121, 6, 44), r4, r3);
        A03(((JG) r6).A00());
    }

    @Override // com.facebook.ads.internal.api.AdViewApi, com.facebook.ads.internal.api.AdViewParentApi
    public final void onConfigurationChanged(Configuration r4) {
        this.A09.onConfigurationChanged(r4);
        View r2 = this.A01;
        if (r2 == null) goto L6;
        AbstractC3392Ji.A01(this.A07, r2, this.A0B);
        return;
    }

    @Override // com.facebook.ads.internal.api.AdViewApi, com.facebook.ads.Ad
    @Deprecated
    public final void setExtraHints(ExtraHints r3) {
        this.A05 = r3.getHints();
        this.A06 = r3.getMediationData();
        if (C3369Ih.A0g(this.A0A) == false) goto L8;
        FR r0 = this.A03;
        if (r0 == null) goto L9;
        r0.A07.A06(this.A05);
        this.A03.A07.A07(this.A06);
        return;
    L9:
        return;
    }
}
