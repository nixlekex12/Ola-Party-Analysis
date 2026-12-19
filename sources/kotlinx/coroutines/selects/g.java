package kotlinx.coroutines.selects;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class g<Q> implements f<Q> {

    @NotNull
    private final Object a;

    @NotNull
    private final kotlin.jvm.functions.n<Object, k<?>, Object, Unit> b;

    @NotNull
    private final kotlin.jvm.functions.n<Object, Object, Object, Object> c;

    @Nullable
    private final kotlin.jvm.functions.n<k<?>, Object, Object, Function1<Throwable, Unit>> d;

    /* JADX WARN: Multi-variable type inference failed */
    public g(@NotNull Object r1, @NotNull kotlin.jvm.functions.n<Object, ? super k<?>, Object, Unit> r2, @NotNull kotlin.jvm.functions.n<Object, Object, Object, ? extends Object> r3, @Nullable kotlin.jvm.functions.n<? super k<?>, Object, Object, ? extends Function1<? super Throwable, Unit>> r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @Override // kotlinx.coroutines.selects.j
    @Nullable
    public kotlin.jvm.functions.n<k<?>, Object, Object, Function1<Throwable, Unit>> a() {
        return this.d;
    }

    @Override // kotlinx.coroutines.selects.j
    @NotNull
    public kotlin.jvm.functions.n<Object, Object, Object, Object> b() {
        return this.c;
    }

    @Override // kotlinx.coroutines.selects.j
    @NotNull
    public kotlin.jvm.functions.n<Object, k<?>, Object, Unit> c() {
        return this.b;
    }

    @Override // kotlinx.coroutines.selects.j
    @NotNull
    public Object d() {
        return this.a;
    }
}
