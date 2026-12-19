package org.cocos2dx.lib.common.widget;

import android.view.Surface;

/* JADX INFO: loaded from: classes12.dex */
public interface ISurfaceStatusListener {
    void onSurfaceChange(Surface r1, int r2, int r3, int r4);

    void onSurfaceCreate(Surface r1);

    void onSurfaceDestroy(Surface r1);
}
