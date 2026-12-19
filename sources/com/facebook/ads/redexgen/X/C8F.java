package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8F, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class C8F {
    public static byte[] A00;
    public static String[] A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L4:
        if (r7 >= r3.length) goto L11;
        int r8 = r3[r7] - r6;
        if (A01[1].charAt(1) == 'a') goto L9;
        String[] r2 = A01;
        r2[4] = "1M2Y98BwTvEPUGLlCwxj254fliWahs1n";
        r2[0] = "azYACSqPfJkxfvivKERNz1YXvsYHtm8K";
        r3[r7] = (byte) (r8 - 68);
        r7 = r7 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r3);
    }

    public static void A02() {
        A00 = new byte[]{-47, -12, -20, -20, -18, -13, -20, -91, -45, -22, -7, -4, -12, -9, -16, -91, -54, -5, -22, -13, -7, -52, -35, -38, -55, -36, -47, -41, -42, 28, 41, 41, 38, 41, -9, 3, 3, -1, -18, 2, 3, -16, 3, 4, 2, -18, -14, -2, -13, -12, 22, 13, 28, 31, 23, 26, 19, -38, -53, -29, -42, -39, -53, -50, -55, -35, -45, -28, -49, 15, 16, -3, 14, 16, -5, 16, 5, 9, 1, -40, -45, -49, -46, -60, -57, -62, -42, -52, -35, -56};
    }

    static {
        A01 = new String[]{"a6IxlCkVmcf1QOD6ZYjDV7INHBfwC5pE", "pjHGmgbtiOqji60ouNqSwKm8iDwdL2il", "jT1wBn6CKnjHaXeX1", "64rNhN6ZFhDWGxpIQ", "ze8vByysvbBiliYVuotBM6Di85tpEUzv", "oRRmyqjSmqskFAvbDRZ10d57ZrKFDjEI", "44vbl6FfanMIMy7ytQNCDD1eXfOrnFTF", "rkbwsxy0OcV7GrP7ELmdkRDeQR2uGuGh"};
        A02();
    }

    public static JSONObject A01(C31087f r9, long r10, long r12, long r14, long r16, int r18, Exception r19) {
        JSONObject r5 = new JSONObject();
        r5.put(A00(69, 10, 88), r10);     // Catch: JSONException -> L22
        String r6 = A00(21, 8, 36);     // Catch: JSONException -> L22
        double r1 = r12;
        if (A01[1].charAt(1) == 'a') goto L21;
        String[] r4 = A01;
        r4[5] = "jMg5lz9yrKYKrG7ow7Rg5ttUcJr1AiZd";
        r4[6] = "pmFVBxkrFRXwpMq5qFraASgBsRnTrBpW";
        r5.put(r6, r1 / 1000.0d);     // Catch: JSONException -> L18
        r5.put(A00(57, 12, 38), r14);     // Catch: JSONException -> L16
        r5.put(A00(79, 11, 31), r16);     // Catch: JSONException -> L26
        r5.put(A00(34, 16, 75), r18);     // Catch: JSONException -> L14
        if (r19 == null) goto L28;
        r5.put(A00(29, 5, 115), r19.getMessage());     // Catch: JSONException -> L14
    L28:
        return r5;
    L14:
        e = e;
    L27:
        r9.A07().A3c(e);
    L26:
        e = e;
    L16:
        e = e;
    L18:
        e = e;
        goto L27
    L21:
        throw new RuntimeException();
    L22:
        e = e;
    L24:
        e = e;
        goto L27
    }

    public static void A03(C31087f r6, long r7, long r9, long r11, long r13, int r15, Exception r16) {
        C8B r5 = new C8B(A00(0, 21, 65));
        r5.A05(1);
        r5.A07(A01(r6, r7, r9, r11, r13, r15, r16));
        AnonymousClass89 r4 = r6.A07();
        int r3 = C8A.A20;
        r4.AAA(A00(50, 7, 100), r3, r5);
    }
}
