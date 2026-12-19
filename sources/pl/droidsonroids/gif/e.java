package pl.droidsonroids.gif;

import androidx.annotation.IntRange;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import pl.droidsonroids.gif.e;

/* JADX INFO: loaded from: classes12.dex */
public abstract class e<T extends e<T>> {
    private i a;
    private c b;
    private ScheduledThreadPoolExecutor c;
    private boolean d;
    private final f e;

    public e() {
        this.d = true;
        this.e = new f();
    }

    public c a() throws IOException {
        i r0 = this.a;
        if (r0 == null) goto L7;
        return r0.a(this.b, this.c, this.d, this.e);
    L7:
        throw new NullPointerException("Source is not set");
    }

    public T b(ByteBuffer r2) {
        this.a = new i.c(r2);
        return (T) e();
    }

    public T c(boolean r1) {
        this.d = r1;
        return (T) e();
    }

    public T d(@IntRange int r2) {
        this.e.b(r2);
        return (T) e();
    }

    protected abstract T e();

    public T f(boolean r1) {
        return (T) c(r1);
    }
}
