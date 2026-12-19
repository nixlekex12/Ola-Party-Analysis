package kotlinx.coroutines.selects;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class e implements d {

    @NotNull
    private final Object a;

    @NotNull
    private final kotlin.jvm.functions.n<Object, k<?>, Object, Unit> b;

    @Nullable
    private final kotlin.jvm.functions.n<k<?>, Object, Object, Function1<Throwable, Unit>> c;

    @NotNull
    private final kotlin.jvm.functions.n<Object, Object, Object, Object> d;

    /* JADX WARN: Multi-variable type inference failed */
    public e(@NotNull Object r1, @NotNull kotlin.jvm.functions.n<Object, ? super k<?>, Object, Unit> r2, @Nullable kotlin.jvm.functions.n<? super k<?>, Object, Object, ? extends Function1<? super Throwable, Unit>> r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = SelectKt.c();
    }

    public /* synthetic */ e(Object r1, kotlin.jvm.functions.n r2, kotlin.jvm.functions.n r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        this(r1, r2, r3);
    }

    @Override // kotlinx.coroutines.selects.j
    @Nullable
    public kotlin.jvm.functions.n<k<?>, Object, Object, Function1<Throwable, Unit>> a() {
        return this.c;
    }

    @Override // kotlinx.coroutines.selects.j
    @NotNull
    public kotlin.jvm.functions.n<Object, Object, Object, Object> b() {
        return this.d;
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
