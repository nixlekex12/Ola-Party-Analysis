package kotlinx.coroutines.internal;

import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.v1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class u {
    private static final boolean a = true;

    static {
    }

    private static final v a(Throwable r1, String r2) {
        if (a == true) goto L5;
        if (r1 == null) goto L8;
        throw r1;
    L8:
        d();
        throw new KotlinNothingValueException();
    L5:
        return new v(r1, r2);
    }

    static /* synthetic */ v b(Throwable r1, String r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = null;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = null;
    L9:
        return a(r1, r2);
    }

    @InternalCoroutinesApi
    public static final boolean c(@NotNull v1 r0) {
        return r0.f0() instanceof v;
    }

    @NotNull
    public static final Void d() {
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }

    @InternalCoroutinesApi
    @NotNull
    public static final v1 e(@NotNull s r0, @NotNull List<? extends s> r1) {
        return r0.c(r1);
    L4:
        th = move-exception;
        return a(th, r0.b());
    }
}
