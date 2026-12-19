package kotlinx.serialization.internal;

import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class o {
    private static final boolean a = false;

    static {
        Result.a r0 = Result.Companion;     // Catch: Throwable -> L4
        Object r1 = Result.m826constructorimpl(Class.forName("java.lang.ClassValue"));     // Catch: Throwable -> L4
    L7:
        if (Result.m833isSuccessimpl(r1) == false) goto L9;
        Class r2 = (Class) r1;
        r1 = Boolean.TRUE;
    L9:
        Object r3 = Result.m826constructorimpl(r1);
        Boolean r4 = Boolean.FALSE;
        if (Result.m832isFailureimpl(r3) == false) goto L12;
        r3 = r4;
    L12:
        a = ((Boolean) r3).booleanValue();
        return;
    L4:
        th = move-exception;
        Result.a r5 = Result.Companion;
        r1 = Result.m826constructorimpl(kotlin.n.a(th));
        goto L7
    }

    @NotNull
    public static final <T> v1<T> a(@NotNull Function1<? super kotlin.reflect.c<?>, ? extends kotlinx.serialization.c<T>> r1) {
        Intrinsics.checkNotNullParameter(r1, "factory");
        if (a == false) goto L6;
        return new s(r1);
    L6:
        return new w(r1);
    }

    @NotNull
    public static final <T> h1<T> b(@NotNull Function2<? super kotlin.reflect.c<Object>, ? super List<? extends kotlin.reflect.p>, ? extends kotlinx.serialization.c<T>> r1) {
        Intrinsics.checkNotNullParameter(r1, "factory");
        if (a == false) goto L6;
        return new t(r1);
    L6:
        return new x(r1);
    }
}
