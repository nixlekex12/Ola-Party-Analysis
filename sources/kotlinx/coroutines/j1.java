package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Unit;
import kotlin.jvm.Volatile;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class j1 extends m1 {

    @NotNull
    private static final AtomicIntegerFieldUpdater g = null;

    @Volatile
    private volatile int _invoked;

    @NotNull
    private final Function1<Throwable, Unit> f;

    static {
        g = AtomicIntegerFieldUpdater.newUpdater(j1.class, "_invoked");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public j1(@NotNull Function1<? super Throwable, Unit> r1) {
        this.f = r1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable r1) {
        q(r1);
        return Unit.a;
    }

    @Override // kotlinx.coroutines.z
    public void q(@Nullable Throwable r4) {
        if (g.compareAndSet(this, 0, 1) == false) goto L6;
        this.f.invoke(r4);
        return;
    }
}
