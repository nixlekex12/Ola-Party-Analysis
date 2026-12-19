package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class c<T> {

    @Nullable
    private final Executor a;

    @NonNull
    private final Executor b;

    @NonNull
    private final h.f<T> c;

    public static final class a<T> {
        private static final Object d = null;
        private static Executor e;

        @Nullable
        private Executor a;
        private Executor b;
        private final h.f<T> c;

        static {
            d = new Object();
        }

        public a(@NonNull h.f<T> r1) {
            this.c = r1;
        }

        @NonNull
        public c<T> a() {
            if (this.b != null) goto L15;
            Object r0 = d;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (e != null) goto L9;
            e = com.yy.base.taskexecutor.hook.a.d(2, "\u200bandroidx.recyclerview.widget.AsyncDifferConfig$Builder", "androidx.recyclerview.widget.AsyncDifferConfig$Builder#build");     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
            this.b = e;
        L15:
            return new c(this.a, this.b, this.c);
        }
    }

    c(@Nullable Executor r1, @NonNull Executor r2, @NonNull h.f<T> r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public Executor a() {
        return this.b;
    }

    @NonNull
    public h.f<T> b() {
        return this.c;
    }

    @Nullable
    @RestrictTo
    public Executor c() {
        return this.a;
    }
}
