package com.yy.mediaframework.filters;

import com.yy.mediaframework.ILiveSession;
import com.yy.mediaframework.base.VideoEncoderConfig;
import com.yy.mediaframework.inteligence.coderate.DefaultCodeRateByFrame;
import com.yy.mediaframework.inteligence.coderate.ICodeRateByFrame;
import com.yy.mediaframework.inteligence.common.ResolutionModifyConfig;
import com.yy.mediaframework.inteligence.common.ResolutionModifyNotFoundException;
import com.yy.mediaframework.inteligence.framerate.AdjustFrameRateModify;
import com.yy.mediaframework.inteligence.framerate.CaptureSyncEncodeFrameRateModify;
import com.yy.mediaframework.inteligence.framerate.IFrameRateModify;
import com.yy.mediaframework.inteligence.resolution.DefaultResolutionModify;
import com.yy.mediaframework.inteligence.resolution.IResolutionModify;
import com.yy.mediaframework.inteligence.resolution.ResolutionModifyListener;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.utils.YMFLog;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class VideoLiveQualityFilter extends AbstractVideoLiveQualityFilter {
    protected AbstractVideoLiveQualityFilter.IWeakerNetworkCallback mCallBack;
    protected ICodeRateByFrame mCodeRateByFrame;
    VideoLiveFilterContext mFilterContext;
    protected IFrameRateModify mFrameRateModify;
    protected boolean mHasAdaptor;
    protected ILiveSession mLiveSession;
    protected IResolutionModify mResolutionModify;
    protected List<ResolutionModifyConfig> mResolutionModifyConfigs;
    protected int mResolutionModifyInterval;
    protected ResolutionModifyListener mResolutionModifyListener;
    protected int mSuggestCodeRate;
    protected boolean mUsedNewStrategy;

    public VideoLiveQualityFilter(VideoLiveFilterContext r2, ILiveSession r3) {
        this.mUsedNewStrategy = true;
        this.mResolutionModifyListener = new AnonymousClass1(this);
        this.mFilterContext = r2;
        this.mLiveSession = r3;
        VideoEncoderConfig r4 = r2.getVideoEncoderConfig();
        if (r4 == null) goto L6;
        this.mSuggestCodeRate = r4.mBitRate;
        this.mLastEncoderInitBitrate = 0;
        this.mLastEncoderInitFrameRate = 0;
        return;
    }

    private void estimateEncoderParamsAndReboot(int r14) {
        int r1 = ((CaptureSyncEncodeFrameRateModify) this.mFrameRateModify).mAjustFRModify.findConfigIdx(0, 0, r14);     // Catch: Exception -> L22
        ResolutionModifyConfig r3 = this.mResolutionModifyConfigs.get(r1);     // Catch: Exception -> L22
        int r4 = r3.maxCodeRate;     // Catch: Exception -> L6
        int r5 = r3.minCodeRate;     // Catch: Exception -> L6
        double r6 = ((double) (r14 - r5)) / ((double) (r4 - r5));     // Catch: Exception -> L6
        int r7 = r3.maxFrameRate;     // Catch: Exception -> L6
        int r8 = r3.minFrameRate;     // Catch: Exception -> L6
        int r9 = (int) (((r7 - r8) * ((float) r6)) + r8);
    L10:
        if (r9 >= 4) goto L12;
        r9 = 4;
    L12:
        IResolutionModify r10 = this.mResolutionModify;
        if (r10 == null) goto L18;
        if ((r10 instanceof DefaultResolutionModify) == false) goto L18;
        ((DefaultResolutionModify) r10).setLastTimestampNanos();
    L18:
        if (this.mResolutionModifyListener == null) goto L27;
        if (r3 == null) goto L28;
        YMFLog.info(this, "[Encoder ]", "%d  %d  %d restart Encoder", new Object[]{Integer.valueOf(r1), Integer.valueOf(r9), Integer.valueOf(r14)});
        this.mResolutionModifyListener.onReceiveSuggestResolution(r3.width, r3.height, r9, r3.encoderParams, r3.videoEncoderType, r14);
        this.mCallBack.notifyInitEncoderParams(r9, r14);
        return;
    L28:
        return;
    L27:
        return;
    L6:
        e = move-exception;
        YMFLog.error(this, "[Encoder ]", e.toString());     // Catch: Exception -> L22
        r9 = 0;
    L22:
        YMFLog.error(this, "[Encoder ]", " estimateRebootEncoder findConfigIdx error");
    }

    @Deprecated
    public void adjustEncoderBitrate(int r4) {
        YMFLog.info(this, "[Encoder ]", "adjustEncoderBitrate suggestCodeRate:%d", new Object[]{Integer.valueOf(r4)});
        this.mSuggestCodeRate = r4;
        this.mLiveSession.adjustEncoderBitrate(r4);
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter
    public void deInit() {
        this.mHasAdaptor = false;
        ICodeRateByFrame r0 = this.mCodeRateByFrame;
        if (r0 == null) goto L5;
        r0.release();
        this.mCodeRateByFrame = null;
    L5:
        IFrameRateModify r1 = this.mFrameRateModify;
        if (r1 == null) goto L8;
        r1.release();
        this.mFrameRateModify = null;
    L8:
        IResolutionModify r2 = this.mResolutionModify;
        if (r2 == null) goto L12;
        r2.release();
        this.mResolutionModify = null;
        return;
    }

    @Override // com.yy.mediaframework.filters.AbstractVideoLiveQualityFilter
    public void estimateRebootEncoder(int r21, int r22) {
        long r3 = System.nanoTime();
        IResolutionModify r5 = this.mResolutionModify;
        if (r5 != null) goto L5;
        long r6 = r3;
    L7:
        if (r6 != 0) goto L10;
        r6 = r3;
    L10:
        if (r22 <= Math.round((((int) getLastFrameRate()) * ((r21 * 1.0f) / this.mSuggestCodeRate)) + 0.5f)) goto L12;
        boolean r7 = true;
    L13:
        int r10 = this.mSuggestCodeRate;
        if (r21 < (r10 / 2)) goto L16;
    L25:
        double r8 = r21;
        int r9 = this.mLastEncoderInitBitrate;
        if (r8 <= (((double) r9) * 1.2d)) goto L37;
        int r11 = this.mLastEncoderInitFrameRate;
        if (r22 <= r11) goto L37;
        if (r9 == 0) goto L37;
        if (r11 == 0) goto L37;
        if ((r3 - r6) < 1.2E9d) goto L37;
        if (r22 < 4) goto L37;
        YMFLog.info(this, "[Encoder ]", "%d __ %d > %d ,%d > %d ,overflow so force reboot encoder", new Object[]{Integer.valueOf(r10), Integer.valueOf(r21), Integer.valueOf(this.mLastEncoderInitBitrate), Integer.valueOf(r22), Integer.valueOf(this.mLastEncoderInitFrameRate)});
    L24:
        estimateEncoderParamsAndReboot(this.mSuggestCodeRate);
        return;
    L37:
        if (r8 >= (((double) r10) * 0.9d)) goto L39;
    L40:
        YMFLog.info(this, "[Encoder ]", "estimateRebootEncoder currentBitrate : " + r21 + "; adjustEncoderBitrate : " + this.mSuggestCodeRate);
        adjustEncoderBitrate(this.mSuggestCodeRate);
        return;
    L39:
        if (r8 > (((double) r9) * 1.1d)) goto L40;
        return;
    L16:
        if ((r3 - r6) < 1.2E9d) goto L25;
        if (r7 == false) goto L25;
        if (this.mFilterContext.mEnableUnderflowStrategy == false) goto L25;
        YMFLog.info(this, "[Encoder ]", "%d < %d / 2 in %d, underflow force reboot encoder", new Object[]{Integer.valueOf(r21), Integer.valueOf(r22), Integer.valueOf(this.mSuggestCodeRate)});
        IFrameRateModify r1 = this.mFrameRateModify;
        if (r1 != null) goto L23;
        return;
    L23:
        if ((r1 instanceof CaptureSyncEncodeFrameRateModify) == true) goto L24;
        return;
    L12:
        r7 = false;
        goto L13
    L5:
        r6 = ((DefaultResolutionModify) r5).getLastTimestampNanos();
        goto L7
    }

    @Override // com.yy.mediaframework.filters.AbstractVideoLiveQualityFilter
    public float getLastFrameRate() {
        IFrameRateModify r0 = this.mFrameRateModify;
        if (r0 != null) goto L5;
        return 0.0f;
    L5:
        return r0.getLastFrameRate();
    }

    @Override // com.yy.mediaframework.filters.AbstractVideoLiveQualityFilter
    public boolean hasAdapator() {
        return this.mHasAdaptor;
    }

    @Override // com.yy.mediaframework.filters.AbstractVideoLiveQualityFilter
    public void installAdaptor() {
        if (this.mHasAdaptor == false) goto L5;
        return;
    L5:
        VideoEncoderConfig r3 = this.mFilterContext.getVideoEncoderConfig();
        DefaultCodeRateByFrame r0 = new DefaultCodeRateByFrame();
        this.mCodeRateByFrame = r0;
        r0.init(r3.mBitRate, r3.mFrameRate, 3000, this.mFilterContext.mGlManager.getHandler());
        List<ResolutionModifyConfig> r1 = this.mResolutionModifyConfigs;
        if (r1 != null) goto L8;
    L18:
        this.mHasAdaptor = true;
        return;
    L8:
        if (r1.size() <= 0) goto L18;
        AdjustFrameRateModify r5 = new AdjustFrameRateModify();
        this.mFrameRateModify = r5;
        r5.init(r3.mFrameRate, r3.mBitRate, r3.getEncodeWidth(), r3.getEncodeHeight(), this.mResolutionModifyConfigs);     // Catch: ResolutionModifyNotFoundException -> L12
    L20:
        DefaultResolutionModify r13 = new DefaultResolutionModify();     // Catch: ResolutionModifyNotFoundException -> L16
        this.mResolutionModify = r13;     // Catch: ResolutionModifyNotFoundException -> L16
        r13.init(r3.mFrameRate, r3.mBitRate, r3.getEncodeWidth(), r3.getEncodeHeight(), this.mResolutionModifyInterval, this.mResolutionModifyConfigs, this.mResolutionModifyListener);     // Catch: ResolutionModifyNotFoundException -> L16
    L16:
        e = move-exception;
        YMFLog.error(this, "[Encoder ]", "init ResolutinModify exception:%s", new Object[]{e.toString()});
        this.mResolutionModify = null;
    L12:
        e = move-exception;
        YMFLog.error(this, "[Encoder ]", "init FrameRateModify exception:%s", new Object[]{e.toString()});
        this.mFrameRateModify = null;
        goto L20
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter, com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r4, Object r5) {
        if (this.mHasAdaptor == false) goto L7;
        IFrameRateModify r0 = this.mFrameRateModify;
        if (r0 == null) goto L7;
        r0.onInterceptDoFrame(r4.mAndoridPtsNanos);
    L7:
        deliverToDownStream(r4);
        return super.processMediaSample(r4, r5);
    }

    @Override // com.yy.mediaframework.filters.AbstractVideoLiveQualityFilter
    @Deprecated
    public void setEncodeStats(int r4, int r5) {
        ICodeRateByFrame r0 = this.mCodeRateByFrame;
        if (r0 == null) goto L5;
        r0.publishCurrentFrameRate(r5, r4);
        int r6 = this.mCodeRateByFrame.getSuggestCodeRate();
        adjustEncoderBitrate(r6);
        String r7 = "Send SuggestCodeRate:" + r6;
    L6:
        YMFLog.info(this, "[Encoder ]", r7);
        return;
    L5:
        adjustEncoderBitrate(this.mSuggestCodeRate);
        r7 = "Send SuggestCodeRate:" + this.mSuggestCodeRate;
        goto L6
    }

    @Override // com.yy.mediaframework.filters.AbstractVideoLiveQualityFilter
    public void setLastFrameRate(float r2) {
        IFrameRateModify r0 = this.mFrameRateModify;
        if (r0 == null) goto L6;
        r0.setLastFrameRate(r2);
        return;
    }

    @Override // com.yy.mediaframework.filters.AbstractVideoLiveQualityFilter
    public void setLastNetWorkBitrate(int r3) {
        this.mSuggestCodeRate = r3;
        if (this.mFrameRateModify == null) goto L6;
        YMFLog.info(this, "[Encoder ]", "reboot setLastNetWorkBitrate=" + r3);
        this.mFrameRateModify.publishNetworkCodeRate(r3);
        return;
    }

    @Override // com.yy.mediaframework.filters.AbstractVideoLiveQualityFilter
    public boolean setNetworkBitrateSuggest(int r9) {
        YMFLog.info(this, "[Encoder ]", "setNetworkBitrateSuggest:" + r9);
        IFrameRateModify r0 = this.mFrameRateModify;
        if (r0 == null) goto L9;
        r0.publishNetworkCodeRate(r9);
        int r1 = this.mLastEncoderInitBitrate;
        if (r1 == 0) goto L7;
        if (r9 < r1) goto L7;
    L8:
        boolean r2 = true;
    L10:
        IResolutionModify r5 = this.mResolutionModify;
        if (r5 == null) goto L13;
        r5.publishNetworkCodeRate(r9);
        r2 = true;
    L13:
        VideoEncoderConfig r6 = this.mFilterContext.getVideoEncoderConfig();
        YMFLog.info(this, "[Encoder ]", "setNetworkBitrateSuggest:" + r9 + " resolution:(%d x %d)", new Object[]{Integer.valueOf(r6.getEncodeWidth()), Integer.valueOf(r6.getEncodeHeight())});
        IFrameRateModify r3 = this.mFrameRateModify;
        if (r3 == null) goto L16;
        r3.publishCurrentResolution(r6.getEncodeWidth(), r6.getEncodeHeight(), r9);
    L16:
        this.mSuggestCodeRate = r9;
        return r2;
    L7:
        this.mFilterContext.getVideoEncoderConfig().setBitRate(r9);
        goto L8
    L9:
        r2 = false;
        goto L10
    }

    @Override // com.yy.mediaframework.filters.AbstractVideoLiveQualityFilter
    public void setResolutionModifyConfigs(List<ResolutionModifyConfig> r6, int r7) {
        StringBuilder r0 = new StringBuilder();
        r0.append("setResolutionModifyConfigs, config.size:");
        int r1 = 0;
        if (r6 != null) goto L5;
        int r2 = 0;
    L6:
        r0.append(r2);
        r0.append(" intervalSecs:");
        r0.append(r7);
        YMFLog.info(this, "[Encoder ]", r0.toString());
        if (r6 != null) goto L11;
        YMFLog.error(this, "[Encoder ]", "setResolutionModifyConfigs config == null");
        return;
    L11:
        if (r1 >= r6.size()) goto L13;
        YMFLog.info(this, "[Encoder ]", "setResolutionModifyConfigs, config.part" + r1 + ":" + r6.get(r1).toString());
        r1 = r1 + 1;
        goto L11
    L13:
        this.mResolutionModifyConfigs = r6;
        this.mResolutionModifyInterval = r7;
        return;
    L5:
        r2 = r6.size();
        goto L6
    }

    @Override // com.yy.mediaframework.filters.AbstractVideoLiveQualityFilter
    public void setWeakNetworkCallback(AbstractVideoLiveQualityFilter.IWeakerNetworkCallback r1) {
        this.mCallBack = r1;
    }
}
