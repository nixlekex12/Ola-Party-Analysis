package kotlinx.coroutines.debug.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class DebugProbesImpl$dumpCoroutinesSynchronized$2 extends Lambda implements Function1<c.a<?>, Boolean> {
    public static final DebugProbesImpl$dumpCoroutinesSynchronized$2 INSTANCE = null;

    static {
        INSTANCE = new DebugProbesImpl$dumpCoroutinesSynchronized$2();
    }

    DebugProbesImpl$dumpCoroutinesSynchronized$2() {
        super(1);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Boolean invoke2(@NotNull c.a<?> r2) {
        return Boolean.valueOf(!c.b(c.a, r2));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(c.a<?> r1) {
        return invoke2(r1);
    }
}
