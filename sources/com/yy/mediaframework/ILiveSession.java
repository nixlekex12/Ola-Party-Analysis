package com.yy.mediaframework;

import android.graphics.Bitmap;
import com.yy.mediaframework.base.VideoEncoderConfig;
import com.yy.mediaframework.base.YMFLowStreamEncoderConfig;
import com.yy.mediaframework.inteligence.common.ResolutionModifyConfig;
import com.yy.mediaframework.inteligence.dynamictexture.IDynamicTexture;
import com.yy.mediaframework.screenshot.ScreenShotCallback;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public interface ILiveSession {
    void adjustEncoderBitrate(int r1);

    boolean isHardwareEncoderAvailable();

    void requestIFrame();

    void setDynamicTexture(IDynamicTexture r1);

    void setEncoderConfig(VideoEncoderConfig r1);

    void setEncoderListener(IEncoderListener r1);

    void setHardwareEncoderAvailable(boolean r1);

    void setLowDelayMode(boolean r1);

    void setLowStreamEncoderConfigs(List<YMFLowStreamEncoderConfig> r1, boolean r2);

    void setNetworkBitrateSuggest(int r1);

    void setResolutionModifyConfigs(List<ResolutionModifyConfig> r1, int r2);

    void setWaterMark(Bitmap r1, int r2, int r3);

    void startEncoder();

    void stopAndRelease();

    void stopEncoder();

    void takeScreenShot(ScreenShotCallback r1);
}
