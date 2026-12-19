package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.channels.BroadcastKt$broadcast$2", f = "Broadcast.kt", l = {56, 57}, m = "invokeSuspend")
final class BroadcastKt$broadcast$2 extends SuspendLambda implements Function2<m<Object>, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ ReceiveChannel<Object> $channel;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    BroadcastKt$broadcast$2(ReceiveChannel<Object> r1, kotlin.coroutines.c<? super BroadcastKt$broadcast$2> r2) {
        this.$channel = r1;
        super(2, r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r3, @NotNull kotlin.coroutines.c<?> r4) {
        BroadcastKt$broadcast$2 r0 = new BroadcastKt$broadcast$2(this.$channel, r4);
        r0.L$0 = r3;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(m<Object> r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull m<Object> r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((BroadcastKt$broadcast$2) create(r1, r2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0068 -> B:12:0x003e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r8) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L9;
        if (r1 != 2) goto L8;
        ChannelIterator<Object> r2 = (ChannelIterator) this.L$1;
        m r4 = (m) this.L$0;
        kotlin.n.b(r8);
        m r9 = r4;
    L11:
        BroadcastKt$broadcast$2 r5 = this;
    L12:
        r5.L$0 = r9;
        r5.L$1 = r2;
        r5.label = 1;
        Object r6 = r2.a(r5);
        if (r6 != r0) goto L15;
        return r0;
    L15:
        BroadcastKt$broadcast$2 r7 = r5;
        m r10 = r9;
        r8 = r6;
        BroadcastKt$broadcast$2 r11 = r7;
    L17:
        if (((Boolean) r8).booleanValue() == false) goto L23;
        Object r12 = r2.next();
        r11.L$0 = r10;
        r11.L$1 = r2;
        r11.label = 2;
        if (r10.G(r12, r11) != r0) goto L21;
        return r0;
    L21:
        r9 = r10;
        r5 = r11;
        goto L12
    L23:
        return Unit.a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        r2 = (ChannelIterator) this.L$1;
        r10 = (m) this.L$0;
        kotlin.n.b(r8);
        r11 = this;
        goto L17
    L10:
        kotlin.n.b(r8);
        r9 = (m) this.L$0;
        r2 = this.$channel.iterator();
        goto L11
    }
}
