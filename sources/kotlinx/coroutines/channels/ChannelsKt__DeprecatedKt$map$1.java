package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$map$1", f = "Deprecated.kt", l = {487, 333, 333}, m = "invokeSuspend")
@SourceDebugExtension
final class ChannelsKt__DeprecatedKt$map$1 extends SuspendLambda implements Function2<m<Object>, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ ReceiveChannel<Object> $this_map;
    final /* synthetic */ Function2<Object, kotlin.coroutines.c<Object>, Object> $transform;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* JADX WARN: Multi-variable type inference failed */
    ChannelsKt__DeprecatedKt$map$1(ReceiveChannel<Object> r1, Function2<Object, ? super kotlin.coroutines.c<Object>, ? extends Object> r2, kotlin.coroutines.c<? super ChannelsKt__DeprecatedKt$map$1> r3) {
        this.$this_map = r1;
        this.$transform = r2;
        super(2, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r4, @NotNull kotlin.coroutines.c<?> r5) {
        ChannelsKt__DeprecatedKt$map$1 r0 = new ChannelsKt__DeprecatedKt$map$1(this.$this_map, this.$transform, r5);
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
        return ((ChannelsKt__DeprecatedKt$map$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00c3 -> B:22:0x0076). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r13) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L20;
        if (r1 == 1) goto L17;
        if (r1 == 2) goto L12;
        if (r1 != 3) goto L11;
        ChannelIterator<Object> r2 = (ChannelIterator) this.L$3;
        ReceiveChannel<Object> r6 = (ReceiveChannel) this.L$2;
        Function2<Object, kotlin.coroutines.c<Object>, Object> r7 = (Function2) this.L$1;
        m r8 = (m) this.L$0;
        kotlin.n.b(r13);     // Catch: Throwable -> L39
        m r14 = r8;
        ChannelsKt__DeprecatedKt$map$1 r9 = this;
    L22:
        r9.L$0 = r14;     // Catch: Throwable -> L39
        r9.L$1 = r7;     // Catch: Throwable -> L39
        r9.L$2 = r6;     // Catch: Throwable -> L39
        r9.L$3 = r2;     // Catch: Throwable -> L39
        r9.label = 1;     // Catch: Throwable -> L39
        Object r10 = r2.a(r9);     // Catch: Throwable -> L39
        if (r10 != r0) goto L25;
        return r0;
    L25:
        ChannelsKt__DeprecatedKt$map$1 r11 = r9;
        m r12 = r14;
        r13 = r10;
        ChannelsKt__DeprecatedKt$map$1 r15 = r11;
    L27:
        if (((Boolean) r13).booleanValue() == false) goto L36;
        Object r16 = r2.next();     // Catch: Throwable -> L39
        r15.L$0 = r12;     // Catch: Throwable -> L39
        r15.L$1 = r7;     // Catch: Throwable -> L39
        r15.L$2 = r6;     // Catch: Throwable -> L39
        r15.L$3 = r2;     // Catch: Throwable -> L39
        r15.L$4 = r12;     // Catch: Throwable -> L39
        r15.label = 2;     // Catch: Throwable -> L39
        r13 = r7.invoke(r16, r15);     // Catch: Throwable -> L39
        if (r13 != r0) goto L31;
        return r0;
    L31:
        ChannelsKt__DeprecatedKt$map$1 r17 = r15;
        m r18 = r12;
        Function2<Object, kotlin.coroutines.c<Object>, Object> r19 = r7;
        ReceiveChannel<Object> r20 = r6;
        ChannelIterator<Object> r21 = r2;
        m r3 = r18;
    L32:
        r17.L$0 = r18;     // Catch: Throwable -> L15
        r17.L$1 = r19;     // Catch: Throwable -> L15
        r17.L$2 = r20;     // Catch: Throwable -> L15
        r17.L$3 = r21;     // Catch: Throwable -> L15
        r17.L$4 = null;     // Catch: Throwable -> L15
        r17.label = 3;     // Catch: Throwable -> L15
        if (r3.G(r13, r17) != r0) goto L35;
        return r0;
    L35:
        r2 = r21;
        r6 = r20;
        r7 = r19;
        r14 = r18;
        r9 = r17;
    L15:
        th = th;
        r6 = r20;
    L46:
        throw th;     // Catch: Throwable -> L41
    L41:
        th = move-exception;
        j.b(r6, th);
        throw th;
    L36:
        Unit r110 = Unit.a;     // Catch: Throwable -> L39
        j.b(r6, null);
        return Unit.a;
    L11:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L12:
        r3 = (m) this.L$4;
        r21 = (ChannelIterator) this.L$3;
        r20 = (ReceiveChannel) this.L$2;
        r19 = (Function2) this.L$1;
        r18 = (m) this.L$0;
        kotlin.n.b(r13);     // Catch: Throwable -> L15
        r17 = this;
        goto L32
    L17:
        r2 = (ChannelIterator) this.L$3;
        r6 = (ReceiveChannel) this.L$2;
        r7 = (Function2) this.L$1;
        r12 = (m) this.L$0;
        kotlin.n.b(r13);     // Catch: Throwable -> L39
        r15 = this;
        goto L27
    L20:
        kotlin.n.b(r13);
        r14 = (m) this.L$0;
        r6 = this.$this_map;
        Function2<Object, kotlin.coroutines.c<Object>, Object> r4 = this.$transform;
        r9 = this;
        r7 = r4;
        r2 = r6.iterator();     // Catch: Throwable -> L39
    L39:
        th = th;
        goto L46
    }
}
