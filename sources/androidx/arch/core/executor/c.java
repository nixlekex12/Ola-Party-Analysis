package androidx.arch.core.executor;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.yy.base.taskexecutor.hook.f;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class c extends d {
    private final Object a;
    private final ExecutorService b;

    @Nullable
    private volatile Handler c;

    class a implements ThreadFactory {
        private final AtomicInteger a;
        final /* synthetic */ c b;

        a(c r2) {
            this.b = r2;
            this.a = new AtomicInteger(0);
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r5) {
            f r0 = new f(r5, "\u200bandroidx.arch.core.executor.DefaultTaskExecutor$1", "androidx.arch.core.executor.DefaultTaskExecutor$1#newThread");
            r0.setName(f.f(String.format("arch_disk_io_%d", new Object[]{Integer.valueOf(this.a.getAndIncrement())}), "\u200bandroidx.arch.core.executor.DefaultTaskExecutor$1"));
            return r0;
        }
    }

    public c() {
        this.a = new Object();
        this.b = com.yy.base.taskexecutor.hook.a.e(4, new a(this), "\u200bandroidx.arch.core.executor.DefaultTaskExecutor", "androidx.arch.core.executor.DefaultTaskExecutor#<init>");
    }

    private static Handler d(@NonNull Looper r7) {
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        return (Handler) Handler.class.getDeclaredConstructor(new Class[]{Looper.class, Handler.Callback.class, Boolean.TYPE}).newInstance(new Object[]{r7, null, Boolean.TRUE});
    L11:
        return new Handler(r7);
    L9:
        return new Handler(r7);
    L5:
        return b.a(r7);
    }

    @Override // androidx.arch.core.executor.d
    public void a(Runnable r2) {
        this.b.execute(r2);
    }

    @Override // androidx.arch.core.executor.d
    public boolean b() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // androidx.arch.core.executor.d
    public void c(Runnable r3) {
        if (this.c != null) goto L14;
        Object r0 = this.a;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (this.c != null) goto L9;
        this.c = d(Looper.getMainLooper());     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L14:
        this.c.post(r3);
    }
}
