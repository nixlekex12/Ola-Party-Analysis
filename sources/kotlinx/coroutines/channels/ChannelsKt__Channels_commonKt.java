package kotlinx.coroutines.channels;

import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.u;
import kotlinx.coroutines.c1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final /* synthetic */ class ChannelsKt__Channels_commonKt {
    @PublishedApi
    public static final void a(@NotNull ReceiveChannel<?> r2, @Nullable Throwable r3) {
        CancellationException r0 = null;
        if (r3 != null) goto L5;
    L9:
        r2.b(r0);
        return;
    L5:
        if ((r3 instanceof CancellationException) == false) goto L7;
        r0 = (CancellationException) r3;
    L7:
        if (r0 != null) goto L9;
        r0 = c1.a("Channel was consumed, consumer had failed", r3);
        goto L9
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0062 -> B:14:0x0038). Please report as a decompilation issue!!! */
    @Deprecated
    @Nullable
    public static final <E> Object b(@NotNull b<E> r6, @NotNull Function1<? super E, Unit> r7, @NotNull kotlin.coroutines.c<? super Unit> r8) {
        if ((r8 instanceof ChannelsKt__Channels_commonKt$consumeEach$3) == false) goto L7;
        ChannelsKt__Channels_commonKt$consumeEach$3 r0 = (ChannelsKt__Channels_commonKt$consumeEach$3) r8;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r9 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L19;
        if (r3 != 1) goto L18;
        ChannelIterator r10 = (ChannelIterator) r0.L$2;
        ReceiveChannel<E> r11 = (ReceiveChannel) r0.L$1;
        Function1<? super E, Unit> r4 = (Function1) r0.L$0;
        kotlin.n.b(r9);     // Catch: Throwable -> L15
        ChannelsKt__Channels_commonKt$consumeEach$3 r5 = r0;
        ReceiveChannel<E> r12 = r11;
        r7 = r4;
    L14:
        Object r13 = r2;
        ChannelsKt__Channels_commonKt$consumeEach$3 r14 = r5;
    L32:
        Throwable th = th;
        r11 = r12;
    L38:
        u.b(1);
        ReceiveChannel.DefaultImpls.a(r11, null, 1, null);
        u.a(1);
        throw th;
    L27:
        if (((Boolean) r9).booleanValue() == false) goto L29;
        r7.invoke((Object) r10.next());     // Catch: Throwable -> L32
        ReceiveChannel<E> r15 = r12;
        r0 = r14;
        r2 = r13;
    L42:
        r0.L$0 = r7;     // Catch: Throwable -> L34
        r0.L$1 = r15;     // Catch: Throwable -> L34
        r0.L$2 = r10;     // Catch: Throwable -> L34
        r0.label = 1;     // Catch: Throwable -> L34
        Object r16 = r10.a(r0);     // Catch: Throwable -> L34
        if (r16 != r2) goto L25;
        return r2;
    L25:
        r5 = r0;
        r12 = r15;
        r9 = r16;
    L34:
        th = th;
        r11 = r15;
        goto L38
    L29:
        Unit r17 = Unit.a;     // Catch: Throwable -> L32
        u.b(1);
        ReceiveChannel.DefaultImpls.a(r12, null, 1, null);
        u.a(1);
        return Unit.a;
    L15:
        th = th;
        goto L38
    L18:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L19:
        kotlin.n.b(r9);
        ReceiveChannel<E> r18 = r6.l();
        r15 = r18;
        r10 = r18.iterator();     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        r11 = r18;
        th = th;
    L7:
        r0 = new ChannelsKt__Channels_commonKt$consumeEach$3(r8);
        goto L8
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0059 -> B:25:0x005c). Please report as a decompilation issue!!! */
    @Nullable
    public static final <E> Object c(@NotNull ReceiveChannel<? extends E> r6, @NotNull Function1<? super E, Unit> r7, @NotNull kotlin.coroutines.c<? super Unit> r8) {
        if ((r8 instanceof ChannelsKt__Channels_commonKt$consumeEach$1) == false) goto L7;
        ChannelsKt__Channels_commonKt$consumeEach$1 r0 = (ChannelsKt__Channels_commonKt$consumeEach$1) r8;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r9 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L18;
        if (r3 != 1) goto L17;
        ChannelIterator r10 = (ChannelIterator) r0.L$2;
        ReceiveChannel<? extends E> r11 = (ReceiveChannel) r0.L$1;
        Function1<? super E, Unit> r4 = (Function1) r0.L$0;
        kotlin.n.b(r9);     // Catch: Throwable -> L14
    L26:
        if (((Boolean) r9).booleanValue() == false) goto L28;
        r4.invoke((Object) r10.next());     // Catch: Throwable -> L14
        Function1<? super E, Unit> r12 = r4;
    L21:
        r0.L$0 = r12;     // Catch: Throwable -> L14
        r0.L$1 = r11;     // Catch: Throwable -> L14
        r0.L$2 = r10;     // Catch: Throwable -> L14
        r0.label = 1;     // Catch: Throwable -> L14
        Object r5 = r10.a(r0);     // Catch: Throwable -> L14
        if (r5 != r2) goto L24;
        return r2;
    L24:
        r4 = r12;
        r9 = r5;
        goto L26
    L28:
        Unit r13 = Unit.a;     // Catch: Throwable -> L14
        u.b(1);
        j.b(r11, null);
        u.a(1);
        return Unit.a;
    L14:
        Throwable th = th;
    L37:
        throw th;     // Catch: Throwable -> L34
    L34:
        th = move-exception;
        u.b(1);
        j.b(r11, th);
        u.a(1);
        throw th;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        kotlin.n.b(r9);
        r11 = r6;
        r10 = r6.iterator();     // Catch: Throwable -> L31
        r12 = r7;
    L31:
        th = move-exception;
        r11 = r6;
        th = th;
    L7:
        r0 = new ChannelsKt__Channels_commonKt$consumeEach$1(r8);
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0064 -> B:25:0x0067). Please report as a decompilation issue!!! */
    @Nullable
    public static final <E> Object d(@NotNull ReceiveChannel<? extends E> r8, @NotNull kotlin.coroutines.c<? super List<? extends E>> r9) {
        if ((r9 instanceof ChannelsKt__Channels_commonKt$toList$1) == false) goto L7;
        ChannelsKt__Channels_commonKt$toList$1 r0 = (ChannelsKt__Channels_commonKt$toList$1) r9;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r10 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L18;
        if (r3 != 1) goto L17;
        ChannelIterator r11 = (ChannelIterator) r0.L$3;
        ReceiveChannel<? extends E> r4 = (ReceiveChannel) r0.L$2;
        List r5 = (List) r0.L$1;
        List r6 = (List) r0.L$0;
        kotlin.n.b(r10);     // Catch: Throwable -> L14
        ?? r7 = r5;
        List r12 = r6;
    L27:
        if (((Boolean) r10).booleanValue() == false) goto L29;
        r7.add(r11.next());     // Catch: Throwable -> L14
        ReceiveChannel<? extends E> r13 = r4;
        ?? r14 = r7;
        List r15 = r12;
    L40:
        r0.L$0 = r15;     // Catch: Throwable -> L32
        r0.L$1 = r14;     // Catch: Throwable -> L32
        r0.L$2 = r13;     // Catch: Throwable -> L32
        r0.L$3 = r11;     // Catch: Throwable -> L32
        r0.label = 1;     // Catch: Throwable -> L32
        Object r16 = r11.a(r0);     // Catch: Throwable -> L32
        if (r16 != r2) goto L24;
        return r2;
    L24:
        r4 = r13;
        r10 = r16;
        r7 = r14;
        r12 = r15;
    L32:
        Throwable th = th;
    L46:
        throw th;     // Catch: Throwable -> L37
    L37:
        th = move-exception;
        j.b(r13, th);
        throw th;
    L29:
        Unit r17 = Unit.a;     // Catch: Throwable -> L14
        j.b(r4, null);
        return r.a(r12);
    L14:
        th = th;
        r13 = r4;
        goto L46
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        kotlin.n.b(r10);
        List r18 = r.c();
        List r19 = r18;
        r15 = r19;
        r13 = r8;
        r11 = r8.iterator();     // Catch: Throwable -> L34
        r14 = r19;
    L34:
        th = move-exception;
        r13 = r8;
        th = th;
    L7:
        r0 = new ChannelsKt__Channels_commonKt$toList$1(r9);
        goto L8
    }
}
