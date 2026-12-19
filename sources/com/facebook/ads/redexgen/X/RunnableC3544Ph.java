package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ph, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC3544Ph implements Runnable {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ C9R A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 18);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        byte[] r3 = {12, 51, 62, Utf8.REPLACEMENT_BYTE, 53, 10, 54, 59, 35, 56, 59, 57, 49, 31, 40, 40, 53, 40};
        if (A02[1].charAt(23) != 'K') goto L5;
        String[] r2 = A02;
        r2[7] = "A0q876J4tZs52Ekfd4RAns8rddsLZMZI";
        r2[0] = "8q1dRMivP5Tdv15zR8IgwT8qhlVYesmy";
        A01 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A02 = new String[]{"8vJSkdftfADdQfAHliFxPF8rPO9WPGls", "GhlXUiQB5e5u02XqNxNWNeCKPeVKjYEZ", "Gph9c0UvmRxipzP0t5nr5UcpcMkZF", "2Hx", "Z7V0Td9h4", "73nZsDchDyg56oZ4XPBfjpsU", "FVxK20XbexvbAX1X2tgr9gQBHO7cWF", "2kskKAMtduGXueKHObaD2J8oFHf05nvp"};
        A01();
    }

    public RunnableC3544Ph(C9R r1) {
        this.A00 = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L15;
        return;
    L15:
        C9Q.A0C(this.A00.A00, A00(0, 18, 72));     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        if (A02[1].charAt(23) != 'K') goto L12;
        String[] r2 = A02;
        r2[4] = "fqamCUNwf";
        r2[5] = "B5vyeoYMTrLFIeMZvtcbxM1r";
        KL.A00(th, this);
        return;
    L12:
        throw new RuntimeException();
    }
}
