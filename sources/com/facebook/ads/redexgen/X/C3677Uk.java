package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Uk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3677Uk extends KT {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ Context A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 11);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A01 = new byte[]{86, -123, -123, 98, 126, -125, 104, 121, -128, 107, 122, -121, -120, 126, -124, -125};
    }

    static {
        A02 = new String[]{"562InPUOhACtlwCEtN", "R5lwX4z8RDFVh5E8umVQyGbxSoVGO", "CYUCoKvLVtAS439EMb", "ChKnavF9Nqo0oetaNymcfBGaHAWTYXo2", "g5ZzVDftJQYE4wszTnHA7JY3RdMW3", "1hyLjyvULyVtl4OO", "Eld6CqAd7cnvJnvbiWS", "Re88eRXq7VTIVsZrXxwUq3yVYBRsOkYZ"};
        A02();
    }

    public C3677Uk(Context r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        if (L6.A04 != L5.A02) goto L5;
        return;
    L5:
        SharedPreferences r5 = KE.A00(this.A00);
        String r4 = A00(0, 16, 10);
        int r0 = r5.getInt(r4, -1);
        if (r0 == (-1)) goto L10;
        L6.A00(r0);
        L6.A04 = L5.A02;
        return;
    L10:
        if (Build.VERSION.SDK_INT < 24) goto L16;
        int returnMinSdkVersion = L6.A04(this.A00);
    L12:
        L6.A00(returnMinSdkVersion);
        if (A02[7].charAt(31) == 'G') goto L18;
        A02[3] = "Y4NBnL2AiN9ppE2ANDhRNdYoO8WQhPKC";
        r5.edit().putInt(r4, returnMinSdkVersion).commit();
        L6.A04 = L5.A02;
        return;
    L18:
        throw new RuntimeException();
    L16:
        returnMinSdkVersion = L6.A02(this.A00);
        goto L12
    }
}
