package com.yy.appbase.account.accountsync;

import android.accounts.Account;
import android.content.AbstractThreadedSyncAdapter;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.SyncResult;
import android.os.Bundle;
import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes5.dex */
public class c extends AbstractThreadedSyncAdapter {
    private int a;

    public c(Context r1, boolean r2) {
        super(r1, r2);
    }

    @Override // android.content.AbstractThreadedSyncAdapter
    public void onPerformSync(Account r1, Bundle r2, String r3, ContentProviderClient r4, SyncResult r5) {
        m.l("keepAlive", "开始同步", new Object[0]);
        int r6 = this.a + 1;
        this.a = r6;
        b.a(r6);
    }
}
