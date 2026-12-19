package androidx.lifecycle;

import android.annotation.SuppressLint;
import androidx.annotation.AnyThread;
import androidx.annotation.MainThread;
import java.util.ArrayDeque;
import java.util.Queue;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.v1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public final class e {
    private boolean a;
    private boolean b;
    private boolean c;

    @NotNull
    private final Queue<Runnable> d;

    @Metadata
    static final class a implements Runnable {
        final /* synthetic */ e a;
        final /* synthetic */ Runnable b;

        a(e r1, Runnable r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            e.a(this.a, this.b);
        }
    }

    public e() {
        this.a = true;
        this.d = new ArrayDeque();
    }

    public static final /* synthetic */ void a(e r0, Runnable r1) {
        r0.e(r1);
    }

    @MainThread
    private final void e(Runnable r2) {
        if (this.d.offer(r2) == false) goto L7;
        d();
        return;
    L7:
        throw new IllegalStateException("cannot enqueue any more runnables".toString());
    }

    @MainThread
    public final boolean b() {
        if (this.b == false) goto L5;
    L8:
        return true;
    L5:
        if (this.a == false) goto L8;
        return false;
    }

    @AnyThread
    @SuppressLint({"WrongThread"})
    public final void c(@NotNull CoroutineContext r3, @NotNull Runnable r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "runnable");
        v1 r0 = s0.c().f0();
        if (r0.d0(r3) == false) goto L5;
    L8:
        r0.b0(r3, new a(this, r4));
        return;
    L5:
        if (b() == true) goto L8;
        e(r4);
    }

    @MainThread
    public final void d() {
        if (this.c == false) goto L22;
        return;
    L22:
        this.c = true;     // Catch: Throwable -> L19
    L8:
        if ((!this.d.isEmpty()) == false) goto L17;
        if (b() == false) goto L17;
        Runnable r2 = this.d.poll();     // Catch: Throwable -> L19
        if (r2 == null) goto L8;
        r2.run();     // Catch: Throwable -> L19
    L17:
        this.c = false;
        return;
    L19:
        th = move-exception;
        this.c = false;
        throw th;
    }

    @MainThread
    public final void f() {
        this.b = true;
        d();
    }

    @MainThread
    public final void g() {
        this.a = true;
    }

    @MainThread
    public final void h() {
        if (this.a == true) goto L6;
        return;
    L6:
        if ((!this.b) == false) goto L10;
        this.a = false;
        d();
        return;
    L10:
        throw new IllegalStateException("Cannot resume a finished dispatcher".toString());
    }
}
