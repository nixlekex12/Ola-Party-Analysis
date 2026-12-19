package kotlinx.coroutines.android;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o1;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.t0;
import kotlinx.coroutines.v1;
import kotlinx.coroutines.x1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class HandlerContext extends d {

    @Nullable
    private volatile HandlerContext _immediate;

    @NotNull
    private final Handler c;

    @Nullable
    private final String d;
    private final boolean f;

    @NotNull
    private final HandlerContext g;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ l a;
        final /* synthetic */ HandlerContext b;

        public a(l r1, HandlerContext r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.D(this.b, Unit.a);
        }
    }

    public HandlerContext(@NotNull Handler r2, @Nullable String r3) {
        this(r2, r3, false);
    }

    public /* synthetic */ HandlerContext(Handler r1, String r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    private HandlerContext(Handler r2, String r3, boolean r4) {
        HandlerContext r0 = null;
        super(null);
        this.c = r2;
        this.d = r3;
        this.f = r4;
        if (r4 == false) goto L5;
        r0 = this;
    L5:
        this._immediate = r0;
        HandlerContext r5 = this._immediate;
        if (r5 != null) goto L8;
        r5 = new HandlerContext(r2, r3, true);
        this._immediate = r5;
    L8:
        this.g = r5;
    }

    public static /* synthetic */ void h0(HandlerContext r0, Runnable r1) {
        l0(r0, r1);
    }

    public static final /* synthetic */ Handler i0(HandlerContext r0) {
        return r0.c;
    }

    private final void j0(CoroutineContext r4, Runnable r5) {
        o1.c(r4, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        s0.b().b0(r4, r5);
    }

    private static final void l0(HandlerContext r0, Runnable r1) {
        r0.c.removeCallbacks(r1);
    }

    @Override // kotlinx.coroutines.android.d, kotlinx.coroutines.n0
    @NotNull
    public t0 O(long r4, @NotNull final Runnable r6, @NotNull CoroutineContext r7) {
        if (this.c.postDelayed(r6, kotlin.ranges.l.g(r4, 4611686018427387903L)) == true) goto L5;
        j0(r7, r6);
        return x1.a;
    L5:
        return new c(this, r6);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void b0(@NotNull CoroutineContext r2, @NotNull Runnable r3) {
        if (this.c.post(r3) == true) goto L6;
        j0(r2, r3);
        return;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public boolean d0(@NotNull CoroutineContext r2) {
        if (this.f == true) goto L5;
    L8:
        return true;
    L5:
        if (Intrinsics.c(Looper.myLooper(), this.c.getLooper()) == false) goto L8;
        return false;
    }

    public boolean equals(@Nullable Object r2) {
        if ((r2 instanceof HandlerContext) == true) goto L5;
    L7:
        return false;
    L5:
        if (((HandlerContext) r2).c != this.c) goto L7;
        return true;
    }

    @Override // kotlinx.coroutines.v1
    public /* bridge */ /* synthetic */ v1 f0() {
        return k0();
    }

    public int hashCode() {
        return System.identityHashCode(this.c);
    }

    @NotNull
    public HandlerContext k0() {
        return this.g;
    }

    @Override // kotlinx.coroutines.v1, kotlinx.coroutines.CoroutineDispatcher
    @NotNull
    public String toString() {
        String r0 = g0();
        if (r0 != null) goto L11;
        String r1 = this.d;
        if (r1 != null) goto L8;
        r1 = this.c.toString();
    L8:
        if (this.f == true) goto L10;
        return r1;
    L10:
        return r1 + ".immediate";
    L11:
        return r0;
    }

    @Override // kotlinx.coroutines.n0
    public void v(long r5, @NotNull l<? super Unit> r7) {
        final a r0 = new a(r7, this);
        if (this.c.postDelayed(r0, kotlin.ranges.l.g(r5, 4611686018427387903L)) == false) goto L5;
        r7.y(new HandlerContext$scheduleResumeAfterDelay$1(this, r0));
        return;
    L5:
        j0(r7.getContext(), r0);
    }
}
