package org.cocos2dx.lib.common.gl;

import android.app.Activity;
import android.view.Surface;
import java.util.Map;
import org.cocos2dx.lib.common.widget.ISurfaceProvider;

/* JADX INFO: loaded from: classes12.dex */
public interface IGlBridge {
    void onDestroy(Runnable r1);

    void onGameViewInit(ISurfaceProvider r1);

    void onPause();

    void onResume();

    boolean onStartGame(Activity r1, Map<String, Object> r2);

    boolean onStartRuntime(Activity r1, Map<String, Object> r2, int r3);

    void onSurfaceChange(Surface r1, int r2, int r3, int r4);

    void onSurfaceCreate(Surface r1);

    void onSurfaceDestroy(Surface r1);
}
