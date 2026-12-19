package com.yy.mediaframework;

import com.yy.mediaframework.api.YMFVideoEncodeFrame;
import com.yy.mediaframework.base.VideoPublisheParam;

/* JADX INFO: loaded from: classes8.dex */
public interface IPublishListener {
    void onEncodeFrameData(YMFVideoEncodeFrame r1);

    void onUpdateVideoSizeChanged(long r1, int r3, int r4);

    void onVideoAnchorStatus(Constant.AnchorStatus r1);

    void onVideoFrameProcessTime(float r1, float r2);

    void onVideoPublisherParamChanged(VideoPublisheParam r1);
}
