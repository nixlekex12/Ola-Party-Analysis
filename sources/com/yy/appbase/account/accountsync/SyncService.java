package com.yy.appbase.account.accountsync;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: loaded from: classes5.dex */
public class SyncService extends Service {
    private c a;

    public SyncService() {
    }

    @Override // android.app.Service
    public IBinder onBind(Intent r1) {
        return this.a.getSyncAdapterBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (this.a != null) goto L6;
        this.a = new c(this, true);
        return;
    }
}
