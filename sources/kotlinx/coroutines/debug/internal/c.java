package kotlinx.coroutines.debug.internal;

import java.text.SimpleDateFormat;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.Volatile;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.e0;
import kotlin.n;
import kotlinx.coroutines.l1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class c {

    @NotNull
    public static final c a = null;

    @NotNull
    private static final StackTraceElement b = null;

    @NotNull
    private static final SimpleDateFormat c = null;

    @NotNull
    private static final ConcurrentWeakMap<a<?>, Boolean> d = null;
    private static boolean e;
    private static boolean f;

    @Nullable
    private static final Function1<Boolean, Unit> g = null;

    @NotNull
    private static final ConcurrentWeakMap<kotlin.coroutines.jvm.internal.c, DebugCoroutineInfoImpl> h = null;

    @NotNull
    private static final b i = null;

    @NotNull
    private static final C2798c j = null;

    private static final class a<T> implements kotlin.coroutines.c<T>, kotlin.coroutines.jvm.internal.c {

        @JvmField
        @NotNull
        public final kotlin.coroutines.c<T> a;

        @JvmField
        @NotNull
        public final DebugCoroutineInfoImpl b;

        private final f b() {
            this.b.d();
            return null;
        }

        @Override // kotlin.coroutines.jvm.internal.c
        @Nullable
        public kotlin.coroutines.jvm.internal.c getCallerFrame() {
            b();
            return null;
        }

        @Override // kotlin.coroutines.c
        @NotNull
        public CoroutineContext getContext() {
            return this.a.getContext();
        }

        @Override // kotlin.coroutines.jvm.internal.c
        @Nullable
        public StackTraceElement getStackTraceElement() {
            b();
            return null;
        }

        @Override // kotlin.coroutines.c
        public void resumeWith(@NotNull Object r2) {
            c.c(c.a, this);
            this.a.resumeWith(r2);
        }

        @NotNull
        public String toString() {
            return this.a.toString();
        }
    }

    private static final class b {

        @NotNull
        private static final AtomicIntegerFieldUpdater a = null;

        @Volatile
        private volatile int installations;

        static {
            a = AtomicIntegerFieldUpdater.newUpdater(b.class, "installations");
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.debug.internal.c$c, reason: collision with other inner class name */
    private static final class C2798c {

        @NotNull
        private static final AtomicLongFieldUpdater a = null;

        @Volatile
        private volatile long sequenceNumber;

        static {
            a = AtomicLongFieldUpdater.newUpdater(C2798c.class, "sequenceNumber");
        }

        private C2798c() {
        }

        public /* synthetic */ C2798c(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c r0 = new c();
        a = r0;
        b = new _COROUTINE.a().b();
        c = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        DefaultConstructorMarker r4 = null;
        d = new ConcurrentWeakMap(false, 1, r4);
        e = true;
        f = true;
        g = r0.d();
        h = new ConcurrentWeakMap(true);
        i = new b(r4);
        j = new C2798c(r4);
    }

    private c() {
    }

    public static final /* synthetic */ ConcurrentWeakMap a() {
        return h;
    }

    public static final /* synthetic */ boolean b(c r0, a r1) {
        return r0.e(r1);
    }

    public static final /* synthetic */ void c(c r0, a r1) {
        r0.f(r1);
    }

    private final Function1<Boolean, Unit> d() {
        Result.a r0 = Result.Companion;     // Catch: Throwable -> L4
        Object r1 = Class.forName("kotlinx.coroutines.debug.internal.ByteBuddyDynamicAttach").getConstructors()[0].newInstance(new Object[0]);     // Catch: Throwable -> L4
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlin.Function1<kotlin.Boolean, kotlin.Unit>");     // Catch: Throwable -> L4
        Object r2 = Result.m826constructorimpl((Function1) e0.f(r1, 1));     // Catch: Throwable -> L4
    L7:
        if (Result.m832isFailureimpl(r2) == false) goto L10;
        r2 = null;
    L10:
        return (Function1) r2;
    L4:
        th = move-exception;
        Result.a r3 = Result.Companion;
        r2 = Result.m826constructorimpl(n.a(th));
        goto L7
    }

    private final boolean e(a<?> r4) {
        CoroutineContext r0 = r4.b.c();
        if (r0 == null) goto L12;
        l1 r1 = (l1) r0.get(l1.d8);
        if (r1 == null) goto L12;
        if (r1.R() == true) goto L10;
        return false;
    L10:
        d.remove(r4);
        return true;
    L12:
        return false;
    }

    private final void f(a<?> r2) {
        d.remove(r2);
        kotlin.coroutines.jvm.internal.c r3 = r2.b.f();
        if (r3 == null) goto L9;
        kotlin.coroutines.jvm.internal.c r4 = g(r3);
        if (r4 == null) goto L10;
        h.remove(r4);
        return;
    L10:
        return;
    }

    private final kotlin.coroutines.jvm.internal.c g(kotlin.coroutines.jvm.internal.c r2) {
    L2:
        r2 = r2.getCallerFrame();
        if (r2 == null) goto L4;
        if (r2.getStackTraceElement() == null) goto L2;
        return r2;
    L4:
        return null;
    }
}
