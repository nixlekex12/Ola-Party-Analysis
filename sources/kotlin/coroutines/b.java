package kotlin.coroutines;

import kotlin.ExperimentalStdlibApi;
import kotlin.SinceKotlin;
import kotlin.coroutines.CoroutineContext.Element;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
@ExperimentalStdlibApi
public abstract class b<B extends CoroutineContext.Element, E extends B> implements CoroutineContext.a<E> {

    @NotNull
    private final Function1<CoroutineContext.Element, E> a;

    @NotNull
    private final CoroutineContext.a<?> b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.coroutines.CoroutineContext$a<?>] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, kotlin.jvm.functions.Function1<? super kotlin.coroutines.CoroutineContext$Element, ? extends E extends B>, kotlin.jvm.functions.Function1<kotlin.coroutines.CoroutineContext$Element, E extends B>] */
    public b(@NotNull CoroutineContext.a<B> r2, @NotNull Function1<? super CoroutineContext.Element, ? extends E> r3) {
        Intrinsics.checkNotNullParameter(r2, "baseKey");
        Intrinsics.checkNotNullParameter(r3, "safeCast");
        this.a = r3;
        boolean r4 = r2 instanceof b;
        ?? r5 = r2;
        if (r4 == false) goto L5;
        r5 = (CoroutineContext.a<B>) ((b) r2).b;
    L5:
        this.b = r5;
    }

    public final boolean a(@NotNull CoroutineContext.a<?> r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        if (r2 != this) goto L5;
    L8:
        return true;
    L5:
        if (this.b == r2) goto L8;
        return false;
    }

    /* JADX WARN: Incorrect return type in method signature: (Lkotlin/coroutines/CoroutineContext$Element;)TE; */
    @Nullable
    public final CoroutineContext.Element b(@NotNull CoroutineContext.Element r2) {
        Intrinsics.checkNotNullParameter(r2, "element");
        return (CoroutineContext.Element) this.a.invoke(r2);
    }
}
