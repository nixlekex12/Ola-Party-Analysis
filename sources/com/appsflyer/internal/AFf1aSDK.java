package com.appsflyer.internal;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class AFf1aSDK extends FilterInputStream {
    private byte[] AFInAppEventParameterName;
    private byte[] AFInAppEventType;
    private final int AFKeystoreWrapper;
    private int AFLogger;
    private int afDebugLog;
    private int afErrorLog;
    private int afInfoLog;
    private int[] afRDLog;
    private byte[] valueOf;
    private AFg1wSDK values;

    public AFf1aSDK(InputStream r3, int[] r4, byte[] r5, int r6, boolean r7, int r8) throws IOException {
        super(r3);
        this.AFLogger = Integer.MAX_VALUE;
        int r9 = Math.min(Math.max(r6, 3), 16);
        this.AFKeystoreWrapper = r9;
        this.AFInAppEventType = new byte[8];
        byte[] r10 = new byte[8];
        this.AFInAppEventParameterName = r10;
        this.valueOf = new byte[8];
        this.afRDLog = new int[2];
        this.afInfoLog = 8;
        this.afDebugLog = 8;
        this.afErrorLog = r8;
        if (r8 != 2) goto L5;
        System.arraycopy(r5, 0, r10, 0, 8);
    L5:
        this.values = new AFg1wSDK(r4, r9, true, false);
    }

    private void AFInAppEventType() {
        if (this.afErrorLog != 2) goto L5;
        byte[] r1 = this.AFInAppEventType;
        System.arraycopy(r1, 0, this.valueOf, 0, r1.length);
    L5:
        byte[] r2 = this.AFInAppEventType;
        int r12 = ((((r2[0] << 24) & (-16777216)) + ((r2[1] << 16) & 16711680)) + ((r2[2] << 8) & 65280)) + (r2[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        int r13 = ((((-16777216) & (r2[4] << 24)) + (16711680 & (r2[5] << 16))) + (65280 & (r2[6] << 8))) + (r2[7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        int r15 = this.AFKeystoreWrapper;
        AFg1wSDK r3 = this.values;
        AFg1ySDK.AFInAppEventParameterName(r12, r13, false, r15, r3.AFInAppEventParameterName, r3.AFKeystoreWrapper, this.afRDLog);
        int[] r4 = this.afRDLog;
        int r5 = r4[0];
        int r6 = r4[1];
        byte[] r9 = this.AFInAppEventType;
        r9[0] = (byte) (r5 >> 24);
        r9[1] = (byte) (r5 >> 16);
        r9[2] = (byte) (r5 >> 8);
        r9[3] = (byte) r5;
        r9[4] = (byte) (r6 >> 24);
        r9[5] = (byte) (r6 >> 16);
        r9[6] = (byte) (r6 >> 8);
        r9[7] = (byte) r6;
        if (this.afErrorLog != 2) goto L13;
        int r7 = 0;
    L8:
        if (r7 >= 8) goto L10;
        byte[] r8 = this.AFInAppEventType;
        r8[r7] = (byte) (r8[r7] ^ this.AFInAppEventParameterName[r7]);
        r7 = r7 + 1;
        goto L8
    L10:
        byte[] r10 = this.valueOf;
        System.arraycopy(r10, 0, this.AFInAppEventParameterName, 0, r10.length);
        return;
    }

    private int AFKeystoreWrapper() throws IOException {
        if (this.AFLogger != Integer.MAX_VALUE) goto L5;
        this.AFLogger = ((FilterInputStream) this).in.read();
    L5:
        int r1 = 8;
        if (this.afInfoLog != 8) goto L24;
        byte[] r0 = this.AFInAppEventType;
        int r2 = this.AFLogger;
        r0[0] = (byte) r2;
        if (r2 < 0) goto L22;
        int r3 = 1;
    L10:
        int r4 = ((FilterInputStream) this).in.read(this.AFInAppEventType, r3, 8 - r3);
        if (r4 <= 0) goto L14;
        r3 = r3 + r4;
        if (r3 < 8) goto L10;
    L14:
        if (r3 < 8) goto L20;
        AFInAppEventType();
        int r5 = ((FilterInputStream) this).in.read();
        this.AFLogger = r5;
        this.afInfoLog = 0;
        if (r5 >= 0) goto L18;
        r1 = 8 - (this.AFInAppEventType[7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    L18:
        this.afDebugLog = r1;
        goto L24
    L20:
        throw new IllegalStateException("unexpected block size");
    L22:
        throw new IllegalStateException("unexpected block size");
    L24:
        return this.afDebugLog;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        AFKeystoreWrapper();
        return this.afDebugLog - this.afInfoLog;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        AFKeystoreWrapper();
        int r0 = this.afInfoLog;
        if (r0 < this.afDebugLog) goto L6;
        return -1;
    L6:
        byte[] r1 = this.AFInAppEventType;
        this.afInfoLog = r0 + 1;
        return r1[r0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] r7, int r8, int r9) throws IOException {
        int r0 = r8 + r9;
        int r1 = r8;
    L3:
        if (r1 >= r0) goto L12;
        AFKeystoreWrapper();
        int r2 = this.afInfoLog;
        if (r2 >= this.afDebugLog) goto L6;
        byte[] r4 = this.AFInAppEventType;
        this.afInfoLog = r2 + 1;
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
