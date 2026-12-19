package retrofit2;

import javax.annotation.Nullable;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes12.dex */
public final class p<T> {
    private final Response a;

    @Nullable
    private final T b;

    @Nullable
    private final ResponseBody c;

    private p(Response r1, @Nullable T r2, @Nullable ResponseBody r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public static <T> p<T> c(ResponseBody r2, Response r3) {
        s.b(r2, "body == null");
        s.b(r3, "rawResponse == null");
        if (r3.isSuccessful() == true) goto L7;
        return new p(r3, null, r2);
    L7:
        throw new IllegalArgumentException("rawResponse should not be successful response");
    }

    public static <T> p<T> g(@Nullable T r2, Response r3) {
        s.b(r3, "rawResponse == null");
        if (r3.isSuccessful() == false) goto L7;
        return new p(r3, r2, null);
    L7:
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    @Nullable
    public T a() {
        return this.b;
    }

    public int b() {
        return this.a.code();
    }

    @Nullable
    public ResponseBody d() {
        return this.c;
    }

    public boolean e() {
        return this.a.isSuccessful();
    }

    public String f() {
        return this.a.message();
    }

    public String toString() {
        return this.a.toString();
    }
}
