package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import okhttp3.Call;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.Field;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.HEAD;
import retrofit2.http.HTTP;
import retrofit2.http.Header;
import retrofit2.http.HeaderMap;
import retrofit2.http.Multipart;
import retrofit2.http.OPTIONS;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Part;
import retrofit2.http.PartMap;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;
import retrofit2.http.QueryName;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes12.dex */
final class r<R, T> {
    static final Pattern m = null;
    static final Pattern n = null;
    private final Call.Factory a;
    private final c<R, T> b;
    private final HttpUrl c;
    private final e<ResponseBody, R> d;
    private final String e;
    private final String f;
    private final Headers g;
    private final MediaType h;
    private final boolean i;
    private final boolean j;
    private final boolean k;
    private final i<?>[] l;

    static final class a<T, R> {
        final q a;
        final Method b;
        final Annotation[] c;
        final Annotation[][] d;
        final Type[] e;
        Type f;
        boolean g;
        boolean h;
        boolean i;
        boolean j;
        boolean k;
        boolean l;
        String m;
        boolean n;
        boolean o;
        boolean p;
        String q;
        Headers r;
        MediaType s;
        Set<String> t;
        i<?>[] u;
        e<ResponseBody, T> v;
        c<T, R> w;

        a(q r1, Method r2) {
            this.a = r1;
            this.b = r2;
            this.c = r2.getAnnotations();
            this.e = r2.getGenericParameterTypes();
            this.d = r2.getParameterAnnotations();
        }

        private c<T, R> b() {
            Type r0 = this.b.getGenericReturnType();
            if (s.k(r0) == true) goto L15;
            if (r0 == Void.TYPE) goto L13;
            return (c<T, R>) this.a.b(r0, this.b.getAnnotations());
        L9:
            e = move-exception;
            throw e(e, "Unable to create call adapter for %s", new Object[]{r0});
        L13:
            throw d("Service methods cannot return void.", new Object[0]);
        L15:
            throw d("Method return type must not include a type variable or wildcard: %s", new Object[]{r0});
        }

        private e<ResponseBody, T> c() {
            return this.a.k(this.f, this.b.getAnnotations());
        L5:
            e = move-exception;
            throw e(e, "Unable to create converter for %s", new Object[]{this.f});
        }

        private RuntimeException d(String r2, Object... r3) {
            return e(null, r2, r3);
        }

        private RuntimeException e(Throwable r2, String r3, Object... r4) {
            return new IllegalArgumentException(String.format(r3, r4) + "\n    for method " + this.b.getDeclaringClass().getSimpleName() + "." + this.b.getName(), r2);
        }

        private RuntimeException f(int r2, String r3, Object... r4) {
            return d(r3 + " (parameter #" + (r2 + 1) + ")", r4);
        }

        private RuntimeException g(Throwable r2, int r3, String r4, Object... r5) {
            return e(r2, r4 + " (parameter #" + (r3 + 1) + ")", r5);
        }

        private Headers h(String[] r9) {
            Headers.Builder r0 = new Headers.Builder();
            int r1 = r9.length;
            int r3 = 0;
        L3:
            if (r3 >= r1) goto L21;
            String r4 = r9[r3];
            int r5 = r4.indexOf(58);
            if (r5 == (-1)) goto L19;
            if (r5 == 0) goto L19;
            if (r5 == (r4.length() - 1)) goto L19;
            String r6 = r4.substring(0, r5);
            String r7 = r4.substring(r5 + 1).trim();
            if ("Content-Type".equalsIgnoreCase(r6) == false) goto L16;
            MediaType r8 = MediaType.parse(r7);
            if (r8 == null) goto L15;
            this.s = r8;
        L17:
            r3 = r3 + 1;
            goto L3
        L15:
            throw d("Malformed content type: %s", new Object[]{r7});
        L16:
            r0.add(r6, r7);
        L19:
            throw d("@Headers value must be in the form \"Name: Value\". Found: \"%s\"", new Object[]{r4});
        L21:
            return r0.build();
        }

        private void i(String r4, String r5, boolean r6) {
            String r0 = this.m;
            if (r0 != null) goto L19;
            this.m = r4;
            this.n = r6;
            if (r5.isEmpty() == false) goto L7;
            return;
        L7:
            int r7 = r5.indexOf(63);
            if (r7 != (-1)) goto L10;
        L16:
            this.q = r5;
            this.t = r.c(r5);
            return;
        L10:
            if (r7 >= (r5.length() - 1)) goto L16;
            String r8 = r5.substring(r7 + 1);
            if (r.m.matcher(r8).find() == false) goto L16;
            throw d("URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", new Object[]{r8});
        L19:
            throw d("Only one HTTP method is allowed. Found: %s and %s.", new Object[]{r0, r4});
        }

        private void j(Annotation r5) {
            if ((r5 instanceof DELETE) == false) goto L7;
            String r6 = ((DELETE) r5).value();
            String r0 = "DELETE";
        L5:
            i(r0, r6, false);
            return;
        L7:
            if ((r5 instanceof GET) == false) goto L10;
            r6 = ((GET) r5).value();
            r0 = "GET";
            goto L5
        L10:
            if ((r5 instanceof HEAD) == false) goto L17;
            i("HEAD", ((HEAD) r5).value(), false);
            if (Void.class.equals(this.f) == false) goto L15;
            return;
        L15:
            throw d("HEAD method must use Void as response type.", new Object[0]);
        L17:
            if ((r5 instanceof PATCH) == false) goto L21;
            String r7 = ((PATCH) r5).value();
            String r1 = "PATCH";
        L19:
            i(r1, r7, true);
            return;
        L21:
            if ((r5 instanceof POST) == false) goto L24;
            r7 = ((POST) r5).value();
            r1 = "POST";
            goto L19
        L24:
            if ((r5 instanceof PUT) == false) goto L27;
            r7 = ((PUT) r5).value();
            r1 = "PUT";
            goto L19
        L27:
            if ((r5 instanceof OPTIONS) == false) goto L30;
            r6 = ((OPTIONS) r5).value();
            r0 = "OPTIONS";
            goto L5
        L30:
            if ((r5 instanceof HTTP) == false) goto L33;
            HTTP r8 = (HTTP) r5;
            i(r8.method(), r8.path(), r8.hasBody());
            return;
        L33:
            if ((r5 instanceof retrofit2.http.Headers) == false) goto L40;
            String[] r9 = ((retrofit2.http.Headers) r5).value();
            if (r9.length == 0) goto L38;
            this.r = h(r9);
            return;
        L38:
            throw d("@Headers annotation is empty.", new Object[0]);
        L40:
            if ((r5 instanceof Multipart) == false) goto L47;
            if (this.o == true) goto L45;
            this.p = true;
            return;
        L45:
            throw d("Only one encoding annotation is allowed.", new Object[0]);
        L47:
            if ((r5 instanceof FormUrlEncoded) == true) goto L49;
            return;
        L49:
            if (this.p == true) goto L52;
            this.o = true;
            return;
        L52:
            throw d("Only one encoding annotation is allowed.", new Object[0]);
        }

        private i<?> k(int r6, Type r7, Annotation[] r8) {
            int r0 = r8.length;
            i<?> r2 = null;
            int r3 = 0;
        L3:
            if (r3 >= r0) goto L12;
            i<?> r4 = l(r6, r7, r8, r8[r3]);
            if (r4 == null) goto L9;
            if (r2 != null) goto L11;
            r2 = r4;
            goto L9
        L11:
            throw f(r6, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
        L9:
            r3 = r3 + 1;
            goto L3
        L12:
            if (r2 == null) goto L15;
            return r2;
        L15:
            throw f(r6, "No Retrofit annotation found.", new Object[0]);
        }

        private i<?> l(int r11, Type r12, Annotation[] r13, Annotation r14) {
            if ((r14 instanceof Url) == false) goto L35;
            if (this.l == true) goto L33;
            if (this.j == true) goto L31;
            if (this.k == true) goto L29;
            if (this.q != null) goto L27;
            this.l = true;
            if (r12 == HttpUrl.class) goto L25;
            if (r12 == String.class) goto L25;
            if (r12 == URI.class) goto L25;
            if ((r12 instanceof Class) == false) goto L23;
            if ("android.net.Uri".equals(((Class) r12).getName()) == true) goto L25;
        L23:
            throw f(r11, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
        L25:
            return new i.o();
        L27:
            throw f(r11, "@Url cannot be used with @%s URL", new Object[]{this.m});
        L29:
            throw f(r11, "A @Url parameter must not come after a @Query", new Object[0]);
        L31:
            throw f(r11, "@Path parameters may not be used with @Url.", new Object[0]);
        L33:
            throw f(r11, "Multiple @Url method annotations found.", new Object[0]);
        L35:
            if ((r14 instanceof Path) == false) goto L51;
            if (this.k == true) goto L49;
            if (this.l == true) goto L47;
            if (this.q == null) goto L45;
            this.j = true;
            Path r15 = (Path) r14;
            String r0 = r15.value();
            m(r11, r0);
            return new i.j(r0, this.a.l(r12, r13), r15.encoded());
        L45:
            throw f(r11, "@Path can only be used with relative url on @%s", new Object[]{this.m});
        L47:
            throw f(r11, "@Path parameters may not be used with @Url.", new Object[0]);
        L49:
            throw f(r11, "A @Path parameter must not come after a @Query.", new Object[0]);
        L51:
            if ((r14 instanceof Query) == false) goto L67;
            Query r16 = (Query) r14;
            String r1 = r16.value();
            boolean r17 = r16.encoded();
            Class<?> r2 = s.i(r12);
            this.k = true;
            if (Iterable.class.isAssignableFrom(r2) == false) goto L61;
            if ((r12 instanceof ParameterizedType) == false) goto L59;
            return new i.k(r1, this.a.l(s.h(0, (ParameterizedType) r12), r13), r17).c();
        L59:
            throw f(r11, r2.getSimpleName() + " must include generic type (e.g., " + r2.getSimpleName() + "<String>)", new Object[0]);
        L61:
            if (r2.isArray() == false) goto L65;
            return new i.k(r1, this.a.l(r.b(r2.getComponentType()), r13), r17).b();
        L65:
            return new i.k(r1, this.a.l(r12, r13), r17);
        L67:
            if ((r14 instanceof QueryName) == false) goto L83;
            boolean r18 = ((QueryName) r14).encoded();
            Class<?> r3 = s.i(r12);
            this.k = true;
            if (Iterable.class.isAssignableFrom(r3) == false) goto L77;
            if ((r12 instanceof ParameterizedType) == false) goto L75;
            return new i.m(this.a.l(s.h(0, (ParameterizedType) r12), r13), r18).c();
        L75:
            throw f(r11, r3.getSimpleName() + " must include generic type (e.g., " + r3.getSimpleName() + "<String>)", new Object[0]);
        L77:
            if (r3.isArray() == false) goto L81;
            return new i.m(this.a.l(r.b(r3.getComponentType()), r13), r18).b();
        L81:
            return new i.m(this.a.l(r12, r13), r18);
        L83:
            if ((r14 instanceof QueryMap) == false) goto L99;
            Class<?> r4 = s.i(r12);
            if (Map.class.isAssignableFrom(r4) == false) goto L97;
            Type r19 = s.j(r12, r4, Map.class);
            if ((r19 instanceof ParameterizedType) == false) goto L95;
            ParameterizedType r110 = (ParameterizedType) r19;
            Type r5 = s.h(0, r110);
            if (String.class != r5) goto L93;
            return new i.l(this.a.l(s.h(1, r110), r13), ((QueryMap) r14).encoded());
        L93:
            throw f(r11, "@QueryMap keys must be of type String: " + r5, new Object[0]);
        L95:
            throw f(r11, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
        L97:
            throw f(r11, "@QueryMap parameter type must be Map.", new Object[0]);
        L99:
            if ((r14 instanceof Header) == false) goto L115;
            String r111 = ((Header) r14).value();
            Class<?> r6 = s.i(r12);
            if (Iterable.class.isAssignableFrom(r6) == false) goto L109;
            if ((r12 instanceof ParameterizedType) == false) goto L107;
            return new i.f(r111, this.a.l(s.h(0, (ParameterizedType) r12), r13)).c();
        L107:
            throw f(r11, r6.getSimpleName() + " must include generic type (e.g., " + r6.getSimpleName() + "<String>)", new Object[0]);
        L109:
            if (r6.isArray() == false) goto L113;
            return new i.f(r111, this.a.l(r.b(r6.getComponentType()), r13)).b();
        L113:
            return new i.f(r111, this.a.l(r12, r13));
        L115:
            if ((r14 instanceof HeaderMap) == false) goto L131;
            Class<?> r112 = s.i(r12);
            if (Map.class.isAssignableFrom(r112) == false) goto L129;
            Type r113 = s.j(r12, r112, Map.class);
            if ((r113 instanceof ParameterizedType) == false) goto L127;
            ParameterizedType r114 = (ParameterizedType) r113;
            Type r115 = s.h(0, r114);
            if (String.class != r115) goto L125;
            return new i.g(this.a.l(s.h(1, r114), r13));
        L125:
            throw f(r11, "@HeaderMap keys must be of type String: " + r115, new Object[0]);
        L127:
            throw f(r11, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
        L129:
            throw f(r11, "@HeaderMap parameter type must be Map.", new Object[0]);
        L131:
            if ((r14 instanceof Field) == false) goto L151;
            if (this.o == false) goto L149;
            Field r116 = (Field) r14;
            String r7 = r116.value();
            boolean r117 = r116.encoded();
            this.g = true;
            Class<?> r8 = s.i(r12);
            if (Iterable.class.isAssignableFrom(r8) == false) goto L143;
            if ((r12 instanceof ParameterizedType) == false) goto L141;
            return new i.d(r7, this.a.l(s.h(0, (ParameterizedType) r12), r13), r117).c();
        L141:
            throw f(r11, r8.getSimpleName() + " must include generic type (e.g., " + r8.getSimpleName() + "<String>)", new Object[0]);
        L143:
            if (r8.isArray() == false) goto L147;
            return new i.d(r7, this.a.l(r.b(r8.getComponentType()), r13), r117).b();
        L147:
            return new i.d(r7, this.a.l(r12, r13), r117);
        L149:
            throw f(r11, "@Field parameters can only be used with form encoding.", new Object[0]);
        L151:
            if ((r14 instanceof FieldMap) == false) goto L171;
            if (this.o == false) goto L169;
            Class<?> r9 = s.i(r12);
            if (Map.class.isAssignableFrom(r9) == false) goto L167;
            Type r118 = s.j(r12, r9, Map.class);
            if ((r118 instanceof ParameterizedType) == false) goto L165;
            ParameterizedType r119 = (ParameterizedType) r118;
            Type r10 = s.h(0, r119);
            if (String.class != r10) goto L163;
            e<T, String> r120 = this.a.l(s.h(1, r119), r13);
            this.g = true;
            return new i.e(r120, ((FieldMap) r14).encoded());
        L163:
            throw f(r11, "@FieldMap keys must be of type String: " + r10, new Object[0]);
        L165:
            throw f(r11, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
        L167:
            throw f(r11, "@FieldMap parameter type must be Map.", new Object[0]);
        L169:
            throw f(r11, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
        L171:
            if ((r14 instanceof Part) == false) goto L231;
            if (this.p == false) goto L229;
            Part r121 = (Part) r14;
            this.h = true;
            String r20 = r121.value();
            Class<?> r21 = s.i(r12);
            if (r20.isEmpty() == true) goto L177;
            Headers r122 = Headers.of(new String[]{"Content-Disposition", "form-data; name=\"" + r20 + "\"", "Content-Transfer-Encoding", r121.encoding()});
            if (Iterable.class.isAssignableFrom(r21) == false) goto L215;
            if ((r12 instanceof ParameterizedType) == false) goto L213;
            Type r123 = s.h(0, (ParameterizedType) r12);
            if (MultipartBody.Part.class.isAssignableFrom(s.i(r123)) == true) goto L211;
            return new i.h(r122, this.a.j(r123, r13, this.c)).c();
        L211:
            throw f(r11, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
        L213:
            throw f(r11, r21.getSimpleName() + " must include generic type (e.g., " + r21.getSimpleName() + "<String>)", new Object[0]);
        L215:
            if (r21.isArray() == false) goto L223;
            Class<?> r124 = r.b(r21.getComponentType());
            if (MultipartBody.Part.class.isAssignableFrom(r124) == true) goto L221;
            return new i.h(r122, this.a.j(r124, r13, this.c)).b();
        L221:
            throw f(r11, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
        L223:
            if (MultipartBody.Part.class.isAssignableFrom(r21) == true) goto L227;
            return new i.h(r122, this.a.j(r12, r13, this.c));
        L227:
            throw f(r11, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
        L177:
            if (Iterable.class.isAssignableFrom(r21) == false) goto L189;
            if ((r12 instanceof ParameterizedType) == false) goto L187;
            if (MultipartBody.Part.class.isAssignableFrom(s.i(s.h(0, (ParameterizedType) r12))) == false) goto L185;
            return i.n.a.c();
        L185:
            throw f(r11, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
        L187:
            throw f(r11, r21.getSimpleName() + " must include generic type (e.g., " + r21.getSimpleName() + "<String>)", new Object[0]);
        L189:
            if (r21.isArray() == false) goto L197;
            if (MultipartBody.Part.class.isAssignableFrom(r21.getComponentType()) == false) goto L195;
            return i.n.a.b();
        L195:
            throw f(r11, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
        L197:
            if (MultipartBody.Part.class.isAssignableFrom(r21) == false) goto L201;
            return i.n.a;
        L201:
            throw f(r11, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
        L229:
            throw f(r11, "@Part parameters can only be used with multipart encoding.", new Object[0]);
        L231:
            if ((r14 instanceof PartMap) == false) goto L255;
            if (this.p == false) goto L253;
            this.h = true;
            Class<?> r22 = s.i(r12);
            if (Map.class.isAssignableFrom(r22) == false) goto L251;
            Type r125 = s.j(r12, r22, Map.class);
            if ((r125 instanceof ParameterizedType) == false) goto L249;
            ParameterizedType r126 = (ParameterizedType) r125;
            Type r23 = s.h(0, r126);
            if (String.class != r23) goto L247;
            Type r127 = s.h(1, r126);
            if (MultipartBody.Part.class.isAssignableFrom(s.i(r127)) == true) goto L245;
            return new i.C2838i(this.a.j(r127, r13, this.c), ((PartMap) r14).encoding());
        L245:
            throw f(r11, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
        L247:
            throw f(r11, "@PartMap keys must be of type String: " + r23, new Object[0]);
        L249:
            throw f(r11, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
        L251:
            throw f(r11, "@PartMap parameter type must be Map.", new Object[0]);
        L253:
            throw f(r11, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
        L255:
            if ((r14 instanceof Body) == true) goto L257;
            return null;
        L257:
            if (this.o == true) goto L271;
            if (this.p == true) goto L271;
            if (this.i == true) goto L269;
            e<T, RequestBody> r128 = this.a.j(r12, r13, this.c);     // Catch: RuntimeException -> L265
            this.i = true;
            return new i.c(r128);
        L265:
            e = move-exception;
            throw g(e, r11, "Unable to create @Body converter for %s", new Object[]{r12});
        L269:
            throw f(r11, "Multiple @Body method annotations found.", new Object[0]);
        L271:
            throw f(r11, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
        }

        private void m(int r5, String r6) {
            if (r.n.matcher(r6).matches() == false) goto L10;
            if (this.t.contains(r6) == false) goto L8;
            return;
        L8:
            throw f(r5, "URL \"%s\" does not contain \"{%s}\".", new Object[]{this.q, r6});
        L10:
            throw f(r5, "@Path parameter name must match %s. Found: %s", new Object[]{r.m.pattern(), r6});
        }

        public r a() {
            c<T, R> r0 = b();
            this.w = r0;
            Type r1 = r0.a();
            this.f = r1;
            if (r1 == p.class) goto L70;
            if (r1 == Response.class) goto L70;
            this.v = c();
            Annotation[] r2 = this.c;
            int r3 = r2.length;
            int r4 = 0;
        L7:
            if (r4 >= r3) goto L10;
            j(r2[r4]);
            r4 = r4 + 1;
            goto L7
        L10:
            if (this.m == null) goto L68;
            if (this.n == false) goto L14;
        L22:
            int r5 = this.d.length;
            this.u = new i[r5];
            int r6 = 0;
        L24:
            if (r6 >= r5) goto L35;
            Type r7 = this.e[r6];
            if (s.k(r7) == true) goto L33;
            Annotation[] r8 = this.d[r6];
            if (r8 == null) goto L31;
            this.u[r6] = k(r6, r7, r8);
            r6 = r6 + 1;
            goto L24
        L31:
            throw f(r6, "No Retrofit annotation found.", new Object[0]);
        L33:
            throw f(r6, "Parameter type must not include a type variable or wildcard: %s", new Object[]{r7});
        L35:
            if (this.q == null) goto L37;
        L41:
            boolean r9 = this.o;
            if (r9 == false) goto L44;
        L52:
            if (r9 == false) goto L59;
            if (this.g == true) goto L59;
            throw d("Form-encoded method must contain at least one @Field.", new Object[0]);
        L59:
            if (this.p == false) goto L66;
            if (this.h == true) goto L66;
            throw d("Multipart method must contain at least one @Part.", new Object[0]);
        L66:
            return new r(this);
        L44:
            if (this.p == true) goto L52;
            if (this.n == true) goto L52;
            if (this.i == false) goto L52;
            throw d("Non-body HTTP method cannot contain @Body.", new Object[0]);
        L37:
            if (this.l == true) goto L41;
            throw d("Missing either @%s URL or @Url parameter.", new Object[]{this.m});
        L14:
            if (this.p == true) goto L21;
            if (this.o == false) goto L22;
            throw d("FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
        L21:
            throw d("Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
        L68:
            throw d("HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
        L70:
            throw d("'" + s.i(this.f).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
        }
    }

    static {
        m = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");
        n = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");
    }

    r(a<R, T> r2) {
        this.a = r2.a.c();
        this.b = r2.w;
        this.c = r2.a.a();
        this.d = r2.v;
        this.e = r2.m;
        this.f = r2.q;
        this.g = r2.r;
        this.h = r2.s;
        this.i = r2.n;
        this.j = r2.o;
        this.k = r2.p;
        this.l = r2.u;
    }

    static Class<?> b(Class<?> r1) {
        if (Boolean.TYPE != r1) goto L7;
        return Boolean.class;
    L7:
        if (Byte.TYPE != r1) goto L11;
        return Byte.class;
    L11:
        if (Character.TYPE != r1) goto L15;
        return Character.class;
    L15:
        if (Double.TYPE != r1) goto L19;
        return Double.class;
    L19:
        if (Float.TYPE != r1) goto L23;
        return Float.class;
    L23:
        if (Integer.TYPE != r1) goto L27;
        return Integer.class;
    L27:
        if (Long.TYPE != r1) goto L31;
        return Long.class;
    L31:
        if (Short.TYPE != r1) goto L34;
        return Short.class;
    L34:
        return r1;
    }

    static Set<String> c(String r2) {
        Matcher r3 = m.matcher(r2);
        LinkedHashSet r0 = new LinkedHashSet();
    L4:
        if (r3.find() == false) goto L6;
        r0.add(r3.group(1));
        goto L4
    L6:
        return r0;
    }

    T a(b<R> r2) {
        return this.b.b(r2);
    }

    Call d(@Nullable Object... r11) throws IOException {
        o r9 = new o(this.e, this.c, this.f, this.g, this.h, this.i, this.j, this.k);
        i<?>[] r0 = this.l;
        int r1 = 0;
        if (r11 == null) goto L5;
        int r2 = r11.length;
    L7:
        if (r2 != r0.length) goto L13;
    L8:
        if (r1 >= r2) goto L11;
        r0[r1].a(r9, r11[r1]);
        r1 = r1 + 1;
        goto L8
    L11:
        return this.a.newCall(r9.g());
    L13:
        throw new IllegalArgumentException("Argument count (" + r2 + ") doesn't match expected count (" + r0.length + ")");
    L5:
        r2 = 0;
        goto L7
    }

    R e(ResponseBody r2) throws IOException {
        return this.d.convert(r2);
    }
}
