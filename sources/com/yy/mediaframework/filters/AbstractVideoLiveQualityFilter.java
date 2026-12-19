package com.yy.mediaframework.filters;

import com.yy.mediaframework.base.VideoEncoderConfig;
import com.yy.mediaframework.inteligence.common.ResolutionModifyConfig;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractVideoLiveQualityFilter extends AbstractYYMediaFilter {
    public int mLastEncoderInitBitrate;
    public int mLastEncoderInitFrameRate;

    public interface IWeakerNetworkCallback {
        void notifyInitEncoderParams(int r1, int r2);

        void onReCreateEncoder(VideoEncoderConfig r1);
    }

    public AbstractVideoLiveQualityFilter() {
    }

    public void estimateRebootEncoder(int r1, int r2) {
    }

    public float getLastFrameRate() {
        return 0.0f;
    }

    public boolean hasAdapator() {
        return false;
    }

    public void installAdaptor() {
    }

    public void setEncodeStats(int r1, int r2) {
    }

    public void setLastFrameRate(float r1) {
    }

    public void setLastNetWorkBitrate(int r1) {
    }

    public boolean setNetworkBitrateSuggest(int r1) {
        return false;
    }

    public void setResolutionModifyConfigs(List<ResolutionModifyConfig> r1, int r2) {
    }

    public void setWeakNetworkCallback(IWeakerNetworkCallback r1) {
    }
}
