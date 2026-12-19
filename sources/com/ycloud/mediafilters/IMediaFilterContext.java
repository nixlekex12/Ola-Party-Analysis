package com.ycloud.mediafilters;

import android.content.Context;
import com.ycloud.mediacodec.VideoEncoderConfig;

/* JADX INFO: loaded from: classes4.dex */
public interface IMediaFilterContext {
    Context getAndroidContext();

    int getDynamicTextureID();

    GlManager getGLManager();

    VideoEncoderConfig getVideoEncoderConfig();

    int getWatermarkTextureID();
}
