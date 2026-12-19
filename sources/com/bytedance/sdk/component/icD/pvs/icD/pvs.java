package com.bytedance.sdk.component.icD.pvs.icD;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final class pvs implements icD, vG, Cloneable, ByteChannel {
    private static final byte[] vG = null;
    long icD;
    NB pvs;

    static {
        vG = new byte[]{48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    }

    public pvs() {
    }

    public final Jd Jd(int r2) {
        if (r2 != 0) goto L6;
        return Jd.vG;
    L6:
        return new yiw(this, r2);
    }

    public pvs Jd() {
        pvs r0 = new pvs();
        if (this.icD != 0) goto L5;
        return r0;
    L5:
        NB r1 = this.pvs.pvs();
        r0.pvs = r1;
        r1.yiw = r1;
        r1.sUS = r1;
        NB r2 = this.pvs;
    L6:
        r2 = r2.sUS;
        if (r2 == this.pvs) goto L9;
        r0.pvs.yiw.pvs(r2.pvs());
        goto L6
    L9:
        r0.icD = this.icD;
        return r0;
    }

    public final Jd NB() {
        long r0 = this.icD;
        if (r0 > 2147483647L) goto L7;
        return Jd((int) r0);
    L7:
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.icD);
    }

    public /* synthetic */ Object clone() throws CloneNotSupportedException {
        return Jd();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
    }

    public boolean equals(Object r14) {
        if (this != r14) goto L6;
        return true;
    L6:
        if ((r14 instanceof pvs) == true) goto L8;
        return false;
    L8:
        pvs r15 = (pvs) r14;
        long r3 = this.icD;
        if (r3 == r15.icD) goto L11;
        return false;
    L11:
        long r5 = 0;
        if (r3 != 0) goto L14;
        return true;
    L14:
        NB r1 = this.pvs;
        NB r16 = r15.pvs;
        int r4 = r1.icD;
        int r6 = r16.icD;
    L16:
        if (r5 >= this.icD) goto L31;
        long r7 = Math.min(r1.vG - r4, r16.vG - r6);
        int r9 = 0;
    L19:
        if (r9 >= r7) goto L25;
        int r11 = r4 + 1;
        int r12 = r6 + 1;
        if (r1.pvs[r4] != r16.pvs[r6]) goto L22;
        r9 = r9 + 1;
        r4 = r11;
        r6 = r12;
        goto L19
    L22:
        return false;
    L25:
        if (r4 != r1.vG) goto L28;
        r1 = r1.sUS;
        r4 = r1.icD;
    L28:
        if (r6 != r16.vG) goto L30;
        r16 = r16.sUS;
        r6 = r16.icD;
    L30:
        r5 = r5 + r7;
        goto L16
    L31:
        return true;
    }

    @Override // java.io.Flushable
    public void flush() {
    }

    public int hashCode() {
        NB r0 = this.pvs;
        if (r0 != null) goto L6;
        return 0;
    L6:
        int r1 = 1;
    L7:
        int r2 = r0.icD;
        int r3 = r0.vG;
    L8:
        if (r2 >= r3) goto L10;
        r1 = (r1 * 31) + r0.pvs[r2];
        r2 = r2 + 1;
        goto L8
    L10:
        r0 = r0.sUS;
        if (r0 != this.pvs) goto L7;
        return r1;
    }

    public byte icD() {
        long r0 = this.icD;
        if (r0 == 0) goto L10;
        NB r2 = this.pvs;
        int r3 = r2.icD;
        int r4 = r2.vG;
        int r6 = r3 + 1;
        byte r5 = r2.pvs[r3];
        this.icD = r0 - 1;
        if (r6 != r4) goto L7;
        this.pvs = r2.icD();
        sUS.pvs(r2);
    L8:
        return r5;
    L7:
        r2.icD = r6;
        goto L8
    L10:
        throw new IllegalStateException("size == 0");
    }

    public pvs icD(int r5) {
        NB r0 = vG(1);
        byte[] r1 = r0.pvs;
        int r2 = r0.vG;
        r0.vG = r2 + 1;
        r1[r2] = (byte) r5;
        this.icD++;
        return this;
    }

    public pvs icD(long r10) {
        if (r10 == 0) goto L5;
        int r0 = (Long.numberOfTrailingZeros(Long.highestOneBit(r10)) / 4) + 1;
        NB r2 = vG(r0);
        byte[] r3 = r2.pvs;
        int r4 = r2.vG;
        int r5 = (r4 + r0) - 1;
    L7:
        if (r5 < r4) goto L9;
        r3[r5] = vG[(int) (15 & r10)];
        r10 = r10 >>> 4;
        r5 = r5 - 1;
        goto L7
    L9:
        r2.vG += r0;
        this.icD += (long) r0;
        return this;
    L5:
        return icD(48);
    }

    public pvs icD(byte[] r10, int r11, int r12) {
        if (r10 == null) goto L9;
        long r7 = r12;
        Mxy.pvs(r10.length, r11, r7);
        int r13 = r12 + r11;
    L4:
        if (r11 >= r13) goto L6;
        NB r0 = vG(1);
        int r1 = Math.min(r13 - r11, 8192 - r0.vG);
        System.arraycopy(r10, r11, r0.pvs, r0.vG, r1);
        r11 = r11 + r1;
        r0.vG += r1;
        goto L4
    L6:
        this.icD += r7;
        return this;
    L9:
        throw new IllegalArgumentException("source == null");
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public int pvs(byte[] r8, int r9, int r10) {
        Mxy.pvs(r8.length, r9, r10);
        NB r0 = this.pvs;
        if (r0 != null) goto L6;
        return -1;
    L6:
        int r11 = Math.min(r10, r0.vG - r0.icD);
        System.arraycopy(r0.pvs, r0.icD, r8, r9, r11);
        int r12 = r0.icD + r11;
        r0.icD = r12;
        this.icD -= (long) r11;
        if (r12 != r0.vG) goto L9;
        this.pvs = r0.icD();
        sUS.pvs(r0);
    L9:
        return r11;
    }

    public pvs pvs(int r4) {
        if (r4 >= 128) goto L6;
    L4:
        icD(r4);
    L21:
        return this;
    L6:
        if (r4 >= 2048) goto L10;
        int r1 = (r4 >> 6) | 192;
    L8:
        icD(r1);
        r4 = (r4 & 63) | TJ.FLAG_FORCESSE3;
        goto L4
    L10:
        if (r4 >= 65536) goto L18;
        if (r4 >= 55296) goto L14;
    L16:
        int r2 = (r4 >> 12) | 224;
    L20:
        icD(r2);
        r1 = ((r4 >> 6) & 63) | TJ.FLAG_FORCESSE3;
        goto L8
    L14:
        if (r4 > 57343) goto L16;
        icD(63);
        goto L21
    L18:
        if (r4 > 1114111) goto L23;
        icD((r4 >> 18) | 240);
        r2 = ((r4 >> 12) & 63) | TJ.FLAG_FORCESSE3;
        goto L20
    L23:
        throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(r4));
    }

    public pvs pvs(String r3) {
        return pvs(r3, 0, r3.length());
    }

    public pvs pvs(String r8, int r9, int r10) {
        if (r8 == null) goto L47;
        if (r9 < 0) goto L45;
        if (r10 < r9) goto L43;
        if (r10 > r8.length()) goto L41;
    L7:
        if (r9 >= r10) goto L39;
        char r0 = r8.charAt(r9);
        if (r0 < 128) goto L10;
        if (r0 < 2048) goto L19;
        if (r0 < 55296) goto L38;
        if (r0 > 57343) goto L38;
        int r4 = r9 + 1;
        if (r4 >= r10) goto L29;
        char r5 = r8.charAt(r4);
    L31:
        if (r0 > 56319) goto L37;
        if (r5 < 56320) goto L37;
        if (r5 > 57343) goto L37;
        int r1 = (((r0 & 10239) << 10) | (9215 & r5)) + 65536;
        icD((r1 >> 18) | 240);
        icD(((r1 >> 12) & 63) | TJ.FLAG_FORCESSE3);
        icD(((r1 >> 6) & 63) | TJ.FLAG_FORCESSE3);
        icD((r1 & 63) | TJ.FLAG_FORCESSE3);
        r9 = r9 + 2;
    L37:
        icD(63);
        r9 = r4;
        goto L7
    L29:
        r5 = 0;
    L38:
        icD((r0 >> '\f') | 224);
        int r2 = ((r0 >> 6) & 63) | TJ.FLAG_FORCESSE3;
    L20:
        icD(r2);
        icD((r0 & '?') | TJ.FLAG_FORCESSE3);
        r9 = r9 + 1;
        goto L7
    L19:
        r2 = (r0 >> 6) | 192;
        goto L20
    L10:
        NB r3 = vG(1);
        byte[] r6 = r3.pvs;
        int r7 = r3.vG - r9;
        int r11 = Math.min(r10, 8192 - r7);
        int r12 = r9 + 1;
        r6[r9 + r7] = (byte) r0;
    L11:
        r9 = r12;
        if (r9 >= r11) goto L16;
        char r13 = r8.charAt(r9);
        if (r13 >= 128) goto L16;
        r12 = r9 + 1;
        r6[r9 + r7] = (byte) r13;
    L16:
        int r14 = r3.vG;
        int r15 = (r7 + r9) - r14;
        r3.vG = r14 + r15;
        this.icD += (long) r15;
        goto L7
    L39:
        return this;
    L41:
        throw new IllegalArgumentException("endIndex > string.length: " + r10 + " > " + r8.length());
    L43:
        throw new IllegalArgumentException("endIndex < beginIndex: " + r10 + " < " + r9);
    L45:
        throw new IllegalArgumentException("beginIndex < 0: ".concat(String.valueOf(r9)));
    L47:
        throw new IllegalArgumentException("string == null");
    }

    public pvs pvs(String r2, int r3, int r4, Charset r5) {
        if (r2 == null) goto L23;
        if (r3 < 0) goto L21;
        if (r4 < r3) goto L19;
        if (r4 > r2.length()) goto L17;
        if (r5 == null) goto L15;
        if (r5.equals(Mxy.pvs) == true) goto L11;
        byte[] r6 = r2.substring(r3, r4).getBytes(r5);
        return icD(r6, 0, r6.length);
    L11:
        return pvs(r2, r3, r4);
    L15:
        throw new IllegalArgumentException("charset == null");
    L17:
        throw new IllegalArgumentException("endIndex > string.length: " + r4 + " > " + r2.length());
    L19:
        throw new IllegalArgumentException("endIndex < beginIndex: " + r4 + " < " + r3);
    L21:
        throw new IllegalAccessError("beginIndex < 0: ".concat(String.valueOf(r3)));
    L23:
        throw new IllegalArgumentException("string == null");
    }

    public String pvs(long r8, Charset r10) throws EOFException {
        Mxy.pvs(this.icD, 0, r8);
        if (r10 == null) goto L21;
        if (r8 > 2147483647L) goto L19;
        if (r8 != 0) goto L10;
        return "";
    L10:
        NB r0 = this.pvs;
        int r1 = r0.icD;
        if ((((long) r1) + r8) > r0.vG) goto L13;
        String r2 = new String(r0.pvs, r1, (int) r8, r10);
        int r11 = (int) (((long) r0.icD) + r8);
        r0.icD = r11;
        this.icD -= r8;
        if (r11 != r0.vG) goto L17;
        this.pvs = r0.icD();
        sUS.pvs(r0);
    L17:
        return r2;
    L13:
        return new String(pvs(r8), r10);
    L19:
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(r8)));
    L21:
        throw new IllegalArgumentException("charset == null");
    }

    public void pvs(byte[] r4) throws EOFException {
        int r0 = 0;
    L4:
        if (r0 >= r4.length) goto L10;
        int r1 = pvs(r4, r0, r4.length - r0);
        if (r1 == (-1)) goto L9;
        r0 = r0 + r1;
        goto L4
    L9:
        throw new EOFException();
    }

    public boolean pvs() {
        if (this.icD != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public byte[] pvs(long r7) throws EOFException {
        Mxy.pvs(this.icD, 0, r7);
        if (r7 > 2147483647L) goto L7;
        byte[] r8 = new byte[(int) r7];
        pvs(r8);
        return r8;
    L7:
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(r7)));
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer r7) throws IOException {
        NB r0 = this.pvs;
        if (r0 != null) goto L6;
        return -1;
    L6:
        int r1 = Math.min(r7.remaining(), r0.vG - r0.icD);
        r7.put(r0.pvs, r0.icD, r1);
        int r8 = r0.icD + r1;
        r0.icD = r8;
        this.icD -= (long) r1;
        if (r8 != r0.vG) goto L9;
        this.pvs = r0.icD();
        sUS.pvs(r0);
    L9:
        return r1;
    }

    public String toString() {
        return NB().toString();
    }

    NB vG(int r4) {
        if (r4 <= 0) goto L16;
        if (r4 > 8192) goto L16;
        NB r1 = this.pvs;
        if (r1 != null) goto L9;
        NB r5 = sUS.pvs();
        this.pvs = r5;
        r5.yiw = r5;
        r5.sUS = r5;
        return r5;
    L9:
        NB r2 = r1.yiw;
        if ((r2.vG + r4) > 8192) goto L14;
        if (r2.NB == false) goto L14;
        return r2;
    L14:
        return r2.pvs(sUS.pvs());
    L16:
        throw new IllegalArgumentException();
    }

    public String vG() {
        return pvs(this.icD, Mxy.pvs);
    L4:
        e = move-exception;
        throw new AssertionError(e);
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer r7) throws IOException {
        if (r7 == null) goto L9;
        int r0 = r7.remaining();
        int r1 = r0;
    L4:
        if (r1 <= 0) goto L6;
        NB r2 = vG(1);
        int r3 = Math.min(r1, 8192 - r2.vG);
        r7.get(r2.pvs, r2.vG, r3);
        r1 = r1 - r3;
        r2.vG += r3;
        goto L4
    L6:
        this.icD += (long) r0;
        return r0;
    L9:
        throw new IllegalArgumentException("source == null");
    }
}
