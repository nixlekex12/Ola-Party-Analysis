package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Du {
    public static String[] A0B;
    public final int A00;
    public final int A01;
    public final int A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final List<C3259Dt> A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static Du A02(C3361Hz r22) {
        long r8 = r22.A0M();
        if ((r22.A0E() & org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3) == 0) goto L19;
        boolean r10 = true;
    L5:
        boolean r11 = false;
        boolean r12 = false;
        long r14 = -9223372036854775807L;
        ArrayList r13 = new ArrayList();
        int r19 = 0;
        int r20 = 0;
        int r21 = 0;
        boolean r16 = false;
        long r17 = -9223372036854775807L;
        if (r10 == true) goto L39;
        int r3 = r22.A0E();
        if ((r3 & org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3) == 0) goto L18;
        r11 = true;
    L11:
        if ((r3 & 64) == 0) goto L17;
        r12 = true;
    L14:
        if (A0B[7].length() != 1) goto L16;
        A0B[1] = "02B3CRg7kTq01s";
        if ((r3 & 32) == 0) goto L29;
        boolean r7 = true;
    L23:
        if (r12 == false) goto L25;
        r14 = r22.A0M();
    L25:
        if (r12 == true) goto L32;
        int r4 = r22.A0E();
        r13 = new ArrayList(r4);
        int r5 = 0;
    L27:
        if (r5 >= r4) goto L30;
        r13.add(new C3259Dt(r22.A0E(), r22.A0M(), null));
        r5 = r5 + 1;
        goto L27
    L30:
        String[] r2 = A0B;
        if (r2[0].charAt(5) != r2[5].charAt(5)) goto L32;
        A0B[1] = "Wfp3iGqyia9VmI";
    L32:
        if (r7 == false) goto L37;
        long r0 = r22.A0E();
        if ((128 & r0) == 0) goto L40;
        r16 = true;
    L36:
        r17 = (1000 * (((1 & r0) << 32) | r22.A0M())) / 90;
        goto L37
    L40:
        r16 = false;
    L37:
        r19 = r22.A0I();
        r20 = r22.A0E();
        r21 = r22.A0E();
        goto L39
    L29:
        r7 = false;
        goto L23
    L16:
        throw new RuntimeException();
    L17:
        r12 = false;
        goto L14
    L18:
        r11 = false;
    L39:
        return new Du(r8, r10, r11, r12, r13, r14, r16, r17, r19, r20, r21);
    L19:
        r10 = false;
        goto L5
    }

    static {
        A0B = new String[]{"WSNeg6N0n7AIShfXSzX5HQmTc8kFkZEc", "6rZRvoV62oNyzf", "F27AMpNiqyccCa5EB6sKY7eKfEMSqhrd", "FVKbL9f5FAHwz7hiZMN0u1v1YdCbdeYK", "vVfLkZocD1NxPHhP9fXAXrt0GsgaX4xN", "cFmUa63iy9OAJJOa0jT7jB1cdvdJ4hQa", "2QFrNOOxadMtahUuhILPt16xKsmCtJsL", "J"};
    }

    public Du(long r2, boolean r4, boolean r5, boolean r6, List<C3259Dt> r7, long r8, boolean r10, long r11, int r13, int r14, int r15) {
        this.A04 = r2;
        this.A0A = r4;
        this.A08 = r5;
        this.A09 = r6;
        this.A06 = Collections.unmodifiableList(r7);
        this.A05 = r8;
        this.A07 = r10;
        this.A03 = r11;
        this.A02 = r13;
        this.A00 = r14;
        this.A01 = r15;
    }

    public Du(Parcel r7) {
        this.A04 = r7.readLong();
        boolean r5 = false;
        if (r7.readByte() != 1) goto L16;
        boolean r0 = true;
    L5:
        this.A0A = r0;
        if (r7.readByte() != 1) goto L15;
        boolean r1 = true;
    L8:
        this.A08 = r1;
        if (r7.readByte() != 1) goto L14;
        boolean r2 = true;
    L11:
        this.A09 = r2;
        int r3 = r7.readInt();
        ArrayList r4 = new ArrayList(r3);
        int r6 = 0;
    L12:
        if (r6 >= r3) goto L17;
        r4.add(C3259Dt.A01(r7));
        r6 = r6 + 1;
        goto L12
    L17:
        this.A06 = Collections.unmodifiableList(r4);
        this.A05 = r7.readLong();
        int componentSpliceListLength = r7.readByte();
        if (componentSpliceListLength != 1) goto L20;
        r5 = true;
    L20:
        this.A07 = r5;
        this.A03 = r7.readLong();
        int componentSpliceListLength2 = r7.readInt();
        this.A02 = componentSpliceListLength2;
        int componentSpliceListLength3 = r7.readInt();
        this.A00 = componentSpliceListLength3;
        int componentSpliceListLength4 = r7.readInt();
        this.A01 = componentSpliceListLength4;
        return;
    L14:
        r2 = false;
        goto L11
    L15:
        r1 = false;
        goto L8
    L16:
        r0 = false;
        goto L5
    }

    public static Du A00(Parcel r1) {
        return new Du(r1);
    }

    public static /* synthetic */ Du A01(Parcel r0) {
        return A00(r0);
    }

    public static /* synthetic */ Du A03(C3361Hz r0) {
        return A02(r0);
    }

    private void A04(Parcel r5) {
        r5.writeLong(this.A04);
        r5.writeByte(this.A0A ? 1 : 0);
        r5.writeByte(this.A08 ? 1 : 0);
        r5.writeByte(this.A09 ? 1 : 0);
        int r2 = this.A06.size();
        r5.writeInt(r2);
        int r1 = 0;
    L3:
        if (r1 >= r2) goto L5;
        C3259Dt.A03(this.A06.get(r1), r5);
        r1 = r1 + 1;
        goto L3
    L5:
        r5.writeLong(this.A05);
        byte r3 = this.A07 ? 1 : 0;
        if (A0B[1].length() != 14) goto L8;
        A0B[1] = "FoD8YYsiaA11j5";
        r5.writeByte(r3);
        r5.writeLong(this.A03);
        r5.writeInt(this.A02);
        r5.writeInt(this.A00);
        r5.writeInt(this.A01);
        return;
    L8:
        throw new RuntimeException();
    }

    public static /* synthetic */ void A05(Du r0, Parcel r1) {
        r0.A04(r1);
    }
}
