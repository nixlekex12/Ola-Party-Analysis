package androidx.lifecycle;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.s0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public final class v extends CoroutineDispatcher {

    @JvmField
    @NotNull
    public final e c;

    public v() {
        this.c = new e();
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void b0(@NotNull CoroutineContext r2, @NotNull Runnable r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "block");
        this.c.c(r2, r3);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public boolean d0(@NotNull CoroutineContext r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        if (s0.c().f0().d0(r2) == false) goto L6;
        return true;
    L6:
        return !this.c.b();
    }
}
