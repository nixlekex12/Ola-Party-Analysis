package com.yy.videoplayer.decoder;

import android.graphics.Bitmap;
import com.yy.videoplayer.a;

/* JADX INFO: loaded from: classes10.dex */
public interface HardDecodeWay extends VideoSurfaceListener {
    VideoDecoderCenterExt.HardDecoderStaffVersion getHardDecodeType();

    Bitmap getScreenShot();

    long getUserGroupId();

    boolean isDecoderNeedReconfig();

    void onCreateRenderAhead(int r1, int r2, String r3);

    void onStreamEnd();

    void onVideoConfig(byte[] r1, int r2, int r3, String r4);

    long onVideoDataArrived(byte[] r1, long r2, VideoConstant.ExtraData r4);

    void quit();

    void setPlayNotify(PlayNotify r1);

    void setVideoIds(long r1, long r3);

    void setVideoInfoCallback(a r1);

    void setVrStream(boolean r1);

    void start();
}
