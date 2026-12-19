package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class o {

    class a implements Executor {
        final /* synthetic */ Executor a;
        final /* synthetic */ AbstractFuture b;

        a(Executor r1, AbstractFuture r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable r2) {
            this.a.execute(r2);     // Catch: RejectedExecutionException -> L4
            return;
        L4:
            e = move-exception;
            this.b.C(e);
        }
    }

    public static Executor a() {
        return DirectExecutor.INSTANCE;
    }

    static Executor b(Executor r1, AbstractFuture<?> r2) {
        com.google.common.base.o.p(r1);
        com.google.common.base.o.p(r2);
        if (r1 != a()) goto L6;
        return r1;
    L6:
        return new a(r1, r2);
    }
}
