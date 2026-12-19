package org.cocos2dx.lib.common.sep.open;

import android.content.ServiceConnection;

/* JADX INFO: loaded from: classes12.dex */
public interface IServiceConnection extends ServiceConnection {
    void addLauncherEventCallback(ILauncherEventCallback r1);

    String getGameId();
}
