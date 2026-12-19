package kotlinx.coroutines.channels;

import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class BufferedChannel$sendImpl$1 extends Lambda implements kotlin.jvm.functions.o {
    public static final BufferedChannel$sendImpl$1 INSTANCE = null;

    static {
        INSTANCE = new BufferedChannel$sendImpl$1();
    }

    public BufferedChannel$sendImpl$1() {
        super(4);
    }

    @Override // kotlin.jvm.functions.o
    public /* bridge */ /* synthetic */ Object invoke(Object r7, Object r8, Object r9, Object r10) {
        return invoke((i) r7, ((Number) r8).intValue(), r9, ((Number) r10).longValue());
    }

    @NotNull
    public final Void invoke(@NotNull i<Object> r1, int r2, Object r3, long r4) {
        throw new IllegalStateException("unexpected".toString());
    }
}
