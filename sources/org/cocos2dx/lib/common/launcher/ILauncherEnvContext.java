package org.cocos2dx.lib.common.launcher;

import android.app.Activity;
import org.cocos2dx.lib.ICocos2dxLauncherCallback;
import org.cocos2dx.lib.common.LauncherStageObserver;
import org.cocos2dx.lib.common.widget.ISurfaceProvider;

/* JADX INFO: loaded from: classes12.dex */
public interface ILauncherEnvContext {
    void addLauncherStageObserver(LauncherStageObserver r1);

    Activity getActivity();

    ICocos2dxLauncherCallback getLauncherCallback();

    int getLauncherId();

    ISurfaceProvider getSurfaceProvider();
}
