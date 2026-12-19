package com.tradplus.ads.common.serialization.asm;

/* JADX INFO: loaded from: classes4.dex */
public class ByteVector {
    public byte[] data;
    public int length;

    public ByteVector() {
        this.data = new byte[64];
    }

    public ByteVector(int r1) {
        this.data = new byte[r1];
    }

    private void enlarge(int r4) {
        byte[] r0 = this.data;
        int r1 = r0.length * 2;
        int r2 = this.length;
        int r5 = r4 + r2;
        if (r1 > r5) goto L6;
        r1 = r5;
    L6:
        byte[] r6 = new byte[r1];
        System.arraycopy(r0, 0, r6, 0, r2);
        this.data = r6;
    }

    ByteVector put11(int r4, int r5) {
        int r0 = this.length;
        if ((r0 + 2) <= this.data.length) goto L5;
        enlarge(2);
    L5:
        byte[] r1 = this.data;
        int r2 = r0 + 1;
        r1[r0] = (byte) r4;
        r1[r2] = (byte) r5;
        this.length = r2 + 1;
        return this;
    }

    public ByteVector put12(int r4, int r5) {
        int r0 = this.length;
        if ((r0 + 3) <= this.data.length) goto L5;
        enlarge(3);
    L5:
        byte[] r1 = this.data;
        int r2 = r0 + 1;
        r1[r0] = (byte) r4;
        int r6 = r2 + 1;
        r1[r2] = (byte) (r5 >>> 8);
        r1[r6] = (byte) r5;
        this.length = r6 + 1;
        return this;
    }

    public ByteVector putByte(int r4) {
        int r0 = this.length;
        int r1 = r0 + 1;
        if (r1 <= this.data.length) goto L5;
        enlarge(1);
    L5:
        this.data[r0] = (byte) r4;
        this.length = r1;
        return this;
    }

    public ByteVector putByteArray(byte[] r3, int r4, int r5) {
        if ((this.length + r5) <= this.data.length) goto L5;
        enlarge(r5);
    L5:
        if (r3 == null) goto L7;
        System.arraycopy(r3, r4, this.data, this.length, r5);
    L7:
        this.length += r5;
        return this;
    }

    public ByteVector putInt(int r5) {
        int r0 = this.length;
        if ((r0 + 4) <= this.data.length) goto L5;
        enlarge(4);
    L5:
        byte[] r1 = this.data;
        int r2 = r0 + 1;
        r1[r0] = (byte) (r5 >>> 24);
        int r3 = r2 + 1;
        r1[r2] = (byte) (r5 >>> 16);
        int r4 = r3 + 1;
        r1[r3] = (byte) (r5 >>> 8);
        r1[r4] = (byte) r5;
        this.length = r4 + 1;
        return this;
    }

    public ByteVector putShort(int r5) {
        int r0 = this.length;
        if ((r0 + 2) <= this.data.length) goto L5;
        enlarge(2);
    L5:
        byte[] r1 = this.data;
        int r2 = r0 + 1;
        r1[r0] = (byte) (r5 >>> 8);
        r1[r2] = (byte) r5;
        this.length = r2 + 1;
        return this;
    }

    public ByteVector putUTF8(String r7) {
        int r0 = r7.length();
        int r1 = this.length;
        if (((r1 + 2) + r0) <= this.data.length) goto L5;
        enlarge(r0 + 2);
    L5:
        byte[] r2 = this.data;
        int r3 = r1 + 1;
        r2[r1] = (byte) (r0 >>> 8);
        int r4 = r3 + 1;
        r2[r3] = (byte) r0;
        int r5 = 0;
    L6:
        if (r5 >= r0) goto L18;
        char r6 = r7.charAt(r5);
        if (r6 < 1) goto L12;
        if (r6 > 127) goto L12;
    L15:
        r2[r4] = (byte) r6;
        r5 = r5 + 1;
        r4 = r4 + 1;
    L12:
        if (r6 < 19968) goto L17;
        if (r6 <= 40959) goto L15;
    L17:
        throw new UnsupportedOperationException();
    L18:
        this.length = r4;
        return this;
    }
}
