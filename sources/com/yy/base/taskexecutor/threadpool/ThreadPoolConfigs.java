package com.yy.base.taskexecutor.threadpool;

import com.yy.base.annotation.KeepSerialize;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@KeepSerialize
public class ThreadPoolConfigs {
    private static final List<ThreadPoolConfig> defaultExecutors = null;
    public boolean enableMonitor1;
    public boolean enableOpt;
    public List<ThreadPoolConfig> executors;
    private volatile boolean hadMerge;
    public long loopInterval;
    public int monitorSamplingRate;
    public boolean reportDetailWhenNormal;
    public int ver;

    static {
        defaultExecutors = h.a(g.d(), g.b(), g.c(), g.a(), g.h(), g.g());
    }

    public ThreadPoolConfigs() {
        this.enableMonitor1 = true;
        this.monitorSamplingRate = 100;
        this.executors = new ArrayList();
        this.hadMerge = false;
    }

    private void b() {
        if (this.hadMerge == false) goto L5;
        return;
    L5:
        monitor-enter(this);
    L27:
        th = move-exception;
        throw th;
    L7:
        if (this.hadMerge == false) goto L10;
        monitor-exit(this);     // Catch: Throwable -> L27
        return;
    L10:
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L27
        Iterator<ThreadPoolConfig> r1 = defaultExecutors.iterator();     // Catch: Throwable -> L27
    L12:
        if (r1.hasNext() == false) goto L22;
        ThreadPoolConfig r2 = r1.next();     // Catch: Throwable -> L27
        ThreadPoolConfig r3 = null;
        Iterator<ThreadPoolConfig> r4 = this.executors.iterator();     // Catch: Throwable -> L27
    L15:
        if (r4.hasNext() == false) goto L19;
        ThreadPoolConfig r5 = r4.next();     // Catch: Throwable -> L27
        if (r2.threadPoolName.equals(r5.threadPoolName) == false) goto L15;
        r3 = r5;
    L19:
        if (r3 != null) goto L12;
        r0.add(r2);     // Catch: Throwable -> L27
        goto L12
    L22:
        if (r0.isEmpty() == true) goto L24;
        this.executors.addAll(r0);     // Catch: Throwable -> L27
    L24:
        this.hadMerge = true;     // Catch: Throwable -> L27
        monitor-exit(this);     // Catch: Throwable -> L27
    }

    public List<ThreadPoolConfig> a() {
        b();
        return this.executors;
    }
}
