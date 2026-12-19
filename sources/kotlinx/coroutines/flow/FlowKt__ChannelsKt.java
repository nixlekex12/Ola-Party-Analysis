package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.ReceiveChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final /* synthetic */ class FlowKt__ChannelsKt {
    public static final /* synthetic */ Object a(e r0, ReceiveChannel r1, boolean r2, kotlin.coroutines.c r3) {
        return c(r0, r1, r2, r3);
    }

    @Nullable
    public static final <T> Object b(@NotNull e<? super T> r1, @NotNull ReceiveChannel<? extends T> r2, @NotNull kotlin.coroutines.c<? super Unit> r3) {
        Object r4 = c(r1, r2, true, r3);
        if (r4 != kotlin.coroutines.intrinsics.a.d()) goto L6;
        return r4;
    L6:
        return Unit.a;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0090 -> B:14:0x0039). Please report as a decompilation issue!!! */
    private static final <T> Object c(e<? super T> r7, ReceiveChannel<? extends T> r8, boolean r9, kotlin.coroutines.c<? super Unit> r10) {
        if ((r10 instanceof FlowKt__ChannelsKt$emitAllImpl$1) == false) goto L7;
        FlowKt__ChannelsKt$emitAllImpl$1 r0 = (FlowKt__ChannelsKt$emitAllImpl$1) r10;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r11 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L20;
        if (r3 == 1) goto L17;
        if (r3 != 2) goto L16;
        r9 = r0.Z$0;
        ChannelIterator<? extends T> r12 = (ChannelIterator) r0.L$2;
        r8 = (ReceiveChannel) r0.L$1;
        e<? super T> r4 = (e) r0.L$0;
        kotlin.n.b(r11);     // Catch: Throwable -> L35
    L14:
        ChannelIterator<? extends T> r13 = r12;
        r7 = r4;
    L22:
        r0.L$0 = r7;     // Catch: Throwable -> L35
        r0.L$1 = r8;     // Catch: Throwable -> L35
        r0.L$2 = r13;     // Catch: Throwable -> L35
        r0.Z$0 = r9;     // Catch: Throwable -> L35
        r0.label = 1;     // Catch: Throwable -> L35
        Object r5 = r13.a(r0);     // Catch: Throwable -> L35
        if (r5 != r2) goto L25;
        return r2;
    L25:
        r4 = r7;
        r12 = r13;
        r11 = r5;
    L27:
        if (((Boolean) r11).booleanValue() == false) goto L31;
        T r14 = r12.next();     // Catch: Throwable -> L35
        r0.L$0 = r4;     // Catch: Throwable -> L35
        r0.L$1 = r8;     // Catch: Throwable -> L35
        r0.L$2 = r12;     // Catch: Throwable -> L35
        r0.Z$0 = r9;     // Catch: Throwable -> L35
        r0.label = 2;     // Catch: Throwable -> L35
        if (r4.emit(r14, r0) != r2) goto L14;
        return r2;
    L31:
        if (r9 == false) goto L34;
        kotlinx.coroutines.channels.j.b(r8, null);
    L34:
        return Unit.a;
    L16:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L17:
        r9 = r0.Z$0;
        r12 = (ChannelIterator) r0.L$2;
        r8 = (ReceiveChannel) r0.L$1;
        r4 = (e) r0.L$0;
        kotlin.n.b(r11);     // Catch: Throwable -> L35
        goto L27
    L20:
        kotlin.n.b(r11);
        f.k(r7);
        r13 = r8.iterator();     // Catch: Throwable -> L35
    L35:
        th = move-exception;
        throw th;     // Catch: Throwable -> L37
    L37:
        th = move-exception;
        if (r9 == false) goto L40;
        kotlinx.coroutines.channels.j.b(r8, th);
    L40:
        throw th;
    L7:
        r0 = new FlowKt__ChannelsKt$emitAllImpl$1(r10);
        goto L8
    }

    @NotNull
    public static final <T> ReceiveChannel<T> d(@NotNull d<? extends T> r0, @NotNull kotlinx.coroutines.g0 r1) {
        return kotlinx.coroutines.flow.internal.d.b(r0).l(r1);
    }
}
