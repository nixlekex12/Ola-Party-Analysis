package kotlinx.coroutines;

import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class i2<U, T extends U> extends kotlinx.coroutines.internal.z<T> implements Runnable {

    @JvmField
    public final long f;

    public i2(long r2, @NotNull kotlin.coroutines.c<? super U> r4) {
        super(r4.getContext(), r4);
        this.f = r2;
    }

    @Override // java.lang.Runnable
    public void run() {
        U(TimeoutKt.a(this.f, DelayKt.c(getContext()), this));
    }

    @Override // kotlinx.coroutines.a, kotlinx.coroutines.r1
    @NotNull
    public String z0() {
        return super.z0() + "(timeMillis=" + this.f + ')';
    }
}
