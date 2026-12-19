package org.twebrtc;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public interface VideoProcessor extends CapturerObserver {

    public static class FrameAdaptationParameters {
        public final int cropHeight;
        public final int cropWidth;
        public final int cropX;
        public final int cropY;
        public final boolean drop;
        public final int scaleHeight;
        public final int scaleWidth;
        public final long timestampNs;

        public FrameAdaptationParameters(int r1, int r2, int r3, int r4, int r5, int r6, long r7, boolean r9) {
            this.cropX = r1;
            this.cropY = r2;
            this.cropWidth = r3;
            this.cropHeight = r4;
            this.scaleWidth = r5;
            this.scaleHeight = r6;
            this.timestampNs = r7;
            this.drop = r9;
        }
    }

    void onFrameCaptured(VideoFrame r1, FrameAdaptationParameters r2);

    void setSink(@Nullable VideoSink r1);
}
