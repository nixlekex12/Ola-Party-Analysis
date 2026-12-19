package com.yy.base.taskexecutor.job;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.taskexecutor.u;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a<E> implements com.yy.base.taskexecutor.job.f<E> {

    /* JADX INFO: renamed from: com.yy.base.taskexecutor.job.a$a, reason: collision with other inner class name */
    class C0822a extends a<E> {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.base.taskexecutor.job.a$a$a, reason: collision with other inner class name */
        class C0823a implements com.yy.base.taskexecutor.job.e<E> {
            final /* synthetic */ com.yy.base.taskexecutor.job.e a;
            final /* synthetic */ C0822a b;

            /* JADX INFO: renamed from: com.yy.base.taskexecutor.job.a$a$a$a, reason: collision with other inner class name */
            class RunnableC0824a implements Runnable {
                final /* synthetic */ Object a;
                final /* synthetic */ C0823a b;

                RunnableC0824a(C0823a r1, Object r2) {
                    this.b = r1;
                    this.a = r2;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public void run() {
                    this.b.a.onResult(this.a);
                }
            }

            /* JADX INFO: renamed from: com.yy.base.taskexecutor.job.a$a$a$b */
            class b implements Runnable {
                final /* synthetic */ Throwable a;
                final /* synthetic */ C0823a b;

                b(C0823a r1, Throwable r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.b.a.onError(this.a);
                }
            }

            C0823a(C0822a r1, com.yy.base.taskexecutor.job.e r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.base.taskexecutor.job.e
            public void onError(@NonNull Throwable r2) {
                u.q(new b(this, r2));
            }

            @Override // com.yy.base.taskexecutor.job.e
            public void onResult(@NonNull E r2) {
                u.q(new RunnableC0824a(this, r2));
            }
        }

        C0822a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.base.taskexecutor.job.f
        public void a(com.yy.base.taskexecutor.job.e<E> r3) {
            this.a.a(new C0823a(this, r3));
        }
    }

    class b extends a<E> {
        final /* synthetic */ androidx.core.util.a a;
        final /* synthetic */ a b;

        /* JADX INFO: renamed from: com.yy.base.taskexecutor.job.a$b$a, reason: collision with other inner class name */
        class C0825a implements com.yy.base.taskexecutor.job.e<E> {
            final /* synthetic */ com.yy.base.taskexecutor.job.e a;
            final /* synthetic */ b b;

            C0825a(b r1, com.yy.base.taskexecutor.job.e r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.base.taskexecutor.job.e
            public void onError(@NonNull Throwable r2) {
                this.a.onError(r2);
            }

            @Override // com.yy.base.taskexecutor.job.e
            public void onResult(@NonNull E r2) {
                this.b.a.accept(r2);     // Catch: Throwable -> L4
                this.a.onResult(r2);     // Catch: Throwable -> L4
                return;
            L4:
                th = move-exception;
                this.a.onError(th);
            }
        }

        b(a r1, androidx.core.util.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.base.taskexecutor.job.f
        public void a(com.yy.base.taskexecutor.job.e<E> r3) {
            this.b.a(new C0825a(this, r3));
        }
    }

    class c extends a<E> {
        final /* synthetic */ androidx.core.util.a a;
        final /* synthetic */ a b;

        /* JADX INFO: renamed from: com.yy.base.taskexecutor.job.a$c$a, reason: collision with other inner class name */
        class C0826a implements com.yy.base.taskexecutor.job.e<E> {
            final /* synthetic */ com.yy.base.taskexecutor.job.e a;
            final /* synthetic */ c b;

            C0826a(c r1, com.yy.base.taskexecutor.job.e r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.base.taskexecutor.job.e
            public void onError(@NonNull Throwable th) {
                this.b.a.accept(th);     // Catch: Throwable -> L4
            L5:
                this.a.onError(th);
                return;
            L4:
                th = th;
                goto L5
            }

            @Override // com.yy.base.taskexecutor.job.e
            public void onResult(@NonNull E r2) {
                this.a.onResult(r2);
            }
        }

        c(a r1, androidx.core.util.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.base.taskexecutor.job.f
        public void a(com.yy.base.taskexecutor.job.e<E> r3) {
            this.b.a(new C0826a(this, r3));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class d<T> extends a<T> {
        final /* synthetic */ Object a;

        d(Object r1) {
            this.a = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.base.taskexecutor.job.f
        public void a(com.yy.base.taskexecutor.job.e<T> r2) {
            r2.onResult(this.a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    class e<R> extends a<R> {
        final /* synthetic */ com.yy.base.taskexecutor.job.f[] a;
        final /* synthetic */ androidx.arch.core.util.a b;

        /* JADX INFO: renamed from: com.yy.base.taskexecutor.job.a$e$a, reason: collision with other inner class name */
        class C0827a implements androidx.core.util.a<Throwable> {
            final /* synthetic */ AtomicBoolean a;
            final /* synthetic */ com.yy.base.taskexecutor.job.e b;
            final /* synthetic */ e c;

            C0827a(e r1, AtomicBoolean r2, com.yy.base.taskexecutor.job.e r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            public void a(Throwable r3) {
                if (this.a.getAndSet(true) == true) goto L5;
                this.b.onError(r3);
                return;
            L5:
                com.yy.base.a.c("SingleStream", "onError: ", new Object[]{r3});
            }

            @Override // androidx.core.util.a
            public /* bridge */ /* synthetic */ void accept(Throwable r1) {
                a(r1);
            }
        }

        class b implements androidx.core.util.a<Unit> {
            final /* synthetic */ AtomicInteger a;
            final /* synthetic */ com.yy.base.taskexecutor.job.e b;
            final /* synthetic */ Object[] c;
            final /* synthetic */ e d;

            b(e r1, AtomicInteger r2, com.yy.base.taskexecutor.job.e r3, Object[] r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public void a(Unit r3) {
                if (this.a.decrementAndGet() != 0) goto L11;
                com.yy.base.taskexecutor.job.e r4 = this.b;     // Catch: Throwable -> L6
                Object r0 = this.d.b.apply(this.c);     // Catch: Throwable -> L6
                Objects.requireNonNull(r0);     // Catch: Throwable -> L6
                r4.onResult(r0);     // Catch: Throwable -> L6
                return;
            L6:
                th = move-exception;
                this.b.onError(th);
                return;
            }

            @Override // androidx.core.util.a
            public /* bridge */ /* synthetic */ void accept(Unit r1) {
                a(r1);
            }
        }

        class c implements com.yy.base.taskexecutor.job.e {
            final /* synthetic */ Object[] a;
            final /* synthetic */ int b;
            final /* synthetic */ androidx.core.util.a c;
            final /* synthetic */ androidx.core.util.a d;
            final /* synthetic */ e e;

            c(e r1, Object[] r2, int r3, androidx.core.util.a r4, androidx.core.util.a r5) {
                this.e = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
                this.d = r5;
            }

            @Override // com.yy.base.taskexecutor.job.e
            public void onError(@NonNull Throwable r2) {
                this.d.accept(r2);
            }

            @Override // com.yy.base.taskexecutor.job.e
            public void onResult(@NonNull Object r3) {
                this.a[this.b] = r3;
                this.c.accept(Unit.a);
            }
        }

        e(com.yy.base.taskexecutor.job.f[] r1, androidx.arch.core.util.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.base.taskexecutor.job.f
        public void a(com.yy.base.taskexecutor.job.e<R> r12) {
            int r1 = 0;
            AtomicBoolean r0 = new AtomicBoolean(false);
            AtomicInteger r2 = new AtomicInteger(this.a.length);
            Object[] r3 = new Object[this.a.length];
            C0827a r10 = new C0827a(this, r0, r12);
            b r4 = new b(this, r2, r12, r3);
        L3:
            com.yy.base.taskexecutor.job.f[] r13 = this.a;
            if (r1 >= r13.length) goto L6;
            r13[r1].a(new c(this, r3, r1, r4, r10));
            r1 = r1 + 1;
            goto L3
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    class f<R> implements androidx.arch.core.util.a<Object[], R> {
        final /* synthetic */ com.yy.base.function.a a;

        f(com.yy.base.function.a r1) {
            this.a = r1;
        }

        @Override // androidx.arch.core.util.a
        public /* bridge */ /* synthetic */ Object apply(Object[] r1) {
            return b(r1);
        }

        public R b(Object[] r4) {
            return (R) this.a.apply(r4[0], r4[1]);
        }
    }

    class g implements com.yy.base.taskexecutor.job.e<E> {
        final /* synthetic */ androidx.core.util.a a;
        final /* synthetic */ androidx.core.util.a b;
        final /* synthetic */ a c;

        g(a r1, androidx.core.util.a r2, androidx.core.util.a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.base.taskexecutor.job.e
        public void onError(@NonNull Throwable r2) {
            androidx.core.util.a r0 = this.b;
            if (r0 == null) goto L6;
            r0.accept(r2);
            return;
        }

        @Override // com.yy.base.taskexecutor.job.e
        public void onResult(@NonNull E r2) {
            androidx.core.util.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.accept(r2);
            return;
        }
    }

    class h implements com.yy.base.taskexecutor.job.e<E> {
        final /* synthetic */ a a;

        h(a r1) {
            this.a = r1;
        }

        @Override // com.yy.base.taskexecutor.job.e
        public void onError(@NonNull Throwable r1) {
        }

        @Override // com.yy.base.taskexecutor.job.e
        public void onResult(@NonNull E r1) {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    class i<R> extends a<R> {
        final /* synthetic */ androidx.arch.core.util.a a;
        final /* synthetic */ a b;

        /* JADX INFO: renamed from: com.yy.base.taskexecutor.job.a$i$a, reason: collision with other inner class name */
        class C0828a implements com.yy.base.taskexecutor.job.e<E> {
            final /* synthetic */ com.yy.base.taskexecutor.job.e a;
            final /* synthetic */ i b;

            C0828a(i r1, com.yy.base.taskexecutor.job.e r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.base.taskexecutor.job.e
            public void onError(@NonNull Throwable r2) {
                this.a.onError(r2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.yy.base.taskexecutor.job.e
            public void onResult(@NonNull E r2) {
                Object r3 = this.b.a.apply(r2);     // Catch: Throwable -> L4
                Objects.requireNonNull(r3);     // Catch: Throwable -> L4
                this.a.onResult(r3);     // Catch: Throwable -> L4
                return;
            L4:
                th = move-exception;
                this.a.onError(th);
            }
        }

        i(a r1, androidx.arch.core.util.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.base.taskexecutor.job.f
        public void a(com.yy.base.taskexecutor.job.e<R> r3) {
            this.b.a(new C0828a(this, r3));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    class j<R> extends a<R> {
        final /* synthetic */ androidx.arch.core.util.a a;
        final /* synthetic */ a b;

        /* JADX INFO: renamed from: com.yy.base.taskexecutor.job.a$j$a, reason: collision with other inner class name */
        class C0829a implements com.yy.base.taskexecutor.job.e<E> {
            final /* synthetic */ com.yy.base.taskexecutor.job.e a;
            final /* synthetic */ j b;

            /* JADX INFO: renamed from: com.yy.base.taskexecutor.job.a$j$a$a, reason: collision with other inner class name */
            class C0830a implements com.yy.base.taskexecutor.job.e<R> {
                final /* synthetic */ C0829a a;

                C0830a(C0829a r1) {
                    this.a = r1;
                }

                @Override // com.yy.base.taskexecutor.job.e
                public void onError(@NonNull Throwable r2) {
                    this.a.a.onError(r2);
                }

                @Override // com.yy.base.taskexecutor.job.e
                public void onResult(@NonNull R r2) {
                    com.yy.base.taskexecutor.job.e r0 = this.a.a;     // Catch: Throwable -> L4
                    Objects.requireNonNull(r2);     // Catch: Throwable -> L4
                    r0.onResult(r2);     // Catch: Throwable -> L4
                    return;
                L4:
                    th = move-exception;
                    this.a.a.onError(th);
                }
            }

            C0829a(j r1, com.yy.base.taskexecutor.job.e r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.base.taskexecutor.job.e
            public void onError(@NonNull Throwable r2) {
                this.a.onError(r2);
            }

            @Override // com.yy.base.taskexecutor.job.e
            public void onResult(@NonNull E r2) {
                com.yy.base.taskexecutor.job.f r3 = (com.yy.base.taskexecutor.job.f) this.b.a.apply(r2);     // Catch: Throwable -> L4
                Objects.requireNonNull(r3);     // Catch: Throwable -> L4
                r3.a(new C0830a(this));     // Catch: Throwable -> L4
                return;
            L4:
                th = move-exception;
                this.a.onError(th);
            }
        }

        j(a r1, androidx.arch.core.util.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.base.taskexecutor.job.f
        public void a(com.yy.base.taskexecutor.job.e<R> r3) {
            this.b.a(new C0829a(this, r3));
        }
    }

    class k extends a<E> {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.base.taskexecutor.job.a$k$a, reason: collision with other inner class name */
        class C0831a implements com.yy.base.taskexecutor.job.e<E> {
            final /* synthetic */ com.yy.base.taskexecutor.job.e a;
            final /* synthetic */ k b;

            /* JADX INFO: renamed from: com.yy.base.taskexecutor.job.a$k$a$a, reason: collision with other inner class name */
            class RunnableC0832a implements Runnable {
                final /* synthetic */ Object a;
                final /* synthetic */ C0831a b;

                RunnableC0832a(C0831a r1, Object r2) {
                    this.b = r1;
                    this.a = r2;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public void run() {
                    this.b.a.onResult(this.a);
                }
            }

            /* JADX INFO: renamed from: com.yy.base.taskexecutor.job.a$k$a$b */
            class b implements Runnable {
                final /* synthetic */ Throwable a;
                final /* synthetic */ C0831a b;

                b(C0831a r1, Throwable r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.b.a.onError(this.a);
                }
            }

            C0831a(k r1, com.yy.base.taskexecutor.job.e r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.base.taskexecutor.job.e
            public void onError(@NonNull Throwable r2) {
                u.W(new b(this, r2));
            }

            @Override // com.yy.base.taskexecutor.job.e
            public void onResult(@NonNull E r2) {
                u.W(new RunnableC0832a(this, r2));
            }
        }

        k(a r1) {
            this.a = r1;
        }

        @Override // com.yy.base.taskexecutor.job.f
        public void a(com.yy.base.taskexecutor.job.e<E> r3) {
            this.a.a(new C0831a(this, r3));
        }
    }

    public a() {
    }

    public static <T> a<T> e(@NonNull T r1) {
        Objects.requireNonNull(r1);
        return new d(r1);
    }

    public static <E1, E2, R> a<R> k(@NonNull com.yy.base.taskexecutor.job.f<E1> r2, @NonNull com.yy.base.taskexecutor.job.f<E2> r3, @NonNull com.yy.base.function.a<E1, E2, R> r4) {
        Objects.requireNonNull(r2);
        Objects.requireNonNull(r3);
        Objects.requireNonNull(r4);
        return l(new f(r4), new com.yy.base.taskexecutor.job.f[]{r2, r3});
    }

    @SafeVarargs
    public static <E, R> a<R> l(@NonNull androidx.arch.core.util.a<Object[], R> r1, @NonNull com.yy.base.taskexecutor.job.f<? extends E>... r2) {
        Objects.requireNonNull(r1);
        Objects.requireNonNull(r2);
        return new e(r2, r1);
    }

    public a<E> b(@NonNull androidx.core.util.a<Throwable> r2) {
        return new c(this, r2);
    }

    public a<E> c(@NonNull androidx.core.util.a<E> r2) {
        return new b(this, r2);
    }

    public <R> a<R> d(@NonNull androidx.arch.core.util.a<E, com.yy.base.taskexecutor.job.f<R>> r2) {
        return new j(this, r2);
    }

    public <R> a<R> f(@NonNull androidx.arch.core.util.a<E, R> r2) {
        return new i(this, r2);
    }

    public void g() {
        a(new h(this));
    }

    public void h(@Nullable androidx.core.util.a<E> r2, @Nullable androidx.core.util.a<Throwable> r3) {
        a(new g(this, r2, r3));
    }

    public a<E> i() {
        return new k(this);
    }

    public a<E> j() {
        return new C0822a(this);
    }

    public <T, R> a<R> m(@NonNull com.yy.base.taskexecutor.job.f<T> r1, @NonNull com.yy.base.function.a<E, T, R> r2) {
        Objects.requireNonNull(r1);
        Objects.requireNonNull(r2);
        return k(this, r1, r2);
    }
}
