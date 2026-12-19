package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filter$1", f = "Deprecated.kt", l = {198, 199, 199}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$filter$1 extends SuspendLambda implements Function2<m<Object>, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ Function2<Object, kotlin.coroutines.c<? super Boolean>, Object> $predicate;
    final /* synthetic */ ReceiveChannel<Object> $this_filter;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: Multi-variable type inference failed */
    ChannelsKt__DeprecatedKt$filter$1(ReceiveChannel<Object> r1, Function2<Object, ? super kotlin.coroutines.c<? super Boolean>, ? extends Object> r2, kotlin.coroutines.c<? super ChannelsKt__DeprecatedKt$filter$1> r3) {
        this.$this_filter = r1;
        this.$predicate = r2;
        super(2, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r4, @NotNull kotlin.coroutines.c<?> r5) {
        ChannelsKt__DeprecatedKt$filter$1 r0 = new ChannelsKt__DeprecatedKt$filter$1(this.$this_filter, this.$predicate, r5);
        r0.L$0 = r4;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(m<Object> r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull m<Object> r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((ChannelsKt__DeprecatedKt$filter$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r11) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L12;
        if (r1 == 1) goto L11;
        if (r1 == 2) goto L10;
        if (r1 != 3) goto L9;
        ChannelIterator<Object> r2 = (ChannelIterator) this.L$1;
        m r6 = (m) this.L$0;
        kotlin.n.b(r11);
    L13:
        ChannelsKt__DeprecatedKt$filter$1 r12 = this;
    L14:
        r12.L$0 = r6;
        r12.L$1 = r2;
        r12.L$2 = null;
        r12.label = 1;
        Object r7 = r2.a(r12);
        if (r7 != r0) goto L17;
        return r0;
    L17:
        Object r9 = r0;
        ChannelsKt__DeprecatedKt$filter$1 r3 = r12;
        r11 = r7;
        m r8 = r6;
        ChannelIterator<Object> r10 = r2;
        Object r4 = r9;
    L19:
        if (((Boolean) r11).booleanValue() == false) goto L31;
        Object r13 = r10.next();
        Function2<Object, kotlin.coroutines.c<? super Boolean>, Object> r14 = r3.$predicate;
        r3.L$0 = r8;
        r3.L$1 = r10;
        r3.L$2 = r13;
        r3.label = 2;
        Object r15 = r14.invoke(r13, r3);
        if (r15 != r4) goto L23;
        return r4;
    L23:
        m r16 = r8;
        Object r17 = r13;
        r11 = r15;
        m r18 = r16;
    L25:
        if (((Boolean) r11).booleanValue() == false) goto L29;
        r3.L$0 = r18;
        r3.L$1 = r10;
        r3.L$2 = null;
        r3.label = 3;
        if (r18.G(r17, r3) != r4) goto L29;
        return r4;
    L29:
        r12 = r3;
        r0 = r4;
        r2 = r10;
        r6 = r18;
        goto L14
    L32:
        r12 = r3;
        r0 = r4;
        r2 = r10;
        r6 = r18;
        goto L14
    L31:
        return Unit.a;
    L9:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L10:
        Object r5 = this.L$2;
        r10 = (ChannelIterator) this.L$1;
        m r19 = (m) this.L$0;
        kotlin.n.b(r11);
        r18 = r19;
        r17 = r5;
        r4 = r0;
        r3 = this;
        goto L25
    L11:
        ChannelIterator<Object> r20 = (ChannelIterator) this.L$1;
        m r21 = (m) this.L$0;
        kotlin.n.b(r11);
        r8 = r21;
        r10 = r20;
        r4 = r0;
        r3 = this;
        goto L19
    L12:
        kotlin.n.b(r11);
        m r110 = (m) this.L$0;
        r2 = this.$this_filter.iterator();
        r6 = r110;
        goto L13
    }
}
