package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Cz {
    public static String[] A04;
    public static final byte[] A05 = null;
    public int A00;
    public int A01;
    public byte[] A02;
    public boolean A03;

    static {
        A04 = new String[]{"2qF5pOFs0IqpaE", "RfbD", "IXwzeXFQZ", "dH", "BZS0QFjYyMMtKdvz4XAttyOti7UPpZp6", "Ysa0lHORyV9SROuBxKvF6aLHu99ippeO", "IeuKB6uAyoApG9pIT7", "E"};
        A05 = new byte[]{0, 0, 1};
    }

    public Cz(int r2) {
        this.A02 = new byte[r2];
    }

    public final void A00() {
        this.A03 = false;
        this.A00 = 0;
        this.A01 = 0;
    }

    public final void A01(byte[] r6, int r7, int r8) {
        if (this.A03 == true) goto L5;
        return;
    L5:
        int r9 = r8 - r7;
        byte[] r3 = this.A02;
        int r1 = r3.length;
        int r4 = this.A00;
        int readLength = r4 + r9;
        if (r1 >= readLength) goto L10;
        int r5 = r4 + r9;
        String[] r2 = A04;
        String r10 = r2[3];
        String r0 = r2[0];
        int r11 = r10.length();
        int readLength2 = r0.length();
        if (r11 == readLength2) goto L13;
        A04[6] = "v6SEB1OgzyQ0Lh40gt";
        int readLength3 = r5 * 2;
        this.A02 = Arrays.copyOf(r3, readLength3);
        goto L10
    L13:
        throw new RuntimeException();
    L10:
        byte[] r12 = this.A02;
        int readLength4 = this.A00;
        System.arraycopy(r6, r7, r12, readLength4, r9);
        int readLength5 = this.A00;
        this.A00 = readLength5 + r9;
    }

    public final boolean A02(int r5, int r6) {
        if (this.A03 == false) goto L12;
        int r1 = this.A00 - r6;
        this.A00 = r1;
        if (this.A01 == 0) goto L7;
    L14:
        this.A03 = false;
        return true;
    L7:
        if (r5 != 181) goto L14;
        this.A01 = r1;
    L9:
        byte[] r2 = A05;
        A01(r2, 0, r2.length);
        return false;
    L12:
        if (r5 != 179) goto L9;
        this.A03 = true;
        goto L9
    }
}
