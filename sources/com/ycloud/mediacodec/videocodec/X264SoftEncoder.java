package com.ycloud.mediacodec.videocodec;

import com.ycloud.mediacodec.VideoEncoderConfig;
import com.ycloud.mediarecord.RecordConfig;
import com.ycloud.toolbox.log.c;
import com.ycloud.ymrmodel.JVideoEncodedData;
import java.nio.ByteBuffer;
import java.util.HashSet;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public class X264SoftEncoder {
    private static HashSet<X264SoftEncoder> mEncoders;
    private int mEncodeFrameCnt;
    private long mNativeEncoderHandle;
    private RecordConfig mRecordConfig;
    private String mSoftConfig;
    private VideoStreamFormat mVideoFormat;

    static {
        mEncoders = new HashSet();
        nativeClassInit();
    }

    public X264SoftEncoder() {
        this.mVideoFormat = new VideoStreamFormat();
        this.mSoftConfig = null;
        nativeCreateEncoder();
    }

    public static X264SoftEncoder createEncoder() {
        X264SoftEncoder r0 = new X264SoftEncoder();
        HashSet<X264SoftEncoder> r1 = mEncoders;
        monitor-enter(r1);
        mEncoders.add(r0);     // Catch: Throwable -> L7
        monitor-exit(r1);     // Catch: Throwable -> L7
        return r0;
    L7:
        th = move-exception;
        throw th;
    }

    private void deInitEncoder() {
        if (this.mNativeEncoderHandle == 0) goto L6;
        nativeDeinitEncoder();
        return;
    }

    private void destroy() {
        nativeDeinitEncoder();
        nativeDestroyEncoder();
    }

    public static void destroyEncoder(X264SoftEncoder r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        r2.destroy();
        HashSet<X264SoftEncoder> r0 = mEncoders;
        monitor-enter(r0);
        mEncoders.remove(r2);     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    private native void nativeAdjuestBitRate(int r1);

    private static native void nativeClassInit();

    private native void nativeCreateEncoder();

    private native void nativeDeinitEncoder();

    private native void nativeDestroyEncoder();

    private native JVideoEncodedData[] nativeFlush();

    private native void nativeInitEncoder(VideoStreamFormat r1, byte[] r2);

    private native JVideoEncodedData[] nativeProcess(byte[] r1, int r2, long r3, int r5);

    public void adjustBitRate(int r6) {
        if (this.mNativeEncoderHandle == 0) goto L6;
        nativeAdjuestBitRate(r6);
        this.mVideoFormat.iBitRate = r6;
        return;
    }

    public JVideoEncodedData[] encode(ByteBuffer r7, long r8, int r10) {
        this.mEncodeFrameCnt++;
        float r0 = this.mRecordConfig.getRecordSpeed();
        if (r0 <= 1.0f) goto L9;
        if ((this.mEncodeFrameCnt % ((int) r0)) == 0) goto L9;
        return null;
    L9:
        return nativeProcess(r7.array(), r7.remaining(), r8, r10);
    }

    public JVideoEncodedData[] flush() {
        return nativeFlush();
    }

    public void initEncoder(VideoEncoderConfig r3, RecordConfig r4) {
        this.mRecordConfig = r4;
        VideoStreamFormat r5 = this.mVideoFormat;
        r5.iBitRate = r3.mBitRate / Segment.SHARE_MINIMUM;
        r5.iFrameRate = r3.mFrameRate;
        r5.iHeight = r3.getEncodeHeight();
        this.mVideoFormat.iWidth = r3.getEncodeWidth();
        VideoStreamFormat r6 = this.mVideoFormat;
        r6.iPicFormat = 3;
        if (r3.mFrameRate >= 15) goto L5;
        int r0 = 0;
    L6:
        r6.iProfile = r0;
        r6.iEncodePreset = 0;
        r6.fCrf = r3.mQuality;
        nativeInitEncoder(this.mVideoFormat, (r3.mEncodeParameter + "crf=" + r3.mQuality + ":").getBytes());
        this.mSoftConfig = r3.mEncodeParameter;
        StringBuilder r7 = new StringBuilder();
        r7.append("[Encoder]software encoder, configure:");
        if (r3.mEncodeParameter != null) goto L9;
        String r8 = "null";
    L10:
        r7.append(r8);
        c.j(this, r7.toString());
        return;
    L9:
        r8 = r3.toString();
        goto L10
    L5:
        r0 = 2;
        goto L6
    }

    public void restartEncoder() {
        deInitEncoder();
        nativeInitEncoder(this.mVideoFormat, this.mSoftConfig.getBytes());
    }

    public void setEnocderImageSize(int r4, int r5) {
        VideoStreamFormat r0 = this.mVideoFormat;
        r0.iWidth = r4;
        r0.iHeight = r5;
    }
}
