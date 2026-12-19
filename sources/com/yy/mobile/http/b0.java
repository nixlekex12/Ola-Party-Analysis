package com.yy.mobile.http;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes10.dex */
public class b0 extends Handler {
    public b0(Looper r1) {
        super(r1);
    }

    @Override // android.os.Handler
    public void dispatchMessage(Message r4) {
        super.dispatchMessage(r4);     // Catch: Error -> L5 Exception -> L7
    L13:
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.c("SafeDispatchHandler", e.getMessage(), e, new Object[0]);
        return;
    L7:
        e = move-exception;
        com.yy.base.logger.m.c("SafeDispatchHandler", e.getMessage(), e, new Object[0]);
    }
}
