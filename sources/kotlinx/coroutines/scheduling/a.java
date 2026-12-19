package kotlinx.coroutines.scheduling;

import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.internal.e0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends ExecutorCoroutineDispatcher implements Executor {

    @NotNull
    public static final a d = null;

    @NotNull
    private static final CoroutineDispatcher f = null;

    static {
        d = new a();
        f = l.c.e0(e0.g("kotlinx.coroutines.io.parallelism", kotlin.ranges.l.c(64, e0.a()), 0, 0, 12, null));
    }

    private a() {
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void b0(@NotNull CoroutineContext r2, @NotNull Runnable r3) {
        f.b0(r2, r3);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @InternalCoroutinesApi
    public void c0(@NotNull CoroutineContext r2, @NotNull Runnable r3) {
        f.c0(r2, r3);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NotNull Runnable r2) {
        b0(EmptyCoroutineContext.INSTANCE, r2);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @NotNull
    public String toString() {
        return "Dispatchers.IO";
    }
}
