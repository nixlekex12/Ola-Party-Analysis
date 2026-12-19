package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$zip$2", f = "Deprecated.kt", l = {487, 469, 471}, m = "invokeSuspend")
@SourceDebugExtension
final class ChannelsKt__DeprecatedKt$zip$2 extends SuspendLambda implements Function2<m<Object>, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ ReceiveChannel<Object> $other;
    final /* synthetic */ ReceiveChannel<Object> $this_zip;
    final /* synthetic */ Function2<Object, Object, Object> $transform;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    ChannelsKt__DeprecatedKt$zip$2(ReceiveChannel<Object> r1, ReceiveChannel<Object> r2, Function2<Object, Object, Object> r3, kotlin.coroutines.c<? super ChannelsKt__DeprecatedKt$zip$2> r4) {
        this.$other = r1;
        this.$this_zip = r2;
        this.$transform = r3;
        super(2, r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r5, @NotNull kotlin.coroutines.c<?> r6) {
        ChannelsKt__DeprecatedKt$zip$2 r0 = new ChannelsKt__DeprecatedKt$zip$2(this.$other, this.$this_zip, this.$transform, r6);
        r0.L$0 = r5;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(m<Object> r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull m<Object> r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((ChannelsKt__DeprecatedKt$zip$2) create(r1, r2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0102 -> B:38:0x0104). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x010a -> B:22:0x0097). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r14) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L20;
        if (r1 == 1) goto L17;
        if (r1 == 2) goto L12;
        if (r1 != 3) goto L11;
        ChannelIterator<Object> r2 = (ChannelIterator) this.L$4;
        ReceiveChannel<Object> r6 = (ReceiveChannel) this.L$3;
        Function2<Object, Object, Object> r7 = (Function2) this.L$2;
        ChannelIterator<Object> r8 = (ChannelIterator) this.L$1;
        m r9 = (m) this.L$0;
        kotlin.n.b(r14);     // Catch: Throwable -> L45
        ChannelIterator<Object> r10 = r8;
        ReceiveChannel<Object> r11 = r6;
        ChannelIterator<Object> r12 = r2;
        Object r3 = r0;
        ChannelsKt__DeprecatedKt$zip$2 r4 = this;
    L38:
        ChannelsKt__DeprecatedKt$zip$2 r15 = r4;
        r0 = r3;
        ChannelIterator<Object> r5 = r12;
        ReceiveChannel<Object> r13 = r11;
        ChannelIterator<Object> r16 = r10;
    L22:
        r15.L$0 = r9;     // Catch: Throwable -> L45
        r15.L$1 = r16;     // Catch: Throwable -> L45
        r15.L$2 = r7;     // Catch: Throwable -> L45
        r15.L$3 = r13;     // Catch: Throwable -> L45
        r15.L$4 = r5;     // Catch: Throwable -> L45
        r15.L$5 = null;     // Catch: Throwable -> L45
        r15.label = 1;     // Catch: Throwable -> L45
        Object r17 = r5.a(r15);     // Catch: Throwable -> L45
        if (r17 != r0) goto L25;
        return r0;
    L25:
        Object r18 = r0;
        r4 = r15;
        r14 = r17;
        m r19 = r9;
        ChannelIterator<Object> r20 = r16;
        Function2<Object, Object, Object> r21 = r7;
        ReceiveChannel<Object> r22 = r13;
        r12 = r5;
        r3 = r18;
    L27:
        if (((Boolean) r14).booleanValue() == false) goto L42;
        Object r110 = r12.next();     // Catch: Throwable -> L15
        r4.L$0 = r19;     // Catch: Throwable -> L15
        r4.L$1 = r20;     // Catch: Throwable -> L15
        r4.L$2 = r21;     // Catch: Throwable -> L15
        r4.L$3 = r22;     // Catch: Throwable -> L15
        r4.L$4 = r12;     // Catch: Throwable -> L15
        r4.L$5 = r110;     // Catch: Throwable -> L15
        r4.label = 2;     // Catch: Throwable -> L15
        Object r111 = r20.a(r4);     // Catch: Throwable -> L15
        if (r111 != r3) goto L31;
        return r3;
    L31:
        ReceiveChannel<Object> r112 = r22;
        Object r23 = r110;
        r14 = r111;
        m r113 = r19;
        r10 = r20;
        Function2<Object, Object, Object> r24 = r21;
        r11 = r112;
    L50:
    L40:
        th = th;
        r13 = r11;
    L56:
        throw th;     // Catch: Throwable -> L47
    L47:
        th = move-exception;
        j.b(r13, th);
        throw th;
    L33:
        if (((Boolean) r14).booleanValue() == false) goto L39;
        Object r114 = r24.invoke(r23, r10.next());     // Catch: Throwable -> L40
        r4.L$0 = r113;     // Catch: Throwable -> L40
        r4.L$1 = r10;     // Catch: Throwable -> L40
        r4.L$2 = r24;     // Catch: Throwable -> L40
        r4.L$3 = r11;     // Catch: Throwable -> L40
        r4.L$4 = r12;     // Catch: Throwable -> L40
        r4.L$5 = null;     // Catch: Throwable -> L40
        r4.label = 3;     // Catch: Throwable -> L40
        if (r113.G(r114, r4) != r3) goto L37;
        return r3;
    L37:
        r7 = r24;
        r9 = r113;
        goto L38
    L39:
        r15 = r4;
        r0 = r3;
        r5 = r12;
        r13 = r11;
        r7 = r24;
        r16 = r10;
        r9 = r113;
        goto L22
    L42:
        Unit r115 = Unit.a;     // Catch: Throwable -> L15
        j.b(r22, null);
        return Unit.a;
    L15:
        th = th;
        r13 = r22;
        goto L56
    L11:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L12:
        Object r25 = this.L$5;
        r12 = (ChannelIterator) this.L$4;
        r22 = (ReceiveChannel) this.L$3;
        Function2<Object, Object, Object> r26 = (Function2) this.L$2;
        ChannelIterator<Object> r27 = (ChannelIterator) this.L$1;
        m r116 = (m) this.L$0;
        kotlin.n.b(r14);     // Catch: Throwable -> L15
        r113 = r116;
        r10 = r27;
        r24 = r26;
        r11 = r22;
        r23 = r25;
        r3 = r0;
        r4 = this;
        goto L50
    L17:
        ChannelIterator<Object> r28 = (ChannelIterator) this.L$4;
        ReceiveChannel<Object> r29 = (ReceiveChannel) this.L$3;
        Function2<Object, Object, Object> r30 = (Function2) this.L$2;
        ChannelIterator<Object> r31 = (ChannelIterator) this.L$1;
        m r32 = (m) this.L$0;
        kotlin.n.b(r14);     // Catch: Throwable -> L45
        r19 = r32;
        r20 = r31;
        r21 = r30;
        r22 = r29;
        r12 = r28;
        r3 = r0;
        r4 = this;
        goto L27
    L20:
        kotlin.n.b(r14);
        m r117 = (m) this.L$0;
        ChannelIterator<Object> r33 = this.$other.iterator();
        r13 = this.$this_zip;
        r7 = this.$transform;
        r9 = r117;
        r15 = this;
        r16 = r33;
        r5 = r13.iterator();     // Catch: Throwable -> L45
    L45:
        th = th;
        goto L56
    }
}
