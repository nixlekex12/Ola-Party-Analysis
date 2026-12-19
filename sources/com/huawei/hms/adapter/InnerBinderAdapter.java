package com.huawei.hms.adapter;

import android.content.Context;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes4.dex */
public class InnerBinderAdapter extends BinderAdapter {
    private static final int INNER_MSG_CONN_TIMEOUT = 2001;
    private static final int INNER_MSG_DELAY_DISCONNECT = 2002;
    private static final Object LOCK_OBJECT_INIT = null;
    private static final String TAG = "InnerBinderAdapter";
    private static BinderAdapter innerAdapter;

    static {
        LOCK_OBJECT_INIT = new Object();
    }

    private InnerBinderAdapter(Context r1, String r2, String r3) {
        super(r1, r2, r3);
    }

    public static BinderAdapter getInstance(Context r2, String r3, String r4) {
        HMSLog.i(TAG, "InnerBinderAdapter getInstance.");
        Object r0 = LOCK_OBJECT_INIT;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (innerAdapter != null) goto L7;
        innerAdapter = new InnerBinderAdapter(r2, r3, r4);     // Catch: Throwable -> L10
    L7:
        BinderAdapter r5 = innerAdapter;     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r5;
    }

    @Override // com.huawei.hms.adapter.BinderAdapter
    protected int getConnTimeOut() {
        return 2001;
    }

    @Override // com.huawei.hms.adapter.BinderAdapter
    protected int getMsgDelayDisconnect() {
        return 2002;
    }
}
