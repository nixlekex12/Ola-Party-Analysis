package com.thunder.livesdk.video;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class VideoPublishConfig {
    public int codecid;
    public int encodeCodeRate;
    public int encodeFrameRate;
    public String encoderParam;
    public float h264h265CodeRateRatio;
    public List<ThunderVideoPublishEngineImp.VideoPublishLowStreamConfig> lowStreamCfgs;
    public int maxCodeRate;
    public int minCodeRate;
    public int resolutionHeight;
    public int resolutionWidth;
    public int transcoding;

    public VideoPublishConfig() {
    }
}
