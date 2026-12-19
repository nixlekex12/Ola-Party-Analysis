package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class UA implements MD {
    public static byte[] A0D;
    public int A00;
    public SF A01;
    public C9I A02;
    public String A03;
    public final C3780Yn A04;
    public final J2 A05;
    public final MC A06;
    public final InterfaceC3463Me A07;
    public final SA A08;
    public final AbstractC3557Pu A09;
    public final AbstractC3555Ps A0A;
    public final AbstractC3524On A0B;
    public final O7 A0C;

    static {
        A03();
    }

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0D, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 38);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A0D = new byte[]{-49, -29, -30, -35, -34, -38, -49, -25, -17, -8, -11, -15, -6, 0, -32, -5, -9, -15, -6, -68, -70, -84, -107, -88, -69, -80, -67, -84, -118, -69, -88, -119, -68, -69, -69, -74, -75, -73, -86, -91, -90, -80, -118, -81, -75, -90, -77, -76, -75, -86, -75, -94, -83, -122, -73, -90, -81, -75, -99, -112, -117, -116, -106, 115, -106, -114, -114, -116, -103, -2, -15, -20, -19, -9, -43, -40, -52, 24, 11, 6, 7, 17, -11, 7, 7, 13, -10, 11, 15, 7, -66, -79, -84, -83, -73, -99, -102, -108};
    }

    public UA(C3780Yn r9, InterfaceC3463Me r10, J2 r11, MC r12) {
        BU r1 = new BU(this);
        this.A0C = r1;
        BT r7 = new BT(this);
        this.A0B = r7;
        BS r6 = new BS(this);
        this.A09 = r6;
        BR r5 = new BR(this);
        this.A0A = r5;
        this.A04 = r9;
        this.A05 = r11;
        this.A07 = r10;
        SA r4 = new SA(r9);
        this.A08 = r4;
        r4.A0c(new AnonymousClass86(r9));
        r4.getEventBus().A03(new AbstractC31428s[]{r1, r7, r6, r5});
        this.A06 = r12;
        r4.setIsFullScreen(true);
        r4.setVolume(1.0f);
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-1, -2);
        r2.addRule(15);
        r12.A3U(r4, r2);
        MK closeButton = new MK(r9);
        closeButton.setOnClickListener(new ViewOnClickListenerC3461Mc(this));
        RelativeLayout.LayoutParams params = closeButton.getDefaultLayoutParams();
        r12.A3U(closeButton, params);
    }

    public static /* synthetic */ MC A00(UA r0) {
        return r0.A06;
    }

    public static /* synthetic */ InterfaceC3463Me A01(UA r0) {
        return r0.A07;
    }

    public final void A04(int r2) {
        this.A08.setVideoProgressReportIntervalMs(r2);
    }

    public final void A05(View r2) {
        this.A08.setControlsAnchorView(r2);
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void A9Q(Intent r11, Bundle r12, C5V r13) {
        String ctaText = A02(8, 11, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        if (r12 != null) goto L21;
        this.A03 = r11.getStringExtra(ctaText);
    L5:
        String r1 = r11.getStringExtra(A02(19, 18, 33));
        if (r1 != null) goto L8;
    L10:
        this.A00 = r11.getIntExtra(A02(77, 13, 124), 0);
        this.A02 = new C9I(this.A04, this.A05, this.A08, this.A03, r11.getBundleExtra(A02(58, 11, 1)));
        if (C3369Ih.A1X(this.A04) == false) goto L20;
        this.A01 = new SF(this.A04, this.A05, this.A08, this.A03, this.A02, null);
    L13:
        this.A08.setVideoMPD(r11.getStringExtra(A02(69, 8, 98)));
        this.A08.setVideoURI(r11.getStringExtra(A02(90, 8, 34)));
        int r2 = this.A00;
        if (r2 <= 0) goto L17;
        this.A08.A0Y(r2);
    L17:
        if (r11.getBooleanExtra(A02(0, 8, 72), false) == false) goto L22;
        this.A08.A0b(QM.A04, 17);
        return;
    L22:
        return;
    L20:
        this.A01 = null;
        goto L13
    L8:
        if (r1.isEmpty() == true) goto L10;
        C3550Pn r3 = new C3550Pn(this.A04, r1);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        int r0 = (int) (16.0f * LD.A02);
        layoutParams.setMargins(r0, r0, r0, r0);
        layoutParams.addRule(10);
        layoutParams.addRule(9);
        r3.setOnClickListener(new ViewOnClickListenerC3462Md(this));
        this.A06.A3U(r3, layoutParams);
        goto L10
    L21:
        this.A03 = r12.getString(ctaText);
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void ACW(boolean r6) {
        MC r4 = this.A06;
        C3547Pk r3 = new C3547Pk();
        r4.A44(A02(37, 21, 27), r3);
        this.A08.A0W();
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void ACu(boolean r6) {
        MC r4 = this.A06;
        P5 r3 = new P5();
        r4.A44(A02(37, 21, 27), r3);
        if (this.A08.A0j() == true) goto L6;
        this.A08.A0b(QM.A04, 18);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void AFT(Bundle r1) {
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final String getCurrentClientToken() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final boolean onActivityResult(int r2, int r3, Intent r4) {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void onDestroy() {
        MC r4 = this.A06;
        C3476Mr r3 = new C3476Mr(this.A00, this.A08.getCurrentPositionInMillis());
        r4.A44(A02(37, 21, 27), r3);
        this.A02.A0e(this.A08.getCurrentPositionInMillis());
        SF r0 = this.A01;
        if (r0 == null) goto L5;
        r0.A0D();
    L5:
        this.A08.A0Z(1);
        this.A08.A0V();
    }
}
