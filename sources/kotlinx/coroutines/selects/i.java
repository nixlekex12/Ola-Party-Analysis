package kotlinx.coroutines.selects;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class i<P, Q> implements h<P, Q> {

    @NotNull
    private final Object a;

    @NotNull
    private final kotlin.jvm.functions.n<Object, k<?>, Object, Unit> b;

    @NotNull
    private final kotlin.jvm.functions.n<Object, Object, Object, Object> c;

    @Nullable
    private final kotlin.jvm.functions.n<k<?>, Object, Object, Function1<Throwable, Unit>> d;

    /* JADX WARN: Multi-variable type inference failed */
    public i(@NotNull Object r1, @NotNull kotlin.jvm.functions.n<Object, ? super k<?>, Object, Unit> r2, @NotNull kotlin.jvm.functions.n<Object, Object, Object, ? extends Object> r3, @Nullable kotlin.jvm.functions.n<? super k<?>, Object, Object, ? extends Function1<? super Throwable, Unit>> r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    public /* synthetic */ i(Object r1, kotlin.jvm.functions.n r2, kotlin.jvm.functions.n r3, kotlin.jvm.functions.n r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = null;
    L5:
        this(r1, r2, r3, r4);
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
}
