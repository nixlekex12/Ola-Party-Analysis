package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.jvm.Volatile;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class h2 implements Function1<Throwable, Unit> {

    @NotNull
    private static final AtomicIntegerFieldUpdater d = null;

    @Volatile
    private volatile int _state;

    @NotNull
    private final l1 a;
    private final Thread b;

    @Nullable
    private t0 c;

    static {
        d = AtomicIntegerFieldUpdater.newUpdater(h2.class, "_state");
    }

    public h2(@NotNull l1 r1) {
        this.a = r1;
        this.b = Thread.currentThread();
    }

    private final Void b(int r4) {
        throw new IllegalStateException(("Illegal state " + r4).toString());
    }

    public final void a() {
        AtomicIntegerFieldUpdater r0 = d;
    L3:
        int r1 = r0.get(this);
        if (r1 != 0) goto L6;
        if (d.compareAndSet(this, r1, 1) == false) goto L3;
        t0 r2 = this.c;
        if (r2 == null) goto L26;
        r2.dispose();
        return;
    L26:
        return;
    L6:
        if (r1 == 2) goto L3;
        if (r1 != 3) goto L11;
        Thread.interrupted();
        return;
    L11:
        b(r1);
        throw new KotlinNothingValueException();
    }

    public void c(@Nullable Throwable r5) {
        AtomicIntegerFieldUpdater r6 = d;
    L3:
        int r0 = r6.get(this);
        if (r0 != 0) goto L6;
        AtomicIntegerFieldUpdater r3 = d;
        if (r3.compareAndSet(this, r0, 2) == false) goto L3;
        this.b.interrupt();
        r3.set(this, 3);
        return;
    L6:
        if (r0 == 1) goto L12;
        if (r0 == 2) goto L20;
        if (r0 == 3) goto L21;
        b(r0);
        throw new KotlinNothingValueException();
    L21:
        return;
    L20:
        return;
    }

    public final void d() {
        this.c = this.a.C(true, true, this);
        AtomicIntegerFieldUpdater r0 = d;
    L3:
        int r1 = r0.get(this);
        if (r1 != 0) goto L6;
        if (d.compareAndSet(this, r1, 0) == false) goto L3;
        return;
    L6:
        if (r1 != 2) goto L8;
        return;
    L8:
        if (r1 == 3) goto L19;
        b(r1);
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable r1) {
        c(r1);
        return Unit.a;
    }
}
