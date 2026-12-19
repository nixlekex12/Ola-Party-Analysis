package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3782Yp implements InterfaceC3588Qz {
    public static byte[] A04;
    public static String[] A05;
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C6X A02;
    public final /* synthetic */ C6Y A03;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 94);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A04 = new byte[]{24, 3, 6, 3, 2, 26, 3, 62, 33, 44, 45, 39};
    }

    static {
        A05 = new String[]{"YemVV2CAzinSYko79pvdFyiaYh6Ax0NW", "FtFCRkuseyQck6qipAKyAgz81MNc63Vq", "zQJLp3VKHBLQ3ByylDAuuS44tkTO3MMG", "42Yp5AyXW20j54q75pN0MZ83oMgNP5AR", "H6ih9Bh2z", "6YmusGfII7QcqEjcRVkg771Wm5bkMvFZ", "MrQdRQonl4dLBaJwcA8", "V6zsFfxQuHmo6VBO3CkkHMQL74uZQLm4"};
        A01();
    }

    public C3782Yp(C6X r1, C6Y r2, long r3, long r5) {
        this.A02 = r1;
        this.A03 = r2;
        this.A00 = r3;
        this.A01 = r5;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3588Qz
    public final void ABL(boolean r18) {
        if (C30886f.A06(C30856c.A07(this.A02.A01)) == false) goto L15;
        C30876e r2 = new C30876e(this.A03.A06, this.A03.A07, A00(7, 5, 22), this.A03.A02, this.A03.A08);
        C30886f.A04(C30856c.A07(this.A02.A01), r2, r18);
        if (r18 == true) goto L7;
        C30886f.A05(C30856c.A07(this.A02.A01), this.A03.A06, this.A03.A07, this.A03.A08, A00(7, 5, 22), this.A03.A02, 2112, null, Long.valueOf(this.A00), Long.valueOf(System.currentTimeMillis() - this.A01), null);
    L7:
        Map r5 = C30856c.A0A();
        if (A05[1].charAt(13) == 'O') goto L11;
        A05[1] = "tpujksKgYg5a3fdXCIDkrfoMaur1s0eW";
        r5.put(r2.A04, r2);
        goto L15
    L11:
        throw new RuntimeException();
    L15:
        C6X.A01(this.A02).put(true);     // Catch: InterruptedException -> L14
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3588Qz
    public final void ABT(Throwable r16) {
        if (C30886f.A06(C30856c.A07(this.A02.A01)) == false) goto L16;
        C31087f r4 = C30856c.A07(this.A02.A01);
        String r5 = this.A03.A06;
        String r6 = this.A03.A07;
        String r7 = this.A03.A08;
        String r8 = A00(7, 5, 22);
        String r9 = this.A03.A02;
        if (r16 == null) goto L10;
        String r11 = r16.toString();
    L7:
        Long r13 = Long.valueOf(System.currentTimeMillis() - this.A01);
        String[] r2 = A05;
        String r1 = r2[3];
        String r3 = r2[0];
        if (r1.charAt(20) == r3.charAt(20)) goto L12;
        String[] r10 = A05;
        r10[2] = "AayJnSlXKOYoed0ZHJ3UlPrg44Go7inE";
        r10[7] = "t2uUu9WqhkybHrBNVhVVT1YnAGopOKs6";
        C30886f.A05(r4, r5, r6, r7, r8, r9, 2119, r11, null, r13, null);
        goto L16
    L12:
        throw new RuntimeException();
    L10:
        r11 = A00(0, 7, 51);
    L16:
        C6X.A01(this.A02).put(false);     // Catch: InterruptedException -> L15
        return;
    }
}
