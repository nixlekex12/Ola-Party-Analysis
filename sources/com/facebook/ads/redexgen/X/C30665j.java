package com.facebook.ads.redexgen.X;

import android.content.Context;
import com.facebook.ads.NativeAdScrollView;
import com.facebook.ads.NativeAdView;
import com.facebook.ads.NativeAdViewAttributes;
import com.facebook.ads.NativeAdsManager;
import com.facebook.ads.internal.api.NativeAdScrollViewApi;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5j, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C30665j implements NativeAdScrollViewApi {
    public static byte[] A07;
    public final int A00;
    public final NativeAdScrollView.AdViewProvider A01;
    public final NativeAdView.Type A02;
    public final NativeAdViewAttributes A03;
    public final NativeAdsManager A04;
    public final ZE A05;
    public final C3780Yn A06;

    static {
        A07();
    }

    public static String A06(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A07, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 33);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A07() {
        A07 = new byte[]{-61, -21, -23, -22, -106, -26, -24, -27, -20, -33, -38, -37, -106, -41, -106, -60, -41, -22, -33, -20, -37, -73, -38, -52, -33, -37, -19, -92, -54, -17, -26, -37, -94, -106, -73, -38, -52, -33, -37, -19, -58, -24, -27, -20, -33, -38, -37, -24, -106, -27, -24, -106, -41, -106, -28, -41, -22, -33, -20, -37, -73, -38, -52, -33, -37, -19, -66, -37, -33, -35, -34, -22, -70, -26, -106, -87, -68, -79, -66, -83, -119, -84, -69, -107, -87, -74, -87, -81, -83, -70, 104, -74, -73, -68, 104, -76, -73, -87, -84, -83, -84};
    }

    public C30665j(NativeAdScrollView r5, Context r6, NativeAdsManager r7, NativeAdScrollView.AdViewProvider r8, int r9, NativeAdView.Type r10, NativeAdViewAttributes r11, int r12) {
        if (r7.isLoaded() == false) goto L17;
        if (r10 != null) goto L7;
        if (r8 != null) goto L7;
        if (r9 > 0) goto L7;
        throw new IllegalArgumentException(A06(0, 74, 85));
    L7:
        this.A06 = C30595c.A03(r6);
        this.A04 = r7;
        this.A03 = r11;
        this.A01 = r8;
        this.A02 = r10;
        this.A00 = r12;
        ZF r3 = new ZF(this);
        ZE r2 = new ZE(r6);
        this.A05 = r2;
        if (r10 == null) goto L12;
        ZE.A01(r2, (int) (LD.A02 * r10.getHeight()));
    L10:
        r2.setAdapter(r3);
        setInset(20);
        r3.A09();
        r5.addView(r2);
        return;
    L12:
        if (r9 <= 0) goto L10;
        ZE.A01(r2, ((int) LD.A02) * r9);
        goto L10
    L17:
        throw new IllegalStateException(A06(74, 27, 39));
    }

    public static /* synthetic */ int A00(C30665j r0) {
        return r0.A00;
    }

    public static /* synthetic */ NativeAdScrollView.AdViewProvider A01(C30665j r0) {
        return r0.A01;
    }

    public static /* synthetic */ NativeAdView.Type A02(C30665j r0) {
        return r0.A02;
    }

    public static /* synthetic */ NativeAdViewAttributes A03(C30665j r0) {
        return r0.A03;
    }

    public static /* synthetic */ NativeAdsManager A04(C30665j r0) {
        return r0.A04;
    }

    public static /* synthetic */ C3780Yn A05(C30665j r0) {
        return r0.A06;
    }

    @Override // com.facebook.ads.internal.api.NativeAdScrollViewApi
    public final void setInset(int r5) {
        if (r5 <= 0) goto L5;
        float r3 = LD.A02;
        float density = r5;
        int insetDp = Math.round(density * r3);
        this.A05.setPadding(insetDp, 0, insetDp, 0);
        float density2 = r5 / 2;
        this.A05.setPageMargin(Math.round(density2 * r3));
        this.A05.setClipToPadding(false);
        return;
    }
}
