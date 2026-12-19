package org.cocos2dx.lib.common.sep.open;

import android.app.Activity;
import android.content.ServiceConnection;
import android.os.Bundle;

/* JADX INFO: loaded from: classes12.dex */
public interface IServiceStarter {
    int bindGameService(Activity r1, IServiceConnection r2, Bundle r3);

    void onServiceDisconnect(Activity r1, ServiceConnection r2, int r3);

    void unbindGameService(Activity r1, ServiceConnection r2);
}
