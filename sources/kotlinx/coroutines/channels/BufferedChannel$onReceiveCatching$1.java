package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
/* synthetic */ class BufferedChannel$onReceiveCatching$1 extends FunctionReferenceImpl implements kotlin.jvm.functions.n<BufferedChannel<?>, kotlinx.coroutines.selects.k<?>, Object, Unit> {
    public static final BufferedChannel$onReceiveCatching$1 INSTANCE = null;

    static {
        INSTANCE = new BufferedChannel$onReceiveCatching$1();
    }

    BufferedChannel$onReceiveCatching$1() {
        super(3, BufferedChannel.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    @Override // kotlin.jvm.functions.n
    public /* bridge */ /* synthetic */ Unit invoke(BufferedChannel<?> r1, kotlinx.coroutines.selects.k<?> r2, Object r3) {
        invoke2(r1, r2, r3);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull BufferedChannel<?> r1, @NotNull kotlinx.coroutines.selects.k<?> r2, @Nullable Object r3) {
        BufferedChannel.A(r1, r2, r3);
    }
}
