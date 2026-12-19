package com.hiyo.networkokhttp;

import com.hiyo.grace.Request;
import com.hiyo.grace.common.RedirectHostManager;
import com.hiyo.grace.m0;
import com.hiyo.grace.y1;
import com.hiyo.grace.z1;
import com.hiyo.networkokhttp.impl.OkhttpWebSocketFactory;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class OkhttpStack<T> implements m0<T> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final c a;

    @Nullable
    private final Object b;

    @Nullable
    private Call c;

    @Nullable
    private Response d;

    @NotNull
    private final kotlin.j e;
    private long f;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class b implements Callback {
        final /* synthetic */ OkhttpStack<T> a;
        final /* synthetic */ m0.a b;
        final /* synthetic */ Request<T> c;

        b(OkhttpStack<T> r1, m0.a r2, Request<T> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // okhttp3.Callback
        public void onFailure(@NotNull Call r2, @NotNull IOException r3) {
            Intrinsics.checkNotNullParameter(r2, "call");
            Intrinsics.checkNotNullParameter(r3, "e");
            if ((r3 instanceof SocketTimeoutException) == false) goto L5;
            OkhttpStack.d(this.a, r2);
        L5:
            m0.a r4 = this.b;
            if (r4 == null) goto L9;
            r4.a(r3);
            return;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // okhttp3.Callback
        public void onResponse(@NotNull Call r4, @NotNull Response r5) throws IOException {
            Intrinsics.checkNotNullParameter(r4, "call");
            Intrinsics.checkNotNullParameter(r5, "response");
            OkhttpStack.f(this.a, r5);
            String r6 = k.a(r4);
            OkhttpStack<T> r7 = this.a;
            Request<T> r0 = this.c;
            Request<?> r1 = (Request<?>) r0;
            r7.k(false, r1, OkhttpStack.e(r7), r6);
            m0.a r8 = this.b;
            if (r8 == null) goto L6;
            r8.b(new g(OkhttpStack.e(this.a), r6));
            return;
        }
    }

    static {
        g = new a(null);
    }

    public OkhttpStack(@NotNull c r2, @Nullable Object r3) {
        Intrinsics.checkNotNullParameter(r2, "network");
        this.a = r2;
        this.b = r3;
        this.e = kotlin.k.b(new OkhttpStack$mWebSocketFactory$2(this));
    }

    public static final /* synthetic */ void d(OkhttpStack r0, Call r1) {
        r0.h(r1);
    }

    public static final /* synthetic */ Response e(OkhttpStack r0) {
        return r0.d;
    }

    public static final /* synthetic */ void f(OkhttpStack r0, Response r1) {
        r0.d = r1;
    }

    private final void g(Request<T> r14) {
        OkHttpClient r0 = this.a.d();
        long r1 = r14.d();
        long r3 = r14.I();
        long r5 = r14.N();
        if (r1 <= 0) goto L7;
        if (r1 == this.a.b()) goto L7;
    L14:
        OkHttpClient.Builder r2 = r0.newBuilder();
        if (r1 <= 0) goto L18;
        r2.connectTimeout(r1, TimeUnit.MILLISECONDS);
    L18:
        if (r3 <= 0) goto L21;
        r2.readTimeout(r3, TimeUnit.MILLISECONDS);
    L21:
        if (r5 <= 0) goto L23;
        r2.writeTimeout(r5, TimeUnit.MILLISECONDS);
    L23:
        r0 = r2.build();
    L24:
        this.c = r0.newCall(f.a.a(r14, this.a.c(), this.b, null));
        long r4 = r14.L();
        if (r4 > 0) goto L27;
        r4 = this.a.h();
    L27:
        this.f = r4;
        return;
    L7:
        if (r3 <= 0) goto L11;
        if (r3 != this.a.g()) goto L14;
    L11:
        if (r5 <= 0) goto L24;
        if (r5 == this.a.i()) goto L24;
        goto L14
    }

    private final void h(Call r4) {
        if ((r4 instanceof RealCall) == true) goto L20;
        com.hago.kmmbase.g r5 = this.a.e().r();
        if (r5 == null) goto L7;
        r5.e("OkhttpStack", "close all connection because websocket", null);
    L7:
        this.a.d().connectionPool().evictAll();
        return;
    L20:
        RealConnection r6 = ((RealCall) r4).getConnection();     // Catch: Exception -> L15
        if (r6 == null) goto L22;
        r6.setNoNewExchanges(true);     // Catch: Exception -> L15
        com.hago.kmmbase.g r7 = this.a.e().r();     // Catch: Exception -> L15
        if (r7 == null) goto L23;
        r7.e("OkhttpStack", "socket timeout, connection onNewStreams set true", null);     // Catch: Exception -> L15
        return;
    L23:
        return;
    L22:
        return;
    L15:
        e = move-exception;
        com.hago.kmmbase.g r0 = this.a.e().r();
        if (r0 == null) goto L24;
        r0.e("OkhttpStack", "socket timeout, onNewStreams set fail", e);
        return;
    }

    private final OkhttpWebSocketFactory i() {
        return (OkhttpWebSocketFactory) this.e.getValue();
    }

    @Override // com.hiyo.grace.m0
    @NotNull
    public y1 a(@NotNull Request<T> r3, @Nullable z1 r4) {
        Intrinsics.checkNotNullParameter(r3, "request");
        return i().b(r3, r4, this.b);
    }

    @Override // com.hiyo.grace.m0
    @NotNull
    public com.hiyo.grace.a b(@NotNull Request<T> r4) throws IOException {
        Intrinsics.checkNotNullParameter(r4, "request");
        g(r4);
        String r0 = k.a(this.c);
        Call r1 = this.c;     // Catch: SocketTimeoutException -> L6
        Intrinsics.e(r1);     // Catch: SocketTimeoutException -> L6
        Response r2 = r1.execute();     // Catch: SocketTimeoutException -> L6
        this.d = r2;     // Catch: SocketTimeoutException -> L6
        k(false, r4, r2, r0);     // Catch: SocketTimeoutException -> L6
        return new g(this.d, r0);
    L6:
        e = move-exception;
        h(this.c);
        throw e;
    }

    @Override // com.hiyo.grace.m0
    public void c(@NotNull Request<T> r3, @Nullable m0.a r4) {
        Intrinsics.checkNotNullParameter(r3, "request");
        g(r3);
        Call r0 = this.c;
        if (r0 == null) goto L6;
        r0.enqueue(new b(this, r4, r3));
        return;
    }

    @Override // com.hiyo.grace.m0
    public void cancel() {
        Call r0 = this.c;
        if (r0 == null) goto L6;
        r0.cancel();
        return;
    }

    @Override // com.hiyo.grace.m0
    public void disconnect() {
        Response r0 = this.d;     // Catch: Exception -> L6
        if (r0 == null) goto L11;
        r0.close();     // Catch: Exception -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        this.a.c().e("OkhttpStack", "disconnect fail", e);
    }

    @NotNull
    public final c j() {
        return this.a;
    }

    public final void k(boolean r4, @Nullable Request<?> r5, @Nullable Response r6, @Nullable String r7) {
        if (r6 == null) goto L16;
        if (r5 == null) goto L17;
        String r8 = Response.header$default(r6, "X-Redirect-Ip", null, 2, null);
        if (r8 != null) goto L7;
    L10:
        boolean r0 = true;
    L11:
        if (r0 == true) goto L18;
        String r9 = com.hiyo.grace.bridge.d.d(r5.M());
        if (r9 == null) goto L19;
        RedirectHostManager.e(this.a.c(), r9, r7, r8, r4);
        h(this.c);
        this.a.c().i("OkhttpStack", "receive " + r8 + " from header, close connection of host: " + r9);
        return;
    L19:
        return;
    L18:
        return;
    L7:
        if (r8.length() == 0) goto L10;
        r0 = false;
        goto L11
    L17:
        return;
    }
}
