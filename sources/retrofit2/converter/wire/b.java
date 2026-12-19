package retrofit2.converter.wire;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import retrofit2.e;

/* JADX INFO: loaded from: classes12.dex */
final class b<T extends Message<T, ?>> implements e<T, RequestBody> {
    private static final MediaType b = null;
    private final ProtoAdapter<T> a;

    static {
        b = MediaType.parse("application/x-protobuf");
    }

    b(ProtoAdapter<T> r1) {
        this.a = r1;
    }

    public RequestBody a(T r3) throws IOException {
        Buffer r0 = new Buffer();
        this.a.encode(r0, r3);
        return RequestBody.create(b, r0.snapshot());
    }

    @Override // retrofit2.e
    public /* bridge */ /* synthetic */ RequestBody convert(Object r1) throws IOException {
        return a((Message) r1);
    }
}
