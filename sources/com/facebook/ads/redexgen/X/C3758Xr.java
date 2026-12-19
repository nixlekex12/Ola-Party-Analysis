package com.facebook.ads.redexgen.X;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3758Xr extends B7 {
    public static byte[] A04;
    public static String[] A05;
    public long A00;
    public ByteBuffer A01;
    public final BA A02;
    public final int A03;

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 27);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A05() {
        A04 = new byte[]{113, 109, 113, 118, 77, 122, 105, 105, 106, 125, 47, 123, 96, 96, 47, 124, 98, 110, 99, 99, 47, 39};
    }

    static {
        A05 = new String[]{"WgYXI97W146UztDd2a1JJEY", "PsmwC9oqdyflgYHEgRnESYlgTeL5m", "sr0zZC", "IkxlPpvfN8PqekaVjdRKnPQ5qAHRvCRG", "ReX0ZTUtTZFjxgVLIFehD5WGT1dwWLSU", "UaiZSduPNT4pUzkcj0jxvMNPl1Qynet7", "ONHsqZM0nT", "E3MBww8xLldGzmr6Q6FQJNMbPzNXN"};
        A05();
    }

    public C3758Xr(int r2) {
        this.A02 = new BA();
        this.A03 = r2;
    }

    public static C3758Xr A02() {
        return new C3758Xr(0);
    }

    private ByteBuffer A04(int r6) {
        int r1 = this.A03;
        if (r1 != 1) goto L11;
        ByteBuffer r3 = ByteBuffer.allocate(r6);
        if (A05[6].length() == 5) goto L9;
        A05[4] = "fER9zQpCkdGo4Mwu26bVu9SaUs9Fh1Su";
        return r3;
    L9:
        throw new RuntimeException();
    L11:
        if (r1 == 2) goto L13;
        ByteBuffer r0 = this.A01;
        if (r0 != null) goto L19;
        int r4 = 0;
    L18:
        throw new IllegalStateException(A03(4, 18, 20) + r4 + A03(0, 3, 74) + r6 + A03(3, 1, 68));
    L19:
        r4 = r0.capacity();
        goto L18
    L13:
        return ByteBuffer.allocateDirect(r6);
    }

    @Override // com.facebook.ads.redexgen.X.B7
    public final void A07() {
        super.A07();
        ByteBuffer r0 = this.A01;
        if (r0 == null) goto L6;
        r0.clear();
        return;
    }

    public final void A08() {
        this.A01.flip();
    }

    public final void A09(int r5) throws IllegalStateException {
        ByteBuffer r0 = this.A01;
        if (r0 != null) goto L6;
        this.A01 = A04(r5);
        return;
    L6:
        int position = r0.capacity();
        int r3 = this.A01.position();
        int capacity = r3 + r5;
        if (position < capacity) goto L9;
        return;
    L9:
        ByteBuffer r2 = A04(capacity);
        if (r3 <= 0) goto L12;
        this.A01.position(0);
        this.A01.limit(r3);
        r2.put(this.A01);
    L12:
        this.A01 = r2;
        int position2 = A05[6].length();
        if (position2 == 5) goto L17;
        String[] r4 = A05;
        r4[2] = "FWU9S4";
        r4[0] = "hmujVtIh5DBUtGb3epSbNIE";
        return;
    L17:
        throw new RuntimeException();
    }

    public final boolean A0A() {
        return A06(1073741824);
    }

    public final boolean A0B() {
        if (this.A01 != null) goto L8;
        int r3 = this.A03;
        if (A05[4].charAt(30) != 'S') goto L7;
        String[] r2 = A05;
        r2[2] = "8PuFrx";
        r2[0] = "MogEwKvIx3RF4VQZDhNq5vz";
        if (r3 != 0) goto L8;
        return true;
    L7:
        throw new RuntimeException();
    L8:
        return false;
    }
}
