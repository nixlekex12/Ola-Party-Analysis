package retrofit2;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import javax.annotation.Nullable;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okio.Buffer;
import okio.BufferedSink;

/* JADX INFO: loaded from: classes12.dex */
final class o {
    private static final char[] k = null;
    private final String a;
    private final HttpUrl b;

    @Nullable
    private String c;

    @Nullable
    private HttpUrl.Builder d;
    private final Request.Builder e;

    @Nullable
    private MediaType f;
    private final boolean g;

    @Nullable
    private MultipartBody.Builder h;

    @Nullable
    private FormBody.Builder i;

    @Nullable
    private RequestBody j;

    private static class a extends RequestBody {
        private final RequestBody a;
        private final MediaType b;

        a(RequestBody r1, MediaType r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // okhttp3.RequestBody
        public long contentLength() throws IOException {
            return this.a.contentLength();
        }

        @Override // okhttp3.RequestBody
        public MediaType contentType() {
            return this.b;
        }

        @Override // okhttp3.RequestBody
        public void writeTo(BufferedSink r2) throws IOException {
            this.a.writeTo(r2);
        }
    }

    static {
        k = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    o(String r1, HttpUrl r2, @Nullable String r3, @Nullable Headers r4, @Nullable MediaType r5, boolean r6, boolean r7, boolean r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        Request.Builder r9 = new Request.Builder();
        this.e = r9;
        this.f = r5;
        this.g = r6;
        if (r4 == null) goto L5;
        r9.headers(r4);
    L5:
        if (r7 == false) goto L7;
        this.i = new FormBody.Builder();
        return;
    L7:
        if (r8 == false) goto L11;
        MultipartBody.Builder r10 = new MultipartBody.Builder();
        this.h = r10;
        r10.setType(MultipartBody.FORM);
        return;
    }

    private static String h(String r6, boolean r7) {
        int r0 = r6.length();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L27;
        int r3 = r6.codePointAt(r2);
        if (r3 < 32) goto L17;
        if (r3 >= 127) goto L17;
        if (" \"<>^`{}|\\?#".indexOf(r3) != (-1)) goto L17;
        if (r7 == true) goto L16;
        if (r3 == 47) goto L17;
        if (r3 == 37) goto L17;
    L16:
        r2 = r2 + Character.charCount(r3);
    L17:
        Buffer r4 = new Buffer();
        r4.writeUtf8(r6, 0, r2);
        i(r4, r6, r2, r0, r7);
        return r4.readUtf8();
    L27:
        return r6;
    }

    private static void i(Buffer r6, String r7, int r8, int r9, boolean r10) {
        Buffer r0 = null;
    L3:
        if (r8 >= r9) goto L34;
        int r1 = r7.codePointAt(r8);
        if (r10 == false) goto L16;
        if (r1 == 9) goto L33;
        if (r1 == 10) goto L33;
        if (r1 == 12) goto L33;
        if (r1 != 13) goto L16;
    L33:
        r8 = r8 + Character.charCount(r1);
    L16:
        if (r1 >= 32) goto L18;
    L27:
        if (r0 != null) goto L29;
        r0 = new Buffer();
    L29:
        r0.writeUtf8CodePoint(r1);
    L31:
        if (r0.exhausted() == true) goto L33;
        int r2 = r0.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        r6.writeByte(37);
        char[] r4 = k;
        r6.writeByte(r4[(r2 >> 4) & 15]);
        r6.writeByte(r4[r2 & 15]);
        goto L31
    L18:
        if (r1 >= 127) goto L27;
        if (" \"<>^`{}|\\?#".indexOf(r1) != (-1)) goto L27;
        if (r10 == false) goto L23;
    L26:
        r6.writeUtf8CodePoint(r1);
        goto L33
    L23:
        if (r1 == 47) goto L27;
        if (r1 != 37) goto L26;
    }

    void a(String r1, String r2, boolean r3) {
        if (r3 == false) goto L4;
        this.i.addEncoded(r1, r2);
        return;
    L4:
        this.i.add(r1, r2);
    }

    void b(String r3, String r4) {
        if ("Content-Type".equalsIgnoreCase(r3) == false) goto L9;
        MediaType r5 = MediaType.parse(r4);
        if (r5 == null) goto L8;
        this.f = r5;
        return;
    L8:
        throw new IllegalArgumentException("Malformed content type: " + r4);
    L9:
        this.e.addHeader(r3, r4);
    }

    void c(Headers r2, RequestBody r3) {
        this.h.addPart(r2, r3);
    }

    void d(MultipartBody.Part r2) {
        this.h.addPart(r2);
    }

    void e(String r4, String r5, boolean r6) {
        String r0 = this.c;
        if (r0 == null) goto L7;
        this.c = r0.replace("{" + r4 + "}", h(r5, r6));
        return;
    L7:
        throw new AssertionError();
    }

    void f(String r3, @Nullable String r4, boolean r5) {
        String r0 = this.c;
        if (r0 == null) goto L9;
        HttpUrl.Builder r1 = this.b.newBuilder(r0);
        this.d = r1;
        if (r1 == null) goto L8;
        this.c = null;
        goto L9
    L8:
        throw new IllegalArgumentException("Malformed URL. Base: " + this.b + ", Relative: " + this.c);
    L9:
        if (r5 == false) goto L11;
        this.d.addEncodedQueryParameter(r3, r4);
        return;
    L11:
        this.d.addQueryParameter(r3, r4);
    }

    Request g() {
        HttpUrl.Builder r0 = this.d;
        if (r0 == null) goto L5;
        HttpUrl r1 = r0.build();
    L7:
        RequestBody r2 = this.j;
        if (r2 != null) goto L18;
        FormBody.Builder r3 = this.i;
        if (r3 == null) goto L12;
        r2 = r3.build();
        goto L18
    L12:
        MultipartBody.Builder r4 = this.h;
        if (r4 == null) goto L16;
        r2 = r4.build();
        goto L18
    L16:
        if (this.g == false) goto L18;
        r2 = RequestBody.create(null, new byte[0]);
    L18:
        MediaType r5 = this.f;
        if (r5 == null) goto L24;
        if (r2 == null) goto L22;
        r2 = new a(r2, r5);
        goto L24
    L22:
        this.e.addHeader("Content-Type", r5.toString());
    L24:
        return this.e.url(r1).method(this.a, r2).build();
    L5:
        r1 = this.b.resolve(this.c);
        if (r1 != null) goto L7;
        throw new IllegalArgumentException("Malformed URL. Base: " + this.b + ", Relative: " + this.c);
    }

    void j(RequestBody r1) {
        this.j = r1;
    }

    void k(Object r1) {
        this.c = r1.toString();
    }
}
