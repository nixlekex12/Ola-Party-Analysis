package com.facebook.ads.redexgen.X;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2n, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C29942n {
    public static byte[] A04;
    public static String[] A05;
    public boolean A00;
    public boolean A01;
    public final BroadcastReceiver A02;
    public final IntentFilter A03;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 19);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A04 = new byte[]{109, 9, 8, 12, 9, 97, 39, 40, 45, 53, 36, 51, 124, 127, 72, 78, 72, 68, 91, 72, 95, 86, 66};
    }

    static {
        A05 = new String[]{"XC94AwcgSvjgVkKSrw6USa9yjPBs64Er", "sEOY3yVdzVjZYc5fCydQIWNRtoI3Ep8p", "tsp8L53mE941fUp", "tfJ", "WI5YCVlpnY9sS2vUV4hGrlGwgmIaf2Io", "oZjWXXS8g7ghKD4scwMqufEnh", "pMetx8l337qhdnOFVjsjKuwa37", "eWa41C8ZyjQQf2L"};
        A01();
    }

    public C29942n(IntentFilter r1, BroadcastReceiver r2) {
        this.A03 = r1;
        this.A02 = r2;
    }

    public final String toString() {
        StringBuilder r4 = new StringBuilder(org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3);
        r4.append(A00(13, 9, 62));
        r4.append(this.A02);
        r4.append(A00(5, 8, 82));
        r4.append(this.A03);
        if (this.A01 == false) goto L5;
        r4.append(A00(0, 5, 94));
    L5:
        String r3 = A00(22, 1, 44);
        String[] r2 = A05;
        String r1 = r2[7];
        String r0 = r2[2];
        if (r1.length() != r0.length()) goto L8;
        A05[5] = "FUdb7WkfGlB";
        r4.append(r3);
        return r4.toString();
    L8:
        throw new RuntimeException();
    }
}
