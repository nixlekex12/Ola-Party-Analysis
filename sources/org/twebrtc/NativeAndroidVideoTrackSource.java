package org.twebrtc;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public class NativeAndroidVideoTrackSource {
    public final long nativeAndroidVideoTrackSource;

    public NativeAndroidVideoTrackSource(long r1) {
        this.nativeAndroidVideoTrackSource = r1;
    }

    @CalledByNative
    public static VideoProcessor.FrameAdaptationParameters createFrameAdaptationParameters(int r11, int r12, int r13, int r14, int r15, int r16, long r17, boolean r19) {
        return new VideoProcessor.FrameAdaptationParameters(r11, r12, r13, r14, r15, r16, r17, r19);
    }

    @Nullable
    public static native VideoProcessor.FrameAdaptationParameters nativeAdaptFrame(long r0, int r2, int r3, int r4, long r5);

    public static native void nativeAdaptOutputFormat(long r0, int r2, int r3, @Nullable Integer r4, int r5, int r6, @Nullable Integer r7, @Nullable Integer r8);

    public static native void nativeOnFrameCaptured(long r0, int r2, long r3, VideoFrame.Buffer r5);

    public static native void nativeSetIsScreencast(long r0, boolean r2);

    public static native void nativeSetState(long r0, boolean r2);

    @Nullable
    public VideoProcessor.FrameAdaptationParameters adaptFrame(VideoFrame r8) {
        return nativeAdaptFrame(this.nativeAndroidVideoTrackSource, r8.getBuffer().getWidth(), r8.getBuffer().getHeight(), r8.getRotation(), r8.getTimestampNs());
    }

    public void adaptOutputFormat(VideoSource.AspectRatio r10, @Nullable Integer r11, VideoSource.AspectRatio r12, @Nullable Integer r13, @Nullable Integer r14) {
        nativeAdaptOutputFormat(this.nativeAndroidVideoTrackSource, r10.width, r10.height, r11, r12.width, r12.height, r13, r14);
    }

    public void onFrameCaptured(VideoFrame r7) {
        nativeOnFrameCaptured(this.nativeAndroidVideoTrackSource, r7.getRotation(), r7.getTimestampNs(), r7.getBuffer());
    }

    public void setIsScreencast(boolean r3) {
        nativeSetIsScreencast(this.nativeAndroidVideoTrackSource, r3);
    }

    public void setState(boolean r3) {
        nativeSetState(this.nativeAndroidVideoTrackSource, r3);
    }
}
