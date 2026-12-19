package kotlinx.coroutines.flow;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final /* synthetic */ class FlowKt__DistinctKt {

    @NotNull
    private static final Function1<Object, Object> a = null;

    @NotNull
    private static final Function2<Object, Object, Boolean> b = null;

    static {
        a = FlowKt__DistinctKt$defaultKeySelector$1.INSTANCE;
        b = FlowKt__DistinctKt$defaultAreEquivalent$1.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <T> d<T> a(@NotNull d<? extends T> r2) {
        if ((r2 instanceof q1) == false) goto L6;
        return r2;
    L6:
        return b(r2, a, b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final <T> d<T> b(d<? extends T> r2, Function1<? super T, ? extends Object> r3, Function2<Object, Object, Boolean> r4) {
        if ((r2 instanceof DistinctFlowImpl) == false) goto L10;
        DistinctFlowImpl r0 = (DistinctFlowImpl) r2;
        if (r0.b != r3) goto L10;
        if (r0.c != r4) goto L10;
        return r2;
    L10:
        return new DistinctFlowImpl(r2, r3, r4);
    }
}
