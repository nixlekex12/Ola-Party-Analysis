package androidx.work;

import android.os.Build;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    @NonNull
    final Executor a;

    @NonNull
    final Executor b;

    @NonNull
    final s c;

    @NonNull
    final i d;

    @NonNull
    final n e;

    @Nullable
    final g f;

    @Nullable
    final String g;
    final int h;
    final int i;
    final int j;
    final int k;
    private final boolean l;

    /* JADX INFO: renamed from: androidx.work.a$a, reason: collision with other inner class name */
    class ThreadFactoryC0097a implements ThreadFactory {
        private final AtomicInteger a;
        final /* synthetic */ boolean b;
        final /* synthetic */ a c;

        ThreadFactoryC0097a(a r1, boolean r2) {
            this.c = r1;
            this.b = r2;
            this.a = new AtomicInteger(0);
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r5) {
            if (this.b == false) goto L5;
            String r0 = "WM.task-";
        L7:
            return new com.yy.base.taskexecutor.hook.f(r5, r0 + this.a.incrementAndGet(), "\u200bandroidx.work.Configuration$1", "androidx.work.Configuration$1#newThread");
        L5:
            r0 = "androidx.work-";
            goto L7
        }
    }

    public static final class b {
        Executor a;
        s b;
        i c;
        Executor d;
        n e;

        @Nullable
        g f;

        @Nullable
        String g;
        int h;
        int i;
        int j;
        int k;

        public b() {
            this.h = 4;
            this.j = Integer.MAX_VALUE;
            this.k = 20;
        }

        @NonNull
        public a a() {
            return new a(this);
        }

        @NonNull
        @RestrictTo
        public b b(@NonNull g r1) {
            this.f = r1;
            return this;
        }
    }

    public interface c {
        @NonNull
        a a();
    }

    a(@NonNull b r3) {
        Executor r0 = r3.a;
        if (r0 != null) goto L5;
        r0 = a(false);
    L5:
        this.a = r0;
        Executor r1 = r3.d;
        if (r1 != null) goto L8;
        this.l = true;
        r1 = a(true);
    L9:
        this.b = r1;
        s r2 = r3.b;
        if (r2 != null) goto L12;
        r2 = s.c();
    L12:
        this.c = r2;
        i r4 = r3.c;
        if (r4 != null) goto L15;
        r4 = i.c();
    L15:
        this.d = r4;
        n r5 = r3.e;
        if (r5 != null) goto L18;
        r5 = new androidx.work.impl.a();
    L18:
        this.e = r5;
        this.h = r3.h;
        this.i = r3.i;
        this.j = r3.j;
        this.k = r3.k;
        this.f = r3.f;
        this.g = r3.g;
        return;
    L8:
        this.l = false;
        goto L9
    }

    @NonNull
    private Executor a(boolean r4) {
        return com.yy.base.taskexecutor.hook.a.e(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), b(r4), "\u200bandroidx.work.Configuration", "androidx.work.Configuration#createDefaultExecutor");
    }

    @NonNull
    private ThreadFactory b(boolean r2) {
        return new ThreadFactoryC0097a(this, r2);
    }

    @Nullable
    public String c() {
        return this.g;
    }

    @Nullable
    @RestrictTo
    public g d() {
        return this.f;
    }

    @NonNull
    public Executor e() {
        return this.a;
    }

    @NonNull
    public i f() {
        return this.d;
    }

    public int g() {
        return this.j;
    }

    @IntRange
    @RestrictTo
    public int h() {
        if (Build.VERSION.SDK_INT != 23) goto L7;
        return this.k / 2;
    L7:
        return this.k;
    }

    public int i() {
        return this.i;
    }

    @RestrictTo
    public int j() {
        return this.h;
    }

    @NonNull
    public n k() {
        return this.e;
    }

    @NonNull
    public Executor l() {
        return this.b;
    }

    @NonNull
    public s m() {
        return this.c;
    }
}
