package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class X3 implements InterfaceC3244Cy {
    public static byte[] A06;
    public static String[] A07;
    public int A00;
    public int A01;
    public long A02;
    public boolean A03;
    public final List<D9> A04;
    public final C4[] A05;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A06, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 85);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A06 = new byte[]{52, 67, 67, Utf8.REPLACEMENT_BYTE, 60, 54, 52, 71, 60, 66, 65, 2, 55, 73, 53, 70, 72, 53, 70};
    }

    static {
        A07 = new String[]{"c0KpkRjZorNQD76", "v", "0d4inMg3wDkuo1aYYl0ssqqGC", "DDXERfdvXnPt4luj6e7N9DVUtx6ZaQcR", "MB0SdpAzdDPGS5LRihVQgeZ9YJgSZ4OW", "1ftUnjVA0zWQWzcI2VyXZGsvfHTse3XE", "DWX3euW52jSmR8J8g1ui9PfHl", "CNcDYli8yhj93EfpNTcuq0KbKbZRyRug"};
        A01();
    }

    public X3(List<D9> r2) {
        this.A04 = r2;
        this.A05 = new C4[r2.size()];
    }

    private boolean A02(C3361Hz r3, int r4) {
        if (r3.A04() != 0) goto L6;
        return false;
    L6:
        if (r3.A0E() == r4) goto L8;
        this.A03 = false;
    L8:
        this.A00--;
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void A4R(C3361Hz r7) {
        if (this.A03 == true) goto L5;
        return;
    L5:
        if (this.A00 == 2) goto L7;
    L9:
        int r5 = 0;
        if (this.A00 == 1) goto L12;
    L14:
        int r4 = r7.A06();
        if (A07[5].charAt(6) != 'V') goto L17;
        String[] r2 = A07;
        r2[2] = "JHIe8W9CfwFDjJjaFpf1hCiFr";
        r2[6] = "vBjglJY7hKXluELD1o7ad0wQv";
        int bytesAvailable = r7.A04();
        C4[] r1 = this.A05;
        int dataPosition = r1.length;
    L19:
        if (r5 >= dataPosition) goto L21;
        C4 r3 = r1[r5];
        r7.A0Y(r4);
        r3.AFR(r7, bytesAvailable);
        r5 = r5 + 1;
        goto L19
    L21:
        int dataPosition2 = this.A01;
        this.A01 = dataPosition2 + bytesAvailable;
        return;
    L17:
        throw new RuntimeException();
    L12:
        if (A02(r7, 0) == true) goto L14;
        return;
    L7:
        if (A02(r7, 32) == true) goto L9;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void A4p(InterfaceC3220Bu r15, DC r16) {
        int r2 = 0;
    L3:
        int i = this.A05.length;
        if (r2 >= i) goto L6;
        D9 r5 = this.A04.get(r2);
        r16.A05();
        C4 r1 = r15.AGi(r16.A03(), 3);
        r1.A5n(Format.A0A(r16.A04(), A00(0, 19, 126), null, -1, 0, Collections.singletonList(r5.A02), r5.A01, null));
        this.A05[r2] = r1;
        r2 = r2 + 1;
        goto L3
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void ADs() {
        if (this.A03 == false) goto L10;
        C4[] r3 = this.A05;
        int r2 = r3.length;
        int r0 = 0;
    L5:
        if (r0 >= r2) goto L7;
        r3[r0].AFS(this.A02, 1, this.A01, 0, null);
        r0 = r0 + 1;
        goto L5
    L7:
        this.A03 = false;
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void ADt(long r2, boolean r4) {
        if (r4 == true) goto L4;
        return;
    L4:
        this.A03 = true;
        this.A02 = r2;
        this.A01 = 0;
        this.A00 = 2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void AFg() {
        this.A03 = false;
    }
}
