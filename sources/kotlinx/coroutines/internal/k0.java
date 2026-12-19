package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class k0 {

    @JvmField
    @NotNull
    public final CoroutineContext a;

    @NotNull
    private final Object[] b;

    @NotNull
    private final f2<Object>[] c;
    private int d;

    public k0(@NotNull CoroutineContext r1, int r2) {
        this.a = r1;
        this.b = new Object[r2];
        this.c = new f2[r2];
    }

    public final void a(@NotNull f2<?> r3, @Nullable Object r4) {
        Object[] r0 = this.b;
        int r1 = this.d;
        r0[r1] = r4;
        f2<Object>[] r5 = this.c;
        this.d = r1 + 1;
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        r5[r1] = r3;
    }

    public final void b(@NotNull CoroutineContext r5) {
        int r0 = this.c.length - 1;
        if (r0 < 0) goto L8;
    L4:
        int r1 = r0 - 1;
        f2<Object> r2 = this.c[r0];
        Intrinsics.e(r2);
        r2.m(r5, this.b[r0]);
        if (r1 < 0) goto L10;
        r0 = r1;
        goto L4
    L10:
        return;
    }
}
