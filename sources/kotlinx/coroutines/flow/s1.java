package kotlinx.coroutines.flow;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final class s1 extends kotlinx.coroutines.flow.internal.c<StateFlowImpl<?>> {

    @NotNull
    private static final AtomicReferenceFieldUpdater a = null;

    @Volatile
    @Nullable
    private volatile Object _state;

    static {
        a = AtomicReferenceFieldUpdater.newUpdater(s1.class, Object.class, "_state");
    }

    public s1() {
    }

    public static final /* synthetic */ AtomicReferenceFieldUpdater c() {
        return a;
    }

    @Override // kotlinx.coroutines.flow.internal.c
    public /* bridge */ /* synthetic */ boolean a(StateFlowImpl<?> r1) {
        return d(r1);
    }

    @Override // kotlinx.coroutines.flow.internal.c
    public /* bridge */ /* synthetic */ kotlin.coroutines.c[] b(StateFlowImpl<?> r1) {
        return f(r1);
    }

    public boolean d(@NotNull StateFlowImpl<?> r2) {
        AtomicReferenceFieldUpdater r3 = a;
        if (r3.get(this) == null) goto L6;
        return false;
    L6:
        r3.set(this, r1.b());
        return true;
    }

    @Nullable
    public final Object e(@NotNull kotlin.coroutines.c<? super Unit> r4) {
        kotlinx.coroutines.m r0 = new kotlinx.coroutines.m(kotlin.coroutines.intrinsics.a.c(r4), 1);
        r0.B();
        if (androidx.concurrent.futures.a.a(c(), this, r1.b(), r0) == true) goto L5;
        Result.a r1 = Result.Companion;
        r0.resumeWith(Result.m826constructorimpl(Unit.a));
    L5:
        Object r2 = r0.v();
        if (r2 != kotlin.coroutines.intrinsics.a.d()) goto L9;
        kotlin.coroutines.jvm.internal.e.c(r4);
    L9:
        if (r2 != kotlin.coroutines.intrinsics.a.d()) goto L12;
        return r2;
    L12:
        return Unit.a;
    }

    @NotNull
    public kotlin.coroutines.c<Unit>[] f(@NotNull StateFlowImpl<?> r2) {
        a.set(this, null);
        return kotlinx.coroutines.flow.internal.b.a;
    }

    public final void g() {
        AtomicReferenceFieldUpdater r0 = a;
    L3:
        Object r1 = r0.get(this);
        if (r1 == null) goto L5;
        if (r1 == r1.c()) goto L8;
        if (r1 == r1.b()) goto L12;
        if (androidx.concurrent.futures.a.a(a, this, r1, r1.b()) == false) goto L3;
        Result.a r2 = Result.Companion;
        ((kotlinx.coroutines.m) r1).resumeWith(Result.m826constructorimpl(Unit.a));
        return;
    L12:
        if (androidx.concurrent.futures.a.a(a, this, r1, r1.c()) == false) goto L3;
        return;
    L8:
        return;
    }

    public final boolean h() {
        Object r0 = a.getAndSet(this, r1.b());
        Intrinsics.e(r0);
        if (r0 != r1.c()) goto L5;
        return true;
    L5:
        return false;
    }
}
