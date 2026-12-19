package tv.athena.util.taskexecutor;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.g;
import kotlinx.coroutines.g0;
import kotlinx.coroutines.l1;
import kotlinx.coroutines.s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class CoroutinesTask<T> {

    @JvmField
    @NotNull
    public static final CoroutineContext g = null;

    @JvmField
    @NotNull
    public static final CoroutineContext h = null;
    public static final a i = null;
    private Function1<? super Throwable, Unit> a;
    private Function1<? super T, Unit> b;
    private CoroutineContext c;
    private CoroutineContext d;
    private CoroutineContext e;
    private final Function1<g0, T> f;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
        g = s0.c();
        h = s0.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CoroutinesTask(@NotNull Function1<? super g0, ? extends T> r2) {
        Intrinsics.g(r2, "mHeavyFunction");
        this.f = r2;
        CoroutineContext r3 = g;
        this.c = r3;
        this.d = r3;
        this.e = s0.a();
    }

    public static final /* synthetic */ CoroutineContext a(CoroutinesTask r0) {
        return r0.c;
    }

    public static final /* synthetic */ Function1 b(CoroutinesTask r0) {
        return r0.f;
    }

    public static final /* synthetic */ Function1 c(CoroutinesTask r0) {
        return r0.a;
    }

    public static final /* synthetic */ Function1 d(CoroutinesTask r0) {
        return r0.b;
    }

    public static final /* synthetic */ CoroutineContext e(CoroutinesTask r0) {
        return r0.d;
    }

    @NotNull
    public final CoroutinesTask<T> f(@NotNull Function1<? super T, Unit> r2) {
        Intrinsics.g(r2, "onResponse");
        this.b = r2;
        return this;
    }

    @NotNull
    public final CoroutinesTask<T> g(@NotNull CoroutineContext r2) {
        Intrinsics.g(r2, "contextType");
        this.d = r2;
        return this;
    }

    @Nullable
    public final tv.athena.util.taskexecutor.a h() {
        return i(0);
    }

    @Nullable
    public final tv.athena.util.taskexecutor.a i(long r8) {
        l1 r0 = null;
        r0 = g.d(d1.a, this.e, null, new CoroutinesTask$runDelay$1(this, r8, null), 2, null);     // Catch: Exception -> L5
    L13:
        return new tv.athena.util.taskexecutor.a(r0);
    L5:
        e = move-exception;
        Function1<? super Throwable, Unit> r9 = this.a;
        if (r9 != null) goto L9;
    L11:
        g.d(d1.a, g, null, new CoroutinesTask$runDelay$3(e, null), 2, null);
        goto L13
    L9:
        if (g.d(d1.a, this.c, null, new CoroutinesTask$runDelay$$inlined$run$lambda$1(r9, null, this, e), 2, null) == null) goto L11;
        goto L11
    }

    @NotNull
    public final CoroutinesTask<T> j(@NotNull CoroutineContext r2) {
        Intrinsics.g(r2, "contextType");
        this.e = r2;
        return this;
    }
}
