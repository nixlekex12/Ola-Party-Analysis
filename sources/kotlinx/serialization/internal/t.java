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
@SuppressAnimalSniffer
final class t<T> implements h1<T> {

    @NotNull
    private final Function2<kotlin.reflect.c<Object>, List<? extends kotlin.reflect.p>, kotlinx.serialization.c<T>> a;

    @NotNull
    private final a b;

    @Metadata
    public static final class a extends ClassValue<g1<T>> {
        a() {
        }

        @NotNull
        protected g1<T> a(@NotNull Class<?> r2) {
            Intrinsics.checkNotNullParameter(r2, "type");
            return new g1();
        }

        @Override // java.lang.ClassValue
        public /* bridge */ /* synthetic */ Object computeValue(Class r1) {
            return a(r1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t(@NotNull Function2<? super kotlin.reflect.c<Object>, ? super List<? extends kotlin.reflect.p>, ? extends kotlinx.serialization.c<T>> r2) {
        Intrinsics.checkNotNullParameter(r2, "compute");
        this.a = r2;
        this.b = b();
    }

    private final a b() {
        return new a();
    }

    @Override // kotlinx.serialization.internal.h1
    @NotNull
    public Object a(@NotNull kotlin.reflect.c<Object> r3, @NotNull List<? extends kotlin.reflect.p> r4) {
        Intrinsics.checkNotNullParameter(r3, "key");
        Intrinsics.checkNotNullParameter(r4, "types");
        ConcurrentHashMap r0 = g1.a(this.b.get(kotlin.jvm.a.a(r3)));
        Object r1 = r0.get(r4);
        if (r1 == null) goto L14;
    L12:
        Intrinsics.checkNotNullExpressionValue(r1, "serializers.getOrPut(typ… { producer() }\n        }");
        return ((Result) r1).m835unboximpl();
    L14:
        Result.a r2 = Result.Companion;     // Catch: Throwable -> L6
        Object r5 = Result.m826constructorimpl(this.a.invoke(r3, r4));     // Catch: Throwable -> L6
    L8:
        Result r6 = Result.m825boximpl(r5);
        Object r7 = r0.putIfAbsent(r4, r6);
        if (r7 != null) goto L11;
        r1 = r6;
        goto L12
    L11:
        r1 = r7;
    L6:
        th = move-exception;
        Result.a r8 = Result.Companion;
        r5 = Result.m826constructorimpl(kotlin.n.a(th));
        goto L8
    }
}
