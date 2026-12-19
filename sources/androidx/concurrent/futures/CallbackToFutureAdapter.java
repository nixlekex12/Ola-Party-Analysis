package androidx.concurrent.futures;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.common.util.concurrent.m;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class CallbackToFutureAdapter {

    static final class FutureGarbageCollectedException extends Throwable {
        FutureGarbageCollectedException(String r1) {
            super(r1);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            monitor-enter(this);
            monitor-exit(this);
            return this;
        }
    }

    public static final class a<T> {
        Object a;
        c<T> b;
        private androidx.concurrent.futures.b<Void> c;
        private boolean d;

        a() {
            this.c = androidx.concurrent.futures.b.a();
        }

        private void d() {
            this.a = null;
            this.b = null;
            this.c = null;
        }

        void a() {
            this.a = null;
            this.b = null;
            this.c.set(null);
        }

        public boolean b(T r3) {
            boolean r0 = true;
            this.d = true;
            c<T> r1 = this.b;
            if (r1 != null) goto L5;
        L7:
            r0 = false;
        L8:
            if (r0 == false) goto L10;
            d();
        L10:
            return r0;
        L5:
            if (r1.b(r3) == false) goto L7;
            goto L7
        }

        public boolean c() {
            boolean r0 = true;
            this.d = true;
            c<T> r1 = this.b;
            if (r1 != null) goto L5;
        L7:
            r0 = false;
        L8:
            if (r0 == false) goto L10;
            d();
        L10:
            return r0;
        L5:
            if (r1.a(true) == false) goto L7;
            goto L7
        }

        public boolean e(@NonNull Throwable r3) {
            boolean r0 = true;
            this.d = true;
            c<T> r1 = this.b;
            if (r1 != null) goto L5;
        L7:
            r0 = false;
        L8:
            if (r0 == false) goto L10;
            d();
        L10:
            return r0;
        L5:
            if (r1.c(r3) == false) goto L7;
            goto L7
        }

        protected void finalize() {
            c<T> r0 = this.b;
            if (r0 == null) goto L8;
            if (r0.isDone() == true) goto L8;
            r0.c(new FutureGarbageCollectedException("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a));
        L8:
            if (this.d == true) goto L13;
            androidx.concurrent.futures.b<Void> r1 = this.c;
            if (r1 == null) goto L14;
            r1.set(null);
            return;
        L14:
            return;
        }
    }

    public interface b<T> {
        @Nullable
        Object a(@NonNull a<T> r1) throws Exception;
    }

    private static final class c<T> implements m<T> {
        final WeakReference<a<T>> a;
        private final AbstractResolvableFuture<T> b;

        class a extends AbstractResolvableFuture<T> {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // androidx.concurrent.futures.AbstractResolvableFuture
            protected String pendingToString() {
                a<T> r0 = this.a.a.get();
                if (r0 != null) goto L7;
                return "Completer object has been garbage collected, future will fail soon";
            L7:
                return "tag=[" + r0.a + "]";
            }
        }

        c(a<T> r2) {
            this.b = new a(this);
            this.a = new WeakReference(r2);
        }

        boolean a(boolean r2) {
            return this.b.cancel(r2);
        }

        @Override // com.google.common.util.concurrent.m
        public void addListener(@NonNull Runnable r2, @NonNull Executor r3) {
            this.b.addListener(r2, r3);
        }

        boolean b(T r2) {
            return this.b.set(r2);
        }

        boolean c(Throwable r2) {
            return this.b.setException(r2);
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean r3) {
            a<T> r0 = this.a.get();
            boolean r4 = this.b.cancel(r3);
            if (r4 == false) goto L6;
            if (r0 == null) goto L6;
            r0.a();
        L6:
            return r4;
        }

        @Override // java.util.concurrent.Future
        public T get() throws InterruptedException, ExecutionException {
            return this.b.get();
        }

        @Override // java.util.concurrent.Future
        public T get(long r2, @NonNull TimeUnit r4) throws InterruptedException, ExecutionException, TimeoutException {
            return this.b.get(r2, r4);
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.b.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.b.isDone();
        }

        public String toString() {
            return this.b.toString();
        }
    }

    @NonNull
    public static <T> m<T> a(@NonNull b<T> r3) {
        a<T> r0 = new a();
        c<T> r1 = new c(r0);
        r0.b = r1;
        r0.a = r3.getClass();
        Object r4 = r3.a(r0);     // Catch: Exception -> L7
        if (r4 == null) goto L9;
        r0.a = r4;     // Catch: Exception -> L7
    L9:
        return r1;
    L7:
        e = move-exception;
        r1.c(e);
        goto L9
    }
}
