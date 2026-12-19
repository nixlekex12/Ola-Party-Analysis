package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class v1 extends CoroutineDispatcher {
    public v1() {
    }

    @NotNull
    public abstract v1 f0();

    @InternalCoroutinesApi
    @Nullable
    protected final String g0() {
        v1 r0 = s0.c();
        if (this != r0) goto L14;
        return "Dispatchers.Main";
    L14:
        v1 r1 = r0.f0();     // Catch: UnsupportedOperationException -> L9
    L10:
        if (this != r1) goto L13;
        return "Dispatchers.Main.immediate";
    L13:
        return null;
    L9:
        r1 = null;
        goto L10
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @NotNull
    public String toString() {
        String r0 = g0();
        if (r0 == null) goto L5;
        return r0;
    L5:
        return i0.a(this) + '@' + i0.b(this);
    }
}
