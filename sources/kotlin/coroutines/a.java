package kotlin.coroutines;

import kotlin.SinceKotlin;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
public abstract class a implements CoroutineContext.Element {

    @NotNull
    private final CoroutineContext.a<?> a;

    public a(@NotNull CoroutineContext.a<?> r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        this.a = r2;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public <R> R fold(R r1, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> r2) {
        return (R) CoroutineContext.Element.a.a(this, r1, r2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @Nullable
    public <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.a<E> r1) {
        return (E) CoroutineContext.Element.a.b(this, r1);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    @NotNull
    public CoroutineContext.a<?> getKey() {
        return this.a;
    }

    @Override // kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext minusKey(@NotNull CoroutineContext.a<?> r1) {
        return CoroutineContext.Element.a.c(this, r1);
    }

    @Override // kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext plus(@NotNull CoroutineContext r1) {
        return CoroutineContext.Element.a.d(this, r1);
    }
}
