package kotlinx.coroutines.channels;

import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
/* synthetic */ class BufferedChannel$onSend$2 extends FunctionReferenceImpl implements kotlin.jvm.functions.n<BufferedChannel<?>, Object, Object, Object> {
    public static final BufferedChannel$onSend$2 INSTANCE = null;

    static {
        INSTANCE = new BufferedChannel$onSend$2();
    }

    BufferedChannel$onSend$2() {
        super(3, BufferedChannel.class, "processResultSelectSend", "processResultSelectSend(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.n
    public /* bridge */ /* synthetic */ Object invoke(BufferedChannel<?> r1, Object r2, Object r3) {
        return invoke2(r1, r2, r3);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull BufferedChannel<?> r1, @Nullable Object r2, @Nullable Object r3) {
        return BufferedChannel.x(r1, r2, r3);
    }
}
