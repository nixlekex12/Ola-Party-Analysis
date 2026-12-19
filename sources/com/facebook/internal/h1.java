package com.facebook.internal;

import com.facebook.FacebookException;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class h1 {

    @NotNull
    public static final a g = null;
    private final int a;

    @NotNull
    private final Executor b;

    @NotNull
    private final ReentrantLock c;

    @Nullable
    private c d;

    @Nullable
    private c e;
    private int f;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ void a(a r0, boolean r1) {
            r0.b(r1);
        }

        private final void b(boolean r2) {
            if (r2 == false) goto L5;
            return;
        L5:
            throw new FacebookException("Validation failed");
        }
    }

    @Metadata
    public interface b {
        void a();

        boolean cancel();
    }

    @Metadata
    private final class c implements b {

        @NotNull
        private final Runnable a;

        @Nullable
        private c b;

        @Nullable
        private c c;
        private boolean d;
        final /* synthetic */ h1 e;

        public c(@NotNull h1 r2, Runnable r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r3, "callback");
            this.e = r2;
            this.a = r3;
        }

        @Override // com.facebook.internal.h1.b
        public void a() {
            ReentrantLock r0 = h1.c(this.e);
            h1 r1 = this.e;
            r0.lock();
        L9:
            th = move-exception;
            r0.unlock();
            throw th;
        L4:
            if (d() == true) goto L6;
            h1.d(r1, e(h1.b(r1)));     // Catch: Throwable -> L9
            h1.d(r1, b(h1.b(r1), true));     // Catch: Throwable -> L9
        L6:
            Unit r2 = Unit.a;     // Catch: Throwable -> L9
            r0.unlock();
        }

        @NotNull
        public final c b(@Nullable c r5, boolean r6) {
            a r0 = h1.g;
            boolean r2 = true;
            if (this.b != null) goto L5;
            boolean r1 = true;
        L6:
            a.a(r0, r1);
            if (this.c == null) goto L10;
            r2 = false;
        L10:
            a.a(r0, r2);
            if (r5 != null) goto L13;
            this.c = this;
            this.b = this;
            r5 = this;
        L24:
            if (r6 == true) goto L26;
            return r5;
        L26:
            return this;
        L13:
            this.b = r5;
            c r3 = r5.c;
            this.c = r3;
            if (r3 == null) goto L17;
            r3.b = this;
        L17:
            c r4 = this.b;
            if (r4 == null) goto L24;
            if (r3 != null) goto L22;
            c r7 = null;
        L23:
            r4.c = r7;
            goto L24
        L22:
            r7 = r3.b;
            goto L23
        L5:
            r1 = false;
            goto L6
        }

        @NotNull
        public final Runnable c() {
            return this.a;
        }

        @Override // com.facebook.internal.h1.b
        public boolean cancel() {
            ReentrantLock r0 = h1.c(this.e);
            h1 r1 = this.e;
            r0.lock();
        L11:
            th = move-exception;
            r0.unlock();
            throw th;
        L4:
            if (d() == true) goto L8;
            h1.d(r1, e(h1.b(r1)));     // Catch: Throwable -> L11
            r0.unlock();
            return true;
        L8:
            Unit r2 = Unit.a;     // Catch: Throwable -> L11
            r0.unlock();
            return false;
        }

        public boolean d() {
            return this.d;
        }

        @Nullable
        public final c e(@Nullable c r5) {
            a r0 = h1.g;
            boolean r2 = true;
            if (this.b == null) goto L5;
            boolean r1 = true;
        L6:
            a.a(r0, r1);
            if (this.c != null) goto L10;
            r2 = false;
        L10:
            a.a(r0, r2);
            if (r5 != this) goto L15;
            r5 = this.b;
            if (r5 != this) goto L15;
            r5 = null;
        L15:
            c r3 = this.b;
            if (r3 == null) goto L19;
            r3.c = this.c;
        L19:
            c r4 = this.c;
            if (r4 == null) goto L23;
            r4.b = r3;
        L23:
            this.c = null;
            this.b = null;
            return r5;
        L5:
            r1 = false;
            goto L6
        }

        public void f(boolean r1) {
            this.d = r1;
        }
    }

    static {
        g = new a(null);
    }

    @JvmOverloads
    public h1(int r2, @NotNull Executor r3) {
        Intrinsics.checkNotNullParameter(r3, "executor");
        this.a = r2;
        this.b = r3;
        this.c = new ReentrantLock();
    }

    public /* synthetic */ h1(int r1, Executor r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = 8;
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = com.facebook.w.u();
    L8:
        this(r1, r2);
    }

    public static /* synthetic */ void a(c r0, h1 r1) {
        h(r0, r1);
    }

    public static final /* synthetic */ c b(h1 r0) {
        return r0.d;
    }

    public static final /* synthetic */ ReentrantLock c(h1 r0) {
        return r0.c;
    }

    public static final /* synthetic */ void d(h1 r0, c r1) {
        r0.d = r1;
    }

    public static /* synthetic */ b f(h1 r0, Runnable r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = true;
    L6:
        return r0.e(r1, r2);
    }

    private final void g(final c r3) {
        this.b.execute(new g1(r3, this));
    }

    private static final void h(c r1, h1 r2) {
        Intrinsics.checkNotNullParameter(r1, "$node");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r1.c().run();     // Catch: Throwable -> L6
        r2.i(r1);
        return;
    L6:
        th = move-exception;
        r2.i(r1);
        throw th;
    }

    private final void i(c r3) {
        this.c.lock();
        if (r3 == null) goto L6;
        this.e = r3.e(this.e);
        this.f--;
    L6:
        if (this.f >= this.a) goto L10;
        c r4 = this.d;
        if (r4 == null) goto L11;
        this.d = r4.e(r4);
        this.e = r4.b(this.e, false);
        this.f++;
        r4.f(true);
    L11:
        this.c.unlock();
        if (r4 == null) goto L15;
        g(r4);
        return;
    L15:
        return;
    L10:
        r4 = null;
        goto L11
    }

    private final void j() {
        i(null);
    }

    @JvmOverloads
    @NotNull
    public final b e(@NotNull Runnable r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        c r0 = new c(this, r3);
        ReentrantLock r5 = this.c;
        r5.lock();
        this.d = r0.b(this.d, r4);     // Catch: Throwable -> L6
        Unit r6 = Unit.a;     // Catch: Throwable -> L6
        r5.unlock();
        j();
        return r0;
    L6:
        th = move-exception;
        r5.unlock();
        throw th;
    }
}
