package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class VM extends KT {
    public static byte[] A07;
    public static String[] A08;
    public final /* synthetic */ long A00;
    public final /* synthetic */ VL A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A07, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 121);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        byte[] r3 = {32, 44, 42, -21, 35, 30, 32, 34, 31, 44, 44, 40, -21, 40, 30, 49, 30, 43, 30, -21, 45, 47, 44, 51, 38, 33, 34, 47, -21, 6, 43, 48, 49, 30, 41, 41, 15, 34, 35, 34, 47, 47, 34, 47, 13, 47, 44, 51, 38, 33, 34, 47, Utf8.REPLACEMENT_BYTE, 75, 73, 10, 69, 74, 79, 80, 61, 67, 78, 61, 73, 10, Utf8.REPLACEMENT_BYTE, 75, 74, 80, 65, 74, 80, 76, 78, 75, 82, 69, 64, 65, 78, 10, 37, 74, 79, 80, 61, 72, 72, 46, 65, 66, 65, 78, 78, 65, 78, 44, 78, 75, 82, 69, 64, 65, 78};
        String[] r2 = A08;
        String r1 = r2[3];
        String r4 = r2[2];
        if (r1.charAt(3) == r4.charAt(3)) goto L7;
        String[] r5 = A08;
        r5[3] = "job85majakbps8FhelyinU82maIeQz0H";
        r5[2] = "0P3hhYaEnra7OBRV2NrCSNwBS2Mryfib";
        A07 = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A08 = new String[]{"ht2nqOphSkGWhcwEDJi", "8e", "VxeFEfzR5TcwmAdrX4F41ND1Y53QMf69", "I5e6pVtTI36knP1S0AklK89IwpeF3gSj", "5FC5pgnei71RKYYZI1kA418znceUrhge", "dl", "F6vYuzA0zSJD8ZvCMyLH6KoHAiWxL7nL", "PkmJbNAHESzTXEgw33lH9qLKsuvyCSGl"};
        A02();
    }

    public VM(VL r1, boolean r2, String r3, String r4, String r5, long r6, boolean r8) {
        this.A01 = r1;
        this.A06 = r2;
        this.A02 = r3;
        this.A04 = r4;
        this.A03 = r5;
        this.A00 = r6;
        this.A05 = r8;
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        boolean fb4aResult = VL.A02(this.A01, A00(0, 52, 68), this.A06, this.A02, this.A04, this.A03, this.A00);
        if (fb4aResult == true) goto L12;
        boolean r3 = this.A05;
        if (A08[6].charAt(24) != 'A') goto L7;
        String[] r2 = A08;
        r2[7] = "GmAnNaRAfSv06BrkDtZAG9sQeFqlxU8t";
        r2[4] = "5Bqyb5CroUXq2Cw8MdPdD4b1bkEXmmNN";
        if (r3 == false) goto L13;
        VL.A02(this.A01, A00(52, 53, 99), this.A06, this.A02, this.A04, this.A03, this.A00);
        return;
    L13:
        return;
    L7:
        throw new RuntimeException();
    }
}
