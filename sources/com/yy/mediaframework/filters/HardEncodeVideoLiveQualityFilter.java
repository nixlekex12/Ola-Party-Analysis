package com.yy.mediaframework.filters;

import com.yy.mediaframework.ILiveSession;
import com.yy.mediaframework.base.VideoEncoderConfig;
import com.yy.mediaframework.inteligence.common.ResolutionModifyConfig;
import com.yy.mediaframework.inteligence.common.ResolutionModifyNotFoundException;
import com.yy.mediaframework.inteligence.framerate.CaptureSyncEncodeFrameRateModify;
import com.yy.mediaframework.inteligence.resolution.DefaultResolutionModify;
import com.yy.mediaframework.utils.YMFLog;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class HardEncodeVideoLiveQualityFilter extends VideoLiveQualityFilter {
    public HardEncodeVideoLiveQualityFilter(VideoLiveFilterContext r1, ILiveSession r2) {
        super(r1, r2);
        YMFLog.info(this, "[Encoder ]", "HardEncodeVideoLiveQualityFilter construct");
    }

    @Override // com.yy.mediaframework.filters.VideoLiveQualityFilter, com.yy.mediaframework.filters.AbstractVideoLiveQualityFilter
    public void installAdaptor() {
        if (this.mHasAdaptor == false) goto L7;
        String r0 = "installAdaptor, has installed";
    L5:
        YMFLog.info(this, "[Encoder ]", r0);
        return;
    L7:
        VideoEncoderConfig r1 = this.mFilterContext.getVideoEncoderConfig();
        List<ResolutionModifyConfig> r3 = this.mResolutionModifyConfigs;
        if (r3 != null) goto L10;
    L16:
        this.mHasAdaptor = true;
        r0 = "installAdaptor, done";
        goto L5
    L10:
        if (r3.size() <= 0) goto L16;
        CaptureSyncEncodeFrameRateModify r5 = new CaptureSyncEncodeFrameRateModify();
        this.mFrameRateModify = r5;
        r5.init(r1.mFrameRate, r1.mBitRate, r1.getEncodeWidth(), r1.getEncodeHeight(), this.mResolutionModifyConfigs);
        DefaultResolutionModify r11 = new DefaultResolutionModify();     // Catch: ResolutionModifyNotFoundException -> L14
        this.mResolutionModify = r11;     // Catch: ResolutionModifyNotFoundException -> L14
        r11.init(r1.mFrameRate, r1.mBitRate, r1.getEncodeWidth(), r1.getEncodeHeight(), this.mResolutionModifyInterval, this.mResolutionModifyConfigs, this.mResolutionModifyListener);     // Catch: ResolutionModifyNotFoundException -> L14
    L14:
        e = move-exception;
        YMFLog.error(this, "[Encoder ]", "init ResolutinModify exception:%s", new Object[]{e.toString()});
        this.mResolutionModify = null;
        goto L16
    }
}
