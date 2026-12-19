package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class SafeCollectorKt {

    @NotNull
    private static final kotlin.jvm.functions.n<kotlinx.coroutines.flow.e<Object>, Object, kotlin.coroutines.c<? super Unit>, Object> a = null;

    static {
        SafeCollectorKt$emitFun$1 r0 = SafeCollectorKt$emitFun$1.INSTANCE;
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.Function3<kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>, kotlin.Any?, kotlin.coroutines.Continuation<kotlin.Unit>, kotlin.Any?>");
        a = (kotlin.jvm.functions.n) e0.f(r0, 3);
    }

    public static final /* synthetic */ kotlin.jvm.functions.n a() {
        return a;
    }
}
