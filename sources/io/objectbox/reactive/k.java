package io.objectbox.reactive;

import io.objectbox.annotation.apihint.Internal;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class k<T> {
    private final b<T> a;
    private final Object b;
    private io.objectbox.reactive.a<T> c;
    private boolean d;
    private boolean e;
    private boolean f;
    private f<T, Object> g;
    private j h;
    private h i;

    class a implements io.objectbox.reactive.a<T>, g<T> {
        private final e a;
        private k<T>.a.b b;
        private k<T>.a.C2744a c;
        final /* synthetic */ k d;

        /* JADX INFO: renamed from: io.objectbox.reactive.k$a$a, reason: collision with other inner class name */
        class C2744a implements i<T> {
            final /* synthetic */ a a;

            C2744a(a r1) {
                this.a = r1;
            }

            @Override // io.objectbox.reactive.i
            public void a(T r3) {
                if (a.c(this.a).isCanceled() == true) goto L13;
                k.d(this.a.d).a(r3);     // Catch: Throwable -> L6 RuntimeException -> L8
                return;
            L6:
                e = move-exception;
                a.d(this.a, e, "Observer failed without an ErrorObserver set");
                return;
            }
        }

        class b implements i<Throwable> {
            final /* synthetic */ a a;

            b(a r1) {
                this.a = r1;
            }

            @Override // io.objectbox.reactive.i
            public /* bridge */ /* synthetic */ void a(Throwable r1) {
                b(r1);
            }

            public void b(Throwable r2) {
                if (a.c(this.a).isCanceled() == true) goto L6;
                k.b(this.a.d).onError(r2);
                return;
            }
        }

        public a(k r1, e r2) {
            this.d = r1;
            this.a = r2;
            if (k.a(r1) == null) goto L8;
            this.c = new C2744a(this);
            if (k.b(r1) == null) goto L9;
            this.b = new b(this);
            return;
        L9:
            return;
        }

        static /* synthetic */ e c(a r0) {
            return r0.a;
        }

        static /* synthetic */ void d(a r0, Throwable r1, String r2) {
            r0.f(r1, r2);
        }

        private void f(Throwable r2, String r3) {
            if (k.b(this.d) != null) goto L5;
            RuntimeException r0 = new RuntimeException(r3, r2);
            r0.printStackTrace();
            throw r0;
        L5:
            if (this.a.isCanceled() == false) goto L7;
            return;
        L7:
            if (k.a(this.d) == null) goto L9;
            k.a(this.d).a(this.b, r2);
            return;
        L9:
            k.b(this.d).onError(r2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private void g(T r2) {
            if (this.a.isCanceled() == false) goto L10;
            return;
        L10:
            e(k.c(this.d).a(r2));     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            f(th, "Transformer failed without an ErrorObserver set");
        }

        @Override // io.objectbox.reactive.a
        public void a(T r2) {
            if (k.c(this.d) == null) goto L5;
            g(r2);
            return;
        L5:
            e(r2);
        }

        @Override // io.objectbox.reactive.g
        public io.objectbox.reactive.a<T> b() {
            return k.d(this.d);
        }

        void e(T r3) {
            if (this.a.isCanceled() == false) goto L5;
            return;
        L5:
            if (k.a(this.d) == null) goto L14;
            k.a(this.d).a(this.c, r3);
            return;
        L14:
            k.d(this.d).a(r3);     // Catch: Error -> L9 Throwable -> L11
            return;
        L11:
            e = move-exception;
            f(e, "Observer failed without an ErrorObserver set");
        }
    }

    @Internal
    public k(b<T> r1, @Nullable Object r2) {
        this.a = r1;
        this.b = r2;
    }

    static /* synthetic */ j a(k r0) {
        return r0.h;
    }

    static /* synthetic */ h b(k r0) {
        return r0.i;
    }

    static /* synthetic */ f c(k r0) {
        return r0.g;
    }

    static /* synthetic */ io.objectbox.reactive.a d(k r0) {
        return r0.c;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public d e(a r5) {
        if (this.d == false) goto L5;
        l r0 = new l(r5);
        r5 = r0;
    L6:
        this.c = r5;
        e r1 = new e(this.a, this.b, r5);
        if (r0 == null) goto L10;
        r0.c(r1);
    L10:
        if (this.g == null) goto L12;
    L15:
        r5 = new a(this, r1);
    L17:
        if (this.e == true) goto L19;
        this.a.b(r5, this.b);
        if (this.f == true) goto L26;
    L25:
        this.a.c(r5, this.b);
    L26:
        return r1;
    L19:
        if (this.f == false) goto L25;
        throw new IllegalStateException("Illegal combination of single() and onlyChanges()");
    L12:
        if (this.h != null) goto L15;
        if (this.i == null) goto L17;
    L5:
        r0 = null;
        goto L6
    }

    public k<T> f(j r2) {
        if (this.h != null) goto L7;
        this.h = r2;
        return this;
    L7:
        throw new IllegalStateException("Only one scheduler allowed");
    }

    public k<T> g() {
        this.f = true;
        return this;
    }

    public k<T> h() {
        this.d = true;
        return this;
    }
}
