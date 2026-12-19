package com.yy.mediaframework;

import com.yy.mediaframework.api.YMFEncoderStatisticInfo;
import com.yy.mediaframework.api.YMFVideoEncodeFrame;
import com.yy.mediaframework.base.VideoEncoderConfig;

/* JADX INFO: loaded from: classes8.dex */
public interface IEncoderListener {
    void onEncodeEncParam(String r1);

    void onEncodeFirstFrame();

    void onEncodeFrameData(YMFVideoEncodeFrame r1);

    void onEncodeResolution(int r1, int r2, int r3);

    void onEncodeStat(YMFEncoderStatisticInfo r1);

    void onEncoderSwitch();

    void onEncoderTypeChanged(int r1, int r2, VideoEncoderConfig r3);

    void onHardEncoderError();

    void onWaterMarkSizeChange(int r1, int r2);
}
