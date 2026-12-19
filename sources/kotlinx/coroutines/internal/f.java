package kotlinx.coroutines.internal;

import java.util.Collection;
import java.util.ServiceLoader;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class f {

    @NotNull
    private static final Collection<kotlinx.coroutines.c0> a = null;

    static {
        a = kotlin.sequences.k.C(kotlin.sequences.k.c(ServiceLoader.load(kotlinx.coroutines.c0.class, kotlinx.coroutines.c0.class.getClassLoader()).iterator()));
    }

    @NotNull
    public static final Collection<kotlinx.coroutines.c0> a() {
        return a;
    }

    public static final void b(@NotNull Throwable r2) {
        Thread r0 = Thread.currentThread();
        r0.getUncaughtExceptionHandler().uncaughtException(r0, r2);
    }
}
