package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class z<T> extends kotlinx.coroutines.a<T> implements kotlin.coroutines.jvm.internal.c {

    @JvmField
    @NotNull
    public final kotlin.coroutines.c<T> d;

    /* JADX WARN: Multi-variable type inference failed */
    public z(@NotNull CoroutineContext r2, @NotNull kotlin.coroutines.c<? super T> r3) {
        super(r2, true, true);
        this.d = r3;
    }

    @Override // kotlinx.coroutines.r1
    protected void P(@Nullable Object r4) {
        i.c(kotlin.coroutines.intrinsics.a.c(this.d), kotlinx.coroutines.a0.a(r4, this.d), null, 2, null);
    }

    @Override // kotlinx.coroutines.a
    protected void X0(@Nullable Object r2) {
        kotlin.coroutines.c<T> r0 = this.d;
        r0.resumeWith(kotlinx.coroutines.a0.a(r2, r0));
    }

    @Override // kotlin.coroutines.jvm.internal.c
    @Nullable
    public final kotlin.coroutines.jvm.internal.c getCallerFrame() {
        kotlin.coroutines.c<T> r0 = this.d;
        if ((r0 instanceof kotlin.coroutines.jvm.internal.c) == true) goto L7;
        return null;
    L7:
        return (kotlin.coroutines.jvm.internal.c) r0;
    }

    @Override // kotlin.coroutines.jvm.internal.c
    @Nullable
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlinx.coroutines.r1
    protected final boolean t0() {
        return true;
    }
}
