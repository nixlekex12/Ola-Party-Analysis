package io.objectbox.flatbuffers;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public class a implements e {
    private byte[] a;
    private int b;

    public a(int r1) {
        this(new byte[r1]);
    }

    public a(byte[] r1) {
        this.a = r1;
    }

    public a(byte[] r1, int r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // io.objectbox.flatbuffers.d
    public byte[] a() {
        return this.a;
    }

    @Override // io.objectbox.flatbuffers.e
    public void b(int r2) {
        q(this.b, r2);
        this.b += 4;
    }

    @Override // io.objectbox.flatbuffers.e
    public void c(long r2) {
        r(this.b, r2);
        this.b += 8;
    }

    @Override // io.objectbox.flatbuffers.e
    public void clear() {
        this.b = 0;
    }

    @Override // io.objectbox.flatbuffers.d
    public int d() {
        return this.b;
    }

    @Override // io.objectbox.flatbuffers.e
    public int e() {
        return this.b;
    }

    @Override // io.objectbox.flatbuffers.e
    public void f(float r2) {
        p(this.b, r2);
        this.b += 4;
    }

    @Override // io.objectbox.flatbuffers.e
    public void g(byte r2) {
        m(this.b, r2);
        this.b++;
    }

    @Override // io.objectbox.flatbuffers.d
    public byte get(int r2) {
        return this.a[r2];
    }

    @Override // io.objectbox.flatbuffers.d
    public double getDouble(int r3) {
        return Double.longBitsToDouble(getLong(r3));
    }

    @Override // io.objectbox.flatbuffers.d
    public float getFloat(int r1) {
        return Float.intBitsToFloat(getInt(r1));
    }

    @Override // io.objectbox.flatbuffers.d
    public int getInt(int r4) {
        byte[] r0 = this.a;
        int r1 = ((r0[r4 + 3] << 24) | ((r0[r4 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((r0[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        return (r0[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r1;
    }

    @Override // io.objectbox.flatbuffers.d
    public long getLong(int r9) {
        byte[] r0 = this.a;
        int r1 = r9 + 1;
        long r2 = ((long) r0[r9]) & 255;
        int r10 = r1 + 1;
        int r3 = r10 + 1;
        long r4 = (r2 | ((((long) r0[r1]) & 255) << 8)) | ((((long) r0[r10]) & 255) << 16);
        int r11 = r3 + 1;
        long r5 = r4 | ((((long) r0[r3]) & 255) << 24);
        int r6 = r11 + 1;
        long r7 = r5 | ((((long) r0[r11]) & 255) << 32);
        int r12 = r6 + 1;
        long r8 = r7 | ((((long) r0[r6]) & 255) << 40);
        int r13 = r12 + 1;
        return (r8 | ((255 & ((long) r0[r12])) << 48)) | (((long) r0[r13]) << 56);
    }

    @Override // io.objectbox.flatbuffers.d
    public short getShort(int r3) {
        byte[] r0 = this.a;
        int r1 = r0[r3 + 1] << 8;
        return (short) ((r0[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r1);
    }

    @Override // io.objectbox.flatbuffers.e
    public void h(double r2) {
        o(this.b, r2);
        this.b += 8;
    }

    @Override // io.objectbox.flatbuffers.d
    public String i(int r2, int r3) {
        return Utf8Safe.e(this.a, r2, r3);
    }

    @Override // io.objectbox.flatbuffers.e
    public void j(short r2) {
        s(this.b, r2);
        this.b += 2;
    }

    @Override // io.objectbox.flatbuffers.e
    public void k(byte[] r2, int r3, int r4) {
        n(this.b, r2, r3, r4);
        this.b += r4;
    }

    public boolean l(int r5) {
        if (r5 < 0) goto L13;
        byte[] r0 = this.a;
        if (r0.length < r5) goto L6;
        return true;
    L6:
        int r1 = r0.length;
        int r2 = r1 + (r1 >> 1);
        if (r2 < r5) goto L10;
        r5 = r2;
    L10:
        this.a = Arrays.copyOf(r0, r5);
        return true;
    L13:
        throw new IllegalArgumentException("Capacity may not be negative (likely a previous int overflow)");
    }

    public void m(int r2, byte r3) {
        l(r2 + 1);
        this.a[r2] = r3;
    }

    public void n(int r2, byte[] r3, int r4, int r5) {
        l((r5 - r4) + r2);
        System.arraycopy(r3, r4, this.a, r2, r5);
    }

    public void o(int r5, double r6) {
        l(r5 + 8);
        long r7 = Double.doubleToRawLongBits(r6);
        int r0 = (int) r7;
        byte[] r1 = this.a;
        int r2 = r5 + 1;
        r1[r5] = (byte) (r0 & 255);
        int r8 = r2 + 1;
        r1[r2] = (byte) ((r0 >> 8) & 255);
        int r3 = r8 + 1;
        r1[r8] = (byte) ((r0 >> 16) & 255);
        int r9 = r3 + 1;
        r1[r3] = (byte) ((r0 >> 24) & 255);
        int r10 = (int) (r7 >> 32);
        int r11 = r9 + 1;
        r1[r9] = (byte) (r10 & 255);
        int r12 = r11 + 1;
        r1[r11] = (byte) ((r10 >> 8) & 255);
        r1[r12] = (byte) ((r10 >> 16) & 255);
        r1[r12 + 1] = (byte) ((r10 >> 24) & 255);
    }

    public void p(int r4, float r5) {
        l(r4 + 4);
        int r6 = Float.floatToRawIntBits(r5);
        byte[] r0 = this.a;
        int r1 = r4 + 1;
        r0[r4] = (byte) (r6 & 255);
        int r7 = r1 + 1;
        r0[r1] = (byte) ((r6 >> 8) & 255);
        r0[r7] = (byte) ((r6 >> 16) & 255);
        r0[r7 + 1] = (byte) ((r6 >> 24) & 255);
    }

    public void q(int r4, int r5) {
        l(r4 + 4);
        byte[] r0 = this.a;
        int r1 = r4 + 1;
        r0[r4] = (byte) (r5 & 255);
        int r6 = r1 + 1;
        r0[r1] = (byte) ((r5 >> 8) & 255);
        r0[r6] = (byte) ((r5 >> 16) & 255);
        r0[r6 + 1] = (byte) ((r5 >> 24) & 255);
    }

    public void r(int r5, long r6) {
        l(r5 + 8);
        int r0 = (int) r6;
        byte[] r1 = this.a;
        int r2 = r5 + 1;
        r1[r5] = (byte) (r0 & 255);
        int r7 = r2 + 1;
        r1[r2] = (byte) ((r0 >> 8) & 255);
        int r3 = r7 + 1;
        r1[r7] = (byte) ((r0 >> 16) & 255);
        int r8 = r3 + 1;
        r1[r3] = (byte) ((r0 >> 24) & 255);
        int r9 = (int) (r6 >> 32);
        int r10 = r8 + 1;
        r1[r8] = (byte) (r9 & 255);
        int r11 = r10 + 1;
        r1[r10] = (byte) ((r9 >> 8) & 255);
        r1[r11] = (byte) ((r9 >> 16) & 255);
        r1[r11 + 1] = (byte) ((r9 >> 24) & 255);
    }

    public void s(int r4, short r5) {
        l(r4 + 2);
        byte[] r0 = this.a;
        r0[r4] = (byte) (r5 & 255);
        r0[r4 + 1] = (byte) ((r5 >> 8) & 255);
    }
}
