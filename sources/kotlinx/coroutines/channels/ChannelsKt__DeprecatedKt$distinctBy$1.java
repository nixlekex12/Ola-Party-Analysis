package kotlinx.coroutines.channels;

import java.util.HashSet;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$distinctBy$1", f = "Deprecated.kt", l = {387, 388, 390}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$distinctBy$1 extends SuspendLambda implements Function2<m<Object>, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ Function2<Object, kotlin.coroutines.c<Object>, Object> $selector;
    final /* synthetic */ ReceiveChannel<Object> $this_distinctBy;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: Multi-variable type inference failed */
    ChannelsKt__DeprecatedKt$distinctBy$1(ReceiveChannel<Object> r1, Function2<Object, ? super kotlin.coroutines.c<Object>, ? extends Object> r2, kotlin.coroutines.c<? super ChannelsKt__DeprecatedKt$distinctBy$1> r3) {
        this.$this_distinctBy = r1;
        this.$selector = r2;
        super(2, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r4, @NotNull kotlin.coroutines.c<?> r5) {
        ChannelsKt__DeprecatedKt$distinctBy$1 r0 = new ChannelsKt__DeprecatedKt$distinctBy$1(this.$this_distinctBy, this.$selector, r5);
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
        return ((ChannelsKt__DeprecatedKt$distinctBy$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00c5 -> B:29:0x00cb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00d2 -> B:13:0x0071). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r12) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L12;
        if (r1 == 1) goto L11;
        if (r1 == 2) goto L10;
        if (r1 != 3) goto L9;
        Object r2 = this.L$3;
        ChannelIterator<Object> r5 = (ChannelIterator) this.L$2;
        HashSet r6 = (HashSet) this.L$1;
        m r7 = (m) this.L$0;
        kotlin.n.b(r12);
        ChannelsKt__DeprecatedKt$distinctBy$1 r13 = this;
    L29:
        r6.add(r2);
        ChannelIterator<Object> r3 = r5;
        HashSet r8 = r6;
        m r9 = r7;
    L13:
        r13.L$0 = r9;
        r13.L$1 = r8;
        r13.L$2 = r3;
        r13.L$3 = null;
        r13.label = 1;
        Object r10 = r3.a(r13);
        if (r10 != r0) goto L16;
        return r0;
    L16:
        Object r11 = r0;
        ChannelsKt__DeprecatedKt$distinctBy$1 r4 = r13;
        r12 = r10;
        m r14 = r9;
        HashSet r15 = r8;
        r5 = r3;
        Object r16 = r11;
    L18:
        if (((Boolean) r12).booleanValue() == false) goto L32;
        Object r17 = r5.next();
        Function2<Object, kotlin.coroutines.c<Object>, Object> r18 = r4.$selector;
        r4.L$0 = r14;
        r4.L$1 = r15;
        r4.L$2 = r5;
        r4.L$3 = r17;
        r4.label = 2;
        Object r19 = r18.invoke(r17, r4);
        if (r19 != r16) goto L22;
        return r16;
    L22:
        HashSet r110 = r15;
        Object r20 = r17;
        r12 = r19;
        m r21 = r14;
        HashSet r22 = r110;
    L24:
        if (r22.contains(r12) == true) goto L30;
        r4.L$0 = r21;
        r4.L$1 = r22;
        r4.L$2 = r5;
        r4.L$3 = r12;
        r4.label = 3;
        if (r21.G(r20, r4) != r16) goto L28;
        return r16;
    L28:
        r6 = r22;
        r7 = r21;
        Object r111 = r16;
        r2 = r12;
        r13 = r4;
        r0 = r111;
        goto L29
    L30:
        r13 = r4;
        r0 = r16;
        r3 = r5;
        r8 = r22;
        r9 = r21;
        goto L13
    L32:
        return Unit.a;
    L9:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L10:
        Object r23 = this.L$3;
        r5 = (ChannelIterator) this.L$2;
        HashSet r24 = (HashSet) this.L$1;
        m r25 = (m) this.L$0;
        kotlin.n.b(r12);
        r21 = r25;
        r22 = r24;
        r20 = r23;
        r16 = r0;
        r4 = this;
        goto L24
    L11:
        ChannelIterator<Object> r26 = (ChannelIterator) this.L$2;
        HashSet r27 = (HashSet) this.L$1;
        m r28 = (m) this.L$0;
        kotlin.n.b(r12);
        r14 = r28;
        r15 = r27;
        r5 = r26;
        r16 = r0;
        r4 = this;
        goto L18
    L12:
        kotlin.n.b(r12);
        m r112 = (m) this.L$0;
        HashSet r29 = new HashSet();
        ChannelIterator<Object> r30 = this.$this_distinctBy.iterator();
        r9 = r112;
        r13 = this;
        r8 = r29;
        r3 = r30;
        goto L13
    }
}
