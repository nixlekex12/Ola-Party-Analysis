package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class PI implements Runnable {
    public static byte[] A02;
    public final /* synthetic */ PM A00;
    public final /* synthetic */ String A01;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 41);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A02 = new byte[]{108, 64, 90, 67, 75, 15, 65, 64, 91, 15, 95, 78, 93, 92, 74, 15, 92, 74, 93, 89, 74, 93, 15, 66, 74, 92, 92, 78, 72, 74, 123, 76, 76, 81, 76, 30, 78, 95, 76, 77, 87, 80, 89, 30, 116, 109, 113, 112, 30, 87, 80, 30, 78, 81, 77, 74, 115, 91, 77, 77, 95, 89, 91, 30, 103, 115, 114, 110, 77, 99, 127, 32, 61, 49, 55, 36, 26, 33, 36, 49, 36, 108, 97, 104, 125, 28, 26};
    }

    public PI(PM r1, String r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L17;
        return;
    L17:
        JSONObject r2 = new JSONObject(this.A01);     // Catch: JSONException -> L11 Throwable -> L14
        if (PM.A02(this.A00).equals(r2.optString(A00(64, 7, 47))) == true) goto L10;
        PM.A00(this.A00).A04(C8A.A11, A00(0, 30, 6));     // Catch: JSONException -> L11 Throwable -> L14
        return;
    L10:
        PM.A0H(this.A00, PK.A00(r2.optString(A00(81, 4, 49))), r2.optString(A00(71, 10, 108), A00(85, 2, 78)));     // Catch: JSONException -> L11 Throwable -> L14
        return;
    L14:
        th = move-exception;
        KL.A00(th, this);
        return;
    L11:
        e = move-exception;
        PM.A00(this.A00).A04(C8A.A15, A00(30, 34, 23) + e.getMessage());     // Catch: Throwable -> L14
    }
}
