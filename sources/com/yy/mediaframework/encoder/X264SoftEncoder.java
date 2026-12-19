package com.yy.mediaframework.encoder;

import com.yy.mediaframework.YYVideoCodec;
import com.yy.mediaframework.base.VideoEncoderConfig;
import com.yy.mediaframework.model.JVideoEncodedData;
import com.yy.mediaframework.stat.VideoDataStat;
import com.yy.mediaframework.utils.YMFLog;
import java.nio.ByteBuffer;
import java.util.HashSet;

/* JADX INFO: loaded from: classes8.dex */
public class X264SoftEncoder {
    private static HashSet<X264SoftEncoder> mEncoders;
    private long mNativeEncoderHandle;
    private String mSoftConfig;
    private VideoStreamFormat mVideoFormat;

    static {
        mEncoders = new HashSet();
        nativeClassInit();
    }

    public X264SoftEncoder() {
        VideoStreamFormat r0 = new VideoStreamFormat();
        this.mVideoFormat = r0;
        this.mSoftConfig = null;
        r0.iUsedBitContorlParams = 0;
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

    private native JVideoEncodedData[] nativeGetCacheData();

    private native void nativeInitEncoder(VideoStreamFormat r1, byte[] r2);

    private native JVideoEncodedData[] nativeProcess(byte[] r1, int r2, long r3, int r5);

    public void adjustBitRate(int r6) {
        if (this.mNativeEncoderHandle == 0) goto L6;
        nativeAdjuestBitRate(r6);
        this.mVideoFormat.iBitRate = r6;
        return;
    }

    public JVideoEncodedData[] encode(ByteBuffer r7, long r8, int r10) {
        return nativeProcess(r7.array(), r7.remaining(), r8, r10);
    }

    public JVideoEncodedData[] getCacheEncodedData() {
        return nativeGetCacheData();
    }

    public void initEncoder(VideoEncoderConfig r4) {
        VideoStreamFormat r0 = this.mVideoFormat;
        r0.iBitRate = r4.mBitRate / 1000;
        r0.iFrameRate = r4.mFrameRate;
        r0.iHeight = r4.getEncodeHeight();
        this.mVideoFormat.iWidth = r4.getEncodeWidth();
        VideoStreamFormat r1 = this.mVideoFormat;
        r1.iPicFormat = 3;
        r1.iProfile = 0;
        r1.iEncodePreset = 0;
        nativeInitEncoder(r1, r4.mEncodeParameter.getBytes());
        this.mSoftConfig = r4.mEncodeParameter;
        YYVideoCodec.setCurrentEncodeName("x264");
        VideoDataStat.getInstance().setDynamicEncodeFrameRate(r4.mFrameRate);
        StringBuilder r2 = new StringBuilder();
        r2.append("software encoder, configure:");
        if (r4.mEncodeParameter != null) goto L5;
        String r5 = "null";
    L6:
        r2.append(r5);
        YMFLog.info(this, "[Encoder ]", r2.toString());
        return;
    L5:
        r5 = r4.toString();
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

    public void setSteadyBitrateControl(boolean r4) {
        VideoStreamFormat r0 = this.mVideoFormat;
        if (r4 == false) goto L5;
        long r1 = 1;
    L6:
        r0.iUsedBitContorlParams = r1;
        YMFLog.info(this, "[Encoder ]", "setSteadyBitrateControl " + this.mVideoFormat.iUsedBitContorlParams);
        return;
    L5:
        r1 = 0;
        goto L6
    }
}
