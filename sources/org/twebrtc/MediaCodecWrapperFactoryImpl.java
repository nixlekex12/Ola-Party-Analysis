package org.twebrtc;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes12.dex */
public class MediaCodecWrapperFactoryImpl implements MediaCodecWrapperFactory {

    public static class MediaCodecWrapperImpl implements MediaCodecWrapper {
        public final MediaCodec mediaCodec;

        public MediaCodecWrapperImpl(MediaCodec r1) {
            this.mediaCodec = r1;
        }

        @Override // org.twebrtc.MediaCodecWrapper
        public void configure(MediaFormat r2, Surface r3, MediaCrypto r4, int r5) {
            this.mediaCodec.configure(r2, r3, r4, r5);
        }

        @Override // org.twebrtc.MediaCodecWrapper
        public Surface createInputSurface() {
            return this.mediaCodec.createInputSurface();
        }

        @Override // org.twebrtc.MediaCodecWrapper
        public int dequeueInputBuffer(long r2) {
            return this.mediaCodec.dequeueInputBuffer(r2);
        }

        @Override // org.twebrtc.MediaCodecWrapper
        public int dequeueOutputBuffer(MediaCodec.BufferInfo r2, long r3) {
            return this.mediaCodec.dequeueOutputBuffer(r2, r3);
        }

        @Override // org.twebrtc.MediaCodecWrapper
        public void flush() {
            this.mediaCodec.flush();
        }

        @Override // org.twebrtc.MediaCodecWrapper
        public ByteBuffer getInputBuffer(int r2) {
            return this.mediaCodec.getInputBuffer(r2);
        }

        @Override // org.twebrtc.MediaCodecWrapper
        public MediaFormat getInputFormat() {
            return this.mediaCodec.getInputFormat();
        }

        @Override // org.twebrtc.MediaCodecWrapper
        public ByteBuffer getOutputBuffer(int r2) {
            return this.mediaCodec.getOutputBuffer(r2);
        }

        @Override // org.twebrtc.MediaCodecWrapper
        public MediaFormat getOutputFormat() {
            return this.mediaCodec.getOutputFormat();
        }

        @Override // org.twebrtc.MediaCodecWrapper
        public void queueInputBuffer(int r8, int r9, int r10, long r11, int r13) {
            this.mediaCodec.queueInputBuffer(r8, r9, r10, r11, r13);
        }

        @Override // org.twebrtc.MediaCodecWrapper
        public void release() {
            this.mediaCodec.release();
        }

        @Override // org.twebrtc.MediaCodecWrapper
        public void releaseOutputBuffer(int r2, boolean r3) {
            this.mediaCodec.releaseOutputBuffer(r2, r3);
        }

        @Override // org.twebrtc.MediaCodecWrapper
        public void setParameters(Bundle r2) {
            this.mediaCodec.setParameters(r2);
        }

        @Override // org.twebrtc.MediaCodecWrapper
        public void start() {
            this.mediaCodec.start();
        }

        @Override // org.twebrtc.MediaCodecWrapper
        public void stop() {
            this.mediaCodec.stop();
        }
    }

    public MediaCodecWrapperFactoryImpl() {
    }

    @Override // org.twebrtc.MediaCodecWrapperFactory
    public MediaCodecWrapper createByCodecName(String r2) throws IOException {
        return new MediaCodecWrapperImpl(MediaCodec.createByCodecName(r2));
    }
}
