package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$withIndex$1", f = "Deprecated.kt", l = {370, 371}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$withIndex$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ReceiveChannel $this_withIndex;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    ChannelsKt__DeprecatedKt$withIndex$1(ReceiveChannel r1, kotlin.coroutines.c r2) {
        this.$this_withIndex = r1;
        super(2, r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r3, @NotNull kotlin.coroutines.c<?> r4) {
        ChannelsKt__DeprecatedKt$withIndex$1 r0 = new ChannelsKt__DeprecatedKt$withIndex$1(this.$this_withIndex, r4);
        r0.L$0 = r3;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
        return invoke((m) r1, (kotlin.coroutines.c) r2);
    }

    @Nullable
    public final Object invoke(@NotNull m r1, @Nullable kotlin.coroutines.c r2) {
        return ((ChannelsKt__DeprecatedKt$withIndex$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0078 -> B:12:0x0043). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r11) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L9;
        if (r1 != 2) goto L8;
        int r2 = this.I$0;
        ChannelIterator r4 = (ChannelIterator) this.L$1;
        m r5 = (m) this.L$0;
        kotlin.n.b(r11);
        m r12 = r5;
    L11:
        ChannelsKt__DeprecatedKt$withIndex$1 r6 = this;
    L12:
        r6.L$0 = r12;
        r6.L$1 = r4;
        r6.I$0 = r2;
        r6.label = 1;
        Object r7 = r4.a(r6);
        if (r7 != r0) goto L15;
        return r0;
    L15:
        ChannelsKt__DeprecatedKt$withIndex$1 r9 = r6;
        m r8 = r12;
        r11 = r7;
        ChannelsKt__DeprecatedKt$withIndex$1 r10 = r9;
    L17:
        if (((Boolean) r11).booleanValue() == false) goto L23;
        int r13 = r2 + 1;
        IndexedValue r14 = new IndexedValue(r2, r4.next());
        r10.L$0 = r8;
        r10.L$1 = r4;
        r10.I$0 = r13;
        r10.label = 2;
        if (r8.G(r14, r10) != r0) goto L21;
        return r0;
    L21:
        r12 = r8;
        r6 = r10;
        r2 = r13;
        goto L12
    L23:
        return Unit.a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        r2 = this.I$0;
        r4 = (ChannelIterator) this.L$1;
        r8 = (m) this.L$0;
        kotlin.n.b(r11);
        r10 = this;
        goto L17
    L10:
        kotlin.n.b(r11);
        r12 = (m) this.L$0;
        r2 = 0;
        r4 = this.$this_withIndex.iterator();
        goto L11
    }
}
