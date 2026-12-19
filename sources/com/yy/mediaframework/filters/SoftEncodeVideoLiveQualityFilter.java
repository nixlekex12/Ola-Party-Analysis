package com.yy.mediaframework.filters;

import com.yy.mediaframework.ILiveSession;
import com.yy.mediaframework.base.VideoEncoderConfig;
import com.yy.mediaframework.inteligence.common.ResolutionModifyConfig;
import com.yy.mediaframework.inteligence.common.ResolutionModifyNotFoundException;
import com.yy.mediaframework.inteligence.framerate.AdjustFrameRateModify;
import com.yy.mediaframework.inteligence.resolution.DefaultResolutionModify;
import com.yy.mediaframework.utils.YMFLog;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class SoftEncodeVideoLiveQualityFilter extends VideoLiveQualityFilter {
    public SoftEncodeVideoLiveQualityFilter(VideoLiveFilterContext r1, ILiveSession r2) {
        super(r1, r2);
        YMFLog.info(this, "[Encoder ]", "SoftEncodeVideoLiveQualityFilter construct");
    }

    public void forceRebootEncoder(VideoEncoderConfig r3) {
        r3.mEncodeParameter = "";
        YMFLog.info(this, "soft forceRebootEncoder: %s", r3.toString());
        this.mCallBack.onReCreateEncoder(r3);
    }

    @Override // com.yy.mediaframework.filters.VideoLiveQualityFilter, com.yy.mediaframework.filters.AbstractVideoLiveQualityFilter
    public void installAdaptor() {
        if (this.mHasAdaptor == false) goto L5;
        return;
    L5:
        VideoEncoderConfig r3 = this.mFilterContext.getVideoEncoderConfig();
        List<ResolutionModifyConfig> r0 = this.mResolutionModifyConfigs;
        if (r0 != null) goto L8;
    L18:
        this.mHasAdaptor = true;
        return;
    L8:
        if (r0.size() <= 0) goto L18;
        AdjustFrameRateModify r5 = new AdjustFrameRateModify();
        this.mFrameRateModify = r5;
        r5.init(r3.mFrameRate, r3.mBitRate, r3.getEncodeWidth(), r3.getEncodeHeight(), this.mResolutionModifyConfigs);     // Catch: ResolutionModifyNotFoundException -> L12
    L22:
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
        goto L22
    }
}
