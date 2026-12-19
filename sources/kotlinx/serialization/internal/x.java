package kotlinx.serialization.internal;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class x<T> implements h1<T> {

    @NotNull
    private final Function2<kotlin.reflect.c<Object>, List<? extends kotlin.reflect.p>, kotlinx.serialization.c<T>> a;

    @NotNull
    private final ConcurrentHashMap<Class<?>, g1<T>> b;

    /* JADX WARN: Multi-variable type inference failed */
    public x(@NotNull Function2<? super kotlin.reflect.c<Object>, ? super List<? extends kotlin.reflect.p>, ? extends kotlinx.serialization.c<T>> r2) {
        Intrinsics.checkNotNullParameter(r2, "compute");
        this.a = r2;
        this.b = new ConcurrentHashMap();
    }

    @Override // kotlinx.serialization.internal.h1
    @NotNull
    public Object a(@NotNull kotlin.reflect.c<Object> r4, @NotNull List<? extends kotlin.reflect.p> r5) {
        Intrinsics.checkNotNullParameter(r4, "key");
        Intrinsics.checkNotNullParameter(r5, "types");
        ConcurrentHashMap<Class<?>, g1<T>> r0 = this.b;
        Class<?> r1 = kotlin.jvm.a.a(r4);
        g1<T> r2 = r0.get(r1);
        if (r2 != null) goto L8;
        r2 = new g1();
        g1<T> r3 = r0.putIfAbsent(r1, r2);
        if (r3 == null) goto L8;
        r2 = r3;
    L8:
        ConcurrentHashMap r6 = g1.a(r2);
        Object r7 = r6.get(r5);
        if (r7 == null) goto L20;
    L18:
        Intrinsics.checkNotNullExpressionValue(r7, "serializers.getOrPut(typ… { producer() }\n        }");
        return ((Result) r7).m835unboximpl();
    L20:
        Result.a r8 = Result.Companion;     // Catch: Throwable -> L12
        Object r9 = Result.m826constructorimpl(this.a.invoke(r4, r5));     // Catch: Throwable -> L12
    L14:
        Result r10 = Result.m825boximpl(r9);
        Object r11 = r6.putIfAbsent(r5, r10);
        if (r11 != null) goto L17;
        r7 = r10;
        goto L18
    L17:
        r7 = r11;
    L12:
        th = move-exception;
        Result.a r12 = Result.Companion;
        r9 = Result.m826constructorimpl(kotlin.n.a(th));
        goto L14
    }
}
