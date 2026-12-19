package kotlinx.coroutines.flow.internal;

import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.q1;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final class r extends SharedFlowImpl<Integer> implements q1<Integer> {
    public r(int r4) {
        super(1, Integer.MAX_VALUE, BufferOverflow.DROP_OLDEST);
        c(Integer.valueOf(r4));
    }

    public final boolean Y(int r2) {
        monitor-enter(this);
        boolean r3 = c(Integer.valueOf(L().intValue() + r2));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }
}
