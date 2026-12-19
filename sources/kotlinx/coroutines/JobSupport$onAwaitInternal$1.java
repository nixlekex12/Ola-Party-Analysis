package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final /* synthetic */ class JobSupport$onAwaitInternal$1 extends FunctionReferenceImpl implements kotlin.jvm.functions.n<r1, kotlinx.coroutines.selects.k<?>, Object, Unit> {
    public static final JobSupport$onAwaitInternal$1 INSTANCE = null;

    static {
        INSTANCE = new JobSupport$onAwaitInternal$1();
    }

    JobSupport$onAwaitInternal$1() {
        super(3, r1.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    @Override // kotlin.jvm.functions.n
    public /* bridge */ /* synthetic */ Unit invoke(r1 r1, kotlinx.coroutines.selects.k<?> r2, Object r3) {
        invoke2(r1, r2, r3);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull r1 r1, @NotNull kotlinx.coroutines.selects.k<?> r2, @Nullable Object r3) {
        r1.L(r1, r2, r3);
    }
}
