package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.h0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class ChannelFlowTransformLatest<T, R> extends ChannelFlowOperator<T, R> {

    @NotNull
    private final kotlin.jvm.functions.n<kotlinx.coroutines.flow.e<? super R>, T, kotlin.coroutines.c<? super Unit>, Object> f;

    /* JADX WARN: Multi-variable type inference failed */
    public ChannelFlowTransformLatest(@NotNull kotlin.jvm.functions.n<? super kotlinx.coroutines.flow.e<? super R>, ? super T, ? super kotlin.coroutines.c<? super Unit>, ? extends Object> r1, @NotNull kotlinx.coroutines.flow.d<? extends T> r2, @NotNull CoroutineContext r3, int r4, @NotNull BufferOverflow r5) {
        super(r2, r3, r4, r5);
        this.f = r1;
    }

    public /* synthetic */ ChannelFlowTransformLatest(kotlin.jvm.functions.n r7, kotlinx.coroutines.flow.d r8, CoroutineContext r9, int r10, BufferOverflow r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 4) == 0) goto L5;
        r9 = EmptyCoroutineContext.INSTANCE;
    L5:
        CoroutineContext r3 = r9;
        if ((r12 & 8) == 0) goto L8;
        int r4 = -2;
    L10:
        if ((r12 & 16) == 0) goto L12;
        r11 = BufferOverflow.SUSPEND;
    L12:
        this(r7, r8, r3, r4, r11);
        return;
    L8:
        r4 = r10;
        goto L10
    }

    public static final /* synthetic */ kotlin.jvm.functions.n q(ChannelFlowTransformLatest r0) {
        return r0.f;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @NotNull
    protected ChannelFlow<R> i(@NotNull CoroutineContext r8, int r9, @NotNull BufferOverflow r10) {
        return new ChannelFlowTransformLatest(this.f, this.d, r8, r9, r10);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlowOperator
    @Nullable
    protected Object p(@NotNull kotlinx.coroutines.flow.e<? super R> r3, @NotNull kotlin.coroutines.c<? super Unit> r4) {
        Object r5 = h0.g(new ChannelFlowTransformLatest$flowCollect$3(this, r3, null), r4);
        if (r5 != kotlin.coroutines.intrinsics.a.d()) goto L6;
        return r5;
    L6:
        return Unit.a;
    }
}
