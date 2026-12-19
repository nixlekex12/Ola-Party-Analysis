package com.bytedance.sdk.component.icD.pvs.icD;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class yiw extends Jd {
    final transient int[] so;
    final transient byte[][] yiw;

    yiw(pvs r8, int r9) {
        super(null);
        Mxy.pvs(r8.icD, 0, r9);
        NB r0 = r8.pvs;
        int r1 = 0;
        int r2 = 0;
        int r3 = 0;
    L3:
        if (r2 >= r9) goto L9;
        int r4 = r0.vG;
        int r5 = r0.icD;
        if (r4 == r5) goto L8;
        r2 = r2 + (r4 - r5);
        r3 = r3 + 1;
        r0 = r0.sUS;
        goto L3
    L8:
        throw new AssertionError("s.limit == s.pos");
    L9:
        this.yiw = new byte[r3][];
        this.so = new int[r3 * 2];
        NB r10 = r8.pvs;
        int r6 = 0;
    L10:
        if (r1 >= r9) goto L15;
        byte[][] r7 = this.yiw;
        r7[r6] = r10.pvs;
        int r11 = r10.vG;
        int r12 = r10.icD;
        r1 = r1 + (r11 - r12);
        if (r1 <= r9) goto L14;
        r1 = r9;
    L14:
        int[] r13 = this.so;
        r13[r6] = r1;
        r13[r7.length + r6] = r12;
        r10.Jd = true;
        r6 = r6 + 1;
        r10 = r10.sUS;
        goto L10
    }

    private Jd NB() {
        return new Jd(Jd());
    }

    private int icD(int r4) {
        int r5 = Arrays.binarySearch(this.so, 0, this.yiw.length, r4 + 1);
        if (r5 < 0) goto L6;
        return r5;
    L6:
        return ~r5;
    }

    @Override // com.bytedance.sdk.component.icD.pvs.icD.Jd
    public byte[] Jd() {
        int[] r0 = this.so;
        byte[][] r1 = this.yiw;
        byte[] r2 = new byte[r0[r1.length - 1]];
        int r3 = r1.length;
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r4 >= r3) goto L5;
        int[] r6 = this.so;
        int r7 = r6[r3 + r4];
        int r8 = r6[r4];
        System.arraycopy(this.yiw[r4], r7, r2, r5, r8 - r5);
        r4 = r4 + 1;
        r5 = r8;
        goto L3
    L5:
        return r2;
    }

    @Override // com.bytedance.sdk.component.icD.pvs.icD.Jd
    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Jd) == false) goto L12;
        Jd r6 = (Jd) r5;
        if (r6.vG() != vG()) goto L12;
        if (pvs(0, r6, 0, vG()) == false) goto L12;
        return true;
    L12:
        return false;
    }

    @Override // com.bytedance.sdk.component.icD.pvs.icD.Jd
    public int hashCode() {
        int r0 = this.NB;
        if (r0 == 0) goto L5;
        return r0;
    L5:
        int r1 = this.yiw.length;
        int r2 = 0;
        int r3 = 0;
        int r4 = 1;
    L6:
        if (r2 >= r1) goto L11;
        byte[] r5 = this.yiw[r2];
        int[] r6 = this.so;
        int r7 = r6[r1 + r2];
        int r8 = r6[r2];
        int r9 = (r8 - r3) + r7;
    L8:
        if (r7 >= r9) goto L10;
        r4 = (r4 * 31) + r5[r7];
        r7 = r7 + 1;
        goto L8
    L10:
        r2 = r2 + 1;
        r3 = r8;
        goto L6
    L11:
        this.NB = r4;
        return r4;
    }

    @Override // com.bytedance.sdk.component.icD.pvs.icD.Jd
    public String icD() {
        return NB().icD();
    }

    @Override // com.bytedance.sdk.component.icD.pvs.icD.Jd
    public byte pvs(int r8) {
        Mxy.pvs(this.so[this.yiw.length - 1], r8, 1);
        int r0 = icD(r8);
        if (r0 != 0) goto L5;
        int r1 = 0;
    L6:
        int[] r2 = this.so;
        byte[][] r3 = this.yiw;
        return r3[r0][(r8 - r1) + r2[r3.length + r0]];
    L5:
        r1 = this.so[r0 - 1];
        goto L6
    }

    @Override // com.bytedance.sdk.component.icD.pvs.icD.Jd
    public Jd pvs(int r2, int r3) {
        return NB().pvs(r2, r3);
    }

    @Override // com.bytedance.sdk.component.icD.pvs.icD.Jd
    public String pvs() {
        return NB().pvs();
    }

    @Override // com.bytedance.sdk.component.icD.pvs.icD.Jd
    public boolean pvs(int r8, Jd r9, int r10, int r11) {
        if (r8 >= 0) goto L5;
    L18:
        return false;
    L5:
        if (r8 > (vG() - r11)) goto L18;
        int r1 = icD(r8);
    L8:
        if (r11 <= 0) goto L16;
        if (r1 != 0) goto L11;
        int r2 = 0;
    L12:
        int r3 = Math.min(r11, ((this.so[r1] - r2) + r2) - r8);
        int[] r4 = this.so;
        byte[][] r5 = this.yiw;
        if (r9.pvs(r10, r5[r1], (r8 - r2) + r4[r5.length + r1], r3) == false) goto L14;
        r8 = r8 + r3;
        r10 = r10 + r3;
        r11 = r11 - r3;
        r1 = r1 + 1;
        goto L8
    L14:
        return false;
    L11:
        r2 = this.so[r1 - 1];
        goto L12
    L16:
        return true;
    }

    @Override // com.bytedance.sdk.component.icD.pvs.icD.Jd
    public boolean pvs(int r8, byte[] r9, int r10, int r11) {
        if (r8 >= 0) goto L5;
    L21:
        return false;
    L5:
        if (r8 > (vG() - r11)) goto L21;
        if (r10 < 0) goto L21;
        if (r10 > (r9.length - r11)) goto L21;
        int r1 = icD(r8);
    L11:
        if (r11 <= 0) goto L19;
        if (r1 != 0) goto L14;
        int r2 = 0;
    L15:
        int r3 = Math.min(r11, ((this.so[r1] - r2) + r2) - r8);
        int[] r4 = this.so;
        byte[][] r5 = this.yiw;
        if (Mxy.pvs(r5[r1], (r8 - r2) + r4[r5.length + r1], r9, r10, r3) == false) goto L17;
        r8 = r8 + r3;
        r10 = r10 + r3;
        r11 = r11 - r3;
        r1 = r1 + 1;
        goto L11
    L17:
        return false;
    L14:
        r2 = this.so[r1 - 1];
        goto L15
    L19:
        return true;
    }

    @Override // com.bytedance.sdk.component.icD.pvs.icD.Jd
    public String toString() {
        return NB().toString();
    }

    @Override // com.bytedance.sdk.component.icD.pvs.icD.Jd
    public int vG() {
        return this.so[this.yiw.length - 1];
    }
}
