package com.ycloud.svplayer;

import android.media.MediaFormat;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
class AudioDecoder extends MediaDecoder {
    private AudioPlayback mAudioPlayback;

    AudioDecoder(MediaExtractor r2, int r3, AudioPlayback r4) throws IOException {
        super(r2, r3, MediaDecoder.CodecType.AUDIO);
        this.mAudioPlayback = r4;
        reinitCodec();
    }

    @Override // com.ycloud.svplayer.MediaDecoder
    protected void configureCodec(ICodec r1, MediaFormat r2) {
        super.configureCodec(r1, r2);
        this.mAudioPlayback.init(r2);
    }

    @Override // com.ycloud.svplayer.MediaDecoder
    public boolean needSeekCorrect() {
        return false;
    }

    @Override // com.ycloud.svplayer.MediaDecoder
    protected void onOutputFormatChanged(MediaFormat r2) {
        this.mAudioPlayback.init(r2);
    }

    @Override // com.ycloud.svplayer.MediaDecoder
    public void renderFrame(FrameInfo r5) {
        this.mAudioPlayback.write(r5.data, r5.presentationTimeUs);
        releaseFrame(r5);
    }

    @Override // com.ycloud.svplayer.MediaDecoder
    protected boolean shouldDecodeAnotherFrame() {
        if (this.mAudioPlayback.getQueueBufferTimeUs() >= 200000) goto L5;
        return true;
    L5:
        return false;
    }
}
