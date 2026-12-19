package retrofit2;

import java.io.IOException;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import okio.Source;

/* JADX INFO: loaded from: classes12.dex */
final class h<T> implements retrofit2.b<T> {
    private final r<T, ?> a;

    @Nullable
    private final Object[] b;
    private volatile boolean c;

    @GuardedBy
    @Nullable
    private Call d;

    @GuardedBy
    @Nullable
    private Throwable f;

    @GuardedBy
    private boolean g;

    class a implements Callback {
        final /* synthetic */ d a;
        final /* synthetic */ h b;

        a(h r1, d r2) {
            this.b = r1;
            this.a = r2;
        }

        private void a(Throwable r3) {
            this.a.onFailure(this.b, r3);     // Catch: Throwable -> L4
            return;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call r1, IOException r2) {
            a(r2);
        }

        @Override // okhttp3.Callback
        public void onResponse(Call r2, Response r3) {
            p<T> r4 = this.b.e(r3);     // Catch: Throwable -> L5
            this.a.onResponse(this.b, r4);     // Catch: Throwable -> L8
            return;
        L13:
            return;
        L5:
            th = move-exception;
            a(th);
        }
    }

    static final class b extends ResponseBody {
        private final ResponseBody a;
        IOException b;

        class a extends ForwardingSource {
            final /* synthetic */ b a;

            a(b r1, Source r2) {
                this.a = r1;
                super(r2);
            }

            @Override // okio.ForwardingSource, okio.Source
            public long read(Buffer r1, long r2) throws IOException {
                return super.read(r1, r2);
            L4:
                e = move-exception;
                this.a.b = e;
                throw e;
            }
        }

        b(ResponseBody r1) {
            this.a = r1;
        }

        @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.a.close();
        }

        @Override // okhttp3.ResponseBody
        public long contentLength() {
            return this.a.contentLength();
        }

        @Override // okhttp3.ResponseBody
        public MediaType contentType() {
            return this.a.contentType();
        }

        @Override // okhttp3.ResponseBody
        public BufferedSource source() {
            return Okio.buffer(new a(this, this.a.source()));
        }

        void throwIfCaught() throws IOException {
            IOException r0 = this.b;
            if (r0 != null) goto L5;
            return;
        L5:
            throw r0;
        }
    }

    static final class c extends ResponseBody {
        private final MediaType a;
        private final long b;

        c(MediaType r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // okhttp3.ResponseBody
        public long contentLength() {
            return this.b;
        }

        @Override // okhttp3.ResponseBody
        public MediaType contentType() {
            return this.a;
        }

        @Override // okhttp3.ResponseBody
        public BufferedSource source() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    h(r<T, ?> r1, @Nullable Object[] r2) {
        this.a = r1;
        this.b = r2;
    }

    private Call c() throws IOException {
        Call r0 = this.a.d(this.b);
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new NullPointerException("Call.Factory returned null.");
    }

    @Override // retrofit2.b
    public void a(d<T> r4) {
        s.b(r4, "callback == null");
        monitor-enter(this);
    L24:
        th = move-exception;
        throw th;
    L5:
        if (this.g == true) goto L23;
        this.g = true;     // Catch: Throwable -> L24
        Call r0 = this.d;     // Catch: Throwable -> L24
        Throwable th = this.f;     // Catch: Throwable -> L24
        if (r0 != null) goto L13;
        if (th != null) goto L13;
        Call r2 = c();     // Catch: Throwable -> L11
        this.d = r2;     // Catch: Throwable -> L11
        r0 = r2;
        goto L13
    L11:
        th = th;
        s.p(th);     // Catch: Throwable -> L24
        this.f = th;     // Catch: Throwable -> L24
    L13:
        monitor-exit(this);     // Catch: Throwable -> L24
        if (th == null) goto L18;
        r4.onFailure(this, th);
        return;
    L18:
        if (this.c == false) goto L20;
        r0.cancel();
    L20:
        r0.enqueue(new a(this, r4));
        return;
    L23:
        throw new IllegalStateException("Already executed.");     // Catch: Throwable -> L24
    }

    public h<T> b() {
        return new h(this.a, this.b);
    }

    public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return b();
    }

    @Override // retrofit2.b
    /* JADX INFO: renamed from: clone */
    public /* bridge */ /* synthetic */ retrofit2.b mo1009clone() {
        return b();
    }

    p<T> e(Response r6) throws IOException {
        ResponseBody r0 = r6.body();
        Response r7 = r6.newBuilder().body(new c(r0.contentType(), r0.contentLength())).build();
        int r1 = r7.code();
        if (r1 >= 200) goto L5;
    L28:
        p<T> r8 = p.c(s.a(r0), r7);     // Catch: Throwable -> L23
        r0.close();
        return r8;
    L23:
        th = move-exception;
        r0.close();
        throw th;
    L5:
        if (r1 >= 300) goto L28;
        if (r1 != 204) goto L10;
    L18:
        r0.close();
        return p.g(null, r7);
    L10:
        if (r1 == 205) goto L18;
        b r2 = new b(r0);
        return p.g(this.a.e(r2), r7);
    L15:
        e = move-exception;
        r2.throwIfCaught();
        throw e;
    }

    @Override // retrofit2.b
    public boolean isCanceled() {
        boolean r1 = true;
        if (this.c == false) goto L5;
        return true;
    L5:
        monitor-enter(this);
        Call r0 = this.d;     // Catch: Throwable -> L14
        if (r0 != null) goto L9;
    L11:
        r1 = false;
    L12:
        monitor-exit(this);     // Catch: Throwable -> L14
        return r1;
    L9:
        if (r0.isCanceled() == false) goto L11;
    L14:
        th = move-exception;
        throw th;
    }
}
