package com.ycloud.svplayer;

import com.ycloud.api.config.h;
import com.ycloud.common.d;
import com.ycloud.toolbox.log.c;
import com.ycloud.toolbox.transition.a;
import com.ycloud.toolbox.transition.b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class Decoders {
    private static final String TAG = "Decoders";
    private AudioDecoder mAudioDecoder;
    private long mAudioMinPTS;
    private List<MediaDecoder> mDecoders;
    private MediaDecoder mVideoDecoder;
    private MediaDecoder mVideoDecoderForTransition;
    private long mVideoMinPTS;

    static {
    }

    Decoders() {
        this.mDecoders = new ArrayList();
    }

    public void addDecoder(MediaDecoder r2) {
        this.mDecoders.add(r2);
        if ((r2 instanceof IVideoDecoder) == false) goto L6;
        this.mVideoDecoder = r2;
        return;
    L6:
        if ((r2 instanceof AudioDecoder) == false) goto L10;
        this.mAudioDecoder = (AudioDecoder) r2;
        return;
    }

    public void addVideoDecoderForTransition(MediaDecoder r1) {
        this.mVideoDecoderForTransition = r1;
    }

    public void decodeAudioFrame() {
        if (this.mAudioDecoder == null) goto L10;
    L4:
        FrameInfo r0 = this.mAudioDecoder.dequeueDecodedFrame();
        if (r0 == null) goto L8;
        this.mAudioDecoder.renderFrame(r0);
    L8:
        if (this.mAudioDecoder.queueSampleToCodec(false) == true) goto L8;
        return;
    }

    public FrameInfo decodeFrame(boolean r10) {
        boolean r1 = false;
        int r2 = 0;
    L4:
        if (r1 == true) goto L33;
        Iterator<MediaDecoder> r3 = this.mDecoders.iterator();
        FrameInfo r4 = null;
        int r5 = 0;
    L7:
        if (r3.hasNext() == false) goto L21;
        MediaDecoder r6 = r3.next();
    L9:
        FrameInfo r7 = r6.dequeueDecodedFrame();
        if (r7 == null) goto L16;
        if (r6 == this.mVideoDecoder) goto L13;
        r6.renderFrame(r7);
        goto L9
    L13:
        r4 = r7;
    L16:
        if (r6.queueSampleToCodec(false) == true) goto L16;
        if (r6.isOutputEos() == false) goto L7;
        r5 = r5 + 1;
        goto L7
    L21:
        if (r4 != null) goto L32;
        if (r2 > 100) goto L32;
        r2 = r2 + 1;
        if (r10 == false) goto L27;
        if (r5 == this.mDecoders.size()) goto L30;
        r1 = false;
        goto L4
    L30:
        r1 = true;
        goto L4
    L27:
        return null;
    L32:
        return r4;
    L33:
        c.l(TAG, "EOS NULL");
        return null;
    }

    public void dismissFrames() {
        Iterator<MediaDecoder> r0 = this.mDecoders.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().dismissFrame();
        goto L4
    }

    public AudioDecoder getAudioDecoder() {
        return this.mAudioDecoder;
    }

    public long getCurrentDecodingPTS() {
        Iterator<MediaDecoder> r0 = this.mDecoders.iterator();
        long r1 = Long.MAX_VALUE;
    L4:
        if (r0.hasNext() == false) goto L10;
        long r3 = r0.next().getCurrentDecodingPTS();
        if (r3 == Long.MIN_VALUE) goto L4;
        if (r1 <= r3) goto L4;
        r1 = r3;
        goto L4
    L10:
        return r1;
    }

    public long getCurrentVideoDecodingPTS() {
        Iterator<MediaDecoder> r0 = this.mDecoders.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        MediaDecoder r1 = r0.next();
        long r2 = r1.getCurrentDecodingPTS();
        if ((r1 instanceof VideoDecoderWithEGL) == false) goto L4;
        return r2;
    L8:
        return 0;
    }

    public List<MediaDecoder> getDecoders() {
        return this.mDecoders;
    }

    public MediaDecoder getVideoDecoder() {
        return this.mVideoDecoder;
    }

    public MediaDecoder getVideoDecoderForTransition() {
        return this.mVideoDecoderForTransition;
    }

    public boolean isEOS() {
        Iterator<MediaDecoder> r0 = this.mDecoders.iterator();
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L9;
        if (r0.next().isOutputEos() == false) goto L4;
        r2 = r2 + 1;
        goto L4
    L9:
        if (r2 != this.mDecoders.size()) goto L17;
        return true;
    L17:
        return false;
    }

    public boolean needSeekCorrect() {
        d.d().e();
        if (h.L == true) goto L5;
        return false;
    L5:
        Iterator<MediaDecoder> r0 = this.mDecoders.iterator();
    L7:
        if (r0.hasNext() == false) goto L12;
        MediaDecoder r2 = r0.next();
        r2.getCurrentDecodingPTS();
        if ((r2 instanceof VideoDecoderWithEGL) == false) goto L7;
        return ((VideoDecoderWithEGL) r2).needSeekCorrect();
    L12:
        return false;
    }

    public void reinitCodec(MediaPlayer.VideoPlayInfo r5) {
        Iterator<MediaDecoder> r0 = this.mDecoders.iterator();
    L4:
        if (r0.hasNext() == false) goto L12;
        MediaDecoder r1 = r0.next();
        if ((r1 instanceof AudioDecoder) == true) goto L7;
        if ((r1 instanceof IVideoDecoder) == false) goto L4;
        MediaExtractor r2 = r5.mVideoExtractor;
        int r3 = r5.mVideoTrackIndex;
    L8:
        r1.reinitCodec(r2, r3);
        goto L4
    L7:
        r2 = r5.mAudioExtractor;
        r3 = r5.mAudioTrackIndex;
        goto L8
    }

    public void release() {
        c.l(TAG, "Decoders.release begin!");
        Iterator<MediaDecoder> r0 = this.mDecoders.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        r0.next().release();     // Catch: Exception -> L8
    L8:
        e = move-exception;
        c.e(TAG, "[exception] release failed" + e.toString());
        goto L4
    L10:
        this.mDecoders.clear();
        this.mDecoders = null;
        this.mVideoDecoder = null;
        this.mAudioDecoder = null;
        MediaDecoder r1 = this.mVideoDecoderForTransition;
        if (r1 != null) goto L18;
    L16:
        c.l(TAG, "Decoders.release done!!");
        return;
    L18:
        r1.release();     // Catch: Exception -> L14
        this.mVideoDecoderForTransition = null;     // Catch: Exception -> L14
    L14:
        e = move-exception;
        c.e(TAG, "[exception]mVideoDecoderForTransition release failed" + e.toString());
        goto L16
    }

    public void releaseVideoDecoderForTransition() {
        MediaDecoder r0 = this.mVideoDecoderForTransition;
        if (r0 == null) goto L6;
        r0.release();
        this.mVideoDecoderForTransition = null;
        return;
    }

    public void renderFrames() {
        MediaDecoder r0 = this.mVideoDecoderForTransition;
        if (r0 == null) goto L5;
        r0.renderFrame();
    L5:
        Iterator<MediaDecoder> r1 = this.mDecoders.iterator();
    L7:
        if (r1.hasNext() == false) goto L9;
        r1.next().renderFrame();
        goto L7
    }

    public void renderVideoFrame(FrameInfo r8, List<com.ycloud.api.common.h> r9) {
        if (r9 != null) goto L5;
    L12:
        r8.needDrawImage = true;
        r8.drawWithTwoSurface = false;
    L13:
        this.mVideoDecoder.renderFrame(r8);
        return;
    L5:
        if (this.mVideoDecoderForTransition == null) goto L12;
        a r10 = b.c(r8.unityPtsUs, r9);
        if (r10.c == (-1)) goto L12;
    L9:
        if (this.mVideoDecoderForTransition.getCurrentDecodingPTS() >= r10.c) goto L11;
        this.mVideoDecoderForTransition.decodeFrame(false, true);
        this.mVideoDecoderForTransition.renderFrame();
        goto L9
    L11:
        r8.needDrawImage = true;
        r8.drawWithTwoSurface = true;
        goto L13
    }

    public FrameInfo seekTo(MediaPlayer.SeekMode r6, long r7) throws IOException {
        Iterator<MediaDecoder> r0 = this.mDecoders.iterator();
        FrameInfo r1 = null;
    L4:
        if (r0.hasNext() == false) goto L15;
        MediaDecoder r2 = r0.next();
        if ((r2 instanceof AudioDecoder) == true) goto L7;
        if ((r2 instanceof IVideoDecoder) == true) goto L11;
        r2.seekTo(r6, r7);
        goto L4
    L11:
        if (r7 == 0) goto L13;
        r7 = r7 + this.mVideoMinPTS;
    L13:
        r1 = r2.seekTo(r6, r7);
        goto L4
    L7:
        r2.seekTo(r6, this.mAudioMinPTS + r7);
        goto L4
    L15:
        return r1;
    }

    public void setCurrentVideoDecodingPTS(long r4) {
        Iterator<MediaDecoder> r0 = this.mDecoders.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        MediaDecoder r1 = r0.next();
        r1.getCurrentDecodingPTS();
        if ((r1 instanceof VideoDecoderWithEGL) == false) goto L4;
        r1.setCurrentDecodingPTS(r4);
        goto L4
    }

    public void setEnableRotate(boolean r2) {
        MediaDecoder r0 = this.mVideoDecoder;
        if (r0 == null) goto L6;
        r0.setEnableRotate(r2);
        return;
    }

    public void setMinPts(long r1, long r3) {
        this.mAudioMinPTS = r1;
        this.mVideoMinPTS = r3;
    }

    public void swapVideoDecoder(MediaPlayer.VideoPlayInfo r4) {
        MediaDecoder r0 = this.mVideoDecoderForTransition;
        if (r0 == null) goto L9;
        this.mDecoders.remove(this.mVideoDecoder);
        this.mVideoDecoderForTransition = this.mVideoDecoder;
        this.mVideoDecoder = r0;
        this.mDecoders.add(r0);
        if (r4 == null) goto L7;
        this.mVideoDecoderForTransition.reinitCodec(r4.mVideoExtractor, r4.mVideoTrackIndex);
        return;
    L7:
        this.mVideoDecoderForTransition.release();
        this.mVideoDecoderForTransition = null;
        return;
    }
}
