package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$take$1", f = "Deprecated.kt", l = {254, 255}, m = "invokeSuspend")
@SourceDebugExtension
final class ChannelsKt__DeprecatedKt$take$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $n;
    final /* synthetic */ ReceiveChannel $this_take;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    ChannelsKt__DeprecatedKt$take$1(int r1, ReceiveChannel r2, kotlin.coroutines.c r3) {
        this.$n = r1;
        this.$this_take = r2;
        super(2, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r4, @NotNull kotlin.coroutines.c<?> r5) {
        ChannelsKt__DeprecatedKt$take$1 r0 = new ChannelsKt__DeprecatedKt$take$1(this.$n, this.$this_take, r5);
        r0.L$0 = r4;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
        return invoke((m) r1, (kotlin.coroutines.c) r2);
    }

    @Nullable
    public final Object invoke(@NotNull m r1, @Nullable kotlin.coroutines.c r2) {
        return ((ChannelsKt__DeprecatedKt$take$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0080 -> B:29:0x0082). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r9) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L9;
        if (r1 != 2) goto L8;
        int r2 = this.I$0;
        ChannelIterator r4 = (ChannelIterator) this.L$1;
        m r5 = (m) this.L$0;
        kotlin.n.b(r9);
        m r10 = r5;
        ChannelsKt__DeprecatedKt$take$1 r6 = this;
    L29:
        r2 = r2 - 1;
        if (r2 == 0) goto L32;
    L19:
        r6.L$0 = r10;
        r6.L$1 = r4;
        r6.I$0 = r2;
        r6.label = 1;
        Object r7 = r4.a(r6);
        if (r7 != r0) goto L22;
        return r0;
    L22:
        ChannelsKt__DeprecatedKt$take$1 r8 = r6;
        m r11 = r10;
        r9 = r7;
        ChannelsKt__DeprecatedKt$take$1 r12 = r8;
    L24:
        if (((Boolean) r9).booleanValue() == false) goto L34;
        Object r13 = r4.next();
        r12.L$0 = r11;
        r12.L$1 = r4;
        r12.I$0 = r2;
        r12.label = 2;
        if (r11.G(r13, r12) != r0) goto L28;
        return r0;
    L28:
        r10 = r11;
        r6 = r12;
        goto L29
    L34:
        return Unit.a;
    L32:
        return Unit.a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        r2 = this.I$0;
        r4 = (ChannelIterator) this.L$1;
        r11 = (m) this.L$0;
        kotlin.n.b(r9);
        r12 = this;
        goto L24
    L10:
        kotlin.n.b(r9);
        r10 = (m) this.L$0;
        r2 = this.$n;
        if (r2 == 0) goto L13;
        if (r2 < 0) goto L16;
        boolean r14 = true;
    L17:
        if (r14 == false) goto L36;
        r4 = this.$this_take.iterator();
        r6 = this;
        goto L19
    L36:
        throw new IllegalArgumentException(("Requested element count " + r2 + " is less than zero.").toString());
    L16:
        r14 = false;
        goto L17
    L13:
        return Unit.a;
    }
}
