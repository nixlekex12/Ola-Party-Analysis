package retrofit2;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.Nullable;
import okhttp3.Headers;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: classes12.dex */
abstract class i<T> {

    class a extends i<Iterable<T>> {
        final /* synthetic */ i a;

        a(i r1) {
            this.a = r1;
        }

        @Override // retrofit2.i
        /* bridge */ /* synthetic */ void a(retrofit2.o r1, @Nullable Object r2) throws IOException {
            d(r1, (Iterable) r2);
        }

        void d(retrofit2.o r3, @Nullable Iterable<T> r4) throws IOException {
            if (r4 != null) goto L4;
            return;
        L4:
            Iterator<T> r5 = r4.iterator();
        L6:
            if (r5.hasNext() == false) goto L8;
            T r0 = r5.next();
            this.a.a(r3, r0);
            goto L6
        }
    }

    class b extends i<Object> {
        final /* synthetic */ i a;

        b(i r1) {
            this.a = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // retrofit2.i
        void a(retrofit2.o r5, @Nullable Object r6) throws IOException {
            if (r6 != null) goto L4;
            return;
        L4:
            int r0 = 0;
            int r1 = Array.getLength(r6);
        L5:
            if (r0 >= r1) goto L7;
            this.a.a(r5, Array.get(r6, r0));
            r0 = r0 + 1;
            goto L5
        }
    }

    static final class c<T> extends i<T> {
        private final retrofit2.e<T, RequestBody> a;

        c(retrofit2.e<T, RequestBody> r1) {
            this.a = r1;
        }

        @Override // retrofit2.i
        void a(retrofit2.o r4, @Nullable T r5) {
            if (r5 == null) goto L10;
            r4.j(this.a.convert(r5));
            return;
        L6:
            e = move-exception;
            throw new RuntimeException("Unable to convert " + r5 + " to RequestBody", e);
        L10:
            throw new IllegalArgumentException("Body parameter value must not be null.");
        }
    }

    static final class d<T> extends i<T> {
        private final String a;
        private final retrofit2.e<T, String> b;
        private final boolean c;

        d(String r2, retrofit2.e<T, String> r3, boolean r4) {
            this.a = (String) s.b(r2, "name == null");
            this.b = r3;
            this.c = r4;
        }

        @Override // retrofit2.i
        void a(retrofit2.o r3, @Nullable T r4) throws IOException {
            if (r4 != null) goto L4;
            return;
        L4:
            String r5 = this.b.convert(r4);
            if (r5 != null) goto L7;
            return;
        L7:
            r3.a(this.a, r5, this.c);
        }
    }

    static final class e<T> extends i<Map<String, T>> {
        private final retrofit2.e<T, String> a;
        private final boolean b;

        e(retrofit2.e<T, String> r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // retrofit2.i
        /* bridge */ /* synthetic */ void a(retrofit2.o r1, @Nullable Object r2) throws IOException {
            d(r1, (Map) r2);
        }

        void d(retrofit2.o r5, @Nullable Map<String, T> r6) throws IOException {
            if (r6 == null) goto L21;
            Iterator<Map.Entry<String, T>> r7 = r6.entrySet().iterator();
        L5:
            if (r7.hasNext() == false) goto L19;
            Map.Entry<String, T> r0 = r7.next();
            String r1 = r0.getKey();
            if (r1 == null) goto L18;
            T r2 = r0.getValue();
            if (r2 == null) goto L16;
            String r3 = this.a.convert(r2);
            if (r3 == null) goto L14;
            r5.a(r1, r3, this.b);
            goto L5
        L14:
            throw new IllegalArgumentException("Field map value '" + r2 + "' converted to null by " + this.a.getClass().getName() + " for key '" + r1 + "'.");
        L16:
            throw new IllegalArgumentException("Field map contained null value for key '" + r1 + "'.");
        L18:
            throw new IllegalArgumentException("Field map contained null key.");
        L19:
            return;
        L21:
            throw new IllegalArgumentException("Field map was null.");
        }
    }

    static final class f<T> extends i<T> {
        private final String a;
        private final retrofit2.e<T, String> b;

        f(String r2, retrofit2.e<T, String> r3) {
            this.a = (String) s.b(r2, "name == null");
            this.b = r3;
        }

        @Override // retrofit2.i
        void a(retrofit2.o r2, @Nullable T r3) throws IOException {
            if (r3 != null) goto L4;
            return;
        L4:
            String r4 = this.b.convert(r3);
            if (r4 != null) goto L7;
            return;
        L7:
            r2.b(this.a, r4);
        }
    }

    static final class g<T> extends i<Map<String, T>> {
        private final retrofit2.e<T, String> a;

        g(retrofit2.e<T, String> r1) {
            this.a = r1;
        }

        @Override // retrofit2.i
        /* bridge */ /* synthetic */ void a(retrofit2.o r1, @Nullable Object r2) throws IOException {
            d(r1, (Map) r2);
        }

        void d(retrofit2.o r4, @Nullable Map<String, T> r5) throws IOException {
            if (r5 == null) goto L17;
            Iterator<Map.Entry<String, T>> r6 = r5.entrySet().iterator();
        L5:
            if (r6.hasNext() == false) goto L15;
            Map.Entry<String, T> r0 = r6.next();
            String r1 = r0.getKey();
            if (r1 == null) goto L14;
            T r2 = r0.getValue();
            if (r2 == null) goto L12;
            r4.b(r1, this.a.convert(r2));
            goto L5
        L12:
            throw new IllegalArgumentException("Header map contained null value for key '" + r1 + "'.");
        L14:
            throw new IllegalArgumentException("Header map contained null key.");
        L15:
            return;
        L17:
            throw new IllegalArgumentException("Header map was null.");
        }
    }

    static final class h<T> extends i<T> {
        private final Headers a;
        private final retrofit2.e<T, RequestBody> b;

        h(Headers r1, retrofit2.e<T, RequestBody> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // retrofit2.i
        void a(retrofit2.o r4, @Nullable T r5) {
            if (r5 != null) goto L10;
            return;
        L10:
            r4.c(this.a, this.b.convert(r5));
            return;
        L7:
            e = move-exception;
            throw new RuntimeException("Unable to convert " + r5 + " to RequestBody", e);
        }
    }

    /* JADX INFO: renamed from: retrofit2.i$i, reason: collision with other inner class name */
    static final class C2838i<T> extends i<Map<String, T>> {
        private final retrofit2.e<T, RequestBody> a;
        private final String b;

        C2838i(retrofit2.e<T, RequestBody> r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // retrofit2.i
        /* bridge */ /* synthetic */ void a(retrofit2.o r1, @Nullable Object r2) throws IOException {
            d(r1, (Map) r2);
        }

        void d(retrofit2.o r7, @Nullable Map<String, T> r8) throws IOException {
            if (r8 == null) goto L17;
            Iterator<Map.Entry<String, T>> r9 = r8.entrySet().iterator();
        L5:
            if (r9.hasNext() == false) goto L15;
            Map.Entry<String, T> r0 = r9.next();
            String r1 = r0.getKey();
            if (r1 == null) goto L14;
            T r2 = r0.getValue();
            if (r2 == null) goto L12;
            r7.c(Headers.of(new String[]{"Content-Disposition", "form-data; name=\"" + r1 + "\"", "Content-Transfer-Encoding", this.b}), this.a.convert(r2));
            goto L5
        L12:
            throw new IllegalArgumentException("Part map contained null value for key '" + r1 + "'.");
        L14:
            throw new IllegalArgumentException("Part map contained null key.");
        L15:
            return;
        L17:
            throw new IllegalArgumentException("Part map was null.");
        }
    }

    static final class j<T> extends i<T> {
        private final String a;
        private final retrofit2.e<T, String> b;
        private final boolean c;

        j(String r2, retrofit2.e<T, String> r3, boolean r4) {
            this.a = (String) s.b(r2, "name == null");
            this.b = r3;
            this.c = r4;
        }

        @Override // retrofit2.i
        void a(retrofit2.o r3, @Nullable T r4) throws IOException {
            if (r4 == null) goto L6;
            r3.e(this.a, this.b.convert(r4), this.c);
            return;
        L6:
            throw new IllegalArgumentException("Path parameter \"" + this.a + "\" value must not be null.");
        }
    }

    static final class k<T> extends i<T> {
        private final String a;
        private final retrofit2.e<T, String> b;
        private final boolean c;

        k(String r2, retrofit2.e<T, String> r3, boolean r4) {
            this.a = (String) s.b(r2, "name == null");
            this.b = r3;
            this.c = r4;
        }

        @Override // retrofit2.i
        void a(retrofit2.o r3, @Nullable T r4) throws IOException {
            if (r4 != null) goto L4;
            return;
        L4:
            String r5 = this.b.convert(r4);
            if (r5 != null) goto L7;
            return;
        L7:
            r3.f(this.a, r5, this.c);
        }
    }

    static final class l<T> extends i<Map<String, T>> {
        private final retrofit2.e<T, String> a;
        private final boolean b;

        l(retrofit2.e<T, String> r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // retrofit2.i
        /* bridge */ /* synthetic */ void a(retrofit2.o r1, @Nullable Object r2) throws IOException {
            d(r1, (Map) r2);
        }

        void d(retrofit2.o r5, @Nullable Map<String, T> r6) throws IOException {
            if (r6 == null) goto L21;
            Iterator<Map.Entry<String, T>> r7 = r6.entrySet().iterator();
        L5:
            if (r7.hasNext() == false) goto L19;
            Map.Entry<String, T> r0 = r7.next();
            String r1 = r0.getKey();
            if (r1 == null) goto L18;
            T r2 = r0.getValue();
            if (r2 == null) goto L16;
            String r3 = this.a.convert(r2);
            if (r3 == null) goto L14;
            r5.f(r1, r3, this.b);
            goto L5
        L14:
            throw new IllegalArgumentException("Query map value '" + r2 + "' converted to null by " + this.a.getClass().getName() + " for key '" + r1 + "'.");
        L16:
            throw new IllegalArgumentException("Query map contained null value for key '" + r1 + "'.");
        L18:
            throw new IllegalArgumentException("Query map contained null key.");
        L19:
            return;
        L21:
            throw new IllegalArgumentException("Query map was null.");
        }
    }

    static final class m<T> extends i<T> {
        private final retrofit2.e<T, String> a;
        private final boolean b;

        m(retrofit2.e<T, String> r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // retrofit2.i
        void a(retrofit2.o r3, @Nullable T r4) throws IOException {
            if (r4 != null) goto L4;
            return;
        L4:
            r3.f(this.a.convert(r4), null, this.b);
        }
    }

    static final class n extends i<MultipartBody.Part> {
        static final n a = null;

        static {
            a = new n();
        }

        private n() {
        }

        @Override // retrofit2.i
        /* bridge */ /* synthetic */ void a(retrofit2.o r1, @Nullable MultipartBody.Part r2) throws IOException {
            d(r1, r2);
        }

        void d(retrofit2.o r1, @Nullable MultipartBody.Part r2) {
            if (r2 == null) goto L5;
            r1.d(r2);
            return;
        }
    }

    static final class o extends i<Object> {
        o() {
        }

        @Override // retrofit2.i
        void a(retrofit2.o r2, @Nullable Object r3) {
            s.b(r3, "@Url parameter is null.");
            r2.k(r3);
        }
    }

    i() {
    }

    abstract void a(retrofit2.o r1, @Nullable T r2) throws IOException;

    final i<Object> b() {
        return new b(this);
    }

    final i<Iterable<T>> c() {
        return new a(this);
    }
}
