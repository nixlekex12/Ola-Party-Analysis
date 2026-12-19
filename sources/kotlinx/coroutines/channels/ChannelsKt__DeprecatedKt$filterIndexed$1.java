package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterIndexed$1", f = "Deprecated.kt", l = {211, 212, 212}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$filterIndexed$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ kotlin.jvm.functions.n $predicate;
    final /* synthetic */ ReceiveChannel $this_filterIndexed;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    ChannelsKt__DeprecatedKt$filterIndexed$1(ReceiveChannel r1, kotlin.jvm.functions.n r2, kotlin.coroutines.c r3) {
        this.$this_filterIndexed = r1;
        this.$predicate = r2;
        super(2, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r4, @NotNull kotlin.coroutines.c<?> r5) {
        ChannelsKt__DeprecatedKt$filterIndexed$1 r0 = new ChannelsKt__DeprecatedKt$filterIndexed$1(this.$this_filterIndexed, this.$predicate, r5);
        r0.L$0 = r4;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
        return invoke((m) r1, (kotlin.coroutines.c) r2);
    }

    @Nullable
    public final Object invoke(@NotNull m r1, @Nullable kotlin.coroutines.c r2) {
        return ((ChannelsKt__DeprecatedKt$filterIndexed$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r13) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L13;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        if (r1 != 3) goto L9;
        int r2 = this.I$0;
        ChannelIterator r6 = (ChannelIterator) this.L$1;
        m r7 = (m) this.L$0;
        kotlin.n.b(r13);
    L14:
        ChannelsKt__DeprecatedKt$filterIndexed$1 r14 = this;
    L15:
        r14.L$0 = r7;
        r14.L$1 = r6;
        r14.L$2 = null;
        r14.I$0 = r2;
        r14.label = 1;
        Object r8 = r6.a(r14);
        if (r8 != r0) goto L18;
        return r0;
    L18:
        Object r11 = r0;
        ChannelsKt__DeprecatedKt$filterIndexed$1 r3 = r14;
        r13 = r8;
        m r9 = r7;
        ChannelIterator r10 = r6;
        int r12 = r2;
        Object r4 = r11;
    L20:
        if (((Boolean) r13).booleanValue() == false) goto L32;
        Object r15 = r10.next();
        kotlin.jvm.functions.n r16 = r3.$predicate;
        int r17 = r12 + 1;
        Integer r18 = kotlin.coroutines.jvm.internal.a.b(r12);
        r3.L$0 = r9;
        r3.L$1 = r10;
        r3.L$2 = r15;
        r3.I$0 = r17;
        r3.label = 2;
        Object r19 = r16.invoke(r18, r15, r3);
        if (r19 != r4) goto L24;
        return r4;
    L24:
        ChannelIterator r110 = r10;
        Object r20 = r15;
        r13 = r19;
    L11:
        r6 = r110;
        if (((Boolean) r13).booleanValue() == false) goto L30;
        r3.L$0 = r9;
        r3.L$1 = r6;
        r3.L$2 = null;
        r3.I$0 = r17;
        r3.label = 3;
        if (r9.G(r20, r3) != r4) goto L30;
        return r4;
    L30:
        r14 = r3;
        r0 = r4;
        r7 = r9;
        r2 = r17;
        goto L15
    L33:
        r14 = r3;
        r0 = r4;
        r7 = r9;
        r2 = r17;
        goto L15
    L32:
        return Unit.a;
    L9:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L10:
        int r5 = this.I$0;
        Object r21 = this.L$2;
        ChannelIterator r22 = (ChannelIterator) this.L$1;
        r9 = (m) this.L$0;
        kotlin.n.b(r13);
        r17 = r5;
        r4 = r0;
        r3 = this;
        r110 = r22;
        r20 = r21;
        goto L11
    L12:
        int r23 = this.I$0;
        ChannelIterator r24 = (ChannelIterator) this.L$1;
        m r25 = (m) this.L$0;
        kotlin.n.b(r13);
        r9 = r25;
        r10 = r24;
        r12 = r23;
        r4 = r0;
        r3 = this;
        goto L20
    L13:
        kotlin.n.b(r13);
        m r111 = (m) this.L$0;
        r2 = 0;
        r6 = this.$this_filterIndexed.iterator();
        r7 = r111;
        goto L14
    }
}
