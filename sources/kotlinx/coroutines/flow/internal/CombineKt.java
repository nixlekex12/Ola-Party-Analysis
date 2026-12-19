package kotlinx.coroutines.flow.internal;

import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class CombineKt {
    @PublishedApi
    @Nullable
    public static final <R, T> Object a(@NotNull kotlinx.coroutines.flow.e<? super R> r7, @NotNull kotlinx.coroutines.flow.d<? extends T>[] r8, @NotNull Function0<T[]> r9, @NotNull kotlin.jvm.functions.n<? super kotlinx.coroutines.flow.e<? super R>, ? super T[], ? super kotlin.coroutines.c<? super Unit>, ? extends Object> r10, @NotNull kotlin.coroutines.c<? super Unit> r11) {
        Object r12 = i.a(new CombineKt$combineInternal$2(r8, r9, r10, r7, null), r11);
        if (r12 != kotlin.coroutines.intrinsics.a.d()) goto L6;
        return r12;
    L6:
        return Unit.a;
    }
}
