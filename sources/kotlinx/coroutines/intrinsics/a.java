package kotlinx.coroutines.intrinsics;

import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class a {
    private static final void a(c<?> r1, Throwable r2) {
        Result.a r0 = Result.Companion;
        r1.resumeWith(Result.m826constructorimpl(n.a(r2)));
        throw r2;
    }

    public static final void b(@NotNull c<? super Unit> r3, @NotNull c<?> r4) {
        c r5 = kotlin.coroutines.intrinsics.a.c(r3);     // Catch: Throwable -> L4
        Result.a r0 = Result.Companion;     // Catch: Throwable -> L4
        i.c(r5, Result.m826constructorimpl(Unit.a), null, 2, null);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        a(r4, th);
    }

    @InternalCoroutinesApi
    public static final <T> void c(@NotNull Function1<? super c<? super T>, ? extends Object> r3, @NotNull c<? super T> r4) {
        c r5 = kotlin.coroutines.intrinsics.a.c(kotlin.coroutines.intrinsics.a.a(r3, r4));     // Catch: Throwable -> L4
        Result.a r0 = Result.Companion;     // Catch: Throwable -> L4
        i.c(r5, Result.m826constructorimpl(Unit.a), null, 2, null);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        a(r4, th);
    }

    public static final <R, T> void d(@NotNull Function2<? super R, ? super c<? super T>, ? extends Object> r0, R r1, @NotNull c<? super T> r2, @Nullable Function1<? super Throwable, Unit> r3) {
        c r4 = kotlin.coroutines.intrinsics.a.c(kotlin.coroutines.intrinsics.a.b(r0, r1, r2));     // Catch: Throwable -> L4
        Result.a r5 = Result.Companion;     // Catch: Throwable -> L4
        i.b(r4, Result.m826constructorimpl(Unit.a), r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        a(r2, th);
    }

    public static /* synthetic */ void e(Function2 r0, Object r1, c r2, Function1 r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        d(r0, r1, r2, r3);
    }
}
