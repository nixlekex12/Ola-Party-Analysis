package com.ycloud.mediafilters;

import android.content.Context;
import com.ycloud.mediacodec.VideoDecodeType;
import com.ycloud.mediacodec.VideoEncoderConfig;
import com.ycloud.mediacodec.engine.InterLeaveSyncer;
import com.ycloud.mediaprocess.i;
import com.ycloud.mediarecord.RecordConfig;
import com.ycloud.toolbox.statistics.c;
import com.ycloud.ymrmodel.YYMediaSampleAlloc;

/* JADX INFO: loaded from: classes4.dex */
public class MediaFilterContext implements IMediaFilterContext {
    public Context mAndroidContext;
    private VideoDecodeType mDecodeType;
    public VideoEncoderConfig mDefaultVideoEncoderConfig;
    private FilterFlowController mFlowController;
    public GlManager mGlManager;
    private InterLeaveSyncer mInterleaveSyncer;
    private c mMediaStats;
    private RecordConfig mRecordConfig;
    private YYMediaSampleAlloc mSampleAllocator;
    public i mStateMonitor;
    public VideoEncoderConfig mVideoEncoderConfig;

    public MediaFilterContext(Context r2, YYMediaSampleAlloc r3) {
        this(r2, null, r3);
    }

    public MediaFilterContext(Context r3, Object r4, YYMediaSampleAlloc r5) {
        this.mVideoEncoderConfig = new VideoEncoderConfig();
        this.mDefaultVideoEncoderConfig = new VideoEncoderConfig();
        this.mStateMonitor = null;
        this.mAndroidContext = null;
        this.mSampleAllocator = null;
        this.mInterleaveSyncer = null;
        this.mDecodeType = VideoDecodeType.HARD_DECODE;
        this.mFlowController = new FilterFlowController();
        this.mMediaStats = new c();
        this.mRecordConfig = null;
        GlManager r0 = new GlManager(r4);
        this.mGlManager = r0;
        r0.waitUntilRun();
        if (r3 == null) goto L5;
        this.mAndroidContext = r3.getApplicationContext();
    L5:
        this.mSampleAllocator = r5;
        this.mStateMonitor = new i();
    }

    @Override // com.ycloud.mediafilters.IMediaFilterContext
    public Context getAndroidContext() {
        return this.mAndroidContext;
    }

    public VideoEncoderConfig getDefaultVideoEncoderConfig() {
        return this.mDefaultVideoEncoderConfig;
    }

    @Override // com.ycloud.mediafilters.IMediaFilterContext
    public int getDynamicTextureID() {
        return -1;
    }

    public FilterFlowController getFilterFlowController() {
        return this.mFlowController;
    }

    @Override // com.ycloud.mediafilters.IMediaFilterContext
    public GlManager getGLManager() {
        return this.mGlManager;
    }

    public InterLeaveSyncer getInterleaveSyncer() {
        return this.mInterleaveSyncer;
    }

    public c getMediaStats() {
        return this.mMediaStats;
    }

    public RecordConfig getRecordConfig() {
        return this.mRecordConfig;
    }

    public YYMediaSampleAlloc getSampleAllocator() {
        return this.mSampleAllocator;
    }

    public VideoDecodeType getVideoDecodeType() {
        if (com.ycloud.api.config.i.d().b() == false) goto L6;
        this.mDecodeType = VideoDecodeType.FFMPEG_DECODE;
    L6:
        return this.mDecodeType;
    }

    @Override // com.ycloud.mediafilters.IMediaFilterContext
    public VideoEncoderConfig getVideoEncoderConfig() {
        return this.mVideoEncoderConfig;
    }

    @Override // com.ycloud.mediafilters.IMediaFilterContext
    public int getWatermarkTextureID() {
        return -1;
    }

    public void setFilterFlowController(FilterFlowController r1) {
        this.mFlowController = r1;
    }

    public void setInterLeaveSyncer(InterLeaveSyncer r1) {
        this.mInterleaveSyncer = r1;
    }

    public void setRecordConfig(RecordConfig r1) {
        this.mRecordConfig = r1;
    }

    public void setVideoEncodeConfig(final VideoEncoderConfig r3) {
        if (getGLManager().checkSameThread() == false) goto L5;
        this.mVideoEncoderConfig = new VideoEncoderConfig(r3);
        return;
    L5:
        getGLManager().post(new AnonymousClass1(this, r3));
    }
}
