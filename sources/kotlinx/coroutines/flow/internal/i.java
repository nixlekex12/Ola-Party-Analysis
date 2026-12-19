package kotlinx.coroutines.flow.internal;

import kotlin.BuilderInference;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class i {
    @Nullable
    public static final <R> Object a(@BuilderInference @NotNull Function2<? super g0, ? super kotlin.coroutines.c<? super R>, ? extends Object> r2, @NotNull kotlin.coroutines.c<? super R> r3) {
        h r0 = new h(r3.getContext(), r3);
        Object r4 = kotlinx.coroutines.intrinsics.b.c(r0, r0, r2);
        if (r4 != kotlin.coroutines.intrinsics.a.d()) goto L5;
        kotlin.coroutines.jvm.internal.e.c(r3);
    L5:
        return r4;
    }
}
