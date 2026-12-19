package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.media.AudioManager;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ll, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3444Ll {
    public static byte[] A00;
    public static String[] A01;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 80);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A00 = new byte[]{-8, -44, -40, -20, -37, -32, -26, -35, -15, -16, -21, -20, -24, -35, -11, -1, 4, 2, -1, 4, -5};
    }

    static {
        A01 = new String[]{"", "SXw", "dejWMVKCcsRHbrwAIECa6aRABNrvRLL1", "Mpo", "dfeQdAe6W2quBxkeKKSlZfT5B8UcRWSp", "PPqjaOYWzYRlppBEr7ot7ueRFIAfsGXr", "QjvNArJcMH0SA20xehHAs5TxpNTDNPBN", "WLwkcjK3klW5xWY"};
        A02();
    }

    public static float A00(Context r4) {
        AudioManager r2 = (AudioManager) r4.getSystemService(A01(2, 5, 39));
        if (r2 == null) goto L12;
        int r0 = r2.getStreamVolume(3);
        int maxVolume = r2.getStreamMaxVolume(3);
        if (maxVolume <= 0) goto L14;
        float r5 = r0 * 1.0f;
        float r3 = maxVolume;
        if (A01[6].charAt(22) != 84) goto L9;
        A01[2] = "0x0JMOwm3zHAjWtXS56jSdeaa6cHcp3J";
        return r5 / r3;
    L9:
        throw new RuntimeException();
    L14:
        return 0.0f;
    L12:
        return 0.0f;
    }

    public static void A03(Map<String, String> r6, boolean r7, boolean r8) {
        String r5 = A01(1, 1, 83);
        String r4 = A01(0, 1, 120);
        if (r7 == false) goto L10;
        String r3 = r5;
    L5:
        r6.put(A01(7, 8, 44), r3);
        if (r8 == false) goto L9;
    L7:
        r6.put(A01(15, 6, 70), r5);
        return;
    L9:
        r5 = r4;
        goto L7
    L10:
        r3 = r4;
        goto L5
    }
}
