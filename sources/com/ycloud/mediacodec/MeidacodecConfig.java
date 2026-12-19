package com.ycloud.mediacodec;

import android.content.Context;
import com.ycloud.mediacodec.utils.HwCodecConfig;

/* JADX INFO: loaded from: classes4.dex */
public class MeidacodecConfig {
    public MeidacodecConfig() {
    }

    public static void loadConfig(Context r1) {
        new HwCodecConfig().asyncLoad(r1);
    }

    public static void unLoadConfig() {
        HwCodecConfig.setContext(null);
    }
}
