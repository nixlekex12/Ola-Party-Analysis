package com.appsflyer.internal;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class AFg1vSDK extends FilterInputStream {
    private static final short values = 0;
    private byte[] AFInAppEventParameterName;
    private byte[] AFInAppEventType;
    private int AFKeystoreWrapper;
    private int AFLogger;
    private int AFLogger$LogLevel;
    private int AFVersionDeclaration;
    private int afDebugLog;
    private int afErrorLog;
    private int afInfoLog;
    private int afRDLog;
    private int getLevel;
    private byte[] valueOf;

    static {
        values = (short) ((Math.sqrt(5.0d) - 1.0d) * Math.pow(2.0d, 15.0d));
    }

    public AFg1vSDK(InputStream r7, int[] r8, int r9, byte[] r10, int r11, int r12) throws IOException {
        super(r7);
        this.afErrorLog = Integer.MAX_VALUE;
        this.valueOf = new byte[8];
        this.AFInAppEventType = new byte[8];
        this.AFInAppEventParameterName = new byte[8];
        this.AFKeystoreWrapper = 8;
        this.AFLogger = 8;
        this.afRDLog = Math.min(Math.max(r11, 5), 16);
        this.afInfoLog = r12;
        if (r12 != 3) goto L5;
        System.arraycopy(r10, 0, this.AFInAppEventType, 0, 8);
    L5:
        long r0 = ((((long) r8[0]) & 4294967295L) << 32) | (4294967295L & ((long) r8[1]));
        int r13 = (int) r0;
        this.afDebugLog = r13;
        if (r9 != 0) goto L9;
        long r14 = r0 >> 3;
        short r15 = values;
        this.getLevel = (int) ((((long) r15) * r14) >> 32);
        this.AFVersionDeclaration = (int) (r0 >> 32);
        this.AFLogger$LogLevel = (int) (r14 + ((long) r15));
        return;
    L9:
        this.getLevel = r13 * r9;
        this.AFVersionDeclaration = r13 ^ r9;
        this.AFLogger$LogLevel = (int) (r0 >> 32);
    }

    private void AFInAppEventType() {
        if (this.afInfoLog != 3) goto L5;
        byte[] r1 = this.valueOf;
        System.arraycopy(r1, 0, this.AFInAppEventParameterName, 0, r1.length);
    L5:
        byte[] r2 = this.valueOf;
        int r4 = ((((r2[0] << 24) & (-16777216)) + ((r2[1] << 16) & 16711680)) + ((r2[2] << 8) & 65280)) + (r2[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        int r5 = ((((-16777216) & (r2[4] << 24)) + (16711680 & (r2[5] << 16))) + (65280 & (r2[6] << 8))) + (r2[7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        int r3 = 0;
    L6:
        int r13 = this.afRDLog;
        if (r3 >= r13) goto L9;
        short r14 = values;
        r5 = r5 - (((((r13 - r3) * r14) + r4) ^ ((r4 << 4) + this.AFVersionDeclaration)) ^ ((r4 >>> 5) + this.AFLogger$LogLevel));
        int r10 = (r5 << 4) + this.afDebugLog;
        r4 = r4 - ((r10 ^ ((r14 * (r13 - r3)) + r5)) ^ ((r5 >>> 5) + this.getLevel));
        r3 = r3 + 1;
        goto L6
    L9:
        byte[] r6 = this.valueOf;
        r6[0] = (byte) (r4 >> 24);
        r6[1] = (byte) (r4 >> 16);
        r6[2] = (byte) (r4 >> 8);
        r6[3] = (byte) r4;
        r6[4] = (byte) (r5 >> 24);
        r6[5] = (byte) (r5 >> 16);
        r6[6] = (byte) (r5 >> 8);
        r6[7] = (byte) r5;
        if (this.afInfoLog != 3) goto L18;
        int r7 = 0;
    L12:
        if (r7 >= 8) goto L14;
        byte[] r8 = this.valueOf;
        r8[r7] = (byte) (r8[r7] ^ this.AFInAppEventType[r7]);
        r7 = r7 + 1;
        goto L12
    L14:
        byte[] r9 = this.AFInAppEventParameterName;
        System.arraycopy(r9, 0, this.AFInAppEventType, 0, r9.length);
        return;
    }

    private int AFKeystoreWrapper() throws IOException {
        if (this.afErrorLog != Integer.MAX_VALUE) goto L5;
        this.afErrorLog = ((FilterInputStream) this).in.read();
    L5:
        int r1 = 8;
        if (this.AFKeystoreWrapper != 8) goto L24;
        byte[] r0 = this.valueOf;
        int r2 = this.afErrorLog;
        r0[0] = (byte) r2;
        if (r2 < 0) goto L22;
        int r3 = 1;
    L10:
        int r4 = ((FilterInputStream) this).in.read(this.valueOf, r3, 8 - r3);
        if (r4 <= 0) goto L14;
        r3 = r3 + r4;
        if (r3 < 8) goto L10;
    L14:
        if (r3 < 8) goto L20;
        AFInAppEventType();
        int r5 = ((FilterInputStream) this).in.read();
        this.afErrorLog = r5;
        this.AFKeystoreWrapper = 0;
        if (r5 >= 0) goto L18;
        r1 = 8 - (this.valueOf[7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    L18:
        this.AFLogger = r1;
        goto L24
    L20:
        throw new IllegalStateException("unexpected block size");
    L22:
        throw new IllegalStateException("unexpected block size");
    L24:
        return this.AFLogger;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        AFKeystoreWrapper();
        return this.AFLogger - this.AFKeystoreWrapper;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        AFKeystoreWrapper();
        int r0 = this.AFKeystoreWrapper;
        if (r0 < this.AFLogger) goto L6;
        return -1;
    L6:
        byte[] r1 = this.valueOf;
        this.AFKeystoreWrapper = r0 + 1;
        return r1[r0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] r7, int r8, int r9) throws IOException {
        int r0 = r8 + r9;
        int r1 = r8;
    L3:
        if (r1 >= r0) goto L12;
        AFKeystoreWrapper();
        int r2 = this.AFKeystoreWrapper;
        if (r2 >= this.AFLogger) goto L6;
        byte[] r4 = this.valueOf;
        this.AFKeystoreWrapper = r2 + 1;
        r7[r1] = r4[r2];
        r1 = r1 + 1;
        goto L3
    L6:
        if (r1 != r8) goto L10;
        return -1;
    L10:
        return r9 - (r0 - r1);
    L12:
        return r9;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long r5) throws IOException {
        long r0 = 0;
    L4:
        if (r0 >= r5) goto L8;
        if (read() == (-1)) goto L8;
        r0 = r0 + 1;
    L8:
        return r0;
    }
}
