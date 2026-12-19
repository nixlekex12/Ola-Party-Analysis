package com.hiyo.grace.singlerequest;

import com.hiyo.grace.Grace;
import com.hiyo.grace.Request;
import com.hiyo.grace.r1;
import com.hiyo.grace.s1;
import com.hiyo.grace.singlerequest.manager.FileCacheManager;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.Okio;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class f implements com.hiyo.grace.singlerequest.a, d {

    @NotNull
    public static final a p = null;

    @NotNull
    private final Grace a;

    @NotNull
    private final String b;

    @Nullable
    private byte[] c;
    private int d;

    @Nullable
    private com.hiyo.grace.bridge.g e;

    @Nullable
    private com.hiyo.grace.bridge.h f;

    @Nullable
    private Buffer g;
    private long h;
    private final int i;

    @Nullable
    private b j;
    private volatile boolean k;
    private volatile boolean l;

    @Nullable
    private r1<?> m;

    @NotNull
    private final Object n;

    @NotNull
    private final ConcurrentHashMap<c, Object> o;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public interface b {
        void a();

        void b(@Nullable IOException r1);
    }

    @Metadata
    public interface c {
        void a(@Nullable IOException r1);

        void onFinish();
    }

    static {
        p = new a(null);
    }

    public f(@NotNull Grace r2, @NotNull String r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "mGrace");
        Intrinsics.checkNotNullParameter(r3, "key");
        this.a = r2;
        this.b = r3;
        this.h = -1;
        this.i = r4 * Segment.SHARE_MINIMUM;
        this.n = new Object();
        this.o = new ConcurrentHashMap();
    }

    public static /* synthetic */ void d(f r0) {
        r(r0);
    }

    private final void e(int r4) throws IOException {
        if (this.e != null) goto L16;
        int r0 = this.d + r4;
        byte[] r5 = this.c;
        Intrinsics.e(r5);
        if (r0 <= r5.length) goto L17;
        com.hiyo.grace.bridge.g r6 = FileCacheManager.a.i(this.a.k(), this.b, 0);
        this.e = r6;
        if (r6 == null) goto L18;
        Intrinsics.e(r6);
        com.hiyo.grace.bridge.h r1 = new com.hiyo.grace.bridge.h(r6, "rw");
        this.f = r1;
        Intrinsics.e(r1);
        byte[] r7 = this.c;
        Intrinsics.e(r7);
        byte[] r2 = this.c;
        Intrinsics.e(r2);
        r1.b(r7, 0, r2.length);
        this.c = null;
        com.hiyo.grace.singlerequest.metric.a r8 = i();
        if (r8 == null) goto L19;
        r1<?> r3 = this.m;
        if (r3 == null) goto L13;
        Intrinsics.e(r3);
        Request<?> r9 = r3.g();
        Intrinsics.e(r9);
        String r10 = r9.A();
    L14:
        r8.e(this.i, r10);
        return;
    L13:
        r10 = "";
        goto L14
    L19:
        return;
    L18:
        return;
    L17:
        return;
    }

    private final void f(byte[] r1, int r2, int r3, int r4) throws IOException {
        com.hiyo.grace.bridge.h r5 = this.f;
        if (r5 == null) goto L6;
        if (r5 == null) goto L7;
        r5.b(r1, 0, r4);
    L7:
        this.d += r4;
        return;
    L6:
        int r6 = this.d;
        this.c = kotlin.collections.j.k(r1, r6, r6 + r4);
        goto L7
    }

    private final void g(byte[] r1, int r2, int r3, int r4) throws IOException {
        if (this.c == null) goto L5;
    L7:
        e(r4);
        return;
    L5:
        if (this.e != null) goto L7;
        this.c = new byte[this.i];
        goto L7
    }

    private final com.hiyo.grace.singlerequest.metric.a i() {
        return this.a.N();
    }

    private final void k() {
        this.l = true;
        Iterator<Map.Entry<c, Object>> r0 = this.o.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        Map.Entry<c, Object> r1 = r0.next();
        Intrinsics.checkNotNullExpressionValue(r1, "dataReadingListeners.entries");
        r1.getKey().onFinish();
        goto L4
    L6:
        com.hiyo.grace.bridge.h r2 = this.f;
        if (r2 == null) goto L11;
        com.hiyo.grace.common.a.c(r2);
        return;
    }

    private final void l(IOException r4) {
        Iterator<Map.Entry<c, Object>> r0 = this.o.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        Map.Entry<c, Object> r1 = r0.next();
        Intrinsics.checkNotNullExpressionValue(r1, "dataReadingListeners.entries");
        r1.getKey().a(r4);
        goto L4
    L6:
        this.o.clear();
        b r2 = this.j;
        if (r2 == null) goto L11;
        r2.b(r4);
        return;
    }

    private final void m() {
        boolean r0 = !this.k;
        this.k = true;
        b r1 = this.j;
        if (r1 == null) goto L7;
        if (r0 == false) goto L8;
        Intrinsics.e(r1);
        r1.a();
        this.j = null;
        return;
    L8:
        return;
    }

    private final void n(String r3) {
        com.hago.kmmbase.g r0 = this.a.r();
        if (r0 == null) goto L6;
        r0.d("ReqDatasource", r3);
        return;
    }

    private final void o(String r4) {
        com.hago.kmmbase.g r0 = this.a.r();
        if (r0 == null) goto L6;
        r0.e("ReqDatasource", r4, null);
        return;
    }

    private static final void r(f r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.o.clear();     // Catch: Exception -> L8
        com.hiyo.grace.bridge.g r0 = r3.e;     // Catch: Exception -> L8
        if (r0 == null) goto L6;
        r0.b();     // Catch: Exception -> L8
    L6:
        r3.n("release source");     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        r3.o("release source error" + e.getMessage());
    }

    @Override // com.hiyo.grace.singlerequest.a
    public void a(@NotNull byte[] r2) {
        Intrinsics.checkNotNullParameter(r2, "bytes");
        m();
        this.c = r2;
        this.d = r2.length;
        k();
    }

    @Override // com.hiyo.grace.singlerequest.a
    public void b(@NotNull Throwable r2) {
        Intrinsics.checkNotNullParameter(r2, "e");
        com.hiyo.grace.singlerequest.metric.a r0 = i();
        if (r0 == null) goto L6;
        r0.b(r2);
        return;
    }

    @Override // com.hiyo.grace.singlerequest.a
    public void c(@NotNull byte[] r4, int r5, int r6, int r7) throws IOException {
        Intrinsics.checkNotNullParameter(r4, "b");
        m();     // Catch: IOException -> L11
        if (r7 == (-1)) goto L7;
        g(r4, r5, r6, r7);     // Catch: IOException -> L11
        f(r4, r5, r6, r7);     // Catch: IOException -> L11
        this.h -= (long) r7;     // Catch: IOException -> L11
    L7:
        if (this.h == 0) goto L9;
        if (r7 == (-1)) goto L9;
        return;
    L9:
        k();     // Catch: IOException -> L11
        return;
    L11:
        e = move-exception;
        l(e);
        throw e;
    }

    @Override // com.hiyo.grace.singlerequest.d
    @NotNull
    public com.hiyo.grace.common.d getInputStream() {
        byte[] r0 = this.c;
        com.hiyo.grace.bridge.g r1 = this.e;
        if (r1 == null) goto L5;
        Buffer r2 = Okio.buffer(r1.g()).getBuffer();
    L11:
        if (r2 != null) goto L13;
        o("data null");
        throw new IOException("ReqDataSource == null");
    L13:
        return new com.hiyo.grace.common.d(r2, null, 2, null);
    L5:
        Buffer r3 = this.g;
        if (r3 == null) goto L8;
    L7:
        r2 = r3;
        goto L11
    L8:
        if (r0 == null) goto L10;
        r3 = new Buffer();
        r3.write(r0);
        goto L7
    L10:
        r2 = null;
        goto L11
    }

    @NotNull
    public final com.hiyo.grace.singlerequest.c h() {
        r1<?> r0 = this.m;
        if (r0 == null) goto L7;
        Intrinsics.e(r0);
        return new com.hiyo.grace.singlerequest.c(r0, this);
    L7:
        throw new IOException("response is null");
    }

    @Nullable
    public final r1<?> j() {
        return this.m;
    }

    public final void p(@NotNull c r3) {
        Intrinsics.checkNotNullParameter(r3, "l");
        this.o.put(r3, this.n);
    }

    public final void q() {
        this.a.X(new e(this));
        if (this.e == null) goto L8;
        com.hiyo.grace.bridge.h r0 = this.f;
        if (r0 == null) goto L9;
        com.hiyo.grace.common.a.c(r0);
        return;
    L9:
        return;
    }

    public final void s(@NotNull r1<?> r3) {
        Intrinsics.checkNotNullParameter(r3, "response");
        s1 r0 = r3.j().a();     // Catch: Exception -> L5
        Intrinsics.e(r0);     // Catch: Exception -> L5
        this.h = r0.d();     // Catch: Exception -> L5
    L6:
        this.m = r3;
        return;
    L5:
        o("getResponseBody throw null");
        goto L6
    }
}
