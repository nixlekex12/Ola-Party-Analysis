package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3748Xh implements InterfaceC3218Bs {
    public static byte[] A07;
    public static String[] A08;
    public static final InterfaceC3221Bv A09 = null;
    public static final int A0A = 0;
    public static final byte[] A0B = null;
    public static final byte[] A0C = null;
    public static final int[] A0D = null;
    public static final int[] A0E = null;
    public int A00;
    public int A01;
    public long A02;
    public C4 A03;
    public boolean A04;
    public boolean A05;
    public final byte[] A06;

    public static String A03(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A07, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = (byte) ((r7[r8] - r6) - 104);
        String[] r2 = A08;
        if (r2[4].length() == r2[1].length()) goto L9;
        A08[7] = "o17bMTHd2bo";
        r7[r8] = r3;
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A05() {
        byte[] r3 = {-89, -19, -7, -24, -12, -20, -89, -5, 0, -9, -20, -89, -65, -67, -35, -23, -18, -90, -17, -19, 13, 25, 30, -7, 35, 14, -42, 14, 58, 64, 55, 47, -21, 57, 58, Utf8.REPLACEMENT_BYTE, -21, 49, 52, 57, 47, -21, 12, 24, 29, -21, 51, 48, 44, 47, 48, 61, -7, 37, 72, 72, 65, 67, 61, 72, -4, 29, 41, 46, -4, 36, 73, 81, 60, 71, 68, Utf8.REPLACEMENT_BYTE, -5, 75, 60, Utf8.REPLACEMENT_BYTE, Utf8.REPLACEMENT_BYTE, 68, 73, 66, -5, 61, 68, 79, 78, -5, 65, 74, 77, -5, 65, 77, 60, 72, 64, -5, 67, 64, 60, Utf8.REPLACEMENT_BYTE, 64, 77, -5, -53, -65, -34, -55, 67, 87, 70, 75, 81, 17, 21, 73, 82, 82, -3, 17, 0, 5, 11, -53, -3, 9, 14, -55, 19, -2};
        if (A08[6].length() != 31) goto L5;
        String[] r2 = A08;
        r2[0] = "iWdi7SFZoODeZbEJMl3L6ntPbKeDMNvO";
        r2[2] = "0wFRuzGYIju4XbKNAoPYNxHAh615x32s";
        A07 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A08 = new String[]{"ovn62aUcwqSIvWTqoELg4J4D8wHkUDmq", "Ycr5XQrqBi4bqXq", "xp8qJzBZ1bRZYruPJEcRAHgYPTR5RYjX", "i3q4o3QoTWkNmhcyfYOgrV6edePVNuRX", "3foLzBlJQPuSe9je9cnopJfCpNuQ", "jIofLs5qujimwrYxWQlB52zkZNTbvGhY", "Oin2hfMzoDcJa9P29jyigMxfd8hffyV", "DiUz7SyfwAQ"};
        A05();
        A09 = new C3749Xi();
        A0D = new int[]{13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
        int[] r3 = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        A0E = r3;
        A0B = IF.A0i(A03(12, 6, 52));
        A0C = IF.A0i(A03(18, 9, 100));
        A0A = r3[8];
    }

    public C3748Xh() {
        this.A06 = new byte[1];
    }

    private int A00(int r6) throws C31699v {
        if (A07(r6) == true) goto L11;
        StringBuilder r3 = new StringBuilder().append(A03(53, 12, 116));
        if (this.A05 == true) goto L7;
        String r0 = A03(103, 2, 21);
    L21:
        throw new C31699v(r3.append(r0).append(A03(0, 12, 31)).append(r6).toString());
    L7:
        if (A08[6].length() != 31) goto L9;
        A08[7] = "wEjTIiVmShi";
        r0 = A03(LocationRequest.PRIORITY_NO_POWER, 2, 31);
    L9:
        throw new RuntimeException();
    L11:
        if (this.A05 == true) goto L13;
        int[] r4 = A0D;
        if (A08[6].length() != 31) goto L9;
        String[] r2 = A08;
        r2[4] = "W5GqdpRCUv4UTAd2FZcqfYNQbOUH";
        r2[1] = "vSYrWd8JkI4l23w";
        return r4[r6];
    L13:
        return A0E[r6];
    }

    private int A01(InterfaceC3219Bt r6) throws IOException, InterruptedException {
        r6.AFM();
        r6.ADv(this.A06, 0, 1);
        byte r4 = this.A06[0];
        if ((r4 & 131) > 0) goto L7;
        return A00((r4 >> 3) & 15);
    L7:
        throw new C31699v(A03(65, 38, 115) + r4);
    }

    private int A02(InterfaceC3219Bt r13) throws IOException, InterruptedException {
        if (this.A00 == 0) goto L15;
    L7:
        int r1 = this.A03.AFQ(r13, this.A00, true);
        if (r1 != (-1)) goto L10;
        return -1;
    L10:
        int bytesAppended = this.A00 - r1;
        this.A00 = bytesAppended;
        if (bytesAppended <= 0) goto L13;
        return 0;
    L13:
        this.A03.AFS(this.A02, 1, this.A01, 0, null);
        this.A02 += 20000;
        return 0;
    L15:
        int r0 = A01(r13);     // Catch: EOFException -> L5
        this.A01 = r0;     // Catch: EOFException -> L5
        this.A00 = r0;
    L5:
        return -1;
    }

    private void A04() {
        if (this.A04 == true) goto L13;
        this.A04 = true;
        boolean r3 = this.A05;
        if (r3 == false) goto L12;
        String r4 = A03(117, 12, 52);
    L7:
        if (r3 == false) goto L11;
        int r9 = 16000;
    L9:
        this.A03.A5n(Format.A06(null, r4, null, -1, A0A, 1, r9, -1, null, null, 0, null));
        return;
    L11:
        r9 = JosStatusCodes.RTN_CODE_COMMON_ERROR;
        goto L9
    L12:
        r4 = A03(107, 10, 122);
        goto L7
    }

    private boolean A06(int r2) {
        if (this.A05 == false) goto L5;
    L10:
        return false;
    L5:
        if (r2 >= 12) goto L7;
    L8:
        return true;
    L7:
        if (r2 <= 14) goto L10;
        goto L8
    }

    private boolean A07(int r2) {
        if (r2 >= 0) goto L4;
    L11:
        return false;
    L4:
        if (r2 > 15) goto L11;
        if (A08(r2) == false) goto L8;
    L9:
        return true;
    L8:
        if (A06(r2) == false) goto L11;
        goto L9
    }

    private boolean A08(int r5) {
        if (this.A05 == true) goto L5;
    L10:
        return false;
    L5:
        if (r5 >= 10) goto L7;
    L13:
        return true;
    L7:
        if (A08[6].length() != 31) goto L9;
        A08[5] = "qMGeUOCLNxoOBJxwE1u31s5i7NTepy4l";
        if (r5 <= 13) goto L10;
    L9:
        throw new RuntimeException();
    }

    private boolean A09(InterfaceC3219Bt r5) throws IOException, InterruptedException {
        byte[] r1 = A0B;
        if (A0A(r5, r1) == false) goto L6;
        this.A05 = false;
        r5.AGP(r1.length);
        return true;
    L6:
        byte[] r2 = A0C;
        if (A0A(r5, r2) == false) goto L10;
        this.A05 = true;
        r5.AGP(r2.length);
        return true;
    L10:
        return false;
    }

    private boolean A0A(InterfaceC3219Bt r4, byte[] r5) throws IOException, InterruptedException {
        r4.AFM();
        byte[] r2 = new byte[r5.length];
        r4.ADv(r2, 0, r5.length);
        return Arrays.equals(r2, r5);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final void A8o(InterfaceC3220Bu r4) {
        r4.AFi(new C3750Xj(-9223372036854775807L));
        this.A03 = r4.AGi(0, 1);
        r4.A5Y();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final int AEH(InterfaceC3219Bt r6, C3223Bz r7) throws IOException, InterruptedException {
        if (r6.A7i() == 0) goto L5;
    L6:
        A04();
        return A02(r6);
    L5:
        if (A09(r6) == true) goto L6;
        throw new C31699v(A03(27, 26, 99));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final void AFh(long r3, long r5) {
        this.A02 = 0;
        this.A01 = 0;
        this.A00 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3218Bs
    public final boolean AGR(InterfaceC3219Bt r2) throws IOException, InterruptedException {
        return A09(r2);
    }
}
