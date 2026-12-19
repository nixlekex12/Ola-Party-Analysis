package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes12.dex */
final class g extends c.a {
    final Executor a;

    class a implements c<Object, retrofit2.b<?>> {
        final /* synthetic */ Type a;
        final /* synthetic */ g b;

        a(g r1, Type r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // retrofit2.c
        public Type a() {
            return this.a;
        }

        @Override // retrofit2.c
        public /* bridge */ /* synthetic */ retrofit2.b<?> b(retrofit2.b<Object> r1) {
            return c(r1);
        }

        public retrofit2.b<Object> c(retrofit2.b<Object> r3) {
            return new b(this.b.a, r3);
        }
    }

    static final class b<T> implements retrofit2.b<T> {
        final Executor a;
        final retrofit2.b<T> b;

        class a implements d<T> {
            final /* synthetic */ d a;
            final /* synthetic */ b b;

            /* JADX INFO: renamed from: retrofit2.g$b$a$a, reason: collision with other inner class name */
            class RunnableC2836a implements Runnable {
                final /* synthetic */ p a;
                final /* synthetic */ a b;

                RunnableC2836a(a r1, p r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (this.b.b.b.isCanceled() == false) goto L5;
                    a r0 = this.b;
                    r0.a.onFailure(r0.b, new IOException("Canceled"));
                    return;
                L5:
                    a r1 = this.b;
                    r1.a.onResponse(r1.b, this.a);
                }
            }

            /* JADX INFO: renamed from: retrofit2.g$b$a$b, reason: collision with other inner class name */
            class RunnableC2837b implements Runnable {
                final /* synthetic */ Throwable a;
                final /* synthetic */ a b;

                RunnableC2837b(a r1, Throwable r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a r0 = this.b;
                    r0.a.onFailure(r0.b, this.a);
                }
            }

            a(b r1, d r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // retrofit2.d
            public void onFailure(retrofit2.b<T> r2, Throwable r3) {
                this.b.a.execute(new RunnableC2837b(this, r3));
            }

            @Override // retrofit2.d
            public void onResponse(retrofit2.b<T> r2, p<T> r3) {
                this.b.a.execute(new RunnableC2836a(this, r3));
            }
        }

        b(Executor r1, retrofit2.b<T> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // retrofit2.b
        public void a(d<T> r3) {
            s.b(r3, "callback == null");
            this.b.a(new a(this, r3));
        }

        public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
            return mo1009clone();
        }

        @Override // retrofit2.b
        /* JADX INFO: renamed from: clone, reason: collision with other method in class */
        public retrofit2.b<T> mo1009clone() {
            return new b(this.a, this.b.mo1009clone());
        }

        @Override // retrofit2.b
        public boolean isCanceled() {
            return this.b.isCanceled();
        }
    }

    g(Executor r1) {
        this.a = r1;
    }

    @Override // retrofit2.c.a
    public c<?, ?> a(Type r1, Annotation[] r2, q r3) {
        if (c.a.b(r1) == retrofit2.b.class) goto L7;
        return null;
    L7:
        return new a(this, s.f(r1));
    }
}
