package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class ChannelFlowOperator<S, T> extends ChannelFlow<T> {

    @JvmField
    @NotNull
    protected final kotlinx.coroutines.flow.d<S> d;

    /* JADX WARN: Multi-variable type inference failed */
    public ChannelFlowOperator(@NotNull kotlinx.coroutines.flow.d<? extends S> r1, @NotNull CoroutineContext r2, int r3, @NotNull BufferOverflow r4) {
        super(r2, r3, r4);
        this.d = r1;
    }

    static /* synthetic */ <S, T> Object m(ChannelFlowOperator<S, T> r4, kotlinx.coroutines.flow.e<? super T> r5, kotlin.coroutines.c<? super Unit> r6) {
        if (r4.b != (-3)) goto L18;
        CoroutineContext r0 = r6.getContext();
        CoroutineContext r1 = r0.plus(r4.a);
        if (Intrinsics.c(r1, r0) == false) goto L11;
        Object r7 = r4.p(r5, r6);
        if (r7 != kotlin.coroutines.intrinsics.a.d()) goto L10;
        return r7;
    L10:
        return Unit.a;
    L11:
        kotlin.coroutines.d.b r2 = kotlin.coroutines.d.b8;
        if (Intrinsics.c(r1.get(r2), r0.get(r2)) == false) goto L18;
        Object r8 = r4.o(r5, r1, r6);
        if (r8 != kotlin.coroutines.intrinsics.a.d()) goto L17;
        return r8;
    L17:
        return Unit.a;
    L18:
        Object r9 = super.a(r5, r6);
        if (r9 != kotlin.coroutines.intrinsics.a.d()) goto L22;
        return r9;
    L22:
        return Unit.a;
    }

    static /* synthetic */ <S, T> Object n(ChannelFlowOperator<S, T> r1, kotlinx.coroutines.channels.m<? super T> r2, kotlin.coroutines.c<? super Unit> r3) {
        Object r4 = r1.p(new p(r2), r3);
        if (r4 != kotlin.coroutines.intrinsics.a.d()) goto L6;
        return r4;
    L6:
        return Unit.a;
    }

    private final Object o(kotlinx.coroutines.flow.e<? super T> r9, CoroutineContext r10, kotlin.coroutines.c<? super Unit> r11) {
        Object r12 = d.d(r10, d.a(r9, r11.getContext()), null, new ChannelFlowOperator$collectWithContextUndispatched$2(this, null), r11, 4, null);
        if (r12 != kotlin.coroutines.intrinsics.a.d()) goto L6;
        return r12;
    L6:
        return Unit.a;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow, kotlinx.coroutines.flow.d
    @Nullable
    public Object a(@NotNull kotlinx.coroutines.flow.e<? super T> r1, @NotNull kotlin.coroutines.c<? super Unit> r2) {
        return m(this, r1, r2);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @Nullable
    protected Object h(@NotNull kotlinx.coroutines.channels.m<? super T> r1, @NotNull kotlin.coroutines.c<? super Unit> r2) {
        return n(this, r1, r2);
    }

    @Nullable
    protected abstract Object p(@NotNull kotlinx.coroutines.flow.e<? super T> r1, @NotNull kotlin.coroutines.c<? super Unit> r2);

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @NotNull
    public String toString() {
        return this.d + " -> " + super.toString();
    }
}
