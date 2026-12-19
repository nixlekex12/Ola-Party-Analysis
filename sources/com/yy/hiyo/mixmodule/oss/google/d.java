package com.yy.hiyo.mixmodule.oss.google;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements Executor {
    public /* synthetic */ d() {
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r1) {
        com.yy.base.taskexecutor.u.q(r1);
    }
}
