package com.huawei.hms.adapter;

import android.content.Context;
import com.huawei.hms.common.internal.Objects;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes4.dex */
public class OuterBinderAdapter extends BinderAdapter {
    private static final Object LOCK_OBJECT_INIT = null;
    private static final int MSG_CONN_TIMEOUT = 1001;
    private static final int MSG_DELAY_DISCONNECT = 1002;
    private static final String TAG = "OuterBinderAdapter";
    private static BinderAdapter adapter;
    private static String sActionName;
    private static String sServiceName;

    static {
        LOCK_OBJECT_INIT = new Object();
    }

    private OuterBinderAdapter(Context r1, String r2, String r3) {
        super(r1, r2, r3);
    }

    public static BinderAdapter getInstance(Context r3, String r4, String r5) {
        HMSLog.i(TAG, "OuterBinderAdapter getInstance.");
        Object r0 = LOCK_OBJECT_INIT;
        monitor-enter(r0);
    L20:
        th = move-exception;
        throw th;
    L5:
        if (adapter != null) goto L9;
        sActionName = r4;     // Catch: Throwable -> L20
        sServiceName = r5;     // Catch: Throwable -> L20
        OuterBinderAdapter r1 = new OuterBinderAdapter(r3, r4, r5);     // Catch: Throwable -> L20
    L7:
        adapter = r1;     // Catch: Throwable -> L20
    L17:
        BinderAdapter r6 = adapter;     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        return r6;
    L9:
        if (Objects.equal(sActionName, r4) == true) goto L11;
    L14:
        boolean r2 = true;
    L15:
        if (r2 == false) goto L17;
        HMSLog.i(TAG, "OuterBinderAdapter getInstance refresh adapter");     // Catch: Throwable -> L20
        sActionName = r4;     // Catch: Throwable -> L20
        sServiceName = r5;     // Catch: Throwable -> L20
        adapter.unBind();     // Catch: Throwable -> L20
        r1 = new OuterBinderAdapter(r3, r4, r5);     // Catch: Throwable -> L20
        goto L7
    L11:
        if (Objects.equal(sServiceName, r5) == false) goto L14;
        r2 = false;
        goto L15
    }

    @Override // com.huawei.hms.adapter.BinderAdapter
    protected int getConnTimeOut() {
        return 1001;
    }

    @Override // com.huawei.hms.adapter.BinderAdapter
    protected int getMsgDelayDisconnect() {
        return 1002;
    }
}
