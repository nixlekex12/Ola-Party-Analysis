package com.yy.base.coroutine;

import com.yy.base.taskexecutor.u;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class h implements Executor {
    public h() {
    }

    @Override // java.util.concurrent.Executor
    public void execute(@Nullable Runnable r1) {
        u.W(r1);
    }
}
