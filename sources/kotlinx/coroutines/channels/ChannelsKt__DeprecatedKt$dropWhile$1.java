package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$dropWhile$1", f = "Deprecated.kt", l = {181, 182, 183, 187, 188}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$dropWhile$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function2 $predicate;
    final /* synthetic */ ReceiveChannel $this_dropWhile;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    ChannelsKt__DeprecatedKt$dropWhile$1(ReceiveChannel r1, Function2 r2, kotlin.coroutines.c r3) {
        this.$this_dropWhile = r1;
        this.$predicate = r2;
        super(2, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r4, @NotNull kotlin.coroutines.c<?> r5) {
        ChannelsKt__DeprecatedKt$dropWhile$1 r0 = new ChannelsKt__DeprecatedKt$dropWhile$1(this.$this_dropWhile, this.$predicate, r5);
        r0.L$0 = r4;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
        return invoke((m) r1, (kotlin.coroutines.c) r2);
    }

    @Nullable
    public final Object invoke(@NotNull m r1, @Nullable kotlin.coroutines.c r2) {
        return ((ChannelsKt__DeprecatedKt$dropWhile$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00b1 -> B:27:0x00b5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0102 -> B:35:0x00d9). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r13) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L16;
        if (r1 == 1) goto L15;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L13;
        if (r1 == 4) goto L12;
        if (r1 != 5) goto L11;
        ChannelIterator r2 = (ChannelIterator) this.L$1;
        m r4 = (m) this.L$0;
        kotlin.n.b(r13);
        ChannelIterator r14 = r2;
        m r9 = r4;
        Object r3 = r0;
        ChannelsKt__DeprecatedKt$dropWhile$1 r5 = this;
    L35:
        r5.L$0 = r9;
        r5.L$1 = r14;
        r5.label = 4;
        Object r6 = r14.a(r5);
        if (r6 != r3) goto L38;
        return r3;
    L38:
        ChannelIterator r7 = r14;
        r13 = r6;
    L40:
        if (((Boolean) r13).booleanValue() == false) goto L46;
        Object r15 = r7.next();
        r5.L$0 = r9;
        r5.L$1 = r7;
        r5.label = 5;
        if (r9.G(r15, r5) != r3) goto L44;
        return r3;
    L44:
        r14 = r7;
        goto L35
    L46:
        return Unit.a;
    L11:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L12:
        ChannelIterator r8 = (ChannelIterator) this.L$1;
        m r10 = (m) this.L$0;
        kotlin.n.b(r13);
        r9 = r10;
        r7 = r8;
        r3 = r0;
        r5 = this;
        goto L40
    L13:
        m r11 = (m) this.L$0;
        kotlin.n.b(r13);
        m r12 = r11;
        r3 = r0;
        r5 = this;
    L32:
        r9 = r12;
    L34:
        r14 = r5.$this_dropWhile.iterator();
        goto L35
    L14:
        Object r16 = this.L$2;
        ChannelIterator r17 = (ChannelIterator) this.L$1;
        m r18 = (m) this.L$0;
        kotlin.n.b(r13);
        r12 = r18;
        Object r19 = r16;
        r3 = r0;
        r5 = this;
    L28:
        if (((Boolean) r13).booleanValue() == true) goto L33;
        r5.L$0 = r12;
        r5.L$1 = null;
        r5.L$2 = null;
        r5.label = 3;
        if (r12.G(r19, r5) != r3) goto L32;
        return r3;
    L33:
        ChannelsKt__DeprecatedKt$dropWhile$1 r110 = r5;
        r0 = r3;
        ChannelIterator r20 = r17;
        m r21 = r12;
    L17:
        r110.L$0 = r21;
        r110.L$1 = r20;
        r110.L$2 = null;
        r110.label = 1;
        Object r22 = r20.a(r110);
        if (r22 != r0) goto L20;
        return r0;
    L20:
        Object r111 = r0;
        r5 = r110;
        r13 = r22;
        r9 = r21;
        r17 = r20;
        r3 = r111;
    L22:
        if (((Boolean) r13).booleanValue() == false) goto L34;
        Object r112 = r17.next();
        Function2 r113 = r5.$predicate;
        r5.L$0 = r9;
        r5.L$1 = r17;
        r5.L$2 = r112;
        r5.label = 2;
        Object r114 = r113.invoke(r112, r5);
        if (r114 != r3) goto L26;
        return r3;
    L26:
        m r115 = r9;
        r19 = r112;
        r13 = r114;
        r12 = r115;
        goto L28
    L15:
        ChannelIterator r23 = (ChannelIterator) this.L$1;
        m r24 = (m) this.L$0;
        kotlin.n.b(r13);
        r9 = r24;
        r17 = r23;
        r3 = r0;
        r5 = this;
        goto L22
    L16:
        kotlin.n.b(r13);
        m r116 = (m) this.L$0;
        r20 = this.$this_dropWhile.iterator();
        r21 = r116;
        r110 = this;
        goto L17
    }
}
