package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3800Zi implements AnonymousClass48 {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ C3263Eb A00;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = (r7[r8] - r6) - 124;
        if (A02[6].length() != 22) goto L8;
        A02[2] = "fZFgh8O1A";
        r7[r8] = (byte) r3;
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A01 = new byte[]{48, 58, 49};
    }

    static {
        A02 = new String[]{"46YXIWmMPzvDd0obWRnJ4BqqVPRLtWBw", "gh8OkU42ZlKkobP3JZNpp9ULZO5A8ZhR", "pYzKTcWKS", "s80LPKQojprV6sWgUGQ2HgvoHgQNhHA6", "mXkvahQSLAFHEVEVhsUobK6", "jBm2h6b3G4Mz5Atqbj4RgeaplM7i81Ud", "dS7v9a2czFlDs6aC1vqF8J", "Ti7FTP9Lv4Lzv8sgvsknxkrAm3hOTwvH"};
        A01();
    }

    public C3800Zi(C3263Eb r1) {
        this.A00 = r1;
    }

    private final void A02(AnonymousClass49 r4) {
        throw new NullPointerException(A00(0, 3, 81));
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass48
    public final void ABK(AnonymousClass49 r2) {
        A02(r2);
        throw null;
    }
}
