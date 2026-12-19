package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class g implements CoroutineContext {

    @JvmField
    @NotNull
    public final Throwable a;
    private final /* synthetic */ CoroutineContext b;

    public g(@NotNull Throwable r1, @NotNull CoroutineContext r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public <R> R fold(R r2, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> r3) {
        return (R) this.b.fold(r2, r3);
    }

    @Override // kotlin.coroutines.CoroutineContext
    @Nullable
    public <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.a<E> r2) {
        return (E) this.b.get(r2);
    }

    @Override // kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext minusKey(@NotNull CoroutineContext.a<?> r2) {
        return this.b.minusKey(r2);
    }

    @Override // kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext plus(@NotNull CoroutineContext r2) {
        return this.b.plus(r2);
    }
}
