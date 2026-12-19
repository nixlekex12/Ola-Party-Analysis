package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class DistinctFlowImpl<T> implements d<T> {

    @NotNull
    private final d<T> a;

    @JvmField
    @NotNull
    public final Function1<T, Object> b;

    @JvmField
    @NotNull
    public final Function2<Object, Object, Boolean> c;

    /* JADX WARN: Multi-variable type inference failed */
    public DistinctFlowImpl(@NotNull d<? extends T> r1, @NotNull Function1<? super T, ? extends Object> r2, @NotNull Function2<Object, Object, Boolean> r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @Override // kotlinx.coroutines.flow.d
    @Nullable
    public Object a(@NotNull e<? super T> r4, @NotNull kotlin.coroutines.c<? super Unit> r5) {
        Ref$ObjectRef r0 = new Ref$ObjectRef();
        r0.element = (T) kotlinx.coroutines.flow.internal.n.a;
        Object r6 = this.a.a(new DistinctFlowImpl$collect$2(this, r0, r4), r5);
        if (r6 != kotlin.coroutines.intrinsics.a.d()) goto L6;
        return r6;
    L6:
        return Unit.a;
    }
}
