package com.facebook.ads.redexgen.X;

import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3360Hy {
    public byte[] A00;
    public int A01;
    public int A02;
    public int A03;

    public C3360Hy() {
    }

    public C3360Hy(byte[] r2) {
        this(r2, r2.length);
    }

    public C3360Hy(byte[] r1, int r2) {
        this.A00 = r1;
        this.A02 = r2;
    }

    private void A00() {
        int r1 = this.A03;
        if (r1 < 0) goto L12;
        int r0 = this.A02;
        if (r1 < r0) goto L9;
        if (r1 != r0) goto L12;
        if (this.A01 != 0) goto L12;
    L9:
        boolean r2 = true;
    L10:
        AbstractC3336Ha.A04(r2);
        return;
    L12:
        r2 = false;
        goto L10
    }

    public final int A01() {
        return ((this.A02 - this.A03) * 8) - this.A01;
    }

    public final int A02() {
        if (this.A01 != 0) goto L7;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A04(r0);
        return this.A03;
    L7:
        r0 = false;
        goto L5
    }

    public final int A03() {
        return (this.A03 * 8) + this.A01;
    }

    public final int A04(int r8) {
        if (r8 != 0) goto L5;
        return 0;
    L5:
        int r6 = 0;
        this.A01 += r8;
    L6:
        int r5 = this.A01;
        if (r5 <= 8) goto L9;
        int r3 = r5 - 8;
        this.A01 = r3;
        byte[] r2 = this.A00;
        int returnValue = this.A03;
        this.A03 = returnValue + 1;
        r6 = r6 | ((r2[returnValue] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << r3);
        goto L6
    L9:
        byte[] r0 = this.A00;
        int r4 = this.A03;
        int returnValue2 = r0[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r7 = r6 | (returnValue2 >> (8 - r5));
        int returnValue3 = 32 - r8;
        int r9 = r7 & ((-1) >>> returnValue3);
        if (r5 != 8) goto L12;
        this.A01 = 0;
        this.A03 = r4 + 1;
    L12:
        A00();
        return r9;
    }

    public final void A05() {
        if (this.A01 != 0) goto L5;
        return;
    L5:
        this.A01 = 0;
        this.A03++;
        A00();
    }

    public final void A06() {
        int r1 = this.A01 + 1;
        this.A01 = r1;
        if (r1 != 8) goto L5;
        this.A01 = 0;
        this.A03++;
    L5:
        A00();
    }

    public final void A07(int r2) {
        int r0 = r2 / 8;
        this.A03 = r0;
        this.A01 = r2 - (r0 * 8);
        A00();
    }

    public final void A08(int r4) {
        int numBytes = r4 / 8;
        int r2 = this.A03 + numBytes;
        this.A03 = r2;
        int r1 = this.A01 + (r4 - (numBytes * 8));
        this.A01 = r1;
        if (r1 <= 7) goto L5;
        this.A03 = r2 + 1;
        this.A01 = r1 - 8;
    L5:
        A00();
    }

    public final void A09(int r2) {
        if (this.A01 != 0) goto L7;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A04(r0);
        this.A03 += r2;
        A00();
        return;
    L7:
        r0 = false;
        goto L5
    }

    public final void A0A(int firstByteInputBits, int r10) {
        if (r10 >= 32) goto L5;
        int remainingBitsToRead = 1 << r10;
        firstByteInputBits = firstByteInputBits & (remainingBitsToRead - 1);
    L5:
        int r6 = Math.min(8 - this.A01, r10);
        int remainingBitsToRead2 = this.A01;
        int firstByteRightPaddingSize = (8 - remainingBitsToRead2) - r6;
        int firstByteReadSize = 65280 >> remainingBitsToRead2;
        int remainingBitsToRead3 = 1 << firstByteRightPaddingSize;
        int firstByteReadSize2 = firstByteReadSize | (remainingBitsToRead3 - 1);
        byte[] r2 = this.A00;
        int firstByteBitmask = this.A03;
        int remainingBitsToRead4 = r2[firstByteBitmask];
        byte r1 = (byte) (remainingBitsToRead4 & firstByteReadSize2);
        r2[firstByteBitmask] = r1;
        int remainingBitsToRead5 = r10 - r6;
        int firstByteReadSize3 = r1 | ((firstByteInputBits >>> remainingBitsToRead5) << firstByteRightPaddingSize);
        r2[firstByteBitmask] = (byte) firstByteReadSize3;
        int firstByteRightPaddingSize2 = r10 - r6;
        int firstByteBitmask2 = firstByteBitmask + 1;
    L6:
        if (firstByteRightPaddingSize2 <= 8) goto L8;
        int firstByteReadSize4 = firstByteBitmask2 + 1;
        this.A00[firstByteBitmask2] = (byte) (firstByteInputBits >>> (firstByteRightPaddingSize2 - 8));
        firstByteRightPaddingSize2 = firstByteRightPaddingSize2 - 8;
        firstByteBitmask2 = firstByteReadSize4;
        goto L6
    L8:
        int lastByteRightPaddingSize = 8 - firstByteRightPaddingSize2;
        byte[] r3 = this.A00;
        int firstByteReadSize5 = r3[firstByteBitmask2];
        byte r4 = (byte) (firstByteReadSize5 & ((1 << lastByteRightPaddingSize) - 1));
        r3[firstByteBitmask2] = r4;
        int firstByteReadSize6 = r4 | ((firstByteInputBits & ((1 << firstByteRightPaddingSize2) - 1)) << lastByteRightPaddingSize);
        r3[firstByteBitmask2] = (byte) firstByteReadSize6;
        A08(r10);
        A00();
    }

    public final void A0B(byte[] r2) {
        A0C(r2, r2.length);
    }

    public final void A0C(byte[] r2, int r3) {
        this.A00 = r2;
        this.A03 = 0;
        this.A01 = 0;
        this.A02 = r3;
    }

    public final void A0D(byte[] r10, int r11, int r12) {
        int r5 = (r12 >> 3) + r11;
    L4:
        if (r11 >= r5) goto L6;
        byte[] r7 = this.A00;
        int to = this.A03;
        int r3 = to + 1;
        this.A03 = r3;
        int to2 = r7[to];
        int r2 = this.A01;
        r10[r11] = (byte) (to2 << r2);
        int i = r10[r11];
        int to3 = r7[r3];
        r10[r11] = (byte) (((255 & to3) >> (8 - r2)) | i);
        r11 = r11 + 1;
        goto L4
    L6:
        int r8 = r12 & 7;
        if (r8 != 0) goto L9;
        return;
    L9:
        int bitsLeft = r10[r5];
        int to4 = 255 >> r8;
        r10[r5] = (byte) (bitsLeft & to4);
        int r9 = this.A01;
        int to5 = r9 + r8;
        if (to5 <= 8) goto L12;
        int r4 = r10[r5];
        byte[] r6 = this.A00;
        int bitsLeft2 = this.A03;
        int to6 = bitsLeft2 + 1;
        this.A03 = to6;
        int to7 = r6[bitsLeft2];
        r10[r5] = (byte) (r4 | ((to7 & 255) << r9));
        this.A01 = r9 - 8;
    L12:
        int r13 = this.A01 + r8;
        this.A01 = r13;
        byte[] r0 = this.A00;
        int lastDataByteTrailingBits = this.A03;
        int to8 = r0[lastDataByteTrailingBits];
        int r14 = 255 & to8;
        int to9 = 8 - r13;
        int r15 = r14 >> to9;
        int bitsLeft3 = r10[r5];
        int to10 = 8 - r8;
        int to11 = (byte) (r15 << to10);
        r10[r5] = (byte) (bitsLeft3 | to11);
        if (r13 != 8) goto L15;
        this.A01 = 0;
        int to12 = lastDataByteTrailingBits + 1;
        this.A03 = to12;
    L15:
        A00();
    }

    public final void A0E(byte[] r3, int r4, int r5) {
        if (this.A01 != 0) goto L7;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A04(r0);
        System.arraycopy(this.A00, this.A03, r3, r4, r5);
        this.A03 += r5;
        A00();
        return;
    L7:
        r0 = false;
        goto L5
    }

    public final boolean A0F() {
        if ((this.A00[this.A03] & (org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3 >> this.A01)) == 0) goto L7;
        boolean returnValue = true;
    L5:
        A06();
        return returnValue;
    L7:
        returnValue = false;
        goto L5
    }
}
