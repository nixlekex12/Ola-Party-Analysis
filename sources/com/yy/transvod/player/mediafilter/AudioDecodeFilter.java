package com.yy.transvod.player.mediafilter;

import android.media.MediaFormat;
import com.yy.transvod.player.core.IVodMessageHandler;
import com.yy.transvod.player.core.QualityMonitor;
import com.yy.transvod.player.log.TLog;
import com.yy.transvod.player.mediacodec.MediaSample;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes10.dex */
public class AudioDecodeFilter extends MediaFilter {
    MediaFilter mAudioDecoder;
    AudioHwDecodeFilter mAudioHwDecodeFilter;
    AudioSwDecodeFilter mAudioSwDecodeFilter;
    private long mCurrentStreamId;
    QualityMonitor mQualityMonitor;
    boolean mUseHWDecoder;

    public AudioDecodeFilter(QualityMonitor r3) {
        this.mCurrentStreamId = -1;
        this.mQualityMonitor = r3;
        this.mAudioSwDecodeFilter = new AudioSwDecodeFilter(r3);
        this.mAudioHwDecodeFilter = new AudioHwDecodeFilter(r3);
    }

    private void createAudioDecoder() {
        if (this.mUseHWDecoder == false) goto L5;
        MediaFilter r0 = this.mAudioHwDecodeFilter;
    L6:
        this.mAudioDecoder = r0;
        this.mAudioDecoder.setMediaSource(this.mMediaSource);
        WeakReference<IVodMessageHandler> r1 = this.mMessageHander;
        if (r1 == null) goto L9;
        this.mAudioDecoder.setMessageHandler(r1.get());
    L9:
        this.mAudioDecoder.setTrackId(this.mTrackId);
        this.mAudioDecoder.setController(this.mController);
        this.mAudioDecoder.connect(this.mDownStream);
        this.mAudioDecoder.setup();
        return;
    L5:
        r0 = this.mAudioSwDecodeFilter;
        goto L6
    }

    @Override // com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void processMediaSample(MediaSample r7) {
        if (r7.avFrame.streamId == this.mCurrentStreamId) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        TLog.info(this, "processMediaSample : audio streamId = " + r7.avFrame.streamId + " mCurrentStreamId = " + this.mCurrentStreamId);
        this.mCurrentStreamId = r7.avFrame.streamId;
        MediaFormat r1 = createAudioMediaFormat(r7);
        createAudioDecoder();
        this.mAudioDecoder.config("setFormat", r1, r7.avFrame.playTaskID, true);
    L8:
        this.mAudioDecoder.processMediaSample(r7);
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void release() {
        this.mAudioDecoder = null;
        AudioHwDecodeFilter r1 = this.mAudioHwDecodeFilter;
        if (r1 == null) goto L5;
        r1.release();
        this.mAudioHwDecodeFilter = null;
    L5:
        AudioSwDecodeFilter r2 = this.mAudioSwDecodeFilter;
        if (r2 == null) goto L9;
        r2.release();
        this.mAudioSwDecodeFilter = null;
        return;
    }

    @Override // com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void setFilterEnable(boolean r2) {
        if (this.mAudioSwDecodeFilter.isFilterEnabled() == true) goto L6;
        this.mAudioSwDecodeFilter.setFilterEnable(r2);
    L6:
        if (this.mAudioHwDecodeFilter.isFilterEnabled() == true) goto L9;
        this.mAudioHwDecodeFilter.setFilterEnable(r2);
        return;
    }

    @Override // com.yy.transvod.player.mediafilter.IMediaFilter
    public void setup() {
    }

    @Override // com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void stop() {
        MediaFilter r0 = this.mAudioDecoder;
        if (r0 == null) goto L5;
        r0.stop();
    L5:
        this.mCurrentStreamId = -1;
    }

    public void useHwDecoder(boolean r1) {
        this.mUseHWDecoder = r1;
    }
}
