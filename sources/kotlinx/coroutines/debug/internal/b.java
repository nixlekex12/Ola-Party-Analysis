package kotlinx.coroutines.debug.internal;

import java.util.List;
import kotlin.PublishedApi;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@PublishedApi
public final class b {

    @NotNull
    private final CoroutineContext a;

    @Nullable
    private final kotlin.coroutines.jvm.internal.c b;
    private final long c;

    @NotNull
    private final List<StackTraceElement> d;

    @NotNull
    private final String e;

    @Nullable
    private final Thread f;

    @Nullable
    private final kotlin.coroutines.jvm.internal.c g;

    @NotNull
    private final List<StackTraceElement> h;

    public b(@NotNull DebugCoroutineInfoImpl r3, @NotNull CoroutineContext r4) {
        this.a = r4;
        r3.d();
        this.b = null;
        this.c = r3.a;
        this.d = r3.e();
        this.e = r3.g();
        this.f = r3.lastObservedThread;
        this.g = r3.f();
        this.h = r3.h();
    }
}
