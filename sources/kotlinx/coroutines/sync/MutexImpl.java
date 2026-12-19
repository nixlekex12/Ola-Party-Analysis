package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.e;
import kotlin.jvm.JvmField;
import kotlin.jvm.Volatile;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.internal.a0;
import kotlinx.coroutines.internal.d0;
import kotlinx.coroutines.l;
import kotlinx.coroutines.m;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.o;
import kotlinx.coroutines.selects.k;
import kotlinx.coroutines.t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public class MutexImpl extends SemaphoreImpl implements kotlinx.coroutines.sync.a {

    @NotNull
    private static final AtomicReferenceFieldUpdater i = null;

    @NotNull
    private final n<k<?>, Object, Object, Function1<Throwable, Unit>> h;

    @Volatile
    @Nullable
    private volatile Object owner;

    @SourceDebugExtension
    private final class CancellableContinuationWithOwner implements l<Unit>, m2 {

        @JvmField
        @NotNull
        public final m<Unit> a;

        @JvmField
        @Nullable
        public final Object b;
        final /* synthetic */ MutexImpl c;

        /* JADX WARN: Multi-variable type inference failed */
        public CancellableContinuationWithOwner(@NotNull MutexImpl r1, @Nullable m<? super Unit> r2, Object r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // kotlinx.coroutines.l
        public /* bridge */ /* synthetic */ Object A(Unit r1, Object r2, Function1 r3) {
            return e(r1, r2, r3);
        }

        @Override // kotlinx.coroutines.l
        public /* bridge */ /* synthetic */ void D(CoroutineDispatcher r1, Unit r2) {
            d(r1, r2);
        }

        @Override // kotlinx.coroutines.l
        public boolean a() {
            return this.a.a();
        }

        @Override // kotlinx.coroutines.m2
        public void b(@NotNull a0<?> r2, int r3) {
            this.a.b(r2, r3);
        }

        public void c(@NotNull Unit r3, @Nullable Function1<? super Throwable, Unit> r4) {
            MutexImpl.p().set(this.c, this.b);
            m<Unit> r5 = this.a;
            final MutexImpl r1 = this.c;
            r5.o(r3, new MutexImpl$CancellableContinuationWithOwner$resume$2(r1, this));
        }

        @ExperimentalCoroutinesApi
        public void d(@NotNull CoroutineDispatcher r2, @NotNull Unit r3) {
            this.a.D(r2, r3);
        }

        @Nullable
        public Object e(@NotNull Unit r3, @Nullable Object r4, @Nullable Function1<? super Throwable, Unit> r5) {
            final MutexImpl r6 = this.c;
            Object r7 = this.a.A(r3, r4, new MutexImpl$CancellableContinuationWithOwner$tryResume$token$1(r6, this));
            if (r7 == null) goto L5;
            MutexImpl.p().set(this.c, this.b);
        L5:
            return r7;
        }

        @Override // kotlinx.coroutines.l
        @ExperimentalCoroutinesApi
        public void f(@NotNull CoroutineDispatcher r2, @NotNull Throwable r3) {
            this.a.f(r2, r3);
        }

        @Override // kotlin.coroutines.c
        @NotNull
        public CoroutineContext getContext() {
            return this.a.getContext();
        }

        @Override // kotlinx.coroutines.l
        public /* bridge */ /* synthetic */ void o(Unit r1, Function1 r2) {
            c(r1, r2);
        }

        @Override // kotlin.coroutines.c
        public void resumeWith(@NotNull Object r2) {
            this.a.resumeWith(r2);
        }

        @Override // kotlinx.coroutines.l
        @InternalCoroutinesApi
        public void x(@NotNull Object r2) {
            this.a.x(r2);
        }

        @Override // kotlinx.coroutines.l
        public void y(@NotNull Function1<? super Throwable, Unit> r2) {
            this.a.y(r2);
        }
    }

    @SourceDebugExtension
    private final class a<Q> implements kotlinx.coroutines.selects.l<Q> {

        @JvmField
        @NotNull
        public final kotlinx.coroutines.selects.l<Q> a;

        @JvmField
        @Nullable
        public final Object b;
        final /* synthetic */ MutexImpl c;

        public a(@NotNull MutexImpl r1, @Nullable kotlinx.coroutines.selects.l<Q> r2, Object r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // kotlinx.coroutines.m2
        public void b(@NotNull a0<?> r2, int r3) {
            this.a.b(r2, r3);
        }

        @Override // kotlinx.coroutines.selects.k
        public void c(@Nullable Object r4) {
            MutexImpl.p().set(this.c, this.b);
            this.a.c(r4);
        }

        @Override // kotlinx.coroutines.selects.k
        public void d(@NotNull t0 r2) {
            this.a.d(r2);
        }

        @Override // kotlinx.coroutines.selects.k
        public boolean e(@NotNull Object r3, @Nullable Object r4) {
            boolean r5 = this.a.e(r3, r4);
            MutexImpl r6 = this.c;
            if (r5 == false) goto L5;
            MutexImpl.p().set(r6, this.b);
        L5:
            return r5;
        }

        @Override // kotlinx.coroutines.selects.k
        @NotNull
        public CoroutineContext getContext() {
            return this.a.getContext();
        }
    }

    static {
        i = AtomicReferenceFieldUpdater.newUpdater(MutexImpl.class, Object.class, "owner");
    }

    public MutexImpl(boolean r2) {
        super(1, r2 ? 1 : 0);
        if (r2 == false) goto L5;
        d0 r3 = null;
    L6:
        this.owner = r3;
        this.h = new MutexImpl$onSelectCancellationUnlockConstructor$1(this);
        return;
    L5:
        r3 = MutexKt.c();
        goto L6
    }

    public static final /* synthetic */ AtomicReferenceFieldUpdater p() {
        return i;
    }

    static /* synthetic */ Object s(MutexImpl r1, Object r2, kotlin.coroutines.c<? super Unit> r3) {
        if (r1.w(r2) == true) goto L5;
        Object r4 = r1.t(r2, r3);
        if (r4 != kotlin.coroutines.intrinsics.a.d()) goto L10;
        return r4;
    L10:
        return Unit.a;
    L5:
        return Unit.a;
    }

    private final Object t(Object r3, kotlin.coroutines.c<? super Unit> r4) {
        m r0 = o.b(kotlin.coroutines.intrinsics.a.c(r4));
        e(new CancellableContinuationWithOwner(this, r0, r3));     // Catch: Throwable -> L12
        Object r5 = r0.v();
        if (r5 != kotlin.coroutines.intrinsics.a.d()) goto L8;
        e.c(r4);
    L8:
        if (r5 != kotlin.coroutines.intrinsics.a.d()) goto L11;
        return r5;
    L11:
        return Unit.a;
    L12:
        th = move-exception;
        r0.L();
        throw th;
    }

    private final int x(Object r2) {
    L3:
        if (m() == true) goto L4;
        if (r2 == null) goto L13;
        if (q(r2) == true) goto L9;
        if (r() == false) goto L3;
        return 1;
    L9:
        return 2;
    L13:
        return 1;
    L4:
        i.set(this, r2);
        return 0;
    }

    @Override // kotlinx.coroutines.sync.a
    @Nullable
    public Object b(@Nullable Object r1, @NotNull kotlin.coroutines.c<? super Unit> r2) {
        return s(this, r1, r2);
    }

    @Override // kotlinx.coroutines.sync.a
    public void c(@Nullable Object r4) {
    L3:
        if (r() == false) goto L19;
        AtomicReferenceFieldUpdater r0 = i;
        Object r1 = r0.get(this);
        if (r1 == MutexKt.c()) goto L3;
        if (r1 == r4) goto L10;
        if (r4 == null) goto L10;
        boolean r2 = false;
    L11:
        if (r2 == false) goto L17;
        if (androidx.concurrent.futures.a.a(r0, this, r1, MutexKt.c()) == false) goto L3;
        release();
        return;
    L17:
        throw new IllegalStateException(("This mutex is locked by " + r1 + ", but " + r4 + " is expected").toString());
    L10:
        r2 = true;
        goto L11
    L19:
        throw new IllegalStateException("This mutex is not locked".toString());
    }

    public boolean q(@NotNull Object r4) {
    L3:
        if (r() == false) goto L4;
        Object r0 = i.get(this);
        if (r0 == MutexKt.c()) goto L3;
        if (r0 != r4) goto L13;
        return true;
    L13:
        return false;
    L4:
        return false;
    }

    public boolean r() {
        if (k() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @NotNull
    public String toString() {
        return "Mutex@" + i0.b(this) + "[isLocked=" + r() + ",owner=" + i.get(this) + ']';
    }

    @Nullable
    protected Object u(@Nullable Object r3, @Nullable Object r4) {
        if (Intrinsics.c(r4, MutexKt.d()) == true) goto L6;
        return this;
    L6:
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + r3).toString());
    }

    protected void v(@NotNull k<?> r3, @Nullable Object r4) {
        if (r4 != null) goto L4;
    L6:
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectInstanceInternal<*>");
        l(new a(this, (kotlinx.coroutines.selects.l) r3, r4), r4);
        return;
    L4:
        if (q(r4) == false) goto L6;
        r3.c(MutexKt.d());
    }

    public boolean w(@Nullable Object r4) {
        int r0 = x(r4);
        if (r0 == 0) goto L13;
        if (r0 != 1) goto L6;
        return false;
    L6:
        if (r0 == 2) goto L10;
        throw new IllegalStateException("unexpected".toString());
    L10:
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + r4).toString());
    L13:
        return true;
    }
}
