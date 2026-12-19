package com.google.firebase.concurrent;

import android.os.Process;
import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
class CustomThreadFactory implements ThreadFactory {
    private static final ThreadFactory DEFAULT = null;
    private final String namePrefix;
    private final StrictMode.ThreadPolicy policy;
    private final int priority;
    private final AtomicLong threadCount;

    static {
        DEFAULT = com.yy.base.taskexecutor.hook.a.a("\u200bcom.google.firebase.concurrent.CustomThreadFactory");
    }

    CustomThreadFactory(String r2, int r3, @Nullable StrictMode.ThreadPolicy r4) {
        this.threadCount = new AtomicLong();
        this.namePrefix = r2;
        this.priority = r3;
        this.policy = r4;
    }

    public static /* synthetic */ void a(CustomThreadFactory r0, Runnable r1) {
        r0.lambda$newThread$0(r1);
    }

    private /* synthetic */ void lambda$newThread$0(Runnable r2) {
        Process.setThreadPriority(this.priority);
        StrictMode.ThreadPolicy r0 = this.policy;
        if (r0 == null) goto L5;
        StrictMode.setThreadPolicy(r0);
    L5:
        r2.run();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable r5) {
        Thread r6 = DEFAULT.newThread(new a(this, r5));
        r6.setName(com.yy.base.taskexecutor.hook.f.f(String.format(Locale.ROOT, "%s Thread #%d", new Object[]{this.namePrefix, Long.valueOf(this.threadCount.getAndIncrement())}), "\u200bcom.google.firebase.concurrent.CustomThreadFactory"));
        return r6;
    }
}
