package com.yy.transvod.player.mediafilter;

import com.yy.transvod.player.log.TLog;
import com.yy.transvod.player.mediacodec.MediaSample;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes10.dex */
public class VideoGopFilter {
    private final List<CacheGopSample> mCacheGopSamples;
    private GopQueueBufferManager mGopQueueBufferManager;
    private final VideoGopFilterCallback mVideoGopFilterCallback;

    /* JADX INFO: renamed from: com.yy.transvod.player.mediafilter.VideoGopFilter$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class CacheGopSample {
        public ByteBuffer data;
        public long dts;
        public boolean isKeyframe;
        public long pts;
        public byte[] spsPps;

        public CacheGopSample() {
        }
    }

    private static class GopQueueBufferManager {
        int gopFrameIndex;
        List<ByteBufferElement> gopQueueBuffers;
        long totalCacheSize;

        private static class ByteBufferElement {
            ByteBuffer byteBuffer;

            ByteBufferElement(int r1) {
                this.byteBuffer = ByteBuffer.allocateDirect(r1);
            }

            void clear() {
                this.byteBuffer.clear();
            }

            int upgradeByteBufferSize(int r3) {
                if (this.byteBuffer.capacity() >= r3) goto L6;
                int r0 = this.byteBuffer.capacity();
                this.byteBuffer = ByteBuffer.allocateDirect(r3);
                return r3 - r0;
            L6:
                return 0;
            }
        }

        private GopQueueBufferManager() {
            this.gopQueueBuffers = new ArrayList();
        }

        /* synthetic */ GopQueueBufferManager(AnonymousClass1 r1) {
            this();
        }

        void clear() {
            this.gopQueueBuffers.clear();
            this.gopFrameIndex = 0;
            this.totalCacheSize = 0;
        }

        String info() {
            return String.format(Locale.ENGLISH, "{gopFrameIndex = %d, gopQueueBuffers.size() = %d, totalCacheSize = %d}", new Object[]{Integer.valueOf(this.gopFrameIndex), Integer.valueOf(this.gopQueueBuffers.size()), Long.valueOf(this.totalCacheSize)});
        }

        ByteBuffer popBuffer(boolean r9, int r10) {
            if (r9 == false) goto L4;
            int r0 = 0;
        L5:
            this.gopFrameIndex = r0;
            int r1 = this.gopQueueBuffers.size();
            int r2 = this.gopFrameIndex;
            if (r1 >= (r2 + 1)) goto L17;
            ByteBufferElement r11 = new ByteBufferElement(r10);
            this.totalCacheSize += (long) r10;
            this.gopQueueBuffers.add(r11);
            r11.clear();
            TLog.debug(this, "popBuffer : new element " + this.gopFrameIndex + " totalCacheSize = " + this.totalCacheSize);
            return r11.byteBuffer;
        L17:
            ByteBufferElement r3 = this.gopQueueBuffers.get(r2);     // Catch: Exception -> L14
            int r4 = r3.upgradeByteBufferSize(r10);     // Catch: Exception -> L14
            if (r4 <= 0) goto L12;
            this.totalCacheSize += (long) r4;     // Catch: Exception -> L14
            TLog.debug(this, "popBuffer : upgradeByteBufferSize " + this.gopFrameIndex + " upgradeSize = " + r4 + " totalCacheSize = " + this.totalCacheSize);     // Catch: Exception -> L14
        L12:
            r3.clear();     // Catch: Exception -> L14
            return r3.byteBuffer;
        L14:
            e = move-exception;
            TLog.error(this, "popBuffer : isKeyFrame = " + r9 + " size = " + r9 + " err:" + e.getMessage());
            return ByteBuffer.allocateDirect(r10);
        L4:
            r0 = this.gopFrameIndex + 1;
            goto L5
        }
    }

    public interface VideoGopFilterCallback {
        boolean onDecoderBuffer(ByteBuffer r1, long r2, long r4, boolean r6, byte[] r7);
    }

    VideoGopFilter(VideoGopFilterCallback r2) {
        this.mCacheGopSamples = new ArrayList();
        this.mVideoGopFilterCallback = r2;
        this.mGopQueueBufferManager = new GopQueueBufferManager(null);
    }

    public boolean fastDecodeTo(long r14) {
        TLog.info(this, String.format(Locale.ENGLISH, "fastDecodeTo : start dts = %d", new Object[]{Long.valueOf(r14)}));
        int r0 = 0;
        boolean r2 = true;
    L4:
        if (r0 >= this.mCacheGopSamples.size()) goto L14;
        CacheGopSample r3 = this.mCacheGopSamples.get(r0);
        long r5 = r3.dts;
        if (r5 >= r14) goto L7;
        if (this.mVideoGopFilterCallback == null) goto L13;
        TLog.info(this, String.format(Locale.ENGLISH, "fastDecodeTo : fast decode sample: dts = %d pts = %d %s", new Object[]{Long.valueOf(r5), Long.valueOf(r3.pts), Boolean.valueOf(r3.isKeyframe)}));
        r2 = this.mVideoGopFilterCallback.onDecoderBuffer(r3.data, r3.dts, r3.pts, r3.isKeyframe, r3.spsPps);
        if (r2 == false) goto L14;
    L13:
        r0 = r0 + 1;
        goto L4
    L7:
        TLog.info(this, String.format(Locale.ENGLISH, "fastDecodeTo : fast decode sample: %d >= %d", new Object[]{Long.valueOf(r5), Long.valueOf(r14)}));
    L14:
        TLog.info(this, String.format(Locale.ENGLISH, "fastDecodeTo : end ret = %s", new Object[]{Boolean.valueOf(r2)}));
        return r2;
    }

    public void flush() {
        TLog.info(this, "flush gopCacheBuffers = " + this.mCacheGopSamples.size() + " mGopQueueBufferManager = " + this.mGopQueueBufferManager.info());
        this.mCacheGopSamples.clear();
        this.mGopQueueBufferManager.clear();
    }

    public void pushSample(MediaSample r6) {
        if (r6.keyFrame == false) goto L5;
        this.mCacheGopSamples.clear();
    L5:
        ByteBuffer r0 = r6.info.data;
        CacheGopSample r1 = new CacheGopSample();
        boolean r2 = r6.keyFrame;
        r1.isKeyframe = r2;
        r1.dts = r6.dts;
        r1.pts = r6.pts;
        ByteBuffer r3 = this.mGopQueueBufferManager.popBuffer(r2, r0.remaining());
        int r4 = r0.mark().limit();
        r3.put(r0);
        r0.reset().limit(r4);
        r3.flip();
        r1.data = r3;
        byte[] r7 = r6.avFrame.spsPps;
        if (r7 == null) goto L8;
        byte[] r5 = new byte[r7.length];
        r1.spsPps = r5;
        System.arraycopy(r7, 0, r5, 0, r5.length);
    L8:
        this.mCacheGopSamples.add(r1);
    }
}
