package retrofit2.converter.gson;

import com.google.gson.r;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.e;
import retrofit2.q;

/* JADX INFO: loaded from: classes12.dex */
public final class a extends e.a {
    private final com.google.gson.e a;

    private a(com.google.gson.e r1) {
        this.a = r1;
    }

    public static a d(com.google.gson.e r1) {
        if (r1 == null) goto L6;
        return new a(r1);
    L6:
        throw new NullPointerException("gson == null");
    }

    @Override // retrofit2.e.a
    public e<?, RequestBody> a(Type r1, Annotation[] r2, Annotation[] r3, q r4) {
        r r5 = this.a.n(com.google.gson.reflect.a.get(r1));
        return new b(this.a, r5);
    }

    @Override // retrofit2.e.a
    public e<ResponseBody, ?> b(Type r1, Annotation[] r2, q r3) {
        r r4 = this.a.n(com.google.gson.reflect.a.get(r1));
        return new c(this.a, r4);
    }
}
