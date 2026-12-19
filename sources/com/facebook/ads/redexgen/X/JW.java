package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class JW implements Runnable {
    public static byte[] A03;
    public final /* synthetic */ C31087f A00;
    public final /* synthetic */ JZ A01;
    public final /* synthetic */ String A02;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 121);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A03 = new byte[]{3, 27, 5, 60, 61, 39, 32, 59, 38, 45, 89, 78, 91, 68, 89, 95, 66, 69, 76, 54, 33, 53, 49, 33, 55, 48, 27, 45, 32};
    }

    public JW(JZ r1, String r2, C31087f r3) {
        this.A01 = r1;
        this.A02 = r2;
        this.A00 = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L25;
        return;
    L25:
        C8B nvl = new C8B(A00(0, 3, 52));     // Catch: JSONException -> L22 Throwable -> L19
        JSONObject r6 = new JSONObject();     // Catch: JSONException -> L22 Throwable -> L19
        JSONArray r4 = new JSONArray();     // Catch: JSONException -> L22 Throwable -> L19
        r6.put(A00(3, 7, 45), r4);     // Catch: JSONException -> L22 Throwable -> L19
        r6.put(A00(19, 10, 61), this.A02);     // Catch: JSONException -> L22 Throwable -> L19
        List r3 = JZ.A02(this.A01);     // Catch: JSONException -> L22 Throwable -> L19
        monitor-enter(r3);     // Catch: JSONException -> L22 Throwable -> L19
        ArrayList r0 = new ArrayList(JZ.A02(this.A01));     // Catch: Throwable -> L15
        JZ.A02(this.A01).clear();     // Catch: Throwable -> L15
        monitor-exit(r3);     // Catch: Throwable -> L15
        Iterator r9 = r0.iterator();     // Catch: JSONException -> L22 Throwable -> L19
    L12:
        if (r9.hasNext() == false) goto L14;
        JY r7 = (JY) r9.next();     // Catch: JSONException -> L22 Throwable -> L19
        r4.put(A00(0, 0, 60) + JY.A00(r7) + ';' + JY.A01(r7) + ';' + JY.A02(r7));     // Catch: JSONException -> L22 Throwable -> L19
        goto L12
    L14:
        nvl.A07(r6);     // Catch: JSONException -> L22 Throwable -> L19
        nvl.A05(1);     // Catch: JSONException -> L22 Throwable -> L19
        this.A00.A07().A9b(A00(10, 9, 82), C8A.A2R, nvl);     // Catch: JSONException -> L22 Throwable -> L19
        return;
    L15:
        th = move-exception;
        throw th;     // Catch: JSONException -> L22 Throwable -> L19
    L19:
        th = move-exception;
        KL.A00(th, this);
        return;
    }
}
