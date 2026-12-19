package com.facebook.ads.redexgen.X;

import android.R;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class UT extends RelativeLayout implements MD {
    public static byte[] A0F;
    public static String[] A0G;
    public static final String A0H = null;
    public long A00;
    public long A01;
    public String A02;
    public boolean A03;
    public String A04;
    public boolean A05;
    public final C5T A06;
    public final C5V A07;
    public final C3780Yn A08;
    public final J2 A09;
    public final MC A0A;
    public final NJ A0B;
    public final NK A0C;
    public final NS A0D;
    public final U1 A0E;

    public static String A0C(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A0F, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A0G;
        if (r2[1].charAt(18) == r2[4].charAt(18)) goto L11;
        A0G[7] = "WrA4t0RN";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] - r6) - 62);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A0D() {
        A0F = new byte[]{114, -120, -120, -107, -120, -84, -41, -43, -120, -85, -41, -42, -36, -51, -42, -36, -120, -76, -41, -55, -52, -51, -52, -120, -68, -47, -43, -51, -94, -120, -70, -48, -48, -35, -48, -4, 31, 17, 20, -48, -10, 25, 30, 25, 35, 24, -48, 4, 25, 29, 21, -22, -48, -98, -76, -76, -63, -76, -32, 3, -11, -8, -76, -25, 8, -11, 6, 8, -76, -24, -3, 1, -7, -50, -76, -101, -79, -79, -66, -79, -29, -10, 4, 1, 0, -1, 4, -10, -79, -42, -1, -11, -79, -27, -6, -2, -10, -53, -79, -57, -35, -35, -22, -35, 16, 32, 47, 44, 41, 41, -35, 15, 34, 30, 33, 54, -35, 17, 38, 42, 34, -9, -35, -112, -90, -90, -77, -90, -39, -21, -7, -7, -17, -11, -12, -90, -52, -17, -12, -17, -7, -18, -90, -38, -17, -13, -21, -64, -90, -116, 92, 114, 114, 127, 114, -102, -77, -64, -74, -66, -73, -60, 114, -90, -69, -65, -73, -116, 114, -90, -42, -45, -37, -41, -55, -42, -124, -41, -55, -41, -41, -51, -45, -46, -124, -56, -59, -40, -59, -124, -48, -45, -53, -53, -55, -56, -124, -92, -124, -58, -57, -44, -38, -39, -97, -57, -47, -58, -45, -48, 9, 25, 22, 30, 26, 12, 25, -4, -7, -13, 24, 33, 30, 26, 35, 41, 9, 36, 32, 26, 35, -54, -61, -48, -58, -50, -57, -44, -74, -53, -49, -57};
    }

    static {
        A0G = new String[]{"VjNTozFJBHBTAbZvfj55MfAwGP9LBSf6", "Pq0aBOwFzXTv3d8c4kUbGJ29Dl7JaeBe", "6Jh9GB1FdSmhvo4jirjJmKwQUVM2B32M", "TGGBgusTs1FvyAgmLwAY3Gsc6eBuJSRW", "x90wDNv6CtBtNBa5WCDyDNAaFj8t5cCY", "GDNjvFSJPJLifqCEdIwxfegvvEeKItWd", "ZGbO0A4ZRQBBFZeQfXm02pkO19XETszh", "zRbEM6nv1u3uOOYe"};
        A0D();
        A0H = UT.class.getSimpleName();
    }

    public UT(C5V r5, C3780Yn r6, J2 r7, MC r8) {
        super(r6);
        UW r3 = new UW(this);
        this.A06 = r3;
        this.A05 = true;
        this.A01 = -1;
        this.A03 = true;
        this.A07 = r5;
        this.A09 = r7;
        this.A0A = r8;
        this.A08 = r6;
        if (r6.A0D() != null) goto L5;
        r6.A0E().A8e();
    L5:
        NS r1 = A0E();
        this.A0D = r1;
        if (AbstractC3370Ii.A02(r6) == false) goto L8;
    L9:
        U1 r2 = new U1(r6, r1);
    L10:
        this.A0E = r2;
        NJ r4 = new NJ(r6, r2);
        this.A0B = r4;
        r4.setId(View.generateViewId());
        r4.setListener(new UV(this));
        r2.setBrowserNavigationListener(r4.getBrowserNavigationListener());
        this.A0C = new NK(r6, null, R.attr.progressBarStyleHorizontal);
        A0F();
        r5.A0N(r3);
        return;
    L8:
        if (r6.A0D() == null) goto L9;
        r2 = new U1(r6, r6.A0D(), r1);
        goto L10
    }

    public NS A0E() {
        return new UU(this);
    }

    public void A0F() {
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-1, -2);
        r2.addRule(10);
        this.A0A.A3U(this.A0B, r2);
        RelativeLayout.LayoutParams webViewParams = new RelativeLayout.LayoutParams(-1, -2);
        webViewParams.addRule(3, this.A0B.getId());
        webViewParams.addRule(12);
        this.A0A.A3U(this.A0E, webViewParams);
        RelativeLayout.LayoutParams webViewParams2 = new RelativeLayout.LayoutParams(-1, (int) (LD.A02 * 2.0f));
        webViewParams2.addRule(3, this.A0B.getId());
        this.A0C.setProgress(0);
        this.A0A.A3U(this.A0C, webViewParams2);
    }

    public void A0G() {
        this.A07.finish(1);
    }

    public void A0H(String r1) {
    }

    public void A9Q(Intent r8, Bundle r9, C5V r10) {
        if (this.A01 >= 0) goto L5;
        this.A01 = System.currentTimeMillis();
    L5:
        String r5 = A0C(231, 11, 36);
        String r6 = A0C(220, 11, 119);
        String r0 = A0C(210, 10, LocationRequest.PRIORITY_NO_POWER);
        if (r9 != null) goto L11;
        this.A02 = r8.getStringExtra(r0);
        this.A04 = r8.getStringExtra(r6);
        String[] r4 = A0G;
        String r3 = r4[0];
        String r7 = r4[2];
        if (r3.charAt(28) != r7.charAt(28)) goto L10;
        A0G[5] = "h34ynCyxETZN0C4DuHOjqZ0ETc7IsjOt";
        this.A00 = r8.getLongExtra(r5, -1);
    L13:
        String r1 = this.A02;
        if (r1 == null) goto L17;
    L15:
        this.A0B.setUrl(r1);
        this.A0E.loadUrl(r1);
        return;
    L17:
        r1 = A0C(199, 11, 39);
        goto L15
    L10:
        throw new RuntimeException();
    L11:
        this.A02 = r9.getString(r0);
        this.A04 = r9.getString(r6);
        this.A00 = r9.getLong(r5, -1);
        goto L13
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void ACW(boolean r6) {
        this.A0E.onPause();
        if (this.A03 == false) goto L8;
        this.A03 = false;
        NN r4 = new NM(this.A0E.getFirstUrl()).A01(this.A00).A03(this.A01).A04(this.A0E.getResponseEndMs()).A00(this.A0E.getDomContentLoadedMs()).A05(this.A0E.getScrollReadyMs()).A02(this.A0E.getLoadFinishMs()).A06(System.currentTimeMillis()).A07();
        this.A09.A9V(this.A04, r4.A02());
        if (BuildConfigApi.isDebug() == false) goto L9;
        String r0 = A0C(169, 30, 38) + System.currentTimeMillis() + A0C(149, 20, 20) + r4.A01 + A0C(53, 22, 86) + r4.A03 + A0C(75, 24, 83) + r4.A04 + A0C(0, 30, 42) + r4.A00 + A0C(99, 24, 127) + r4.A05 + A0C(30, 23, 114) + r4.A02 + A0C(123, 26, 72) + r4.A06;
        return;
    L9:
        return;
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void ACu(boolean r2) {
        this.A0E.onResume();
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final void AFT(Bundle r4) {
        r4.putString(A0C(210, 10, LocationRequest.PRIORITY_NO_POWER), this.A02);
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public String getCurrentClientToken() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.MD
    public final boolean onActivityResult(int r2, int r3, Intent r4) {
        return false;
    }

    public void onDestroy() {
        this.A07.A0O(this.A06);
        AbstractC3489Ne.A03(this.A0E);
        this.A0E.destroy();
    }

    public void setListener(MC r1) {
    }
}
