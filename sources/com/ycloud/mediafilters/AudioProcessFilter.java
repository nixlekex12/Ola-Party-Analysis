package com.ycloud.mediafilters;

import com.ycloud.mediarecord.audio.AudioRecordConstant;
import com.ycloud.mediarecord.audio.AudioVoiceChangerToolbox;
import com.ycloud.toolbox.log.c;
import com.ycloud.ymrmodel.YYMediaSample;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class AudioProcessFilter extends AbstractYYMediaFilter {
    private AudioVoiceChangerToolbox mAudioVoiceChangerToolbox;
    private AudioFilterContext mFilterContext;
    private AtomicBoolean mInited;

    public AudioProcessFilter(AudioFilterContext r3) {
        this.mInited = new AtomicBoolean(false);
        this.mAudioVoiceChangerToolbox = null;
        this.mFilterContext = r3;
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter
    public void deInit() {
        c.j(this, "[tracer] AudioProcessFilter deinit begin!!!");
        super.deInit();
        if (this.mInited.getAndSet(false) == true) goto L7;
        String r0 = "[tracer] AudioProcessFilter deinit, but it is not initialized state!!!";
    L5:
        c.j(this, r0);
        return;
    L7:
        monitor-enter(this);
        AudioVoiceChangerToolbox r1 = this.mAudioVoiceChangerToolbox;     // Catch: Throwable -> L13
        if (r1 == null) goto L11;
        r1.deInit();     // Catch: Throwable -> L13
        this.mAudioVoiceChangerToolbox = null;     // Catch: Throwable -> L13
    L11:
        monitor-exit(this);     // Catch: Throwable -> L13
        r0 = "[tracer] AudioProcessFilter deinit success!!!";
    L13:
        th = move-exception;
        throw th;
    }

    public void init() {
        c.j(this, "[tracer] AudioProcessFilter init begin!!!");
        if (this.mInited.get() == false) goto L7;
        c.j(this, "AudioProcessFilter is initialized already, so just return");
        return;
    L7:
        if (this.mFilterContext.getRecordConfig().getVoiceChangeMode() == 0) goto L9;
        AudioVoiceChangerToolbox r0 = AudioVoiceChangerToolbox.getInstance();
        this.mAudioVoiceChangerToolbox = r0;
        r0.initWithSampleRate(AudioRecordConstant.SAMPLE_RATE, AudioRecordConstant.CHANNELS);
        this.mAudioVoiceChangerToolbox.setEffectMode(this.mFilterContext.getRecordConfig().getVoiceChangeMode());
    L9:
        c.j(this, "AudioProcessFilter init success!!");
        this.mInited.set(true);
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r2, Object r3) {
        AudioVoiceChangerToolbox r4 = this.mAudioVoiceChangerToolbox;
        if (r4 == null) goto L6;
        r4.audioEngineProcess(r2.mDataBytes);
        deliverToDownStream(r2);
        return true;
    L6:
        deliverToDownStream(r2);
        return false;
    }
}
