package com.ycloud.mediafilters;

import com.ycloud.api.common.SampleType;
import com.ycloud.audio.AudioPlaybackRateProcessor;
import com.ycloud.toolbox.log.c;
import com.ycloud.ymrmodel.YYMediaSample;

/* JADX INFO: loaded from: classes4.dex */
public class AudioSpeedFilter extends AbstractYYMediaFilter {
    private AudioFilterContext mAudioFilterContext;
    private AudioPlaybackRateProcessor mAudioPlaybackRateProcessor;

    public AudioSpeedFilter(AudioFilterContext r1) {
        this.mAudioFilterContext = r1;
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter
    public void deInit() {
        AudioPlaybackRateProcessor r0 = this.mAudioPlaybackRateProcessor;
        if (r0 == null) goto L14;
        r0.b();
        YYMediaSample r1 = this.mAudioFilterContext.getAllocator().alloc();
        r1.mDeliverToEncoder = true;
        r1.mSampleType = SampleType.AUDIO;
        r1.mDataBytes = new byte[4096];
        r1.mBufferSize = 4096;
    L5:
        AudioPlaybackRateProcessor r2 = this.mAudioPlaybackRateProcessor;
        if (r2 == null) goto L10;
        int r3 = r2.g(r1.mDataBytes, 0, 4096);
        r1.mBufferSize = r3;
        if (r3 <= 0) goto L10;
        deliverToDownStream(r1);
    L10:
        r1.decRef();
        this.mAudioPlaybackRateProcessor.j();
        this.mAudioPlaybackRateProcessor = null;
        return;
    }

    public void init(int r3, int r4) {
        deInit();
        AudioPlaybackRateProcessor r0 = new AudioPlaybackRateProcessor();
        this.mAudioPlaybackRateProcessor = r0;
        r0.c(r3, r4, true);
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r4, Object r5) {
        AudioPlaybackRateProcessor r6 = this.mAudioPlaybackRateProcessor;
        if (r6 == null) goto L14;
        r6.h(r4.mDataBytes, r4.mBufferSize);
        int r7 = r4.mBufferSize;
    L5:
        AudioPlaybackRateProcessor r0 = this.mAudioPlaybackRateProcessor;
        if (r0 == null) goto L26;
        if (r0.d() < r7) goto L27;
        int r1 = this.mAudioPlaybackRateProcessor.g(r4.mDataBytes, 0, r7);
        r4.mBufferSize = r1;
        if (r1 <= 0) goto L5;
        if (r1 == r7) goto L12;
        c.u("AudioSpeedFilter", " not in frame size ");
        goto L5
    L12:
        deliverToDownStream(r4);
        goto L5
    L27:
        return true;
    L26:
        return true;
    L14:
        deliverToDownStream(r4);
        return true;
    }

    public void setRate(float r3) {
        if (this.mAudioPlaybackRateProcessor == null) goto L6;
        c.l("AudioSpeedFilter", " setRate " + r3);
        this.mAudioPlaybackRateProcessor.i(r3);
        return;
    }
}
