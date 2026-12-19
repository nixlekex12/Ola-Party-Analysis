package kotlin.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.PublishedApi;
import kotlin.Result;
import kotlin.SinceKotlin;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
@PublishedApi
public final class f<T> implements c<T>, kotlin.coroutines.jvm.internal.c {

    @NotNull
    private static final a b = null;
    private static final AtomicReferenceFieldUpdater<f<?>, Object> c = null;

    @NotNull
    private final c<T> a;

    @Nullable
    private volatile Object result;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
        c = AtomicReferenceFieldUpdater.newUpdater(f.class, Object.class, "result");
    }

    @PublishedApi
    public f(@NotNull c<? super T> r2) {
        Intrinsics.checkNotNullParameter(r2, "delegate");
        this(r2, CoroutineSingletons.UNDECIDED);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f(@NotNull c<? super T> r2, @Nullable Object r3) {
        Intrinsics.checkNotNullParameter(r2, "delegate");
        this.a = r2;
        this.result = r3;
    }

    @PublishedApi
    @Nullable
    public final Object b() {
        Object r0 = this.result;
        CoroutineSingletons r1 = CoroutineSingletons.UNDECIDED;
        if (r0 != r1) goto L10;
        if (androidx.concurrent.futures.a.a(c, this, r1, kotlin.coroutines.intrinsics.a.d()) == true) goto L7;
        r0 = this.result;
        goto L10
    L7:
        return kotlin.coroutines.intrinsics.a.d();
    L10:
        if (r0 != CoroutineSingletons.RESUMED) goto L13;
        return kotlin.coroutines.intrinsics.a.d();
    L13:
        if ((r0 instanceof Result.Failure) == true) goto L16;
        return r0;
    L16:
        throw ((Result.Failure) r0).exception;
    }

    @Override // kotlin.coroutines.jvm.internal.c
    @Nullable
    public kotlin.coroutines.jvm.internal.c getCallerFrame() {
        c<T> r0 = this.a;
        if ((r0 instanceof kotlin.coroutines.jvm.internal.c) == true) goto L7;
        return null;
    L7:
        return (kotlin.coroutines.jvm.internal.c) r0;
    }

    @Override // kotlin.coroutines.c
    @NotNull
    public CoroutineContext getContext() {
        return this.a.getContext();
    }

    @Override // kotlin.coroutines.jvm.internal.c
    @Nullable
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.coroutines.c
    public void resumeWith(@NotNull Object r4) {
    L2:
        Object r0 = this.result;
        CoroutineSingletons r1 = CoroutineSingletons.UNDECIDED;
        if (r0 == r1) goto L5;
        if (r0 != kotlin.coroutines.intrinsics.a.d()) goto L14;
        if (androidx.concurrent.futures.a.a(c, this, kotlin.coroutines.intrinsics.a.d(), CoroutineSingletons.RESUMED) == false) goto L2;
        this.a.resumeWith(r4);
        return;
    L14:
        throw new IllegalStateException("Already resumed");
    L5:
        if (androidx.concurrent.futures.a.a(c, this, r1, r4) == false) goto L2;
    }

    @NotNull
    public String toString() {
        return "SafeContinuation for " + this.a;
    }
}
