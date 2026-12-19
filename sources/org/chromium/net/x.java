package org.chromium.net;

import androidx.annotation.Nullable;
import java.util.Collection;
import java.util.Date;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes10.dex */
public abstract class x {

    public static abstract class a {
        private final Executor a;

        public a(Executor r2) {
            if (r2 == null) goto L7;
            this.a = r2;
            return;
        L7:
            throw new IllegalStateException("Executor must not be null");
        }

        public Executor a() {
            return this.a;
        }

        public abstract void b(x r1);
    }

    public static abstract class b {
        public b() {
        }

        @Nullable
        public abstract Date a();

        @Nullable
        public abstract Date b();

        @Nullable
        public abstract Date c();

        @Nullable
        public abstract Date d();

        public abstract String e();

        @Nullable
        public abstract Date f();

        @Nullable
        public abstract Date g();

        @Nullable
        public abstract Date h();

        @Nullable
        public abstract Date i();

        @Nullable
        public abstract Date j();

        public abstract boolean k();

        @Nullable
        public abstract Date l();

        @Nullable
        public abstract Date m();
    }

    public x() {
    }

    public abstract Collection<Object> a();

    @Nullable
    public abstract CronetException b();

    public abstract int c();

    public abstract b d();

    @Nullable
    public abstract e0 e();

    public abstract Object f();

    public abstract String g();
}
