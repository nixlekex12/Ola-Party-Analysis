package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$drop$1", f = "Deprecated.kt", l = {164, 169, 170}, m = "invokeSuspend")
@SourceDebugExtension
final class ChannelsKt__DeprecatedKt$drop$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $n;
    final /* synthetic */ ReceiveChannel $this_drop;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    ChannelsKt__DeprecatedKt$drop$1(int r1, ReceiveChannel r2, kotlin.coroutines.c r3) {
        this.$n = r1;
        this.$this_drop = r2;
        super(2, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r4, @NotNull kotlin.coroutines.c<?> r5) {
        ChannelsKt__DeprecatedKt$drop$1 r0 = new ChannelsKt__DeprecatedKt$drop$1(this.$n, this.$this_drop, r5);
        r0.L$0 = r4;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
        return invoke((m) r1, (kotlin.coroutines.c) r2);
    }

    @Nullable
    public final Object invoke(@NotNull m r1, @Nullable kotlin.coroutines.c r2) {
        return ((ChannelsKt__DeprecatedKt$drop$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0077 -> B:23:0x007e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00c8 -> B:32:0x009f). Please report as a decompilation issue!!! */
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
        m r4 = (m) this.L$0;
        kotlin.n.b(r10);
        m r11 = r4;
        ChannelIterator r5 = r2;
        Object r3 = r0;
        ChannelsKt__DeprecatedKt$drop$1 r6 = this;
    L32:
        r6.L$0 = r11;
        r6.L$1 = r5;
        r6.label = 2;
        Object r7 = r5.a(r6);
        if (r7 != r3) goto L35;
        return r3;
    L35:
        m r8 = r11;
        r10 = r7;
    L37:
        if (((Boolean) r10).booleanValue() == false) goto L43;
        Object r12 = r5.next();
        r6.L$0 = r8;
        r6.L$1 = r5;
        r6.label = 3;
        if (r8.G(r12, r6) != r3) goto L41;
        return r3;
    L41:
        r11 = r8;
        goto L32
    L43:
        return Unit.a;
    L9:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L10:
        ChannelIterator r9 = (ChannelIterator) this.L$1;
        m r13 = (m) this.L$0;
        kotlin.n.b(r10);
        r8 = r13;
        r5 = r9;
        r3 = r0;
        r6 = this;
        goto L37
    L11:
        int r14 = this.I$0;
        ChannelIterator r15 = (ChannelIterator) this.L$1;
        m r16 = (m) this.L$0;
        kotlin.n.b(r10);
        m r17 = r16;
        ChannelIterator r18 = r15;
        int r19 = r14;
        r3 = r0;
        r6 = this;
    L24:
        if (((Boolean) r10).booleanValue() == false) goto L29;
        r18.next();
        int r110 = r19 - 1;
        if (r110 == 0) goto L29;
        ChannelIterator r20 = r18;
        m r21 = r17;
        Object r22 = r3;
        int r23 = r110;
        ChannelsKt__DeprecatedKt$drop$1 r111 = r6;
        r0 = r22;
    L19:
        r111.L$0 = r21;
        r111.L$1 = r20;
        r111.I$0 = r23;
        r111.label = 1;
        Object r24 = r20.a(r111);
        if (r24 != r0) goto L22;
        return r0;
    L22:
        Object r25 = r0;
        r6 = r111;
        r10 = r24;
        r17 = r21;
        r18 = r20;
        r19 = r23;
        r3 = r25;
    L29:
        r11 = r17;
    L31:
        r5 = r6.$this_drop.iterator();
        goto L32
    L12:
        kotlin.n.b(r10);
        r11 = (m) this.L$0;
        r23 = this.$n;
        if (r23 < 0) goto L15;
        boolean r26 = true;
    L16:
        if (r26 == false) goto L45;
        if (r23 <= 0) goto L30;
        r20 = this.$this_drop.iterator();
        r21 = r11;
        r111 = this;
        goto L19
    L30:
        r3 = r0;
        r6 = this;
        goto L31
    L45:
        throw new IllegalArgumentException(("Requested element count " + r23 + " is less than zero.").toString());
    L15:
        r26 = false;
        goto L16
    }
}
