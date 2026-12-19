package kotlinx.serialization.internal;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class w<T> implements v1<T> {

    @NotNull
    private final Function1<kotlin.reflect.c<?>, kotlinx.serialization.c<T>> a;

    @NotNull
    private final ConcurrentHashMap<Class<?>, m<T>> b;

    /* JADX WARN: Multi-variable type inference failed */
    public w(@NotNull Function1<? super kotlin.reflect.c<?>, ? extends kotlinx.serialization.c<T>> r2) {
        Intrinsics.checkNotNullParameter(r2, "compute");
        this.a = r2;
        this.b = new ConcurrentHashMap();
    }

    @Override // kotlinx.serialization.internal.v1
    @Nullable
    public kotlinx.serialization.c<T> a(@NotNull kotlin.reflect.c<Object> r5) {
        Intrinsics.checkNotNullParameter(r5, "key");
        ConcurrentHashMap<Class<?>, m<T>> r0 = this.b;
        Class<?> r1 = kotlin.jvm.a.a(r5);
        m<T> r2 = r0.get(r1);
        if (r2 != null) goto L9;
        r2 = new m(this.a.invoke(r5));
        m<T> r6 = r0.putIfAbsent(r1, r2);
        if (r6 == null) goto L9;
        r2 = r6;
    L9:
        return r2.a;
    }
}
