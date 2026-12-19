package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class UX implements NS {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ ViewOnClickListenerC3208Bi A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 100);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{79, 73, 95, 72, 101, 88, 79, 92, 92, 95, 72, 95, 94, 101, 89, 86, 83, 89, 81, 101, 83, 91, 88, 101, 84, 91, 76, 83, 93, 91, 78, 83, 85, 84};
    }

    static {
        A02 = new String[]{"yUnSsugZEqBvOWeWThYJXSUWJr98hEn9", "v1Zq", "vxAHZYDX9w6ucwOVSplT3", "JJMQVo6GPYWEzjGHy5WTa", "lME5sv3YYwuy9JAOW9qVgD8", "DlJJS3tIuTCvZ0MdUSHO9FzR8ufOm18", "kywp41vHVnWBiZX0SE6DEwI4oCFMz", "7CWOaxJQPrz5qAknrW7tkHM6WZbECHWN"};
        A01();
    }

    public UX(ViewOnClickListenerC3208Bi r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.NS
    public final void ACT(String r3) {
        this.A00.A0C.setProgress(100);
        this.A00.A05 = false;
    }

    @Override // com.facebook.ads.redexgen.X.NS
    public final void ACV(String r5) {
        this.A00.A05 = true;
        this.A00.A0B.setUrl(r5);
        if (ViewOnClickListenerC3208Bi.A01(this.A00) <= 1) goto L5;
        this.A00.A0H(A00(0, 34, 94));
    L5:
        ViewOnClickListenerC3208Bi.A02(this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.NS
    public final void ACn(int r5) {
        if (this.A00.A05 == false) goto L10;
        ViewOnClickListenerC3208Bi r3 = this.A00;
        if (A02[6].length() == 8) goto L9;
        String[] r2 = A02;
        r2[2] = "ozb06X96Ky3QCfknnucaT";
        r2[3] = "ZNoDxQJp8ccLn1qnPdtqa";
        r3.A0C.setProgress(r5);
        return;
    L9:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.NS
    public final void ACq(String r2) {
        this.A00.A0B.setTitle(r2);
    }

    @Override // com.facebook.ads.redexgen.X.NS
    public final void ACs() {
        this.A00.A0A.AB0(14);
    }
}
