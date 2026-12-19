package com.ycloud.mediafilters;

import com.ycloud.mediacodec.engine.InterLeaveSyncer;
import com.ycloud.mediarecord.RecordConfig;
import com.ycloud.ymrmodel.YYMediaSampleAlloc;

/* JADX INFO: loaded from: classes4.dex */
public class AudioFilterContext {
    private AudioManager mAudioManager;
    private InterLeaveSyncer mInterLeaveSyncer;
    private RecordConfig mRecordConfig;
    private YYMediaSampleAlloc mSampleAllocator;

    public AudioFilterContext(YYMediaSampleAlloc r2) {
        this.mAudioManager = new AudioManager();
        this.mSampleAllocator = r2;
    }

    public YYMediaSampleAlloc getAllocator() {
        return this.mSampleAllocator;
    }

    public AudioManager getAudioManager() {
        return this.mAudioManager;
    }

    public InterLeaveSyncer getInterleaveSyncer() {
        return this.mInterLeaveSyncer;
    }

    public RecordConfig getRecordConfig() {
        return this.mRecordConfig;
    }

    public void setInterleaveSyncer(InterLeaveSyncer r1) {
        this.mInterLeaveSyncer = r1;
    }

    public void setRecordConfig(RecordConfig r1) {
        this.mRecordConfig = r1;
    }
}
