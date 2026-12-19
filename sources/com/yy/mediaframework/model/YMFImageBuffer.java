package com.yy.mediaframework.model;

import android.graphics.ImageFormat;
import com.yy.mediaframework.utils.YMFLog;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes9.dex */
public class YMFImageBuffer {
    private static int mDirectoryBufferOffset;
    public int mBufSize;
    public ByteBuffer mData;
    public int mFormat;
    public int mHeight;
    public int mWidth;

    static {
        ByteBuffer r0 = ByteBuffer.allocateDirect(4);
        if (r0.hasArray() == false) goto L6;
        mDirectoryBufferOffset = r0.arrayOffset();
        YMFLog.warn("", "[Util    ]", "mDirectoryBufferOffset:" + mDirectoryBufferOffset);
        return;
    }

    public YMFImageBuffer(int r3, int r4, int r5, boolean r6) {
        if (r3 <= 0) goto L25;
        if (r4 <= 0) goto L25;
        this.mWidth = r3;
        this.mHeight = r4;
        this.mFormat = r5;
        if (r5 != 1) goto L9;
    L18:
        int r7 = r3 * r4;
        int r8 = ImageFormat.getBitsPerPixel(17);
    L19:
        this.mBufSize = (r7 * r8) / 8;
    L20:
        if (r6 == false) goto L27;
        int r9 = this.mBufSize;
        if (r9 <= 0) goto L28;
        this.mData = ByteBuffer.allocateDirect(r9 + offset());
        return;
    L28:
        return;
    L27:
        return;
    L9:
        if (r5 == 2) goto L18;
        if (r5 == 0) goto L18;
        if (r5 == 3) goto L18;
        if (r5 != 36) goto L17;
        r7 = r3 * r4;
        r8 = getBitsPerRgbPixel(r5);
        goto L19
    L17:
        YMFLog.error(this, "[Util    ]", " unsupported format:" + r5);
    L25:
        YMFLog.error(this, "[Util    ]", "invalid width or height.");
    }

    private int getBitsPerRgbPixel(int r2) {
        if (r2 != 20) goto L5;
        return 24;
    L5:
        if (r2 != 36) goto L7;
        return 32;
    L7:
        if (r2 == 52) goto L10;
        return -1;
    L10:
        return 16;
    }

    public static int offset() {
        return mDirectoryBufferOffset;
    }

    public boolean deepCopy(YMFImageBuffer r5) {
        int r0 = this.mWidth;
        int r1 = r5.mWidth;
        if (r0 != r1) goto L11;
        int r2 = this.mHeight;
        int r3 = r5.mHeight;
        if (r2 != r3) goto L11;
        if (this.mBufSize != r5.mBufSize) goto L11;
        this.mWidth = r1;
        this.mHeight = r3;
        this.mFormat = r5.mFormat;
        System.arraycopy(r5.mData.array(), r5.mData.arrayOffset(), this.mData.array(), this.mData.arrayOffset(), this.mBufSize);
        return true;
    L11:
        YMFLog.error(this, "[Util    ]", "copy with different buffer size.");
        return false;
    }

    public int getUoffset() {
        return this.mWidth * this.mHeight;
    }

    public int getVoffset() {
        return ((this.mWidth * this.mHeight) * 5) / 4;
    }

    public int getYoffset() {
        return 0;
    }

    public YMFImageBuffer wrap(byte[] r3, int r4, int r5, int r6) {
        if (this.mWidth != r4) goto L9;
        if (this.mHeight != r5) goto L9;
        if (this.mFormat != r6) goto L9;
    L14:
        if (this.mBufSize < r3.length) goto L16;
        this.mData = ByteBuffer.wrap(r3);
    L16:
        return this;
    L9:
        if (r6 != 36) goto L11;
        int r0 = r4 * r5;
        int r1 = getBitsPerRgbPixel(r6);
    L12:
        this.mBufSize = (r0 * r1) / 8;
        this.mWidth = r4;
        this.mHeight = r5;
        this.mFormat = r6;
        goto L14
    L11:
        r0 = r4 * r5;
        r1 = ImageFormat.getBitsPerPixel(17);
        goto L12
    }
}
