package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$mapIndexed$1", f = "Deprecated.kt", l = {344, 345, 345}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$mapIndexed$1 extends SuspendLambda implements Function2<m<Object>, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ ReceiveChannel<Object> $this_mapIndexed;
    final /* synthetic */ kotlin.jvm.functions.n<Integer, Object, kotlin.coroutines.c<Object>, Object> $transform;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: Multi-variable type inference failed */
    ChannelsKt__DeprecatedKt$mapIndexed$1(ReceiveChannel<Object> r1, kotlin.jvm.functions.n<? super Integer, Object, ? super kotlin.coroutines.c<Object>, ? extends Object> r2, kotlin.coroutines.c<? super ChannelsKt__DeprecatedKt$mapIndexed$1> r3) {
        this.$this_mapIndexed = r1;
        this.$transform = r2;
        super(2, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r4, @NotNull kotlin.coroutines.c<?> r5) {
        ChannelsKt__DeprecatedKt$mapIndexed$1 r0 = new ChannelsKt__DeprecatedKt$mapIndexed$1(this.$this_mapIndexed, this.$transform, r5);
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
        return ((ChannelsKt__DeprecatedKt$mapIndexed$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00a8 -> B:14:0x0059). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r12) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L12;
        if (r1 == 1) goto L11;
        if (r1 == 2) goto L10;
        if (r1 != 3) goto L9;
        int r2 = this.I$0;
        ChannelIterator<Object> r5 = (ChannelIterator) this.L$1;
        m r6 = (m) this.L$0;
        kotlin.n.b(r12);
        m r13 = r6;
    L13:
        ChannelsKt__DeprecatedKt$mapIndexed$1 r7 = this;
    L14:
        r7.L$0 = r13;
        r7.L$1 = r5;
        r7.I$0 = r2;
        r7.label = 1;
        Object r8 = r5.a(r7);
        if (r8 != r0) goto L17;
        return r0;
    L17:
        ChannelsKt__DeprecatedKt$mapIndexed$1 r10 = r7;
        m r9 = r13;
        r12 = r8;
        ChannelsKt__DeprecatedKt$mapIndexed$1 r11 = r10;
    L19:
        if (((Boolean) r12).booleanValue() == false) goto L29;
        Object r14 = r5.next();
        kotlin.jvm.functions.n<Integer, Object, kotlin.coroutines.c<Object>, Object> r15 = r11.$transform;
        int r16 = r2 + 1;
        Integer r3 = kotlin.coroutines.jvm.internal.a.b(r2);
        r11.L$0 = r9;
        r11.L$1 = r5;
        r11.L$2 = r9;
        r11.I$0 = r16;
        r11.label = 2;
        r12 = r15.invoke(r3, r14, r11);
        if (r12 != r0) goto L23;
        return r0;
    L23:
        ChannelsKt__DeprecatedKt$mapIndexed$1 r17 = r11;
        r2 = r16;
        m r18 = r9;
        ChannelIterator<Object> r19 = r5;
        m r20 = r18;
    L24:
        r17.L$0 = r18;
        r17.L$1 = r19;
        r17.L$2 = null;
        r17.I$0 = r2;
        r17.label = 3;
        if (r20.G(r12, r17) != r0) goto L27;
        return r0;
    L27:
        r5 = r19;
        r13 = r18;
        r7 = r17;
        goto L14
    L29:
        return Unit.a;
    L9:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L10:
        r2 = this.I$0;
        r20 = (m) this.L$2;
        r19 = (ChannelIterator) this.L$1;
        r18 = (m) this.L$0;
        kotlin.n.b(r12);
        r17 = this;
        goto L24
    L11:
        r2 = this.I$0;
        r5 = (ChannelIterator) this.L$1;
        r9 = (m) this.L$0;
        kotlin.n.b(r12);
        r11 = this;
        goto L19
    L12:
        kotlin.n.b(r12);
        r13 = (m) this.L$0;
        r2 = 0;
        r5 = this.$this_mapIndexed.iterator();
        goto L13
    }
}
