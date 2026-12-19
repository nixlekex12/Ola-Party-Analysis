package com.yy.mediaframework.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes9.dex */
public class SafeDispatchHandler extends Handler {
    public SafeDispatchHandler() {
    }

    public SafeDispatchHandler(Handler.Callback r1) {
        super(r1);
    }

    public SafeDispatchHandler(Looper r1) {
        super(r1);
    }

    public SafeDispatchHandler(Looper r1, Handler.Callback r2) {
        super(r1, r2);
    }

    @Override // android.os.Handler
    public void dispatchMessage(Message r3) {
        super.dispatchMessage(r3);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        YMFLog.error(this, "[Util    ]", "dispatchMessage exception:%s", new Object[]{e.toString()});
    }
}
