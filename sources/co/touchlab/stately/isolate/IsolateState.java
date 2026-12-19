package co.touchlab.stately.isolate;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public class IsolateState<T> {

    @NotNull
    private final e<T> a;

    /* JADX WARN: Multi-variable type inference failed */
    public IsolateState(@NotNull e<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r2, "stateHolder");
        this.a = r2;
    }

    public static final /* synthetic */ e d(IsolateState r0) {
        return r0.a;
    }

    public final <R> R a(@NotNull final Function1<? super T, ? extends R> r3) {
        Intrinsics.checkNotNullParameter(r3, "block");
        if (this.a.c() == false) goto L6;
        return r3.invoke(this.a.b());
    L6:
        return (R) this.a.d().a(new IsolateState$access$1(r3, this));
    }

    @NotNull
    public final <R> e<R> f(@NotNull R r3) {
        Intrinsics.checkNotNullParameter(r3, "r");
        if (this.a.c() == false) goto L7;
        return new e(r3, this.a.d());
    L7:
        throw new IllegalStateException("Must fork state from the state thread");
    }
}
