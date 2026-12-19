package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import com.facebook.ads.NativeAd;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ba, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3200Ba extends SA {
    public static byte[] A0F;
    public static final String A0G = null;
    public Uri A00;
    public NativeAd A01;
    public J2 A02;
    public MP A03;
    public SF A04;
    public C9I A05;
    public String A06;
    public String A07;
    public String A08;
    public final C1A A09;
    public final C3780Yn A0A;
    public final AbstractC3557Pu A0B;
    public final AbstractC3524On A0C;
    public final O7 A0D;
    public final String A0E;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0F, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 17);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A0F = new byte[]{122, -104, -91, 94, -85, 87, -86, -85, -104, -87, -85, 87, 120, -84, -101, -96, -100, -91, -102, -100, -123, -100, -85, -82, -90, -87, -94, 120, -102, -85, -96, -83, -96, -85, -80, 101, 87, -124, -104, -94, -100, 87, -86, -84, -87, -100, 87, -85, -97, -104, -85, 87, -96, -85, 94, -86, 87, -96, -91, 87, -80, -90, -84, -87, 87, 120, -91, -101, -87, -90, -96, -101, -124, -104, -91, -96, -99, -100, -86, -85, 101, -81, -92, -93, 87, -99, -96, -93, -100, 101, -77, -32, -32, -35, -32, -88, -114, 109, 105, 104, -100, -117, -112, -116, -107, -118, -116, 117, -116, -101, -98, -106, -103, -110, 113, -103, -105, -104, 68, -105, -119, -104, 103, -112, -115, -119, -110, -104, 120, -109, -113, -119, -110, 68, -118, -115, -106, -105, -104, 113, -103, -105, -104, 68, -105, -119, -104, 122, -115, -120, -119, -109, 121, 118, 109, 68, -109, -106, 68, -105, -119, -104, 122, -115, -120, -119, -109, 113, 116, 104, 68, -118, -115, -106, -105, -104, -16, -3, -18, -16, -14, 3, -8, 5, -8, 3, 8, -80, -71, -74, -78, -69, -63, -95, -68, -72, -78, -69, -7, -22, -5, -4, -14, -9, -16, -107, -105, -118, -119, -118, -117, -114, -109, -118, -119, 116, -105, -114, -118, -109, -103, -122, -103, -114, -108, -109, 112, -118, -98, -48, -55, -60, -52, -48, -64, -92, -65, -39, -41, -55, -78, -59, -40, -51, -38, -55, -89, -40, -59, -90, -39, -40, -40, -45, -46, -41, -54, -59, -58, -48, -83, -48, -56, -56, -58, -45, -22, -35, -40, -39, -29, -63, -60, -72, -120, 123, 118, 119, -127, 101, 119, 119, 125, 102, 123, 127, 119, -40, -53, -58, -57, -47, -73, -76, -82, -3, -16, -21, -20, -10, -26, -5, -16, -12, -20, -26, -9, -10, -13, -13, -16, -11, -18, -26, -16, -11, -5, -20, -7, -3, -24, -13, -87, -100, -104, -86, -121, -84, -93, -104};
    }

    static {
        A03();
        A0G = C3200Ba.class.getSimpleName();
    }

    public C3200Ba(C3780Yn r2) {
        super(r2);
        this.A0E = UUID.randomUUID().toString();
        this.A0D = new C3205Bf(this);
        this.A0C = new C3204Be(this);
        this.A0B = new C3203Bd(this);
        this.A09 = new C1A(this, r2);
        this.A0A = r2;
        A02();
    }

    public C3200Ba(C3780Yn r2, AttributeSet r3) {
        super(r2, r3);
        this.A0E = UUID.randomUUID().toString();
        this.A0D = new C3205Bf(this);
        this.A0C = new C3204Be(this);
        this.A0B = new C3203Bd(this);
        this.A09 = new C1A(this, r2);
        this.A0A = r2;
        A02();
    }

    public C3200Ba(C3780Yn r2, AttributeSet r3, int r4) {
        super(r2, r3, r4);
        this.A0E = UUID.randomUUID().toString();
        this.A0D = new C3205Bf(this);
        this.A0C = new C3204Be(this);
        this.A0B = new C3203Bd(this);
        this.A09 = new C1A(this, r2);
        this.A0A = r2;
        A02();
    }

    public static /* synthetic */ MP A00(C3200Ba r0) {
        return r0.A03;
    }

    private void A02() {
        getEventBus().A03(new AbstractC31428s[]{this.A0D, this.A0C, this.A0B});
    }

    private void A04(Intent r5) {
        if (this.A05 != null) goto L7;
        A05(A01(114, 25, 19));
        return;
    L7:
        if (this.A00 == null) goto L9;
    L12:
        r5.putExtra(A01(237, 18, 83), this.A07);
        r5.putExtra(A01(322, 8, 34), KB.A09);
        String r3 = this.A00.toString();
        r5.putExtra(A01(287, 8, 81), r3);
        String r4 = this.A06;
        if (r4 != null) goto L15;
        r4 = A01(0, 0, 39);
    L15:
        r5.putExtra(A01(187, 11, 60), r4);
        r5.putExtra(A01(266, 8, 99), this.A08);
        int r6 = LD.A00(this.A0A);
        r5.putExtra(A01(205, 24, 20), r6);
        r5.putExtra(A01(274, 13, 1), getCurrentPositionInMillis());
        r5.putExtra(A01(229, 8, 74), this.A0E);
        Bundle r7 = this.A05.A0X();
        r5.putExtra(A01(255, 11, 80), r7);
        int r8 = getVideoProgressReportIntervalMs();
        r5.putExtra(A01(295, 27, 118), r8);
        r5.addFlags(268435456);
        return;
    L9:
        if (this.A08 != null) goto L12;
        A05(A01(139, 37, 19));
    }

    private void A05(String r8) {
        this.A0A.A07().A9a(A01(198, 7, 120), C8A.A28, new C8B(AdErrorType.PARSER_FAILURE.getDefaultErrorMessage(), A01(90, 7, 93) + r8));
        if (AdInternalSettings.isDebugBuild() == false) goto L6;
        Log.w(A0G, r8);
        return;
    }

    public final void A0m() {
        NativeAd r0 = this.A01;
        if (r0 == null) goto L6;
        r0.onCtaBroadcast();
        return;
    }

    public final void A0n() {
        AdActivityIntent r2 = C3418Kj.A04(this.A0A);
        A04(r2);
        A0e(false, 6);     // Catch: Exception -> L4
        setVisibility(8);     // Catch: Exception -> L4
        C3418Kj.A0A(this.A0A, r2);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        AnonymousClass89 r6 = this.A0A.A07();
        int r4 = C8A.A0D;
        C8B r3 = new C8B(e);
        r6.A9a(A01(176, 11, 126), r4, r3);
        Log.e(A01(97, 17, 22), A01(0, 90, 38), e);
    }

    public MP getListener() {
        return this.A03;
    }

    public String getUniqueId() {
        return this.A0E;
    }

    @Override // com.facebook.ads.redexgen.X.SA, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A09.A02();
    }

    @Override // com.facebook.ads.redexgen.X.SA, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.A09.A03();
        super.onDetachedFromWindow();
    }

    public void setAdEventManager(J2 r1) {
        this.A02 = r1;
    }

    public void setClientToken(String r11) {
        SF r0 = this.A04;
        if (r0 == null) goto L5;
        r0.A0C();
    L5:
        C9I r1 = this.A05;
        if (r1 == null) goto L8;
        r1.A0i();
    L8:
        this.A06 = r11;
        SF r3 = null;
        if (r11 == null) goto L20;
        C9I r2 = new C9I(this.A0A, this.A02, this, r11);
    L11:
        this.A05 = r2;
        if (r2 != null) goto L14;
    L19:
        this.A04 = null;
        return;
    L14:
        if (C3369Ih.A1X(this.A0A) == false) goto L19;
        if (r11 == null) goto L17;
        r3 = new SF(this.A0A, this.A02, this, r11, this.A05, null);
    L17:
        this.A04 = r3;
        return;
    L20:
        r2 = null;
        goto L11
    }

    public void setEnableBackgroundVideo(boolean r2) {
        this.A0D.setBackgroundPlaybackEnabled(r2);
    }

    public void setListener(MP r1) {
        this.A03 = r1;
    }

    public void setNativeAd(NativeAd r1) {
        this.A01 = r1;
    }

    public void setVideoCTA(String r1) {
        this.A07 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.SA
    public void setVideoMPD(String r4) {
        if (r4 != null) goto L4;
    L7:
        this.A08 = r4;
        super.setVideoMPD(r4);
        return;
    L4:
        if (this.A05 != null) goto L7;
        A05(A01(114, 25, 19));
    }

    @Override // com.facebook.ads.redexgen.X.SA
    public void setVideoURI(Uri r4) {
        if (r4 != null) goto L4;
    L7:
        this.A00 = r4;
        super.setVideoURI(r4);
        return;
    L4:
        if (this.A05 != null) goto L7;
        A05(A01(114, 25, 19));
    }
}
