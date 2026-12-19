package androidx.core.provider;

import android.os.Handler;
import android.os.Process;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
class g {

    private static class a implements ThreadFactory {
        private String a;
        private int b;

        /* JADX INFO: renamed from: androidx.core.provider.g$a$a, reason: collision with other inner class name */
        private static class C0044a extends Thread {
            private final int a;

            C0044a(Runnable r2, String r3, int r4) {
                super(r2, com.yy.base.taskexecutor.hook.f.f(r3, "\u200bandroidx.core.provider.RequestExecutor$DefaultThreadFactory$ProcessPriorityThread"));
                this.a = r4;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.a);
                super.run();
            }
        }

        a(@NonNull String r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r4) {
            return new C0044a(r4, this.a, this.b);
        }
    }

    private static class b<T> implements Runnable {

        @NonNull
        private Callable<T> a;

        @NonNull
        private androidx.core.util.a<T> b;

        @NonNull
        private Handler c;

        class a implements Runnable {
            final /* synthetic */ androidx.core.util.a a;
            final /* synthetic */ Object b;
            final /* synthetic */ b c;

            a(b r1, androidx.core.util.a r2, Object r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                this.a.accept(this.b);
            }
        }

        b(@NonNull Handler r1, @NonNull Callable<T> r2, @NonNull androidx.core.util.a<T> r3) {
            this.a = r2;
            this.b = r3;
            this.c = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            T r0 = this.a.call();     // Catch: Exception -> L4
        L5:
            androidx.core.util.a<T> r1 = this.b;
            this.c.post(new a(this, r1, r0));
            return;
        L4:
            r0 = null;
            goto L5
        }
    }

    static ThreadPoolExecutor a(@NonNull String r10, int r11, @IntRange int r12) {
        com.yy.base.taskexecutor.hook.g r13 = new com.yy.base.taskexecutor.hook.g(0, 1, r12, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(r10, r11), "\u200bandroidx.core.provider.RequestExecutor", "androidx.core.provider.RequestExecutor#createDefaultExecutor");
        r13.allowCoreThreadTimeOut(true);
        return r13;
    }

    static <T> void b(@NonNull Executor r2, @NonNull Callable<T> r3, @NonNull androidx.core.util.a<T> r4) {
        r2.execute(new b(androidx.core.provider.b.a(), r3, r4));
    }

    static <T> T c(@NonNull ExecutorService r1, @NonNull Callable<T> r2, @IntRange int r3) throws InterruptedException {
        return r1.submit(r2).get(r3, TimeUnit.MILLISECONDS);
    L7:
        e = move-exception;
        throw e;
    L9:
        e = move-exception;
        throw new RuntimeException(e);
    L6:
        throw new InterruptedException("timeout");
    }
}
