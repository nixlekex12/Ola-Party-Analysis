package com.yy.base.taskexecutor.monitor.loop;

import android.os.Handler;
import android.os.HandlerThread;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends HandlerThread {

    @NotNull
    public static final b a = null;

    @NotNull
    private static final Handler b = null;

    static {
        b r0 = new b();
        a = r0;
        r0.start();
        b = new Handler(r0.getLooper());
    }

    private b() {
        super("task_monitor_loop_thread", 10);
    }

    @NotNull
    public final Handler a() {
        return b;
    }
}
