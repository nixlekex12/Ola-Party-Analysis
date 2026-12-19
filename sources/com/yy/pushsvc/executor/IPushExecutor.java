package com.yy.pushsvc.executor;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes10.dex */
public interface IPushExecutor extends Executor {
    void cancel(Runnable r1);

    void execute(Runnable r1, long r2);
}
