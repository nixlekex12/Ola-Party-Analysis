package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.JvmField;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public class x {

    @NotNull
    private static final AtomicIntegerFieldUpdater b = null;

    @Volatile
    private volatile int _handled;

    @JvmField
    @NotNull
    public final Throwable a;

    static {
        b = AtomicIntegerFieldUpdater.newUpdater(x.class, "_handled");
    }

    public x(@NotNull Throwable r1, boolean r2) {
        this.a = r1;
        this._handled = r2 ? 1 : 0;
    }

    public /* synthetic */ x(Throwable r1, boolean r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        this(r1, r2);
    }

    public final boolean a() {
        if (b.get(this) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean b() {
        return b.compareAndSet(this, 0, 1);
    }

    @NotNull
    public String toString() {
        return i0.a(this) + '[' + this.a + ']';
    }
}
