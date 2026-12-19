package com.ycloud.common;

import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes4.dex */
public class e {
    private HandlerThread a;
    private b b;
    private Handler c;
    private a d;

    public interface a {
        void a(boolean r1);

        boolean run();
    }

    class b extends Handler {
        final /* synthetic */ e a;

        b(e r1, Looper r2) {
            this.a = r1;
            super(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r4) {
            super.handleMessage(r4);
            if (e.a(this.a) == null) goto L5;
            boolean r5 = e.a(this.a).run();
            e.a(this.a).a(r5);
        L7:
            if (e.b(this.a) == null) goto L10;
            Message r0 = e.b(this.a).obtainMessage();
            Bundle r1 = new Bundle();
            r1.putBoolean("resutl", r5);
            r0.setData(r1);
            e.b(this.a).sendMessage(r0);
            return;
        L10:
            return;
        L5:
            r5 = false;
            goto L7
        }
    }

    public e(String r4) {
        if (this.a != null) goto L6;
        com.yy.base.taskexecutor.hook.b r0 = new com.yy.base.taskexecutor.hook.b("ymrsdk_" + r4, "\u200bcom.ycloud.common.MediaHandlerThread", "com.ycloud.common.MediaHandlerThread#<init>");
        this.a = r0;
        com.yy.base.taskexecutor.hook.f.h(r0, "\u200bcom.ycloud.common.MediaHandlerThread").start();
        this.b = new b(this, this.a.getLooper());
        return;
    }

    static /* synthetic */ a a(e r0) {
        return r0.d;
    }

    static /* synthetic */ Handler b(e r0) {
        return r0.c;
    }

    public void c(Runnable r2) {
        b r0 = this.b;
        if (r0 == null) goto L6;
        r0.post(r2);
        return;
    }

    public void d() {
        HandlerThread r0 = this.a;
        if (r0 == null) goto L5;
        r0.quit();
        this.a = null;
    L5:
        b r1 = this.b;
        if (r1 == null) goto L9;
        r1.removeCallbacksAndMessages(null);
        this.b = null;
        return;
    }
}
