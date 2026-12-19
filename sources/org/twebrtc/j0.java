package org.twebrtc;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class j0 {
    public static void a(VideoProcessor r0, VideoFrame r1, VideoProcessor.FrameAdaptationParameters r2) {
        VideoFrame r3 = b(r1, r2);
        if (r3 == null) goto L6;
        r0.onFrameCaptured(r3);
        r3.release();
        return;
    }

    @Nullable
    public static VideoFrame b(VideoFrame r7, VideoProcessor.FrameAdaptationParameters r8) {
        if (r8.drop == false) goto L7;
        return null;
    L7:
        return new VideoFrame(r7.getBuffer().cropAndScale(r8.cropX, r8.cropY, r8.cropWidth, r8.cropHeight, r8.scaleWidth, r8.scaleHeight), r7.getRotation(), r8.timestampNs);
    }
}
