package com.tencent.monet.api.outputstream;

import android.view.Surface;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public interface IMonetSurfaceOutputStream extends IMonetOutputStream {
    void setFrameRenderedListener(RenderFrameListener r1);

    void updateSurface(@Nullable Surface r1);
}
