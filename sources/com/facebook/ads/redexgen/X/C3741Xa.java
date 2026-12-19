package com.facebook.ads.redexgen.X;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3741Xa implements CA {
    public static byte[] A07;
    public static String[] A08;
    public int A00;
    public int A01;
    public long A02;
    public CC A03;
    public final CH A04;
    public final ArrayDeque<C9> A05;
    public final byte[] A06;

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A07, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 40);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A05() {
        A07 = new byte[]{124, -95, -87, -108, -97, -100, -105, 83, -104, -97, -104, -96, -104, -95, -89, 83, -89, -84, -93, -104, 83, -100, -63, -55, -76, -65, -68, -73, 115, -71, -65, -62, -76, -57, 115, -58, -68, -51, -72, -115, 115, -27, 10, 18, -3, 8, 5, 0, -68, 5, 10, 16, 1, 3, 1, 14, -68, 15, 5, 22, 1, -42, -68, -127, -94, -96, -105, -100, -107, 78, -109, -102, -109, -101, -109, -100, -94, 78, -95, -105, -88, -109, 104, 78};
    }

    static {
        A08 = new String[]{"S6y5l6jxI9", "6mnEH66ZFffSlH4yeHJS8qNG", "YOAMbMDgHDJdJlquETda64yXe2Dsnigk", "hsyrHKVntalAWTsGKMDD", "vPfGZ", "fU8euoLNwl", "f8hQ6WKdo4yu3", "0USUeFTSnT76dGHmDwgcSkrJJgtZvyOb"};
        A05();
    }

    public C3741Xa() {
        this.A06 = new byte[8];
        this.A05 = new ArrayDeque();
        this.A04 = new CH();
    }

    private double A00(InterfaceC3219Bt r4, int r5) throws IOException, InterruptedException {
        long r1 = A02(r4, r5);
        if (r5 != 4) goto L7;
        return Float.intBitsToFloat((int) r1);
    L7:
        return Double.longBitsToDouble(r1);
    }

    private long A01(InterfaceC3219Bt r6) throws IOException, InterruptedException {
        r6.AFM();
    L3:
        r6.ADv(this.A06, 0, 4);
        int r4 = CH.A00(this.A06[0]);
        if (r4 == (-1)) goto L10;
        if (r4 > 4) goto L10;
        int r1 = (int) CH.A01(this.A06, r4, false);
        if (this.A03.A96(r1) == false) goto L10;
        r6.AGP(r4);
        return r1;
    L10:
        r6.AGP(1);
        goto L3
    }

    private long A02(InterfaceC3219Bt r6, int r7) throws IOException, InterruptedException {
        r6.readFully(this.A06, 0, r7);
        long r3 = 0;
        int i = 0;
    L3:
        if (i >= r7) goto L5;
        long value = this.A06[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        r3 = (r3 << 8) | value;
        i = i + 1;
        goto L3
    L5:
        return r3;
    }

    private String A04(InterfaceC3219Bt r4, int r5) throws IOException, InterruptedException {
        if (r5 == 0) goto L4;
        byte[] r2 = new byte[r5];
        r4.readFully(r2, 0, r5);
    L6:
        if (r5 <= 0) goto L11;
        if (r2[r5 - 1] != 0) goto L11;
        r5 = r5 - 1;
    L11:
        return new String(r2, 0, r5);
    L4:
        return A03(0, 0, 103);
    }

    @Override // com.facebook.ads.redexgen.X.CA
    public final void A8p(CC r1) {
        this.A03 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.CA
    public final boolean AEJ(InterfaceC3219Bt r13) throws IOException, InterruptedException {
        if (this.A03 == null) goto L31;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A04(r0);
    L7:
        if (this.A05.isEmpty() == true) goto L15;
        long r6 = r13.A7i();
        C9 r5 = this.A05.peek();
        if (A08[4].length() == 19) goto L33;
        A08[1] = "iTM85rd";
        if (r6 < C9.A01(r5)) goto L15;
        this.A03.A5X(C9.A00(this.A05.pop()));
        return true;
    L33:
        throw new RuntimeException();
    L15:
        if (this.A01 != 0) goto L24;
        long r1 = this.A04.A05(r13, true, false, 4);
        if (r1 != (-2)) goto L20;
        r1 = A01(r13);
    L20:
        if (r1 == (-1)) goto L21;
        this.A00 = (int) r1;
        this.A01 = 1;
        goto L24
    L21:
        return false;
    L24:
        if (this.A01 != 1) goto L26;
        this.A02 = this.A04.A05(r13, false, true, 8);
        this.A01 = 2;
    L26:
        int r7 = this.A03.A6s(this.A00);
        switch(r7) {
            case 0: goto L30;
            case 1: goto L60;
            case 2: goto L54;
            case 3: goto L48;
            case 4: goto L42;
            case 5: goto L34;
            default: goto L29;
        };
    L30:
        int type = (int) this.A02;
        r13.AGP(type);
        this.A01 = 0;
        goto L7
    L29:
        throw new C31699v(A03(0, 21, 11) + r7);
    L34:
        long r2 = this.A02;
        if (r2 != 4) goto L37;
    L38:
        this.A03.A5j(this.A00, A00(r13, (int) r2));
        this.A01 = 0;
        return true;
    L37:
        if (r2 == 8) goto L38;
        throw new C31699v(A03(21, 20, 43) + this.A02);
    L42:
        this.A03.A42(this.A00, (int) this.A02, r13);
        if (A08[7].charAt(2) == 'S') goto L46;
        A08[2] = "x8X2xTnJq9Kheln0ABdW7PO8kghsREvE";
        this.A01 = 0;
        return true;
    L46:
        A08[4] = "mGqeeb15RRoJ11oGs7LhfnjQvY";
        this.A01 = 0;
        return true;
    L48:
        long r3 = this.A02;
        if (r3 > 2147483647L) goto L53;
        this.A03.AGc(this.A00, A04(r13, (int) r3));
        this.A01 = 0;
        return true;
    L53:
        throw new C31699v(A03(63, 21, 6) + this.A02);
    L54:
        long r4 = this.A02;
        if (r4 > 8) goto L59;
        this.A03.A8t(this.A00, A02(r13, (int) r4));
        this.A01 = 0;
        return true;
    L59:
        throw new C31699v(A03(41, 22, 116) + this.A02);
    L60:
        long r8 = r13.A7i();
        this.A05.push(new C9(this.A00, r8 + this.A02, null));
        this.A03.AGU(this.A00, r8, this.A02);
        this.A01 = 0;
        return true;
    L31:
        r0 = false;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.CA
    public final void reset() {
        this.A01 = 0;
        this.A05.clear();
        this.A04.A06();
    }
}
