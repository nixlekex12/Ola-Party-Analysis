package com.yy.videoplayer.render;

import android.graphics.ImageFormat;
import com.yy.videoplayer.utils.n;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes10.dex */
public class YMFImageBuffer {
    private static int mDirectoryBufferOffset;
    public int mBufSize;
    public boolean mChangeRenderMode;
    public boolean mClipWindow;
    public int mCropBottom;
    public int mCropLeft;
    public int mCropRight;
    public int mCropTop;
    public ByteBuffer mData;
    public long mDeltaPts;
    public boolean mDirectHardRender;
    public long mDts;
    public int mFormat;
    public boolean mHardware;
    public int mHeight;
    public boolean mIgnore;
    public long mLastNotifyRenderInfoPts;
    public boolean mMultiIgnoreState;
    public boolean mNeedRendered;
    public boolean mNotifyRenderInfo;
    public long mPts;
    public int mSsrc;
    public long mStreamId;
    public boolean mStreamStart;
    public ReentrantReadWriteLock mSyncLock;
    public int mWidth;

    static {
        ByteBuffer r0 = ByteBuffer.allocateDirect(4);
        if (r0.hasArray() == false) goto L6;
        mDirectoryBufferOffset = r0.arrayOffset();
        n.e(null, " YMFImageBuffer ", " mDirectoryBufferOffset " + mDirectoryBufferOffset);
        return;
    }

    public YMFImageBuffer(int r6, int r7, int r8, int r9, boolean r10) {
        this.mNeedRendered = true;
        this.mNotifyRenderInfo = true;
        this.mSyncLock = new ReentrantReadWriteLock();
        if (r6 <= 0) goto L23;
        if (r7 <= 0) goto L23;
        this.mWidth = r6;
        this.mHeight = r7;
        this.mFormat = r8;
        this.mCropLeft = 0;
        this.mCropRight = r6 - 1;
        this.mCropTop = 0;
        this.mCropBottom = r7 - 1;
        this.mClipWindow = false;
        this.mStreamStart = true;
        this.mNotifyRenderInfo = true;
        this.mIgnore = false;
        this.mChangeRenderMode = false;
        this.mSsrc = 0;
        if (r8 == 1) goto L17;
        if (r8 == 2) goto L17;
        if (r8 == 0) goto L17;
        if (r8 == 3) goto L17;
        if (r8 != 36) goto L16;
        int r11 = r6 * r7;
        int r12 = getBitsPerRgbPixel(r8);
    L18:
        this.mBufSize = (r11 * r12) / 8;
    L19:
        if (r10 == false) goto L25;
        if (r9 <= 0) goto L26;
        ByteBuffer r13 = ByteBuffer.allocateDirect(r9 + offset());
        this.mData = r13;
        r13.order(ByteOrder.nativeOrder());
        return;
    L26:
        return;
    L25:
        return;
    L16:
        n.c(this, "[Util    ]", "unsupported format:" + r8);
    L17:
        r11 = r6 * r7;
        r12 = ImageFormat.getBitsPerPixel(17);
    L23:
        n.d(this, "[Util    ]", "invalid width or height. width:%d, height:%d", new Object[]{Integer.valueOf(r6), Integer.valueOf(r7)});
    }

    public YMFImageBuffer(int r6, int r7, int r8, boolean r9) {
        this.mNeedRendered = true;
        this.mNotifyRenderInfo = true;
        this.mSyncLock = new ReentrantReadWriteLock();
        if (r6 <= 0) goto L24;
        if (r7 <= 0) goto L24;
        this.mWidth = r6;
        this.mHeight = r7;
        this.mFormat = r8;
        this.mCropLeft = 0;
        this.mCropRight = r6 - 1;
        this.mCropTop = 0;
        this.mCropBottom = r7 - 1;
        this.mClipWindow = false;
        this.mStreamStart = true;
        this.mNotifyRenderInfo = true;
        this.mIgnore = false;
        this.mChangeRenderMode = false;
        this.mSsrc = 0;
        if (r8 == 1) goto L17;
        if (r8 == 2) goto L17;
        if (r8 == 0) goto L17;
        if (r8 == 3) goto L17;
        if (r8 != 36) goto L16;
        int r10 = r6 * r7;
        int r11 = getBitsPerRgbPixel(r8);
    L18:
        this.mBufSize = (r10 * r11) / 8;
    L19:
        if (r9 == false) goto L26;
        int r12 = this.mBufSize;
        if (r12 <= 0) goto L27;
        ByteBuffer r13 = ByteBuffer.allocateDirect(r12 + offset());
        this.mData = r13;
        r13.order(ByteOrder.nativeOrder());
        return;
    L27:
        return;
    L26:
        return;
    L16:
        n.c(this, "[Util    ]", "unsupported format:" + r8);
    L17:
        r10 = r6 * r7;
        r11 = ImageFormat.getBitsPerPixel(17);
    L24:
        n.d(this, "[Util    ]", "invalid width or height. width:%d, height:%d", new Object[]{Integer.valueOf(r6), Integer.valueOf(r7)});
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

    public YMFImageBuffer assign(YMFImageBuffer r3) {
        this.mPts = r3.mPts;
        this.mDts = r3.mDts;
        this.mData = r3.mData;
        this.mWidth = r3.mWidth;
        this.mHeight = r3.mHeight;
        this.mFormat = r3.mFormat;
        this.mBufSize = r3.mBufSize;
        this.mHardware = r3.mHardware;
        this.mStreamId = r3.mStreamId;
        this.mCropRight = r3.mCropRight;
        this.mCropBottom = r3.mCropBottom;
        this.mCropLeft = r3.mCropLeft;
        this.mCropTop = r3.mCropTop;
        this.mClipWindow = r3.mClipWindow;
        this.mNeedRendered = r3.mNeedRendered;
        this.mStreamStart = r3.mStreamStart;
        this.mSsrc = r3.mSsrc;
        this.mNotifyRenderInfo = r3.mNotifyRenderInfo;
        this.mIgnore = r3.mIgnore;
        this.mChangeRenderMode = r3.mChangeRenderMode;
        this.mDeltaPts = r3.mDeltaPts;
        if (this.mMultiIgnoreState != true) goto L5;
        this.mIgnore = true;
    L6:
        return this;
    L5:
        this.mMultiIgnoreState = r3.mMultiIgnoreState;
        goto L6
    }

    public YMFImageBuffer assign(ByteBuffer r7, int r8, int r9, int r10, long r11, long r13, boolean r15, long r16, int r18, int r19, int r20, int r21, boolean r22, int r23) {
        if (r7.isDirect() == true) goto L7;
        n.c(this, "[Util    ]", "wrap error, only support directory ByteBuffer.");
        return null;
    L7:
        if (r10 != 36) goto L9;
        int r4 = r8 * r9;
        int r5 = getBitsPerRgbPixel(r10);
    L10:
        this.mBufSize = (r4 * r5) / 8;
        this.mWidth = r8;
        this.mHeight = r9;
        this.mCropRight = r19;
        this.mCropBottom = r20;
        this.mCropLeft = r18;
        this.mCropTop = r21;
        this.mFormat = r10;
        this.mData = r7;
        this.mPts = r11;
        this.mDts = r13;
        this.mHardware = r15;
        this.mStreamId = r16;
        this.mClipWindow = r22;
        this.mSsrc = r23;
        return this;
    L9:
        r4 = r8 * r9;
        r5 = ImageFormat.getBitsPerPixel(17);
        goto L10
    }

    public YMFImageBuffer assignBufferMetaData(int r1, int r2, int r3, int r4, int r5, int r6) {
        this.mWidth = r1;
        this.mHeight = r2;
        this.mCropRight = r4;
        this.mCropBottom = r6;
        this.mCropLeft = r3;
        this.mCropTop = r5;
        return this;
    }

    public YMFImageBuffer assignWithoutBuffer(YMFImageBuffer r3) {
        this.mPts = r3.mPts;
        this.mDeltaPts = r3.mDeltaPts;
        this.mDts = r3.mDts;
        this.mWidth = r3.mWidth;
        this.mHeight = r3.mHeight;
        this.mFormat = r3.mFormat;
        this.mBufSize = r3.mBufSize;
        this.mHardware = r3.mHardware;
        this.mStreamId = r3.mStreamId;
        this.mCropRight = r3.mCropRight;
        this.mCropBottom = r3.mCropBottom;
        this.mCropLeft = r3.mCropLeft;
        this.mCropTop = r3.mCropTop;
        this.mClipWindow = r3.mClipWindow;
        this.mNeedRendered = r3.mNeedRendered;
        this.mStreamStart = r3.mStreamStart;
        this.mSsrc = r3.mSsrc;
        this.mNotifyRenderInfo = r3.mNotifyRenderInfo;
        this.mIgnore = r3.mIgnore;
        this.mChangeRenderMode = r3.mChangeRenderMode;
        if (this.mMultiIgnoreState != true) goto L5;
        this.mIgnore = true;
    L6:
        return this;
    L5:
        this.mMultiIgnoreState = r3.mMultiIgnoreState;
        goto L6
    }

    public boolean deepCopy(YMFImageBuffer r5) {
        if (this.mWidth == r5.mWidth) goto L5;
    L16:
        String r6 = "copy with different buffer size.";
    L12:
        n.c(this, "[Util    ]", r6);
        return false;
    L5:
        if (this.mHeight != r5.mHeight) goto L16;
        if (this.mBufSize != r5.mBufSize) goto L16;
        int r0 = this.mFormat;
        int r1 = r5.mFormat;
        if (r0 == r1) goto L14;
        r6 = "copy with different image format";
        goto L12
    L14:
        this.mPts = r5.mPts;
        this.mDts = r5.mDts;
        this.mFormat = r1;
        System.arraycopy(r5.mData.array(), r5.mData.arrayOffset(), this.mData.array(), this.mData.arrayOffset(), this.mBufSize);
        return true;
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

    public String toCropInfoStr() {
        return "Width:" + this.mWidth + "Height:" + this.mHeight + "isHardware:" + this.mHardware + "CropLeft:" + this.mCropLeft + "CropRight:" + this.mCropRight + "CropBottom:" + this.mCropBottom + "CropTop:" + this.mCropTop + "ClipWindow:" + this.mClipWindow + "isChangeRenderMode:" + this.mChangeRenderMode;
    }

    public void tryLockData() {
        this.mSyncLock.writeLock().lock();
    }

    public void tryUnlockData() {
    L9:
    L6:
        e = move-exception;
        n.p(this, "[Decoder ]", "tryUnlockData more than once, exception:" + e.toString());
        return;
    L3:
        if (this.mSyncLock.getWriteHoldCount() == 0) goto L13;
        this.mSyncLock.writeLock().unlock();     // Catch: IllegalMonitorStateException -> L6
        goto L9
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
