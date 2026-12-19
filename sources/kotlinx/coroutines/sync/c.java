package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.a0;
import kotlinx.coroutines.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final class c extends a0<c> {

    @NotNull
    private final AtomicReferenceArray f;

    public c(long r1, @Nullable c r3, int r4) {
        super(r1, r3, r4);
        this.f = new AtomicReferenceArray(SemaphoreKt.f());
    }

    @Override // kotlinx.coroutines.internal.a0
    public int n() {
        return SemaphoreKt.f();
    }

    @Override // kotlinx.coroutines.internal.a0
    public void o(int r1, @Nullable Throwable r2, @NotNull CoroutineContext r3) {
        d0 r4 = SemaphoreKt.c();
        r().set(r1, r4);
        p();
    }

    @NotNull
    public final AtomicReferenceArray r() {
        return this.f;
    }

    @NotNull
    public String toString() {
        return "SemaphoreSegment[id=" + this.c + ", hashCode=" + hashCode() + ']';
    }
}
