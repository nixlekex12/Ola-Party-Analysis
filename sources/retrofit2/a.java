package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.http.Streaming;

/* JADX INFO: loaded from: classes12.dex */
final class a extends retrofit2.e.a {

    /* JADX INFO: renamed from: retrofit2.a$a, reason: collision with other inner class name */
    static final class C2835a implements retrofit2.e<ResponseBody, ResponseBody> {
        static final C2835a a = null;

        static {
            a = new C2835a();
        }

        C2835a() {
        }

        public ResponseBody a(ResponseBody r2) throws IOException {
            ResponseBody r0 = s.a(r2);     // Catch: Throwable -> L5
            r2.close();
            return r0;
        L5:
            th = move-exception;
            r2.close();
            throw th;
        }

        @Override // retrofit2.e
        public /* bridge */ /* synthetic */ ResponseBody convert(ResponseBody r1) throws IOException {
            return a(r1);
        }
    }

    static final class b implements retrofit2.e<RequestBody, RequestBody> {
        static final b a = null;

        static {
            a = new b();
        }

        b() {
        }

        public RequestBody a(RequestBody r1) {
            return r1;
        }

        @Override // retrofit2.e
        public /* bridge */ /* synthetic */ RequestBody convert(RequestBody r1) throws IOException {
            return a(r1);
        }
    }

    static final class c implements retrofit2.e<ResponseBody, ResponseBody> {
        static final c a = null;

        static {
            a = new c();
        }

        c() {
        }

        public ResponseBody a(ResponseBody r1) {
            return r1;
        }

        @Override // retrofit2.e
        public /* bridge */ /* synthetic */ ResponseBody convert(ResponseBody r1) throws IOException {
            return a(r1);
        }
    }

    static final class d implements retrofit2.e<Object, String> {
        static final d a = null;

        static {
            a = new d();
        }

        d() {
        }

        public String a(Object r1) {
            return r1.toString();
        }

        @Override // retrofit2.e
        public /* bridge */ /* synthetic */ String convert(Object r1) throws IOException {
            return a(r1);
        }
    }

    static final class e implements retrofit2.e<ResponseBody, Void> {
        static final e a = null;

        static {
            a = new e();
        }

        e() {
        }

        public Void a(ResponseBody r1) {
            r1.close();
            return null;
        }

        @Override // retrofit2.e
        public /* bridge */ /* synthetic */ Void convert(ResponseBody r1) throws IOException {
            return a(r1);
        }
    }

    a() {
    }

    @Override // retrofit2.e.a
    public retrofit2.e<?, RequestBody> a(Type r1, Annotation[] r2, Annotation[] r3, q r4) {
        if (RequestBody.class.isAssignableFrom(s.i(r1)) == true) goto L5;
        return null;
    L5:
        return b.a;
    }

    @Override // retrofit2.e.a
    public retrofit2.e<ResponseBody, ?> b(Type r1, Annotation[] r2, q r3) {
        if (r1 != ResponseBody.class) goto L10;
        if (s.m(r2, Streaming.class) == false) goto L8;
        return c.a;
    L8:
        return C2835a.a;
    L10:
        if (r1 == Void.class) goto L12;
        return null;
    L12:
        return e.a;
    }
}
