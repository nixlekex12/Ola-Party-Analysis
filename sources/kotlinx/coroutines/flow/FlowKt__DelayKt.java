package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final /* synthetic */ class FlowKt__DelayKt {
    @NotNull
    public static final ReceiveChannel<Unit> a(@NotNull kotlinx.coroutines.g0 r10, long r11, long r13) {
        boolean r0 = true;
        if (r11 < 0) goto L5;
        boolean r8 = true;
    L7:
        if (r8 == false) goto L18;
        if (r13 >= 0) goto L12;
        r0 = false;
    L12:
        if (r0 == false) goto L16;
        return ProduceKt.d(r10, null, 0, new FlowKt__DelayKt$fixedPeriodTicker$3(r13, r11, null), 1, null);
    L16:
        throw new IllegalArgumentException(("Expected non-negative initial delay, but has " + r13 + " ms").toString());
    L18:
        throw new IllegalArgumentException(("Expected non-negative delay, but has " + r11 + " ms").toString());
    L5:
        r8 = false;
        goto L7
    }

    public static /* synthetic */ ReceiveChannel b(kotlinx.coroutines.g0 r0, long r1, long r3, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L6;
        r3 = r1;
    L6:
        return f.p(r0, r1, r3);
    }
}
