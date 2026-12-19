package androidx.arch.core.executor;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class a extends d {
    private static volatile a c;

    @NonNull
    private static final Executor d = null;

    @NonNull
    private static final Executor e = null;

    @NonNull
    private d a;

    @NonNull
    private d b;

    /* JADX INFO: renamed from: androidx.arch.core.executor.a$a, reason: collision with other inner class name */
    static class ExecutorC0024a implements Executor {
        ExecutorC0024a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable r2) {
            a.e().c(r2);
        }
    }

    static class b implements Executor {
        b() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable r2) {
            a.e().a(r2);
        }
    }

    static {
        d = new ExecutorC0024a();
        e = new b();
    }

    private a() {
        c r0 = new c();
        this.b = r0;
        this.a = r0;
    }

    @NonNull
    public static Executor d() {
        return e;
    }

    @NonNull
    public static a e() {
        if (c == null) goto L7;
        return c;
    L7:
        monitor-enter(a.class);
    L14:
        th = move-exception;
        throw th;
    L9:
        if (c != null) goto L11;
        c = new a();     // Catch: Throwable -> L14
    L11:
        monitor-exit(a.class);     // Catch: Throwable -> L14
        return c;
    }

    @Override // androidx.arch.core.executor.d
    public void a(Runnable r2) {
        this.a.a(r2);
    }

    @Override // androidx.arch.core.executor.d
    public boolean b() {
        return this.a.b();
    }

    @Override // androidx.arch.core.executor.d
    public void c(Runnable r2) {
        this.a.c(r2);
    }
}
