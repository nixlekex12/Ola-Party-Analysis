package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
/* synthetic */ class SafeCollectorKt$emitFun$1 extends FunctionReferenceImpl implements kotlin.jvm.functions.n<kotlinx.coroutines.flow.e<? super Object>, Object, kotlin.coroutines.c<? super Unit>, Object> {
    public static final SafeCollectorKt$emitFun$1 INSTANCE = null;

    static {
        INSTANCE = new SafeCollectorKt$emitFun$1();
    }

    SafeCollectorKt$emitFun$1() {
        super(3, kotlinx.coroutines.flow.e.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.n
    public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.flow.e<? super Object> r1, Object r2, kotlin.coroutines.c<? super Unit> r3) {
        return invoke2(r1, r2, r3);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull kotlinx.coroutines.flow.e<Object> r1, @Nullable Object r2, @NotNull kotlin.coroutines.c<? super Unit> r3) {
        return r1.emit(r2, r3);
    }
}
