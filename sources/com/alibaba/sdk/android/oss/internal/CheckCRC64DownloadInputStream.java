package com.alibaba.sdk.android.oss.internal;

import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.CheckedInputStream;
import java.util.zip.Checksum;

/* JADX INFO: loaded from: classes.dex */
public class CheckCRC64DownloadInputStream extends CheckedInputStream {
    private long mClientCRC64;
    private String mRequestId;
    private long mServerCRC64;
    private long mTotalBytesRead;
    private long mTotalLength;

    public CheckCRC64DownloadInputStream(InputStream r1, Checksum r2, long r3, long r5, String r7) {
        super(r1, r2);
        this.mTotalLength = r3;
        this.mServerCRC64 = r5;
        this.mRequestId = r7;
    }

    private void checkCRC64(int r5) throws IOException {
        long r0 = this.mTotalBytesRead + ((long) r5);
        this.mTotalBytesRead = r0;
        if (r0 < this.mTotalLength) goto L6;
        long r1 = getChecksum().getValue();
        this.mClientCRC64 = r1;
        OSSUtils.checkChecksum(Long.valueOf(r1), Long.valueOf(this.mServerCRC64), this.mRequestId);
        return;
    }

    public long getClientCRC64() {
        return this.mClientCRC64;
    }

    @Override // java.util.zip.CheckedInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int r0 = super.read();
        checkCRC64(r0);
        return r0;
    }

    @Override // java.util.zip.CheckedInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] r1, int r2, int r3) throws IOException {
        int r4 = super.read(r1, r2, r3);
        checkCRC64(r4);
        return r4;
    }
}
