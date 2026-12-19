package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.e0;
import kotlinx.coroutines.internal.ThreadContextKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class d {
    public static final /* synthetic */ kotlinx.coroutines.flow.e a(kotlinx.coroutines.flow.e r0, CoroutineContext r1) {
        return e(r0, r1);
    }

    @NotNull
    public static final <T> ChannelFlow<T> b(@NotNull kotlinx.coroutines.flow.d<? extends T> r8) {
        if ((r8 instanceof ChannelFlow) == false) goto L5;
        ChannelFlow<T> r0 = (ChannelFlow) r8;
    L6:
        if (r0 == null) goto L8;
        return r0;
    L8:
        return new f(r8, null, 0, null, 14, null);
    L5:
        r0 = null;
        goto L6
    }

    @Nullable
    public static final <T, V> Object c(@NotNull CoroutineContext r2, V r3, @NotNull Object r4, @NotNull Function2<? super V, ? super kotlin.coroutines.c<? super T>, ? extends Object> r5, @NotNull kotlin.coroutines.c<? super T> r6) {
        Object r7 = ThreadContextKt.c(r2, r4);
        q r0 = new q(r6, r2);     // Catch: Throwable -> L8
        Object r8 = ((Function2) e0.f(r5, 2)).invoke(r3, r0);     // Catch: Throwable -> L8
        ThreadContextKt.a(r2, r7);
        if (r8 != kotlin.coroutines.intrinsics.a.d()) goto L7;
        kotlin.coroutines.jvm.internal.e.c(r6);
    L7:
        return r8;
    L8:
        th = move-exception;
        ThreadContextKt.a(r2, r7);
        throw th;
    }

    public static /* synthetic */ Object d(CoroutineContext r0, Object r1, Object r2, Function2 r3, kotlin.coroutines.c r4, int r5, Object r6) {
        if ((r5 & 4) == 0) goto L6;
        r2 = ThreadContextKt.b(r0);
    L6:
        return c(r0, r1, r2, r3, r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final <T> kotlinx.coroutines.flow.e<T> e(kotlinx.coroutines.flow.e<? super T> r1, CoroutineContext r2) {
        if ((r1 instanceof p) == false) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        return r1;
    L9:
        return new UndispatchedContextCollector(r1, r2);
    L5:
        r0 = r1 instanceof m;
        goto L6
    }
}
