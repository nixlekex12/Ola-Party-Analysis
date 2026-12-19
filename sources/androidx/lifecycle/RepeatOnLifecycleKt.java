package androidx.lifecycle;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public final class RepeatOnLifecycleKt {
    @Nullable
    public static final Object a(@NotNull Lifecycle r2, @NotNull Lifecycle.State r3, @NotNull Function2<? super kotlinx.coroutines.g0, ? super kotlin.coroutines.c<? super Unit>, ? extends Object> r4, @NotNull kotlin.coroutines.c<? super Unit> r5) {
        if (r3 == Lifecycle.State.INITIALIZED) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L17;
        if (r2.b() == Lifecycle.State.DESTROYED) goto L10;
        Object r6 = kotlinx.coroutines.h0.g(new RepeatOnLifecycleKt$repeatOnLifecycle$3(r2, r3, r4, null), r5);
        if (r6 != kotlin.coroutines.intrinsics.a.d()) goto L15;
        return r6;
    L15:
        return Unit.a;
    L10:
        return Unit.a;
    L17:
        throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.".toString());
    L5:
        r0 = false;
        goto L6
    }
}
