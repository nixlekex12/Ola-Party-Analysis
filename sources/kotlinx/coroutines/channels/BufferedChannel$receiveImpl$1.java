package kotlinx.coroutines.channels;

import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class BufferedChannel$receiveImpl$1 extends Lambda implements kotlin.jvm.functions.n {
    public static final BufferedChannel$receiveImpl$1 INSTANCE = null;

    static {
        INSTANCE = new BufferedChannel$receiveImpl$1();
    }

    public BufferedChannel$receiveImpl$1() {
        super(3);
    }

    @Override // kotlin.jvm.functions.n
    public /* bridge */ /* synthetic */ Object invoke(Object r3, Object r4, Object r5) {
        return invoke((i) r3, ((Number) r4).intValue(), ((Number) r5).longValue());
    }

    @NotNull
    public final Void invoke(@NotNull i<Object> r1, int r2, long r3) {
        throw new IllegalStateException("unexpected".toString());
    }
}
