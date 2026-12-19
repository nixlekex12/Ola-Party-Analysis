package com.yy.abtest.utils;

import com.yy.base.taskexecutor.hook.f;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private static b b;
    private ScheduledExecutorService a;

    class a implements ThreadFactory {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r5) {
            return new f(r5, "abThread", "\u200bcom.yy.abtest.utils.ProtoThreadPool$1", "com.yy.abtest.utils.ProtoThreadPool$1#newThread");
        }
    }

    static {
    }

    private b() {
    }

    private ScheduledExecutorService b() {
        if (this.a != null) goto L6;
        this.a = com.yy.base.taskexecutor.hook.a.g(3, new a(this), "\u200bcom.yy.abtest.utils.ProtoThreadPool", "com.yy.abtest.utils.ProtoThreadPool#getExecutor");
    L6:
        return this.a;
    }

    public static b c() {
        if (b != null) goto L6;
        b = new b();
    L6:
        return b;
    }

    public void a(Runnable r2) {
        b().execute(r2);
    }
}
