package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$flatMap$1", f = "Deprecated.kt", l = {321, 322, 322}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$flatMap$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ReceiveChannel $this_flatMap;
    final /* synthetic */ Function2 $transform;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    ChannelsKt__DeprecatedKt$flatMap$1(ReceiveChannel r1, Function2 r2, kotlin.coroutines.c r3) {
        this.$this_flatMap = r1;
        this.$transform = r2;
        super(2, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r4, @NotNull kotlin.coroutines.c<?> r5) {
        ChannelsKt__DeprecatedKt$flatMap$1 r0 = new ChannelsKt__DeprecatedKt$flatMap$1(this.$this_flatMap, this.$transform, r5);
        r0.L$0 = r4;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
        return invoke((m) r1, (kotlin.coroutines.c) r2);
    }

    @Nullable
    public final Object invoke(@NotNull m r1, @Nullable kotlin.coroutines.c r2) {
        return ((ChannelsKt__DeprecatedKt$flatMap$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0091 -> B:14:0x0054). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r10) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L12;
        if (r1 == 1) goto L11;
        if (r1 == 2) goto L10;
        if (r1 != 3) goto L9;
        ChannelIterator r2 = (ChannelIterator) this.L$1;
        m r5 = (m) this.L$0;
        kotlin.n.b(r10);
    L13:
        ChannelsKt__DeprecatedKt$flatMap$1 r11 = this;
    L14:
        r11.L$0 = r5;
        r11.L$1 = r2;
        r11.label = 1;
        Object r6 = r2.a(r11);
        if (r6 != r0) goto L17;
        return r0;
    L17:
        Object r8 = r0;
        ChannelsKt__DeprecatedKt$flatMap$1 r3 = r11;
        r10 = r6;
        m r7 = r5;
        ChannelIterator r9 = r2;
        Object r4 = r8;
    L19:
        if (((Boolean) r10).booleanValue() == false) goto L28;
        Object r12 = r9.next();
        Function2 r13 = r3.$transform;
        r3.L$0 = r7;
        r3.L$1 = r9;
        r3.label = 2;
        r10 = r13.invoke(r12, r3);
        if (r10 != r4) goto L23;
        return r4;
    L23:
        r3.L$0 = r7;
        r3.L$1 = r9;
        r3.label = 3;
        if (j.s((ReceiveChannel) r10, r7, r3) != r4) goto L26;
        return r4;
    L26:
        r11 = r3;
        r0 = r4;
        r2 = r9;
        r5 = r7;
        goto L14
    L28:
        return Unit.a;
    L9:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L10:
        ChannelIterator r14 = (ChannelIterator) this.L$1;
        m r15 = (m) this.L$0;
        kotlin.n.b(r10);
        r7 = r15;
        r9 = r14;
        r4 = r0;
        r3 = this;
        goto L23
    L11:
        ChannelIterator r16 = (ChannelIterator) this.L$1;
        m r17 = (m) this.L$0;
        kotlin.n.b(r10);
        r7 = r17;
        r9 = r16;
        r4 = r0;
        r3 = this;
        goto L19
    L12:
        kotlin.n.b(r10);
        m r18 = (m) this.L$0;
        r2 = this.$this_flatMap.iterator();
        r5 = r18;
        goto L13
    }
}
