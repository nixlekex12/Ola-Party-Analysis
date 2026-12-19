package com.heytap.mcssdk;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import com.heytap.mcssdk.utils.LogUtil;

/* JADX INFO: loaded from: classes3.dex */
final class d implements ServiceConnection {
    final /* synthetic */ Intent a;
    final /* synthetic */ PushManager b;

    d(PushManager r1, Intent r2) {
        this.b = r1;
        this.a = r2;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName r2, IBinder r3) {
        Bundle r4 = new Bundle();
        r4.putAll(this.a.getExtras());
        com.mcs.aidl.b.Z(r3).q(r4);     // Catch: Exception -> L5
    L7:
        PushManager.access$100(this.b).unbindService(this);
        return;
    L5:
        e = move-exception;
        LogUtil.d("bindMcsService exception:" + e);
        goto L7
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName r1) {
    }
}
