package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class l2 implements CoroutineContext.Element, CoroutineContext.a<l2> {

    @NotNull
    public static final l2 a = null;

    static {
        a = new l2();
    }

    private l2() {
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
        return this;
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
