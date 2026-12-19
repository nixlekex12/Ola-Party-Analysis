package retrofit2.converter.wire;

import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.e;
import retrofit2.q;

/* JADX INFO: loaded from: classes12.dex */
public final class a extends e.a {
    private a() {
    }

    public static a d() {
        return new a();
    }

    @Override // retrofit2.e.a
    public e<?, RequestBody> a(Type r1, Annotation[] r2, Annotation[] r3, q r4) {
        if ((r1 instanceof Class) == true) goto L5;
        return null;
    L5:
        Class r5 = (Class) r1;
        if (Message.class.isAssignableFrom(r5) == true) goto L9;
        return null;
    L9:
        return new b(ProtoAdapter.get(r5));
    }

    @Override // retrofit2.e.a
    public e<ResponseBody, ?> b(Type r1, Annotation[] r2, q r3) {
        if ((r1 instanceof Class) == true) goto L5;
        return null;
    L5:
        Class r4 = (Class) r1;
        if (Message.class.isAssignableFrom(r4) == true) goto L9;
        return null;
    L9:
        return new c(ProtoAdapter.get(r4));
    }
}
