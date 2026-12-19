package com.ycloud.svplayer.surface;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.view.Surface;
import com.ycloud.mediacodec.compat.MediaCodecBufferCompatWrapper;
import com.ycloud.svplayer.MediaExtractor;
import com.ycloud.toolbox.gles.utils.h;
import com.ycloud.toolbox.log.c;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(16)
public class MediacodecVideoDecoderForTransition {
    private static final String TAG = "MediacodecVideoDecoderForTransition";
    MediaCodec.BufferInfo mBufferInfo;
    MediaCodecBufferCompatWrapper mBufferWrapper;
    private long mCurrentPtsUs;
    private h mExtSurfaceTexture;
    private boolean mIsDecoderEOS;
    private boolean mIsExtractorEOS;
    private Surface mSurface;
    private SurfaceTexture mSurfaceTexture;
    private MediaCodec mVideoDecoder;
    private MediaExtractor mVideoExtractor;
    private String mVideoPath;
    private int mVideoTrackIndex;

    static {
    }

    public MediacodecVideoDecoderForTransition(String r5) throws IOException {
        this.mCurrentPtsUs = -1;
        this.mVideoPath = r5;
        MediaExtractor r0 = new MediaExtractor(0);
        this.mVideoExtractor = r0;
        r0.setDataSource(r5);
        int r6 = getTrackIndex(this.mVideoExtractor, "video/");
        this.mVideoTrackIndex = r6;
        this.mVideoExtractor.selectTrack(r6);
        this.mExtSurfaceTexture = new h(true);
        this.mSurfaceTexture = new SurfaceTexture(this.mExtSurfaceTexture.f());
        this.mSurface = new Surface(this.mSurfaceTexture);
        MediaFormat r7 = this.mVideoExtractor.getTrackFormat(this.mVideoTrackIndex);
        MediaCodec r1 = MediaCodec.createDecoderByType(r7.getString("mime"));
        this.mVideoDecoder = r1;
        r1.configure(r7, this.mSurface, null, 0);
        this.mVideoDecoder.start();
        this.mBufferWrapper = new MediaCodecBufferCompatWrapper(this.mVideoDecoder);
        this.mBufferInfo = new MediaCodec.BufferInfo();
        decodeFrame();
    }

    private void drainExtractor(long r10) {
    L2:
        int r0 = this.mVideoExtractor.getSampleTrackIndex();
        if (r0 >= 0) goto L5;
    L7:
        int r3 = this.mVideoDecoder.dequeueInputBuffer(r10);
        if (r3 < 0) goto L25;
        if (r0 < 0) goto L12;
        int r5 = this.mVideoExtractor.readSampleData(this.mBufferWrapper.getInputBuffer(r3), 0);
        if ((this.mVideoExtractor.getSampleFlags() & 1) == 0) goto L16;
        int r8 = 1;
    L17:
        this.mVideoDecoder.queueInputBuffer(r3, 0, r5, this.mVideoExtractor.getSampleTime(), r8);
        this.mVideoExtractor.advance();
    L19:
        if (this.mIsExtractorEOS == false) goto L2;
        return;
    L16:
        r8 = 0;
        goto L17
    L12:
        this.mVideoDecoder.queueInputBuffer(r3, 0, 0, 0, 4);
        this.mIsExtractorEOS = true;
        return;
    L25:
        return;
    L5:
        if (r0 == this.mVideoTrackIndex) goto L7;
        goto L7
    }

    private int getTrackIndex(MediaExtractor r6, String r7) {
        int r0 = r6.getTrackCount();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        MediaFormat r2 = r6.getTrackFormat(r1);
        c.l(TAG, r2.toString());
        if (r2.getString("mime").startsWith(r7) == true) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return r1;
    L8:
        return -1;
    }

    public long decodeFrame() {
        int r0 = -1;
    L3:
        if (r0 >= 0) goto L21;
        r0 = this.mVideoDecoder.dequeueOutputBuffer(this.mBufferInfo, 0);
        if (r0 <= 0) goto L16;
        MediaCodec.BufferInfo r1 = this.mBufferInfo;
        boolean r5 = false;
        if ((r1.flags & 4) == 0) goto L10;
        this.mIsDecoderEOS = true;
        r1.size = 0;
    L10:
        if (r1.size <= 0) goto L12;
        r5 = true;
    L12:
        this.mVideoDecoder.releaseOutputBuffer(r0, r5);
        if (r5 == false) goto L19;
        this.mSurfaceTexture.updateTexImage();
        this.mCurrentPtsUs = this.mBufferInfo.presentationTimeUs;
    L19:
        drainExtractor(0);
        goto L3
    L16:
        if (r0 != (-3)) goto L19;
        this.mBufferWrapper = new MediaCodecBufferCompatWrapper(this.mVideoDecoder);
        goto L19
    L21:
        return this.mCurrentPtsUs;
    }

    public long getCurrentTimeUs() {
        return this.mCurrentPtsUs;
    }

    public int getTextureId() {
        return this.mExtSurfaceTexture.f();
    }

    public void getTransformMatrix(float[] r2) {
        this.mSurfaceTexture.getTransformMatrix(r2);
    }

    public boolean isDecoderEOS() {
        return this.mIsDecoderEOS;
    }

    public void release() {
        h r0 = this.mExtSurfaceTexture;
        if (r0 == null) goto L5;
        r0.d();
        this.mExtSurfaceTexture = null;
    L5:
        MediaExtractor r1 = this.mVideoExtractor;
        if (r1 == null) goto L8;
        r1.release();
        this.mVideoExtractor = null;
    L8:
        MediaCodec r2 = this.mVideoDecoder;
        if (r2 == null) goto L11;
        r2.stop();
        this.mVideoDecoder.release();
        this.mVideoDecoder = null;
    L11:
        SurfaceTexture r3 = this.mSurfaceTexture;
        if (r3 == null) goto L14;
        r3.release();
        this.mSurfaceTexture = null;
    L14:
        Surface r4 = this.mSurface;
        if (r4 == null) goto L17;
        r4.release();
        this.mSurface = null;
    L17:
        this.mBufferWrapper = null;
    }

    public void resetPosition() throws IOException {
        this.mIsExtractorEOS = false;
        this.mIsDecoderEOS = false;
        this.mCurrentPtsUs = -1;
        this.mVideoDecoder.flush();
        this.mVideoExtractor.seekTo(0, 0);
        decodeFrame();
    }

    public boolean seekTo(long r8) throws IOException {
        long r2 = r8 / 1000;
        this.mVideoDecoder.flush();
        this.mVideoExtractor.seekTo(r8, 0);
        long r9 = decodeFrame() / 1000;
        int r4 = 0;
    L4:
        if (r9 >= r2) goto L9;
        if (r4 != 0) goto L7;
        c.l(TAG, "skipping frames...");
    L7:
        r4 = r4 + 1;
        r9 = decodeFrame() / 1000;
        if (this.mIsDecoderEOS == false) goto L4;
    L9:
        String r0 = TAG;
        c.l(r0, "seeking finished, skipped " + r4 + " frames");
        if (r9 != r2) goto L12;
        c.l(r0, "exact seek match!");
    L12:
        if (r9 < r2) goto L18;
        return true;
    L18:
        return false;
    }
}
