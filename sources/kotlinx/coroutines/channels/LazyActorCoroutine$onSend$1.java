package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
/* synthetic */ class LazyActorCoroutine$onSend$1 extends FunctionReferenceImpl implements kotlin.jvm.functions.n<LazyActorCoroutine<?>, kotlinx.coroutines.selects.k<?>, Object, Unit> {
    public static final LazyActorCoroutine$onSend$1 INSTANCE = null;

    static {
        INSTANCE = new LazyActorCoroutine$onSend$1();
    }

    LazyActorCoroutine$onSend$1() {
        super(3, LazyActorCoroutine.class, "onSendRegFunction", "onSendRegFunction(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    @Override // kotlin.jvm.functions.n
    public /* bridge */ /* synthetic */ Unit invoke(LazyActorCoroutine<?> r1, kotlinx.coroutines.selects.k<?> r2, Object r3) {
        invoke2(r1, r2, r3);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull LazyActorCoroutine<?> r1, @NotNull kotlinx.coroutines.selects.k<?> r2, @Nullable Object r3) {
        LazyActorCoroutine.d1(r1, r2, r3);
    }
}
