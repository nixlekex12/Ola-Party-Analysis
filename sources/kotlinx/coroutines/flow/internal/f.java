package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class f<T> extends ChannelFlowOperator<T, T> {
    public f(@NotNull kotlinx.coroutines.flow.d<? extends T> r1, @NotNull CoroutineContext r2, int r3, @NotNull BufferOverflow r4) {
        super(r1, r2, r3, r4);
    }

    public /* synthetic */ f(kotlinx.coroutines.flow.d r1, CoroutineContext r2, int r3, BufferOverflow r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L6;
        r2 = EmptyCoroutineContext.INSTANCE;
    L6:
        if ((r5 & 4) == 0) goto L9;
        r3 = -3;
    L9:
        if ((r5 & 8) == 0) goto L11;
        r4 = BufferOverflow.SUSPEND;
    L11:
        this(r1, r2, r3, r4);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @NotNull
    protected ChannelFlow<T> i(@NotNull CoroutineContext r3, int r4, @NotNull BufferOverflow r5) {
        return new f(this.d, r3, r4, r5);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlinx.coroutines.flow.internal.ChannelFlowOperator
    @Nullable
    protected Object p(@NotNull kotlinx.coroutines.flow.e<? super T> r2, @NotNull kotlin.coroutines.c<? super Unit> r3) {
        Object r4 = this.d.a((kotlinx.coroutines.flow.e<? super S>) r2, r3);
        if (r4 != kotlin.coroutines.intrinsics.a.d()) goto L6;
        return r4;
    L6:
        return Unit.a;
    }
}
