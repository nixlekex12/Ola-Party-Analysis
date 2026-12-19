package retrofit2.converter.wire;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.e;

/* JADX INFO: loaded from: classes12.dex */
final class c<T extends Message<T, ?>> implements e<ResponseBody, T> {
    private final ProtoAdapter<T> a;

    c(ProtoAdapter<T> r1) {
        this.a = r1;
    }

    public T a(ResponseBody r3) throws IOException {
        T r0 = this.a.decode(r3.source());     // Catch: Throwable -> L5
        r3.close();
        return r0;
    L5:
        th = move-exception;
        r3.close();
        throw th;
    }

    @Override // retrofit2.e
    public /* bridge */ /* synthetic */ Object convert(ResponseBody r1) throws IOException {
        return a(r1);
    }
}
