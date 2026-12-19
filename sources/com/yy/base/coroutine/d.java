package com.yy.base.coroutine;

import com.yy.base.taskexecutor.u;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class d implements Executor {
    public d() {
    }

    @Override // java.util.concurrent.Executor
    public void execute(@Nullable Runnable r1) {
        u.q(r1);
    }
}
