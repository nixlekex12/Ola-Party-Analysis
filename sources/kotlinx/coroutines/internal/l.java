package kotlinx.coroutines.internal;

import java.util.ArrayList;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@JvmInline
@SourceDebugExtension
public final class l<E> {
    @NotNull
    public static <E> Object a(@Nullable Object r0) {
        return r0;
    }

    public static /* synthetic */ Object b(Object r0, int r1, DefaultConstructorMarker r2) {
        if ((r1 & 1) == 0) goto L6;
        r0 = null;
    L6:
        return a(r0);
    }

    @NotNull
    public static final Object c(Object r2, E r3) {
        if (r2 != null) goto L5;
        return a(r3);
    L5:
        if ((r2 instanceof ArrayList) == false) goto L7;
        Intrinsics.f(r2, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
        ((ArrayList) r2).add(r3);
        return a(r2);
    L7:
        ArrayList r0 = new ArrayList(4);
        r0.add(r2);
        r0.add(r3);
        return a(r0);
    }
}
