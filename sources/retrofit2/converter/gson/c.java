package retrofit2.converter.gson;

import com.google.gson.JsonIOException;
import com.google.gson.r;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.e;

/* JADX INFO: loaded from: classes12.dex */
final class c<T> implements e<ResponseBody, T> {
    private final com.google.gson.e a;
    private final r<T> b;

    c(com.google.gson.e r1, r<T> r2) {
        this.a = r1;
        this.b = r2;
    }

    public T a(ResponseBody r4) throws IOException {
        com.google.gson.stream.a r0 = this.a.r(r4.charStream());
        T r1 = this.b.read(r0);     // Catch: Throwable -> L9
        if (r0.R() != JsonToken.END_DOCUMENT) goto L8;
        r4.close();
        return r1;
    L8:
        throw new JsonIOException("JSON document was not fully consumed.");     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        r4.close();
        throw th;
    }

    @Override // retrofit2.e
    public /* bridge */ /* synthetic */ Object convert(ResponseBody r1) throws IOException {
        return a(r1);
    }
}
