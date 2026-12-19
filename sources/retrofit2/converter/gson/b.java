package retrofit2.converter.gson;

import com.google.gson.r;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import retrofit2.e;

/* JADX INFO: loaded from: classes12.dex */
final class b<T> implements e<T, RequestBody> {
    private static final MediaType c = null;
    private static final Charset d = null;
    private final com.google.gson.e a;
    private final r<T> b;

    static {
        c = MediaType.parse("application/json; charset=UTF-8");
        d = Charset.forName("UTF-8");
    }

    b(com.google.gson.e r1, r<T> r2) {
        this.a = r1;
        this.b = r2;
    }

    public RequestBody a(T r5) throws IOException {
        Buffer r0 = new Buffer();
        OutputStreamWriter r1 = new OutputStreamWriter(r0.outputStream(), d);
        com.google.gson.stream.b r2 = this.a.s(r1);
        this.b.write(r2, r5);
        r2.close();
        return RequestBody.create(c, r0.readByteString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // retrofit2.e
    public /* bridge */ /* synthetic */ RequestBody convert(Object r1) throws IOException {
        return a(r1);
    }
}
