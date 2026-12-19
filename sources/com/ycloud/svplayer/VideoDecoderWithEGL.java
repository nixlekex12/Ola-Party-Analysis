package com.ycloud.svplayer;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Point;
import android.graphics.RectF;
import android.media.MediaFormat;
import android.util.Log;
import com.ycloud.api.config.h;
import com.ycloud.common.d;
import com.ycloud.gpuimagefilter.utils.b;
import com.ycloud.mediaprocess.k;
import com.ycloud.svplayer.surface.IPlayerGLManager;
import com.ycloud.svplayer.surface.InputSurface;
import com.ycloud.svplayer.surface.PlayerGLManager;
import com.ycloud.toolbox.log.c;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(16)
class VideoDecoderWithEGL extends MediaDecoder implements IVideoDecoder, MediaCodecWrapperCompositor.TextureSwitchListener {
    private IPlayerGLManager mPlayerGLManager;
    private boolean mShouldWaitFrameAvailable;
    private PlayerGLManager.SurfaceWrapper mSurfaceWrapper;

    VideoDecoderWithEGL(MediaExtractor r2, int r3, IPlayerGLManager r4) throws IOException {
        super(r2, r3, MediaDecoder.CodecType.VIDEO);
        this.mPlayerGLManager = r4;
        this.mSurfaceWrapper = r4.getInputSurface();
        reinitCodec();
    }

    @Override // com.ycloud.svplayer.MediaDecoder
    protected void awaitNewImage() {
        if (this.mShouldWaitFrameAvailable == false) goto L8;
        PlayerGLManager.SurfaceWrapper r0 = this.mSurfaceWrapper;
        if (r0 == null) goto L9;
        r0.awaitNewImage();
        return;
    L9:
        return;
    }

    @Override // com.ycloud.svplayer.MediaDecoder
    protected void configureCodec(ICodec r8, MediaFormat r9) {
        c.l(MediaDecoder.TAG, "configureCodec:" + r9.toString());
        d.d().e();
        if (h.L == true) goto L5;
    L8:
        int r0 = getVideoWidth();
        int r3 = getVideoHeight();
        int r4 = getVideoRotation();
        if (r4 != 90) goto L11;
    L12:
        r3 = r0;
        r0 = r3;
    L13:
        this.mSurfaceWrapper.mSurfaceTexture.setDefaultBufferSize(r0, r3);
        if ((getCodec() instanceof FfmpegCodecWrapper) == false) goto L16;
        this.mSurfaceWrapper.setRotateAngle(r4);
    L16:
        r8.configure(r9, this.mSurfaceWrapper.mSurface, null, 0);
        return;
    L11:
        if (r4 != 270) goto L13;
    L5:
        if ((r8 instanceof MediaCodecWrapperCompositor) == false) goto L8;
        MediaCodecWrapperCompositor r10 = (MediaCodecWrapperCompositor) r8;
        r10.configure(r9, ((PlayerGLManager) this.mPlayerGLManager).inputSurface1(), null, 0);
        r10.setTextureSwitchListener(this);
    }

    @Override // com.ycloud.svplayer.IVideoDecoder
    public void decodeFrame() {
        decodeFrame(false, true);
    }

    @Override // com.ycloud.svplayer.IVideoDecoder
    public long getCurrentTimeUs() {
        return this.mCurrentFrameInfo.presentationTimeUs;
    }

    @Override // com.ycloud.svplayer.IVideoDecoder
    public int getVideoHeight() {
        MediaFormat r0 = getFormat();
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getInteger("height");
    }

    @Override // com.ycloud.svplayer.IVideoDecoder
    public int getVideoRotation() {
        MediaFormat r2 = getFormat();     // Catch: Exception -> L9
        if (r2 != null) goto L6;
        return 0;
    L6:
        if (r2.containsKey("rotation-degrees") == false) goto L14;
        return r2.getInteger("rotation-degrees");
    L14:
        return 0;
    L9:
        c.e(MediaDecoder.TAG, "get rotation-degrees fail");
        return 0;
    }

    @Override // com.ycloud.svplayer.IVideoDecoder
    public int getVideoWidth() {
        MediaFormat r0 = getFormat();
        if (r0 != null) goto L7;
        return 0;
    L7:
        return (int) (r0.getInteger("height") * r0.getFloat("mpx-dar"));
    }

    @Override // com.ycloud.svplayer.MediaDecoder
    public boolean needSeekCorrect() {
        d.d().e();
        if (h.L == true) goto L5;
        return false;
    L5:
        ICodec r0 = this.mCodec;
        if ((r0 instanceof MediaCodecWrapperCompositor) == true) goto L8;
        return false;
    L8:
        return ((MediaCodecWrapperCompositor) r0).isCodecSwitching();
    }

    @Override // com.ycloud.svplayer.MediaCodecWrapperCompositor.TextureSwitchListener
    public void onTextureSwitched(InputSurface r3) {
        IPlayerGLManager r0 = this.mPlayerGLManager;
        if ((r0 instanceof PlayerGLManager) == false) goto L6;
        ((PlayerGLManager) r0).updateInputSurface(r3);
        return;
    }

    @Override // com.ycloud.svplayer.MediaDecoder
    protected void onVideoChanged(long r8, int r10, int r11) {
        super.onVideoChanged(r8, r10, r11);
        if (r11 < 0) goto L33;
        MediaExtractor r12 = this.mExtractor;
        if ((r12 instanceof MediaExtractorCompositor) == true) goto L7;
        return;
    L7:
        if (this.mPlayerGLManager != null) goto L9;
        return;
    L9:
        if (((MediaExtractorCompositor) r12).getLastKey() != null) goto L11;
        boolean r5 = true;
    L12:
        if (r5 == false) goto L14;
        r8 = 0;
    L14:
        long r3 = r8;
        int r9 = b.d(((MediaExtractorCompositor) this.mExtractor).getTimeRanges(), r3);
        if (r11 <= 0) goto L17;
        r9 = r9 + 1;
    L17:
        RectF r2 = ((MediaExtractorCompositor) this.mExtractor).getClipRect(r9);
        String r13 = MediaDecoder.TAG;
        c.l(r13, "VideoDecoderWithEGL onVideoChanged index " + r9 + " clipRect " + r2 + " csdType " + r11);
        if (r2 == null) goto L36;
        if (r5 == true) goto L22;
        if (r11 != 0) goto L22;
        return;
    L22:
        c.l(r13, "VideoDecoderWithEGL onVideoChanged clipRect left " + r2.left + " top " + r2.top + " right " + r2.right + " bottom " + r2.bottom + " timeStamp " + r3 + " currentKey " + ((MediaExtractorCompositor) this.mExtractor).getCurrentKey());
        Point r14 = ((MediaExtractorCompositor) this.mExtractor).getClipSize();
        if (r14 != null) goto L31;
        MediaFormat r15 = (MediaFormat) ((MediaExtractorCompositor) this.mExtractor).getFormats().toArray()[0];
        if (r15 == null) goto L31;
        if (r15.containsKey("width") == false) goto L31;
        if (r15.containsKey("height") == false) goto L31;
        r14 = new Point(r15.getInteger("width"), r15.getInteger("height"));
    L31:
        ((PlayerGLManager) this.mPlayerGLManager).updateClipRect(r2, r3, r5, r14);
        return;
    L36:
        return;
    L11:
        r5 = false;
        goto L12
    }

    public void processImages(String r4, int r5) {
        if (this.mPlayerGLManager == null) goto L5;
        c.l(MediaDecoder.TAG, "processImages imageBasePath=" + r4 + " imageRate=" + r5);
        this.mPlayerGLManager.processImages(r4, r5);
        return;
    L5:
        c.l(MediaDecoder.TAG, "processImages mPlayerGLManager is null");
    }

    @Override // com.ycloud.svplayer.MediaDecoder, com.ycloud.svplayer.IVideoDecoder
    public void release() {
        ICodec r0 = this.mCodec;
        if (r0 != null) goto L5;
    L7:
        super.release();
        IPlayerGLManager r1 = this.mPlayerGLManager;
        if (r1 == null) goto L10;
        r1.returnSurface(this.mSurfaceWrapper.mSurfaceIndex);
    L10:
        this.mPlayerGLManager = null;
        this.mSurfaceWrapper = null;
        return;
    L5:
        if ((r0 instanceof MediaCodecWrapperCompositor) == false) goto L7;
        ((MediaCodecWrapperCompositor) r0).setTextureSwitchListener(null);
        goto L7
    }

    public void releaseFrame(FrameInfo r2, boolean r3) {
        getCodec().releaseOutputBuffer(r2.bufferIndex, r3);
    }

    @Override // com.ycloud.svplayer.MediaDecoder
    @SuppressLint({"NewApi"})
    public void renderFrame(FrameInfo r4) {
        releaseFrame(r4, true);
        this.mPlayerGLManager.renderFrame(r4, this.mSurfaceWrapper.mSurfaceIndex, false);
        releaseFrameInfo(r4);
    }

    @Override // com.ycloud.svplayer.MediaDecoder
    protected FrameInfo seekTo(MediaPlayer.SeekMode r19, long r20, MediaExtractor r22, ICodec r23) throws IOException {
        long r2 = r20;
        long r7 = r2 / 1000;
        FrameInfo r0 = super.seekTo(r19, r20, r22, r23);
        if (r0 != null) goto L7;
        return null;
    L7:
        if (r19 != MediaPlayer.SeekMode.FAST_TO_CLOSEST_SYNC) goto L9;
    L41:
        c.l(MediaDecoder.TAG, "fast seek to " + r2 + " arrived at " + r0.presentationTimeUs);
    L42:
        long r10 = -1;
    L44:
        if (r10 != r7) goto L46;
        c.l(MediaDecoder.TAG, "exact seek match!");
    L46:
        r0.needDrawImage = true;
        return r0;
    L9:
        if (r19 == MediaPlayer.SeekMode.FAST_TO_PREVIOUS_SYNC) goto L41;
        if (r19 == MediaPlayer.SeekMode.FAST_TO_NEXT_SYNC) goto L41;
        if (r19 != MediaPlayer.SeekMode.PRECISE) goto L16;
    L17:
        long r15 = r0.presentationTimeUs / 1000;
        int r12 = 0;
        long r13 = r7;
        long r8 = -1;
    L19:
        if (r15 >= r13) goto L34;
        if (r12 != 0) goto L22;
        c.l(MediaDecoder.TAG, "skipping frames...");
    L22:
        r12 = r12 + 1;
        if (isOutputEos() == false) goto L26;
        r2 = r0.presentationTimeUs;
        r13 = r2 / 1000;
    L26:
        if (r0.endOfStream == true) goto L27;
        r8 = r0.presentationTimeUs;
        releaseFrame(r0, false);
        FrameInfo r16 = decodeFrame(true, true);
        r0 = r16;
        r15 = r16.presentationTimeUs / 1000;
        goto L19
    L27:
        c.l(MediaDecoder.TAG, "end of stream reached, seeking to last frame");
        releaseFrame(r0, false);
        if (r8 == (-1)) goto L31;
    L29:
        r2 = r8;
    L31:
        return seekTo(r19, r2, r22, r23);
    L34:
        String r3 = MediaDecoder.TAG;
        c.l(r3, "frame new position:         " + r0.presentationTimeUs);
        c.l(r3, "seeking finished, skipped " + r12 + " frames");
        if (r19 != MediaPlayer.SeekMode.EXACT) goto L40;
        if (r15 <= r13) goto L40;
        if (r12 != 0) goto L39;
        Log.w(r3, "this should never happen");
        goto L40
    L39:
        c.l(r3, "exact seek: repeat seek for previous frame at " + r8);
        releaseFrame(r0, false);
    L40:
        r7 = r13;
        r10 = r15;
        goto L44
    L16:
        if (r19 != MediaPlayer.SeekMode.EXACT) goto L42;
        goto L17
    }

    public void setVideoFilter(k r2) {
        IPlayerGLManager r0 = this.mPlayerGLManager;
        if (r0 == null) goto L6;
        r0.setVideoFilter(r2);
        return;
    }
}
