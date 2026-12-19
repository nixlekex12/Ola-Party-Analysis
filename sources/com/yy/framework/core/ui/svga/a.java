package com.yy.framework.core.ui.svga;

import androidx.annotation.UiThread;
import com.opensource.svgaplayer.z;

/* JADX INFO: loaded from: classes5.dex */
public interface a {
    @UiThread
    void onFailed(Exception r1);

    @UiThread
    void onFinished(z r1);
}
