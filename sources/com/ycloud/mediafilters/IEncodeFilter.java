package com.ycloud.mediafilters;

import com.ycloud.mediacodec.VideoEncoderType;

/* JADX INFO: loaded from: classes4.dex */
public abstract class IEncodeFilter extends AbstractYYMediaFilter {
    public IEncodeFilter() {
    }

    public void adjustBitRate(int r1) {
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter
    public void deInit() {
    }

    public VideoEncoderType getEncoderFilterType() {
        return VideoEncoderType.HARD_ENCODER_H264;
    }

    public boolean init() {
        return false;
    }

    public void requestSyncFrame() {
    }

    public void setEncoderListener(IEncoderListener r1) {
    }

    public boolean startEncode() {
        return false;
    }

    public void stopEncode() {
    }
}
