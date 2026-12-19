package com.yy.mediaframework;

import android.content.Context;
import com.yy.mediaframework.api.YMFEncoderStatisticInfo;
import com.yy.mediaframework.api.YMFVideoEncodeFrame;
import com.yy.mediaframework.base.VideoEncoderConfig;
import com.yy.mediaframework.base.YMFLowStreamEncoderConfig;
import com.yy.mediaframework.base.YYUserLiveConfig;
import com.yy.mediaframework.filters.GPUPreprocessFilter;
import com.yy.mediaframework.filters.LiveSessionType;
import com.yy.mediaframework.filters.VideoEncoderGroupFilter;
import com.yy.mediaframework.filters.VideoLiveFilterContext;
import com.yy.mediaframework.inteligence.common.ResolutionModifyConfig;
import com.yy.mediaframework.inteligence.dynamictexture.IDynamicTexture;
import com.yy.mediaframework.utils.YMFLog;
import com.yy.mediaframework.watermark.WaterMark;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractLiveSession implements IEncoderListener, ILiveSession {
    public VideoEncoderGroupFilter mEncoderGroupFilter;
    private WeakReference<IEncoderListener> mEncoderListener;
    public VideoLiveFilterContext mFilterContext;
    private AtomicBoolean mHardwareEncoderAvailable;
    private long mLastCountTime;
    public GPUPreprocessFilter mPreprocessFilter;

    public AbstractLiveSession(Context r4) {
        this.mEncoderListener = new WeakReference(null);
        this.mHardwareEncoderAvailable = new AtomicBoolean(true);
        this.mLastCountTime = 0;
        YMFLog.info(this, "[Procedur]", "AbstractLiveSession construct begin");
        VideoLiveFilterContext r1 = new VideoLiveFilterContext(r4, Constant.VideoStreamType.Undef);
        this.mFilterContext = r1;
        r1.setLiveMode(LiveSessionType.LIVE_MODE_SCREEN_RECORD);
        this.mFilterContext.setAndroidContext(r4);
        this.mPreprocessFilter = new GPUPreprocessFilter(this.mFilterContext);
        VideoEncoderGroupFilter r5 = new VideoEncoderGroupFilter(this.mFilterContext, this);
        this.mEncoderGroupFilter = r5;
        r5.setEncoderListener(this);
        this.mFilterContext.getGlManager().registerFilter(this.mPreprocessFilter);
        this.mFilterContext.getGlManager().registerFilter(this.mEncoderGroupFilter);
        YMFLog.info(this, "[Procedur]", "AbstractLiveSession construct done");
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void adjustEncoderBitrate(int r3) {
        if (this.mEncoderGroupFilter == null) goto L6;
        YMFLog.info(this, "[Encoder ]", "setNetworkBitrateSuggest:" + r3);
        this.mEncoderGroupFilter.adjustBitRate((r3 + 999) / 1000);
        return;
    }

    @Override // com.yy.mediaframework.ILiveSession
    public boolean isHardwareEncoderAvailable() {
        YMFLog.info(this, "[Encoder ]", "HardwareEncoderAvailable get status:" + this.mHardwareEncoderAvailable.get());
        return this.mHardwareEncoderAvailable.get();
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncodeEncParam(String r2) {
        IEncoderListener r0 = this.mEncoderListener.get();
        if (r0 == null) goto L6;
        r0.onEncodeEncParam(r2);
        return;
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncodeFirstFrame() {
        IEncoderListener r0 = this.mEncoderListener.get();
        if (r0 == null) goto L6;
        r0.onEncodeFirstFrame();
        return;
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncodeFrameData(YMFVideoEncodeFrame r7) {
        IEncoderListener r0 = this.mEncoderListener.get();
        if ((System.currentTimeMillis() - this.mLastCountTime) < 6000) goto L5;
        this.mLastCountTime = System.currentTimeMillis();
        YMFLog.info(this, "[Encoder ]", "onEncodeFrameData, listener:" + r0);
    L5:
        if (r0 == null) goto L8;
        r0.onEncodeFrameData(r7);
        return;
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncodeResolution(int r2, int r3, int r4) {
        IEncoderListener r0 = this.mEncoderListener.get();
        if (r0 == null) goto L6;
        r0.onEncodeResolution(r2, r3, r4);
        return;
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncodeStat(YMFEncoderStatisticInfo r2) {
        IEncoderListener r0 = this.mEncoderListener.get();
        if (r0 == null) goto L6;
        r0.onEncodeStat(r2);
        return;
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncoderSwitch() {
        YMFLog.info(this, "[Encoder ]", "encoder switch in AbstractLiveSession");
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncoderTypeChanged(int r2, int r3, VideoEncoderConfig r4) {
        IEncoderListener r0 = this.mEncoderListener.get();
        if (r0 == null) goto L6;
        r0.onEncoderTypeChanged(r2, r3, r4);
        return;
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onHardEncoderError() {
        IEncoderListener r0 = this.mEncoderListener.get();
        if (r0 == null) goto L6;
        r0.onHardEncoderError();
        return;
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onWaterMarkSizeChange(int r1, int r2) {
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void requestIFrame() {
        YMFLog.info(this, "[Encoder ]", "requestIFrame");
        this.mFilterContext.getGLManager().post(new AnonymousClass10(this));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setDynamicTexture(final IDynamicTexture r3) {
        this.mFilterContext.getGLManager().post(new AnonymousClass5(this, r3));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setEncoderConfig(final VideoEncoderConfig r3) {
        this.mFilterContext.getGLManager().post(new AnonymousClass7(this, r3));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setEncoderListener(IEncoderListener r3) {
        YMFLog.info(this, "[Encoder ]", "setEncoderListener:" + r3);
        this.mEncoderListener = new WeakReference(r3);
        if (r3 == null) goto L6;
        r3.onEncodeEncParam(this.mFilterContext.getEncodeParamTipsMgr().getParam());
        return;
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setHardwareEncoderAvailable(boolean r3) {
        YMFLog.info(this, "[Encoder ]", "HardwareEncoderAvailable set status:" + r3);
        this.mHardwareEncoderAvailable.set(r3);
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setLowDelayMode(final boolean r3) {
        this.mFilterContext.getGLManager().post(new AnonymousClass9(this, r3));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setLowStreamEncoderConfigs(final List<YMFLowStreamEncoderConfig> r3, final boolean r4) {
        this.mFilterContext.getGLManager().post(new AnonymousClass8(this, r3, r4));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setNetworkBitrateSuggest(final int r3) {
        YMFLog.info(this, "[Encoder ]", "setNetworkBitrateSuggest:" + r3);
        this.mFilterContext.getGLManager().post(new AnonymousClass6(this, r3));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setResolutionModifyConfigs(List<ResolutionModifyConfig> r1, int r2) {
    }

    public void setUserLiveConfig(final YYUserLiveConfig r3) {
        this.mFilterContext.getGLManager().post(new AnonymousClass11(this, r3));
    }

    public void setWaterMark(final WaterMark r3) {
        StringBuilder r0 = new StringBuilder();
        r0.append("setWaterMark, waterMark==null? ");
        if (r3 != null) goto L5;
        String r1 = "y";
    L6:
        r0.append(r1);
        YMFLog.info(this, "[Beauty  ]", r0.toString());
        this.mFilterContext.getGLManager().post(new AnonymousClass4(this, r3));
        return;
    L5:
        r1 = "n";
        goto L6
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void startEncoder() {
        this.mFilterContext.getGLManager().post(new AnonymousClass2(this));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void stopAndRelease() {
        YMFLog.info(this, "[Procedur]", "AbstractLiveSession stopAndRelease begin");
        this.mFilterContext.getGLManager().getHandler().removeCallbacksAndMessages(null);
        this.mFilterContext.getGLManager().post(new AnonymousClass1(this));
        YMFLog.info(this, "[Procedur]", "AbstractLiveSession stopAndRelease done");
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void stopEncoder() {
        this.mFilterContext.getGLManager().post(new AnonymousClass3(this));
    }
}
