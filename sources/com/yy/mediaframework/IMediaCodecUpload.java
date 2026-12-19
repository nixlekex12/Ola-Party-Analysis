package com.yy.mediaframework;

import com.yy.mediaframework.background.Background;
import com.yy.mediaframework.base.VideoEncoderConfig;
import com.yy.mediaframework.inteligence.dynamictexture.IDynamicTexture;
import com.yy.mediaframework.model.DecodeVideoConfig;
import com.yy.mediaframework.model.DecodeVideoSample;
import com.yy.mediaframework.model.ExternalDecodeInfo;
import com.yy.mediaframework.model.ExternalYYMediaSample;
import com.yy.mediaframework.screenshot.ScreenShotCallback;
import com.yy.mediaframework.watermark.WaterMark;

/* JADX INFO: loaded from: classes8.dex */
public interface IMediaCodecUpload {
    void onExternalVideoEnd();

    void onPeripheralsVideoConfigReceived(DecodeVideoConfig r1);

    void onPeripheralsVideoDataReceived(DecodeVideoSample r1);

    void onPeripheralsVideoEnd();

    void pushEncodeExternalData(ExternalYYMediaSample r1);

    void pushExternalVideoDecodeInfo(ExternalDecodeInfo r1);

    void setBackground(Background r1);

    void setDynamicTexture(IDynamicTexture r1);

    void setEncoderConfig(VideoEncoderConfig r1);

    void setEncoderListener(IEncoderListener r1);

    void setExternalDecodeInterface(ExternalInterface.IExternalDecode r1);

    void setExternalVideoInterface(ExternalInterface.IExternalCameraData r1);

    void setGLManagerRunnable(Runnable r1);

    void setNetworkBitrateSuggest(int r1);

    void setVideoRenderPosition(VideoRenderPosition r1);

    void setWaterMark(WaterMark r1);

    void startEncoder();

    void stopEncoder();

    void takeScreenShot(ScreenShotCallback r1);
}
