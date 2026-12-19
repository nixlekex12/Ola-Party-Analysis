package com.appsflyer.internal;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class AFg1uSDK extends FilterInputStream {
    private long[] AFInAppEventParameterName;
    private final int AFInAppEventType;
    private short AFKeystoreWrapper;
    private int AFLogger;
    private int afInfoLog;
    private int afRDLog;
    private long[] valueOf;
    private byte[] values;

    public AFg1uSDK(InputStream r2, int r3, int r4, short r5, int r6, int r7) throws IOException {
        super(r2);
        this.afInfoLog = Integer.MAX_VALUE;
        int r8 = Math.min(Math.max(r5, 4), 8);
        this.AFInAppEventType = r8;
        this.values = new byte[r8];
        this.valueOf = new long[4];
        this.AFInAppEventParameterName = new long[4];
        this.afRDLog = r8;
        this.AFLogger = r8;
        this.valueOf = AFg1rSDK.values(r3 ^ r7, r8 ^ r7);
        this.AFInAppEventParameterName = AFg1rSDK.values(r4 ^ r7, r6 ^ r7);
    }

    private void AFInAppEventParameterName() {
        long[] r0 = this.valueOf;
        long[] r1 = this.AFInAppEventParameterName;
        short r2 = this.AFKeystoreWrapper;
        long r3 = r0[r2 % 4] * 2147483085;
        long r7 = r1[(r2 + 2) % 4];
        int r4 = (r2 + 3) % 4;
        r1[r4] = ((r0[r4] * 2147483085) + r7) / 2147483647L;
        r0[r4] = (r3 + r7) % 2147483647L;
        int r5 = 0;
    L4:
        if (r5 >= this.AFInAppEventType) goto L6;
        byte[] r6 = this.values;
        r6[r5] = (byte) (((long) r6[r5]) ^ ((this.valueOf[this.AFKeystoreWrapper] >> (r5 << 3)) & 255));
        r5 = r5 + 1;
        goto L4
    L6:
        this.AFKeystoreWrapper = (short) ((this.AFKeystoreWrapper + 1) % 4);
    }

    private int valueOf() throws IOException {
        if (this.afInfoLog != Integer.MAX_VALUE) goto L6;
        this.afInfoLog = ((FilterInputStream) this).in.read();
    L6:
        if (this.afRDLog != this.AFInAppEventType) goto L26;
        byte[] r0 = this.values;
        int r1 = this.afInfoLog;
        r0[0] = (byte) r1;
        if (r1 < 0) goto L24;
        int r2 = 1;
    L10:
        int r3 = ((FilterInputStream) this).in.read(this.values, r2, this.AFInAppEventType - r2);
        if (r3 <= 0) goto L15;
        r2 = r2 + r3;
        if (r2 < this.AFInAppEventType) goto L10;
    L15:
        if (r2 < this.AFInAppEventType) goto L22;
        AFInAppEventParameterName();
        int r4 = ((FilterInputStream) this).in.read();
        this.afInfoLog = r4;
        this.afRDLog = 0;
        if (r4 >= 0) goto L19;
        int r5 = this.AFInAppEventType;
        int r6 = r5 - (this.values[r5 - 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    L20:
        this.AFLogger = r6;
        goto L26
    L19:
        r6 = this.AFInAppEventType;
        goto L20
    L22:
        throw new IllegalStateException("unexpected block size");
    L24:
        throw new IllegalStateException("unexpected block size");
    L26:
        return this.AFLogger;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        valueOf();
        return this.AFLogger - this.afRDLog;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        valueOf();
        int r0 = this.afRDLog;
        if (r0 < this.AFLogger) goto L6;
        return -1;
    L6:
        byte[] r1 = this.values;
        this.afRDLog = r0 + 1;
        return r1[r0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] r7, int r8, int r9) throws IOException {
        int r0 = r8 + r9;
        int r1 = r8;
    L3:
        if (r1 >= r0) goto L12;
        valueOf();
        int r2 = this.afRDLog;
        if (r2 >= this.AFLogger) goto L6;
        byte[] r4 = this.values;
        this.afRDLog = r2 + 1;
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
