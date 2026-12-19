package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.b1;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class TickerChannelsKt {
    public static final /* synthetic */ Object a(long r0, long r2, o r4, kotlin.coroutines.c r5) {
        return c(r0, r2, r4, r5);
    }

    public static final /* synthetic */ Object b(long r0, long r2, o r4, kotlin.coroutines.c r5) {
        return d(r0, r2, r4, r5);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x007d -> B:14:0x0034). Please report as a decompilation issue!!! */
    private static final Object c(long r6, long r8, o<? super Unit> r10, kotlin.coroutines.c<? super Unit> r11) {
        if ((r11 instanceof TickerChannelsKt$fixedDelayTicker$1) == false) goto L7;
        TickerChannelsKt$fixedDelayTicker$1 r0 = (TickerChannelsKt$fixedDelayTicker$1) r11;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r12 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L19;
        if (r3 == 1) goto L18;
        if (r3 == 2) goto L17;
        if (r3 != 3) goto L16;
        r6 = r0.J$0;
        o<? super Unit> r9 = (o) r0.L$0;
        kotlin.n.b(r12);
    L14:
        r10 = r9;
    L22:
        Unit r13 = Unit.a;
        r0.L$0 = r10;
        r0.J$0 = r6;
        r0.label = 2;
        if (r10.G(r13, r0) != r2) goto L25;
        return r2;
    L25:
        r9 = r10;
    L26:
        r0.L$0 = r9;
        r0.J$0 = r6;
        r0.label = 3;
        if (DelayKt.b(r6, r0) != r2) goto L14;
        return r2;
    L16:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L17:
        r6 = r0.J$0;
        r9 = (o) r0.L$0;
        kotlin.n.b(r12);
        goto L26
    L18:
        r6 = r0.J$0;
        r10 = (o) r0.L$0;
        kotlin.n.b(r12);
        goto L22
    L19:
        kotlin.n.b(r12);
        r0.L$0 = r10;
        r0.J$0 = r6;
        r0.label = 1;
        if (DelayKt.b(r8, r0) != r2) goto L22;
        return r2;
    L7:
        r0 = new TickerChannelsKt$fixedDelayTicker$1(r11);
        goto L8
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00e3 -> B:18:0x0052). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00fc -> B:18:0x0052). Please report as a decompilation issue!!! */
    private static final Object d(long r18, long r20, o<? super Unit> r22, kotlin.coroutines.c<? super Unit> r23) {
        if ((r23 instanceof TickerChannelsKt$fixedPeriodTicker$1) == false) goto L7;
        TickerChannelsKt$fixedPeriodTicker$1 r1 = (TickerChannelsKt$fixedPeriodTicker$1) r23;
        int r2 = r1.label;
        if ((r2 & Integer.MIN_VALUE) == 0) goto L7;
        r1.label = r2 - Integer.MIN_VALUE;
    L8:
        Object r0 = r1.result;
        Object r3 = kotlin.coroutines.intrinsics.a.d();
        int r4 = r1.label;
        if (r4 == 0) goto L21;
        if (r4 == 1) goto L20;
        if (r4 == 2) goto L19;
        if (r4 == 3) goto L17;
        if (r4 != 4) goto L16;
        long r7 = r1.J$1;
        long r9 = r1.J$0;
        o r5 = (o) r1.L$0;
        kotlin.n.b(r0);
    L18:
        long r16 = r7;
        long r8 = r9;
        long r10 = r16;
        o r6 = r5;
    L26:
        long r11 = r8 + r10;
        Unit r12 = Unit.a;
        r1.L$0 = r6;
        r1.J$0 = r11;
        r1.J$1 = r10;
        r1.label = 2;
        if (r6.G(r12, r1) != r3) goto L29;
        return r3;
    L29:
        r5 = r6;
        r7 = r10;
        r9 = r11;
    L30:
        kotlinx.coroutines.c.a();
        long r13 = System.nanoTime();
        long r14 = kotlin.ranges.l.d(r9 - r13, 0);
        if (r14 == 0) goto L33;
    L38:
        long r15 = b1.c(r14);
        r1.L$0 = r5;
        r1.J$0 = r9;
        r1.J$1 = r7;
        r1.label = 4;
        if (DelayKt.b(r15, r1) != r3) goto L18;
        return r3;
    L33:
        if (r7 == 0) goto L38;
        long r17 = r7 - ((r13 - r9) % r7);
        r9 = r13 + r17;
        long r19 = b1.c(r17);
        r1.L$0 = r5;
        r1.J$0 = r9;
        r1.J$1 = r7;
        r1.label = 3;
        if (DelayKt.b(r19, r1) != r3) goto L18;
        return r3;
    L16:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L17:
        r7 = r1.J$1;
        r9 = r1.J$0;
        r5 = (o) r1.L$0;
        kotlin.n.b(r0);
        goto L18
    L19:
        r7 = r1.J$1;
        r9 = r1.J$0;
        r5 = (o) r1.L$0;
        kotlin.n.b(r0);
        goto L30
    L20:
        r8 = r1.J$1;
        long r21 = r1.J$0;
        o r24 = (o) r1.L$0;
        kotlin.n.b(r0);
        r6 = r24;
        long r110 = r21;
    L25:
        r10 = b1.d(r110);
        goto L26
    L21:
        kotlin.n.b(r0);
        kotlinx.coroutines.c.a();
        long r25 = System.nanoTime() + b1.d(r20);
        r6 = r22;
        r1.L$0 = r6;
        r110 = r18;
        r1.J$0 = r110;
        r1.J$1 = r25;
        r1.label = 1;
        if (DelayKt.b(r20, r1) != r3) goto L24;
        return r3;
    L24:
        r8 = r25;
    L7:
        r1 = new TickerChannelsKt$fixedPeriodTicker$1(r23);
        goto L8
    }
}
