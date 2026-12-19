package com.facebook.ads.redexgen.X;

import android.util.Log;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class VN implements RL {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ C31087f A00;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r7 = 0;
    L4:
        if (r7 >= r3.length) goto L11;
        int r8 = (r3[r7] - r6) - 117;
        String[] r2 = A02;
        if (r2[3].charAt(0) == r2[6].charAt(0)) goto L9;
        String[] r9 = A02;
        r9[3] = "sKECfnlovjgTE3hUnC6hiyxfwSx6iZYU";
        r9[6] = "FWGh7KUlNSgjRKrBTTVWdRGVuB2lw617";
        r3[r7] = (byte) r8;
        r7 = r7 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r3);
    }

    public static void A01() {
        A01 = new byte[]{-12, 18, 31, -40, 37, -47, 21, 26, 36, 33, 18, 37, 20, 25, -47, 20, 32, 38, 31, 37, 22, 35, 36, -33, 1, 38, 48, 45, 30, 49, 32, 37, 34, 33, -35, 32, 44, 50, 43, 49, 34, 47, 48, -21, -35, 15, 34, 48, 45, 44, 43, 48, 34, -9, -35};
    }

    static {
        A02 = new String[]{"XEdsDf1ZbmPdObC9OTEW2z8", "P58GYLlTlw8ULSmid4", "Mge4MDnEmweXwYPX4YofvB", "Ml9Qgu3DLJEhAVMYvCD1k2vZQtwOfhBB", "E1ltw8QxIeAvk6pflmFLXm8YnaEq6i", "JKuYCHjaj2TXENBLxEiyXLq9QhlooG47", "FRLGU9mx00WiiljPewQioxO6UtPhxOrA", "0cr7cMD0TGsotYn7hqiGPP2awzQMRhBn"};
        A01();
    }

    public VN(C31087f r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.RL
    public final void AB9(RJ r5) {
        if (this.A00.A04().A8z() == false) goto L7;
        if (r5 == null) goto L8;
        String r0 = A00(24, 31, 72) + r5.A69();
        return;
    L8:
        return;
    }

    @Override // com.facebook.ads.redexgen.X.RL
    public final void ABS(Exception r5) {
        if (this.A00.A04().A8z() == false) goto L6;
        Log.e(JD.A00(), A00(0, 24, 60), r5);
        return;
    }
}
