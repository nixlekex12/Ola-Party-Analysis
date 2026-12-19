package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.os.Message;
import android.util.Log;
import com.facebook.ads.AdError;
import com.facebook.ads.RewardedVideoAdExtendedListener;
import com.facebook.ads.S2SRewardedVideoAdListener;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3835aJ implements C2D {
    public static byte[] A05;
    public static String[] A06;
    public final AbstractC3852aa A00;
    public final AnonymousClass21 A01;
    public final AnonymousClass29 A02;
    public final C2F A03;
    public final C3780Yn A04;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 116);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A05 = new byte[]{57, 28, 88, 23, 26, 18, 29, 27, 12, 88, 17, 11, 88, 22, 13, 20, 20, 56, 47, 52, 62, 54, Utf8.REPLACEMENT_BYTE, 37, Utf8.REPLACEMENT_BYTE, 34, 46, 40, 59, 41, 37, 49, Utf8.REPLACEMENT_BYTE, 35, 9, 13, 14, 58, 43, 38, 42, 33, 44, 42, 1, 42, 59, 56, 32, 61, 36, 98, 101, 127, 116, 110, 121, 121, 100, 121, 116, 104, 100, 111, 110, 116, 96, 110, 114, 14, 9, 19, 24, 21, 17, 24, 17, 14, 3, 2, 8, 24, 3, 18, 21, 6, 19, 14, 8, 9, 24, 12, 2, 30, 111, 108, 109, 100, 124, 106, 109, 117, 98, 111, 106, 103, 98, 119, 106, 108, 109, 124, 119, 106, 110, 102, 124, 104, 102, 122, 59, 19, 5, 5, 23, 17, 19, 76, 86, 96, 68, 94, 94, 68, 67, 74, 13, 79, 88, 67, 73, 65, 72, 13, 75, 66, 95, 13, 64, 72, 94, 94, 76, 74, 72, 8, 44, 54, 54, 44, 43, 34, 101, 39, 48, 43, 33, 41, 32, 101, 35, 42, 55, 101, 40, 32, 54, 54, 36, 34, 32, 107, 90, 93, 91, 86, 76, 91, 91, 70, 91, 86, 68, 76, 90, 90, 72, 78, 76, 86, 66, 76, 80, 5, 20, 13};
        String[] r2 = A06;
        String r1 = r2[6];
        String r0 = r2[7];
        if (r1.length() == r0.length()) goto L7;
        String[] r3 = A06;
        r3[1] = "11z8nLjTbJ8kXGgkHyQ0qsLYj80GB6ec";
        r3[2] = "E5wc";
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A06 = new String[]{"l1o30ubgNMqwIxdsvAhdwl", "uEolzpc8zYF03u8DLAeDfs0A9wQx2vsd", "zKwy", "mFz9Za5MD8BXE4Lkxv", "Wms6Ep20", "", "s6yiLC", "izOiniaIEQHycLDhhOkzL"};
        A01();
    }

    public C3835aJ(C3780Yn r1, C2F r2, AnonymousClass21 r3, AbstractC3852aa r4, AnonymousClass29 r5) {
        this.A04 = r1;
        this.A03 = r2;
        this.A01 = r3;
        this.A00 = r4;
        this.A02 = r5;
    }

    @Override // com.facebook.ads.redexgen.X.C2D
    public final Bundle A4e(String r2) {
        return C2L.A03(r2, this.A03);
    }

    @Override // com.facebook.ads.redexgen.X.C2D
    public final void A56() {
        this.A02.A0F(AdError.CACHE_ERROR_CODE, null);
        this.A02.A0C();
        this.A03.A03(null);
    }

    @Override // com.facebook.ads.redexgen.X.C2D
    public final int A7J() {
        return AdError.SERVER_ERROR_CODE;
    }

    @Override // com.facebook.ads.redexgen.X.C2D
    public final void A8W(Message r10) {
        com.facebook.ads.Ad r3 = this.A03.A00();
        String r7 = A00(203, 3, 16);
        if (r3 != null) goto L6;
        this.A04.A07().A9a(r7, C8A.A0K, new C8B(A00(0, 17, 12)));
        return;
    L6:
        int r5 = r10.what;
        String r2 = A00(120, 9, 2);
        String r1 = A00(17, 17, 14);
        switch(r5) {
            case 10: goto L44;
            case 2100: goto L13;
            case 2103: goto L44;
            case 2106: goto L12;
            case 2110: goto L11;
            default: goto L9;
        };
    L11:
        this.A01.AGF();
        goto L9
    L12:
        this.A03.A03(null);
        goto L9
    L13:
        this.A01.AG5();
        Bundle r6 = r10.getData().getBundle(r1);
        if (r6 == null) goto L19;
        this.A03.A01 = r6.getLong(A00(94, 26, 87));
        C2F r8 = this.A03;
        int r9 = r6.getInt(A00(69, 25, 51));
        String[] r4 = A06;
        if (r4[6].length() == r4[7].length()) goto L54;
        String[] r11 = A06;
        r11[6] = "eimvHB";
        r11[7] = "9nAYjps8XJWkdVKe7ORqJ";
        r8.A00 = r9;
    L18:
        this.A03.A03(null);
        goto L9
    L54:
        throw new RuntimeException();
    L19:
        this.A04.A07().A9a(r7, C8A.A0V, new C8B(A00(129, 26, 89), r2 + r10));
        goto L18
    L44:
        Bundle r12 = r10.getData().getBundle(r1);
        if (r12 == null) goto L52;
        int r13 = r12.getInt(A00(51, 18, 95));
        String r14 = r12.getString(A00(182, 21, 125));
        AdError r15 = new AdError(r13, r14);
        this.A01.AG0(r15);
        if (this.A03.A04 == null) goto L51;
        this.A03.A04.onError(r3, r15);
    L49:
        this.A03.A03(null);
        return;
    L51:
        Log.e(A00(34, 17, 59), r14);
        goto L49
    L52:
        this.A01.AFw(AnonymousClass20.A05);
        String errorMessage = r2 + r10;
        this.A04.A07().A9a(r7, C8A.A0V, new C8B(A00(155, 27, 49), errorMessage));
    L9:
        if (this.A03.A04 != null) goto L21;
        return;
    L21:
        switch(r10.what) {
            case 2100: goto L42;
            case 2104: goto L40;
            case 2105: goto L38;
            case 2106: goto L35;
            case 2110: goto L32;
            case 3000: goto L23;
            case 3001: goto L29;
            case 3002: goto L25;
            default: goto L22;
        };
    L22:
        return;
    L23:
        this.A03.A04.onRewardedVideoCompleted();
        return;
    L32:
        this.A03.A04.onRewardedVideoClosed();
        return;
    L38:
        this.A03.A04.onLoggingImpression(r3);
        return;
    L40:
        this.A03.A04.onAdClicked(r3);
        return;
    L42:
        this.A03.A04.onAdLoaded(r3);
        return;
    L25:
        if ((this.A03.A04 instanceof S2SRewardedVideoAdListener) == false) goto L56;
        ((S2SRewardedVideoAdListener) this.A03.A04).onRewardServerFailed();
        return;
    L56:
        return;
    L29:
        if ((this.A03.A04 instanceof S2SRewardedVideoAdListener) == false) goto L57;
        ((S2SRewardedVideoAdListener) this.A03.A04).onRewardServerSuccess();
        return;
    L57:
        return;
    L35:
        if ((this.A03.A04 instanceof RewardedVideoAdExtendedListener) == false) goto L58;
        ((RewardedVideoAdExtendedListener) this.A03.A04).onRewardedVideoActivityDestroyed();
        return;
    }
}
