package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes12.dex */
public final class q {
    private final Map<Method, r<?, ?>> a;
    final Call.Factory b;
    final HttpUrl c;
    final List<e.a> d;
    final List<c.a> e;

    @Nullable
    final Executor f;
    final boolean g;

    class a implements InvocationHandler {
        private final j a;
        final /* synthetic */ Class b;
        final /* synthetic */ q c;

        a(q r1, Class r2) {
            this.c = r1;
            this.b = r2;
            this.a = j.d();
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object r3, Method r4, @Nullable Object[] r5) throws Throwable {
            if (r4.getDeclaringClass() != Object.class) goto L7;
            return r4.invoke(this, r5);
        L7:
            if (this.a.f(r4) == true) goto L9;
            r<?, ?> r6 = this.c.f(r4);
            return r6.a(new h(r6, r5));
        L9:
            return this.a.e(r4, this.b, r3, r5);
        }
    }

    public static final class b {
        private final j a;

        @Nullable
        private Call.Factory b;
        private HttpUrl c;
        private final List<e.a> d;
        private final List<c.a> e;

        @Nullable
        private Executor f;
        private boolean g;

        public b() {
            this(j.d());
        }

        b(j r2) {
            this.d = new ArrayList();
            this.e = new ArrayList();
            this.a = r2;
        }

        public b a(e.a r3) {
            this.d.add((e.a) s.b(r3, "factory == null"));
            return this;
        }

        public b b(String r4) {
            s.b(r4, "baseUrl == null");
            HttpUrl r0 = HttpUrl.parse(r4);
            if (r0 == null) goto L7;
            return c(r0);
        L7:
            throw new IllegalArgumentException("Illegal URL: " + r4);
        }

        public b c(HttpUrl r4) {
            s.b(r4, "baseUrl == null");
            List<String> r0 = r4.pathSegments();
            if ("".equals(r0.get(r0.size() - 1)) == false) goto L7;
            this.c = r4;
            return this;
        L7:
            throw new IllegalArgumentException("baseUrl must end in /: " + r4);
        }

        public q d() {
            if (this.c == null) goto L13;
            Call.Factory r0 = this.b;
            if (r0 != null) goto L7;
            r0 = new OkHttpClient();
        L7:
            Call.Factory r2 = r0;
            Executor r1 = this.f;
            if (r1 != null) goto L10;
            r1 = this.a.b();
        L10:
            Executor r6 = r1;
            ArrayList r3 = new ArrayList(this.e);
            r3.add(this.a.a(r6));
            ArrayList r4 = new ArrayList(this.d.size() + 1);
            r4.add(new retrofit2.a());
            r4.addAll(this.d);
            return new q(r2, this.c, Collections.unmodifiableList(r4), Collections.unmodifiableList(r3), r6, this.g);
        L13:
            throw new IllegalStateException("Base URL required.");
        }

        public b e(Call.Factory r2) {
            this.b = (Call.Factory) s.b(r2, "factory == null");
            return this;
        }

        public b f(OkHttpClient r2) {
            return e((Call.Factory) s.b(r2, "client == null"));
        }
    }

    q(Call.Factory r2, HttpUrl r3, List<e.a> r4, List<c.a> r5, @Nullable Executor r6, boolean r7) {
        this.a = new ConcurrentHashMap();
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = r6;
        this.g = r7;
    }

    private void e(Class<?> r6) {
        j r0 = j.d();
        Method[] r7 = r6.getDeclaredMethods();
        int r1 = r7.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L8;
        Method r3 = r7[r2];
        if (r0.f(r3) == true) goto L7;
        f(r3);
    L7:
        r2 = r2 + 1;
        goto L3
    }

    public HttpUrl a() {
        return this.c;
    }

    public c<?, ?> b(Type r2, Annotation[] r3) {
        return g(null, r2, r3);
    }

    public Call.Factory c() {
        return this.b;
    }

    public <T> T d(Class<T> r4) {
        s.r(r4);
        if (this.g == false) goto L6;
        e(r4);
    L6:
        return (T) Proxy.newProxyInstance(r4.getClassLoader(), new Class[]{r4}, new a(this, r4));
    }

    r<?, ?> f(Method r4) {
        r<?, ?> r0 = this.a.get(r4);
        if (r0 == null) goto L5;
        return r0;
    L5:
        Map<Method, r<?, ?>> r1 = this.a;
        monitor-enter(r1);
        r r2 = this.a.get(r4);     // Catch: Throwable -> L12
        if (r2 != null) goto L10;
        r2 = new r.a(this, r4).a();     // Catch: Throwable -> L12
        this.a.put(r4, r2);     // Catch: Throwable -> L12
    L10:
        monitor-exit(r1);     // Catch: Throwable -> L12
        return r2;
    L12:
        th = move-exception;
        throw th;
    }

    public c<?, ?> g(@Nullable c.a r5, Type r6, Annotation[] r7) {
        s.b(r6, "returnType == null");
        s.b(r7, "annotations == null");
        int r0 = this.e.indexOf(r5) + 1;
        int r1 = this.e.size();
        int r2 = r0;
    L3:
        if (r2 >= r1) goto L8;
        c<?, ?> r3 = this.e.get(r2).a(r6, r7, this);
        if (r3 != null) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r3;
    L8:
        StringBuilder r8 = new StringBuilder("Could not locate call adapter for ");
        r8.append(r6);
        r8.append(".\n");
        if (r5 == null) goto L14;
        r8.append("  Skipped:");
        int r9 = 0;
    L11:
        if (r9 >= r0) goto L13;
        r8.append("\n   * ");
        r8.append(this.e.get(r9).getClass().getName());
        r9 = r9 + 1;
        goto L11
    L13:
        r8.append('\n');
    L14:
        r8.append("  Tried:");
        int r10 = this.e.size();
    L15:
        if (r0 >= r10) goto L18;
        r8.append("\n   * ");
        r8.append(this.e.get(r0).getClass().getName());
        r0 = r0 + 1;
        goto L15
    L18:
        throw new IllegalArgumentException(r8.toString());
    }

    public <T> e<T, RequestBody> h(@Nullable e.a r5, Type r6, Annotation[] r7, Annotation[] r8) {
        s.b(r6, "type == null");
        s.b(r7, "parameterAnnotations == null");
        s.b(r8, "methodAnnotations == null");
        int r0 = this.d.indexOf(r5) + 1;
        int r1 = this.d.size();
        int r2 = r0;
    L3:
        if (r2 >= r1) goto L8;
        e<T, RequestBody> r3 = (e<T, RequestBody>) this.d.get(r2).a(r6, r7, r8, this);
        if (r3 != null) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r3;
    L8:
        StringBuilder r9 = new StringBuilder("Could not locate RequestBody converter for ");
        r9.append(r6);
        r9.append(".\n");
        if (r5 == null) goto L14;
        r9.append("  Skipped:");
        int r10 = 0;
    L11:
        if (r10 >= r0) goto L13;
        r9.append("\n   * ");
        r9.append(this.d.get(r10).getClass().getName());
        r10 = r10 + 1;
        goto L11
    L13:
        r9.append('\n');
    L14:
        r9.append("  Tried:");
        int r11 = this.d.size();
    L15:
        if (r0 >= r11) goto L18;
        r9.append("\n   * ");
        r9.append(this.d.get(r0).getClass().getName());
        r0 = r0 + 1;
        goto L15
    L18:
        throw new IllegalArgumentException(r9.toString());
    }

    public <T> e<ResponseBody, T> i(@Nullable e.a r5, Type r6, Annotation[] r7) {
        s.b(r6, "type == null");
        s.b(r7, "annotations == null");
        int r0 = this.d.indexOf(r5) + 1;
        int r1 = this.d.size();
        int r2 = r0;
    L3:
        if (r2 >= r1) goto L8;
        e<ResponseBody, T> r3 = (e<ResponseBody, T>) this.d.get(r2).b(r6, r7, this);
        if (r3 != null) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r3;
    L8:
        StringBuilder r8 = new StringBuilder("Could not locate ResponseBody converter for ");
        r8.append(r6);
        r8.append(".\n");
        if (r5 == null) goto L14;
        r8.append("  Skipped:");
        int r9 = 0;
    L11:
        if (r9 >= r0) goto L13;
        r8.append("\n   * ");
        r8.append(this.d.get(r9).getClass().getName());
        r9 = r9 + 1;
        goto L11
    L13:
        r8.append('\n');
    L14:
        r8.append("  Tried:");
        int r10 = this.d.size();
    L15:
        if (r0 >= r10) goto L18;
        r8.append("\n   * ");
        r8.append(this.d.get(r0).getClass().getName());
        r0 = r0 + 1;
        goto L15
    L18:
        throw new IllegalArgumentException(r8.toString());
    }

    public <T> e<T, RequestBody> j(Type r2, Annotation[] r3, Annotation[] r4) {
        return h(null, r2, r3, r4);
    }

    public <T> e<ResponseBody, T> k(Type r2, Annotation[] r3) {
        return i(null, r2, r3);
    }

    public <T> e<T, String> l(Type r4, Annotation[] r5) {
        s.b(r4, "type == null");
        s.b(r5, "annotations == null");
        int r0 = this.d.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L9;
        e<T, String> r2 = (e<T, String>) this.d.get(r1).c(r4, r5, this);
        if (r2 != null) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return r2;
    L9:
        return retrofit2.a.d.a;
    }
}
