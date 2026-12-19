package com.yy.pushsvc.service;

import android.accounts.Account;
import android.app.Service;
import android.content.AbstractThreadedSyncAdapter;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.content.SyncResult;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import com.yy.pushsvc.util.PushLog;

/* JADX INFO: loaded from: classes10.dex */
public class AccountSyncService extends Service {
    private static SyncAdapter sSyncAdapter;
    private static final Object sSyncAdapterLock = null;

    public class SyncAdapter extends AbstractThreadedSyncAdapter {
        final /* synthetic */ AccountSyncService this$0;

        public SyncAdapter(AccountSyncService r1, Context r2, boolean r3) {
            this.this$0 = r1;
            super(r2, r3);
        }

        @Override // android.content.AbstractThreadedSyncAdapter
        public void onPerformSync(Account r2, Bundle r3, String r4, ContentProviderClient r5, SyncResult r6) {
            Log.i("AccountSyncService", "onPerformSync: account type:" + r2.type + " authority:" + r4);
            PushLog.inst().log("AccountSyncService.onPerformSync account type:" + r2.type + " authority:" + r4);
        }
    }

    static {
        sSyncAdapterLock = new Object();
    }

    public AccountSyncService() {
    }

    @Override // android.app.Service
    public IBinder onBind(Intent r1) {
        return sSyncAdapter.getSyncAdapterBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        Object r0 = sSyncAdapterLock;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (sSyncAdapter != null) goto L7;
        sSyncAdapter = new SyncAdapter(this, getApplicationContext(), true);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }
}
