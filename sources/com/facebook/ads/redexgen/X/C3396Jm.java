package com.facebook.ads.redexgen.X;

import android.util.Log;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3396Jm implements RJ {
    public static byte[] A04;
    public int A00;
    public String A01;
    public Map<String, List<String>> A02;
    public byte[] A03;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 65);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A04 = new byte[]{-79, -56, -41, -38, -46, -43, -50, -125, -56, -43, -43, -46, -43};
    }

    public C3396Jm(HttpURLConnection r6, byte[] r7) {
        this.A00 = r6.getResponseCode();     // Catch: IOException -> L4
        this.A01 = r6.getURL().toString();     // Catch: IOException -> L4
    L6:
        this.A02 = r6.getHeaderFields();
        this.A03 = r7;
        return;
    L4:
        e = move-exception;
        Log.e(getClass().getSimpleName(), A00(0, 13, 34), e);
        goto L6
    }

    @Override // com.facebook.ads.redexgen.X.RJ
    public final byte[] A68() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.RJ
    public final String A69() {
        byte[] r1 = this.A03;
        if (r1 != null) goto L5;
        return null;
    L5:
        return new String(r1);
    }

    @Override // com.facebook.ads.redexgen.X.RJ
    public final Map<String, List<String>> A79() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.RJ
    public final int A83() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.RJ
    public final String getUrl() {
        return this.A01;
    }
}
