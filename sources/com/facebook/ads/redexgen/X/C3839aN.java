package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.os.Message;
import android.util.Log;
import com.facebook.ads.AdError;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdExtendedListener;
import com.facebook.ads.RewardedAdListener;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3839aN implements C2D {
    public static byte[] A05;
    public static String[] A06;
    public final AbstractC3852aa A00;
    public final AnonymousClass21 A01;
    public final AnonymousClass26 A02;
    public final AnonymousClass29 A03;
    public final C3780Yn A04;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 57);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A05 = new byte[]{-77, -42, -110, -31, -44, -36, -41, -43, -26, -110, -37, -27, -110, -32, -25, -34, -34, -115, -96, -103, -113, -105, -112, -86, -112, -93, -97, -99, -116, -98, -86, -106, -112, -92, -74, -78, -79, -27, -44, -39, -43, -34, -45, -43, -66, -43, -28, -25, -33, -30, -37, -87, -82, -76, -65, -91, -78, -78, -81, -78, -65, -93, -81, -92, -91, -65, -85, -91, -71, 4, 7, 6, -1, 23, 1, 6, 14, -7, 4, 1, -4, -7, 12, 1, 7, 6, 23, 12, 1, 5, -3, 23, 3, -3, 17, -61, -37, -23, -23, -41, -35, -37, -80, -106, -66, -38, -28, -28, -38, -33, -40, -111, -45, -26, -33, -43, -35, -42, -111, -41, -32, -29, -111, -34, -42, -28, -28, -46, -40, -42, -97, -95, -94, -96, -83, -109, -96, -96, -99, -96, -83, -101, -109, -95, -95, -113, -107, -109, -83, -103, -109, -89, 4, 19, 12};
    }

    static {
        A06 = new String[]{"PyT2XUnl", "3EmvKqRjFYzRkizxlD8eotggUBC8U5J9", "Ib6uyfMRsh5ysHZ3i8ryXk3sO16qq9Ys", "q2kkzr74cnXMazMYxmC9c", "9U931lGThJH7Qz6wctlm6EKEWHFtvDAV", "f15MquYM06llw3BWZWASFwAp5egI2HKX", "yMUgiPhi", "t3xZZPMR"};
        A01();
    }

    public C3839aN(C3780Yn r1, AnonymousClass26 r2, AnonymousClass21 r3, AbstractC3852aa r4, AnonymousClass29 r5) {
        this.A04 = r1;
        this.A02 = r2;
        this.A01 = r3;
        this.A00 = r4;
        this.A03 = r5;
    }

    @Override // com.facebook.ads.redexgen.X.C2D
    public final Bundle A4e(String r2) {
        return C2L.A02(r2, this.A02);
    }

    @Override // com.facebook.ads.redexgen.X.C2D
    public final void A56() {
        this.A03.A0F(1012, null);
        this.A03.A0C();
        this.A02.A0D(null);
    }

    @Override // com.facebook.ads.redexgen.X.C2D
    public final int A7J() {
        return 1010;
    }

    @Override // com.facebook.ads.redexgen.X.C2D
    public final void A8W(Message r11) {
        InterstitialAd r6 = this.A02.A01();
        String r7 = A00(152, 3, 106);
        if (r6 != null) goto L6;
        this.A04.A07().A9a(r7, C8A.A0K, new C8B(A00(0, 17, 57)));
        return;
    L6:
        int r3 = r11.what;
        String r8 = A00(95, 9, 61);
        String r5 = A00(LocationRequest.PRIORITY_LOW_POWER, 27, 56);
        String r1 = A00(17, 17, 18);
        switch(r3) {
            case 10: goto L55;
            case 1020: goto L12;
            case 1022: goto L11;
            case 1023: goto L55;
            default: goto L9;
        };
    L11:
        this.A01.AGF();
        goto L9
    L12:
        this.A01.AG5();
        Bundle r9 = r11.getData().getBundle(r1);
        if (r9 == null) goto L16;
        this.A02.A0C(r9.getLong(A00(69, 26, 127)));
    L15:
        this.A02.A0D(null);
        goto L9
    L16:
        this.A04.A07().A9a(r7, C8A.A0V, new C8B(r5, r8 + r11));
        goto L15
    L55:
        Bundle r4 = r11.getData().getBundle(r1);
        if (r4 == null) goto L63;
        int r10 = r4.getInt(A00(51, 18, 39));
        String r12 = r4.getString(A00(131, 21, 21));
        AdError r2 = new AdError(r10, r12);
        this.A01.AG0(r2);
        if (this.A02.A02() == null) goto L62;
        this.A02.A02().onError(r6, r2);
    L60:
        this.A02.A0D(null);
        return;
    L62:
        Log.e(A00(34, 17, 55), r12);
        goto L60
    L63:
        this.A01.AFw(AnonymousClass20.A05);
        this.A04.A07().A9a(r7, C8A.A0V, new C8B(r5, r8 + r11));
    L9:
        if (this.A02.A02() != null) goto L18;
        return;
    L18:
        switch(r11.what) {
            case 1020: goto L51;
            case 1021: goto L47;
            case 1022: goto L45;
            case 1023: goto L20;
            case 1024: goto L43;
            case 1025: goto L41;
            case 1026: goto L23;
            default: goto L20;
        };
    L41:
        this.A02.A02().onLoggingImpression(r6);
        return;
    L43:
        this.A02.A02().onAdClicked(r6);
        return;
    L45:
        this.A02.A02().onInterstitialDismissed(r6);
        return;
    L47:
        this.A02.A02().onInterstitialDisplayed(r6);
        if (A06[2].charAt(18) == 'n') goto L54;
        String[] r13 = A06;
        r13[1] = "IMuRostxJ5htnzhiOcsxYcu1iidsGUgj";
        r13[5] = "ubJ4M5GxN6FfPval4rtOnbhl8vPUgGKC";
        return;
    L54:
        throw new RuntimeException();
    L51:
        this.A02.A02().onAdLoaded(r6);
        return;
    L20:
        if (this.A02.A04() != null) goto L27;
        return;
    L27:
        int r14 = r11.what;
        String[] r15 = A06;
        if (r15[3].length() == r15[7].length()) goto L54;
        A06[4] = "YO9dGq40ZDljeOjTjHA4uB3VVKU9R56I";
        switch(r14) {
            case 3000: goto L39;
            case 3001: goto L33;
            case 3002: goto L32;
            default: goto L31;
        };
    L31:
        return;
    L32:
        this.A02.A04().onRewardedAdServerFailed();
        return;
    L33:
        RewardedAdListener r16 = this.A02.A04();
        if (A06[2].charAt(18) == 'n') goto L37;
        String[] r17 = A06;
        r17[1] = "4ubpoteMIucGsWyTMsTtOH4ZOdBl9bHr";
        r17[5] = "Xxx4qDjyhZoijrhiIp4u1mFMOEMCLZoL";
        r16.onRewardedAdServerSucceeded();
        return;
    L37:
        r16.onRewardedAdServerSucceeded();
        return;
    L39:
        this.A02.A04().onRewardedAdCompleted();
        return;
    L23:
        if ((this.A02.A02() instanceof InterstitialAdExtendedListener) == false) goto L20;
        AnonymousClass26 r18 = this.A02;
        if (A06[2].charAt(18) == 'n') goto L54;
        A06[2] = "QiAUsDkapNh1fTZA9J8Gsz0JLC17Ghy8";
        ((InterstitialAdExtendedListener) r18.A02()).onInterstitialActivityDestroyed();
        goto L20
    }
}
