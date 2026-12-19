package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.HashMap;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class OM {
    public static byte[] A00;
    public static String[] A01;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 71);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A00 = new byte[]{8, 97, 91, 8, 97, 70, 91, 92, 73, 70, 92, 8, 79, 73, 69, 77, 91, 8, 73, 68, 68, 71, 95, 77, 76, 18, 8, 64, 41, 19, 64, 41, 14, 19, 20, 1, 14, 20, 64, 7, 1, 13, 5, 19, 90, 64, 77, 10, 2, 2, 10, 1, 8, 77, 11, 12, 1, 1, 15, 12, 14, 6, 77, 24, 31, 1, 77, 12, 27, 12, 4, 1, 12, 15, 1, 8, 87, 77, 119, 62, 36, 4, 35, 56, 37, 50, 109, 119, 124, 108, 58, 37, 40, 41, 35, 108, 57, 62, 32, 108, 37, Utf8.REPLACEMENT_BYTE, 108, 34, 57, 32, 32, 118, 108, 94, 82, 80, 19, 91, 92, 94, 88, 95, 82, 82, 86, 19, 86, 92, 73, 92, 83, 92, 74, 77, 86, 75, 92, 120, 127, 100, 121, 110, 84, 126, 121, 103, 84, 124, 110, 105, 84, 109, 106, 103, 103, 105, 106, 104, 96, 69, 90, 87, 86, 92, 108, 70, 65, 95};
    }

    static {
        A01 = new String[]{"zHQaRI8Z04iZfuq60cOZ3MtOUQtnyLXk", "Py81lTfXTPvOohagzwztlFMwKgIeaa04", "ZBx", "ff4Sljy7OS0rEQC0yVPpTgSrr8dBXGgO", "WJ7E7dTZMlxiqC9ofw7stZL7dYzOgEyn", "lEp0yqe8iFuZgqtiF5MEL7dQIxoaDf7o", "1LQBU", "K3MGC9Pem9CSlPJADsZARPOkTW1wXgVW"};
        A02();
    }

    public static OL A00(OP r20, Bundle r21, boolean r22) {
        boolean r6 = false;
        r20.A05().A0F().A00(false);
        C1G r17 = r20.A04().A0x();
        double r0 = OI.A00(r17);
        boolean r10 = r20.A04().A0x().A0N();
        boolean r4 = OI.A06(r20.A00(), r20.A01(), r0);
        AbstractC29370h r9 = C29380i.A00(r20.A05(), r20.A06(), A01(0, 0, 67), AbstractC3431Ky.A00(r20.A04().A0x().A0F().A05()), new HashMap(), r20.A04().A0y());
        boolean r8 = !TextUtils.isEmpty(r17.A0D().A08());
        if (C3369Ih.A1W(r20.A05()) == false) goto L5;
        r20.A05().A0A().AGv(r20.A02(), r20.A04().A12(), r8);
    L5:
        boolean r7 = A03(r20, r8);
        if (r10 == true) goto L8;
    L9:
        if (r7 == false) goto L14;
    L10:
        OL r3 = new TT(r20, r7);
    L11:
        if (r22 == false) goto L13;
        r3.A10(r17, r20.A04().A12(), r0, r21);
    L13:
        return r3;
    L14:
        if (r8 == false) goto L16;
        r3 = new BI(r20);
        goto L11
    L16:
        if (r8 == false) goto L18;
    L20:
        if (r4 == false) goto L29;
        int r11 = r20.A00();
        if (A01[2].length() != 3) goto L24;
        A01[6] = "JelR9";
        if (r11 != 2) goto L28;
        r6 = true;
    L28:
        r3 = new C3646Tf(r20, r6);
        goto L11
    L24:
        throw new RuntimeException();
    L29:
        r3 = new C3643Tc(r20, OI.A04(r0));
        goto L11
    L18:
        if (C3369Ih.A2A(r20.A05()) == false) goto L20;
        r3 = new BJ(r20, r4);
        goto L11
    L8:
        if ((r9 instanceof C3292Fe) == true) goto L10;
        goto L9
    }

    public static boolean A03(OP r11, boolean r12) {
        boolean r10 = false;
        if (r11.A04().A0p() == false) goto L5;
        if (r12 == false) goto L5;
        Uri r4 = AbstractC3431Ky.A00(r11.A04().A0x().A0F().A05());
        String r3 = r4.getAuthority();
        if (TextUtils.isEmpty(r3) == false) goto L10;
        r11.A05().A0E().AAF();
        return false;
    L10:
        boolean isInstantGames = r3.equals(A01(org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3, 5, 126));
        if (r4.getQueryParameter(A01(155, 9, 116)) != null) goto L31;
        boolean isStoreUrl = true;
    L13:
        String r1 = r4.getQueryParameter(A01(133, 22, 76));
        if (TextUtils.isEmpty(r1) == false) goto L16;
    L30:
        boolean isGoogleFallBackUrlAvailable = false;
    L18:
        boolean r6 = r11.A05().getPackageName().equals(A01(109, 19, 122));
        boolean isVideoUrlNull = r11.A04().A0q();
        if (isInstantGames == false) goto L25;
        if (isStoreUrl == false) goto L25;
        if (isGoogleFallBackUrlAvailable == false) goto L25;
        if (r6 == false) goto L24;
        if (isVideoUrlNull == false) goto L25;
    L24:
        r10 = true;
    L25:
        if (r10 == true) goto L35;
        int r5 = Build.VERSION.SDK_INT;
        if (A01[2].length() != 3) goto L29;
        String[] r2 = A01;
        r2[4] = "ixVJz4LKAvkUhWpfUwnrm68OXA5reQsq";
        r2[1] = "n4hyezKFC81nHjNiPwRfUtRp762j8aVq";
        if (r5 < 24) goto L35;
        r11.A05().A0E().AAE(A01(78, 11, 16) + isInstantGames + A01(89, 20, 11) + isStoreUrl + A01(46, 32, 42) + isGoogleFallBackUrlAvailable + A01(27, 19, 39) + r6 + A01(0, 27, 111) + isVideoUrlNull);
        goto L35
    L29:
        throw new RuntimeException();
    L35:
        return r10;
    L16:
        if (r1.contains(r11.A04().A0Q()) == false) goto L30;
        isGoogleFallBackUrlAvailable = true;
        goto L18
    L31:
        isStoreUrl = false;
    L5:
        return false;
    }
}
