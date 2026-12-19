package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes12.dex */
final class f extends c.a {
    static final c.a a = null;

    class a implements c<Object, b<?>> {
        final /* synthetic */ Type a;
        final /* synthetic */ f b;

        a(f r1, Type r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // retrofit2.c
        public Type a() {
            return this.a;
        }

        @Override // retrofit2.c
        public /* bridge */ /* synthetic */ b<?> b(b<Object> r1) {
            return c(r1);
        }

        public b<Object> c(b<Object> r1) {
            return r1;
        }
    }

    static {
        a = new f();
    }

    f() {
    }

    @Override // retrofit2.c.a
    public c<?, ?> a(Type r1, Annotation[] r2, q r3) {
        if (c.a.b(r1) == b.class) goto L7;
        return null;
    L7:
        return new a(this, s.f(r1));
    }
}
