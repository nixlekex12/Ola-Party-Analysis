package kotlinx.coroutines.flow.internal;

import java.util.Arrays;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.internal.c;
import kotlinx.coroutines.flow.q1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public abstract class a<S extends c<?>> {

    @Nullable
    private S[] a;
    private int b;
    private int c;

    @Nullable
    private r d;

    public a() {
    }

    public static final /* synthetic */ int f(a r0) {
        return r0.b;
    }

    public static final /* synthetic */ c[] g(a r0) {
        return r0.a;
    }

    @NotNull
    public final q1<Integer> d() {
        monitor-enter(this);
        r r0 = this.d;     // Catch: Throwable -> L8
        if (r0 != null) goto L6;
        r0 = new r(this.b);     // Catch: Throwable -> L8
        this.d = r0;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return r0;
    L8:
        th = move-exception;
        throw th;
    }

    @NotNull
    protected final S h() {
        monitor-enter(this);
        S[] r0 = this.a;     // Catch: Throwable -> L23
        if (r0 != null) goto L7;
        r0 = (S[]) j(2);
        this.a = r0;     // Catch: Throwable -> L23
    L9:
        int r1 = this.c;     // Catch: Throwable -> L23
    L10:
        S r2 = r0[r1];     // Catch: Throwable -> L23
        if (r2 != null) goto L13;
        r2 = (S) i();
        r0[r1] = r2;     // Catch: Throwable -> L23
    L13:
        r1 = r1 + 1;     // Catch: Throwable -> L23
        if (r1 < r0.length) goto L16;
        r1 = 0;
    L16:
        Intrinsics.f(r2, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");     // Catch: Throwable -> L23
        if (r2.a(this) == false) goto L10;
        this.c = r1;     // Catch: Throwable -> L23
        this.b++;     // Catch: Throwable -> L23
        r r3 = this.d;     // Catch: Throwable -> L23
        monitor-exit(this);
        if (r3 == null) goto L22;
        r3.Y(1);
    L22:
        return r2;
    L7:
        if (this.b < r0.length) goto L9;
        Object[] r4 = Arrays.copyOf(r0, r0.length * 2);     // Catch: Throwable -> L23
        Intrinsics.checkNotNullExpressionValue(r4, "copyOf(this, newSize)");     // Catch: Throwable -> L23
        this.a = (S[]) ((c[]) r4);     // Catch: Throwable -> L23
        r0 = (S[]) ((c[]) r4);
    L23:
        th = move-exception;
        throw th;
    }

    @NotNull
    protected abstract S i();

    @NotNull
    protected abstract S[] j(int r1);

    protected final void k(@NotNull S r7) {
        monitor-enter(this);
        int r0 = this.b - 1;     // Catch: Throwable -> L17
        this.b = r0;     // Catch: Throwable -> L17
        r r2 = this.d;     // Catch: Throwable -> L17
        int r3 = 0;
        if (r0 != 0) goto L6;
        this.c = 0;     // Catch: Throwable -> L17
    L6:
        Intrinsics.f(r7, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");     // Catch: Throwable -> L17
        kotlin.coroutines.c<Unit>[] r8 = r7.b(this);     // Catch: Throwable -> L17
        monitor-exit(this);
        int r1 = r8.length;
    L9:
        if (r3 >= r1) goto L14;
        kotlin.coroutines.c<Unit> r4 = r8[r3];
        if (r4 == null) goto L13;
        Result.a r5 = Result.Companion;
        r4.resumeWith(Result.m826constructorimpl(Unit.a));
    L13:
        r3 = r3 + 1;
        goto L9
    L14:
        if (r2 == null) goto L25;
        r2.Y(-1);
        return;
    L25:
        return;
    L17:
        th = move-exception;
        throw th;
    }

    protected final int l() {
        return this.b;
    }

    @Nullable
    protected final S[] m() {
        return this.a;
    }
}
