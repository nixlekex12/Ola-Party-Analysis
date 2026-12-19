package com.hiyo.networkokhttp;

import android.content.Context;
import com.hiyo.grace.c0;
import com.hiyo.grace.exception.CancelException;
import com.hiyo.grace.r0;
import com.hiyo.grace.v0;
import com.hiyo.netlibbase.NetLibDef;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.TlsVersion;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class OkHttpStat extends EventListener {

    @NotNull
    private final r0.a a;

    @NotNull
    private final Call b;

    @Nullable
    private final com.hiyo.netlibbase.stat.d c;

    @NotNull
    private final com.hiyo.netlibbase.stat.a d;
    private final long e;

    @NotNull
    private final kotlin.j f;

    @Nullable
    private String g;

    @NotNull
    private final String h;

    @NotNull
    private final String i;
    private int j;
    private int k;
    private boolean l;

    @NotNull
    private final kotlin.j m;

    @Nullable
    private String n;

    @Nullable
    private String o;

    public OkHttpStat(@NotNull r0.a r3, @NotNull Call r4, @Nullable com.hiyo.netlibbase.stat.d r5) {
        Intrinsics.checkNotNullParameter(r3, "mContext");
        Intrinsics.checkNotNullParameter(r4, "mCall");
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.e = System.currentTimeMillis();
        this.f = kotlin.k.b(OkHttpStat$mExtraMap$2.INSTANCE);
        this.j = -999;
        this.m = kotlin.k.b(new OkHttpStat$mBizTag$2(this));
        this.h = e();
        com.hiyo.netlibbase.stat.c r6 = f();
        if (r6 == null) goto L6;
        String r7 = r6.d();
        if (r7 == null) goto L6;
    L7:
        this.i = r7;
        this.d = new com.hiyo.netlibbase.stat.e(r3);
        this.n = r4.request().header("X-Ymicro-Api-Service-Name");
        this.o = r4.request().header("X-Ymicro-Api-Method-Name");
        return;
    L6:
        r7 = "OkhttpStat";
        goto L7
    }

    public static /* synthetic */ void a(OkHttpStat r0, int r1, int r2, Exception r3) {
        i(r0, r1, r2, r3);
    }

    public static final /* synthetic */ Call b(OkHttpStat r0) {
        return r0.b;
    }

    private final com.hiyo.netlibbase.stat.c c() {
        return f();
    }

    private final boolean d() {
        if (this.j == (-999)) goto L5;
        return true;
    L5:
        return false;
    }

    private final String e() {
        Request r0 = this.b.request();
        HttpUrl r1 = r0.url();
        String r2 = r0.header("Host");     // Catch: Exception -> L17
        String r3 = r1.host();     // Catch: Exception -> L17
        if (r2 != null) goto L6;
    L9:
        boolean r4 = true;
    L10:
        if (r4 == true) goto L20;
        if (com.hiyo.grace.common.a.g(r3) == false) goto L20;
        String r5 = com.hiyo.grace.bridge.d.i(r1.toString(), r2);     // Catch: Exception -> L17
        if (r5 != null) goto L23;
        return r1.toString();
    L23:
        return r5;
    L20:
        return r1.toString();
    L6:
        if (r2.length() == 0) goto L9;
        r4 = false;
    L17:
        e = move-exception;
        e.printStackTrace();
        goto L20
    }

    private final com.hiyo.netlibbase.stat.c f() {
        return (com.hiyo.netlibbase.stat.c) this.m.getValue();
    }

    private final HashMap<String, String> g() {
        return (HashMap) this.f.getValue();
    }

    private final void h(final int r5, final int r6, final Exception r7) {
        g().put("remoteip", this.g);
        g().put("redirects", String.valueOf(this.k));
        if (com.hiyo.grace.common.a.g(this.b.request().url().host()) == false) goto L5;
        String r0 = "1";
    L6:
        g().put("use_direct", r0);
        HashMap<String, String> r1 = g();
        v0 r2 = v0.a;
        Object r3 = this.a.appContext();
        if ((r3 instanceof Context) == false) goto L9;
        Context r4 = (Context) r3;
    L10:
        r1.put("device_net", String.valueOf(r2.a(r4)));
        c0 r8 = this.a.queue();
        if (r8 == null) goto L14;
        r8.execute(new j(this, r5, r6, r7));
        return;
    L14:
        return;
    L9:
        r4 = null;
        goto L10
    L5:
        r0 = "0";
        goto L6
    }

    private static final void i(OkHttpStat r14, int r15, int r16, Exception r17) {
        Intrinsics.checkNotNullParameter(r14, "this$0");
        r14.d.b(NetLibDef.OKHTTP.getNetLibName(), r14.c(), r15, r16, r17, r14.b.request().method(), r14.h, r14.n, r14.o, false, r14.g());
    }

    private final boolean j(String r4, int r5) {
        if (r5 == 307) goto L16;
        if (r5 == 308) goto L16;
        if (r5 != 300) goto L9;
    L19:
        return true;
    L9:
        if (r5 == 301) goto L19;
        if (r5 == 302) goto L19;
        if (r5 == 303) goto L19;
        return false;
    L16:
        if (Intrinsics.c("GET", r4) == true) goto L19;
        if (Intrinsics.c("HEAD", r4) == true) goto L19;
        return false;
    }

    private final long k() {
        return System.currentTimeMillis() - this.e;
    }

    @Override // okhttp3.EventListener
    public void callEnd(@NotNull Call r6) {
        Intrinsics.checkNotNullParameter(r6, "call");
        if (r6 == this.b) goto L5;
        return;
    L5:
        super.callEnd(r6);
        if (j(r6.request().method(), this.j) == false) goto L8;
    L22:
        this.l = false;
        com.hiyo.netlibbase.stat.d r7 = this.c;
        if (r7 == null) goto L26;
        r7.b(this.b.request().url().host(), this.g);
        return;
    L26:
        return;
    L8:
        if (this.l == false) goto L22;
        if (d() == false) goto L22;
        boolean r8 = r6.isCanceled();
        if (r8 == false) goto L14;
        int r0 = 32;
    L15:
        CancelException r2 = null;
        if (r8 == false) goto L18;
        r2 = new CancelException(null, 1, null);
    L18:
        if (r8 == false) goto L20;
        int r9 = 2;
    L21:
        h(r0, r9, r2);
        goto L22
    L20:
        r9 = 0;
        goto L21
    L14:
        r0 = this.j;
        goto L15
    }

    @Override // okhttp3.EventListener
    public void callFailed(@NotNull Call r6, @NotNull IOException r7) {
        Intrinsics.checkNotNullParameter(r6, "call");
        Intrinsics.checkNotNullParameter(r7, "ioe");
        if (r6 == this.b) goto L5;
        return;
    L5:
        boolean r0 = r6.isCanceled();
        if (r0 == false) goto L8;
        int r1 = 32;
    L9:
        int r2 = 1;
        if (r0 == false) goto L12;
        IOException r3 = new CancelException(null, 1, null);
    L13:
        if (r0 == false) goto L15;
        r2 = 2;
    L15:
        h(r1, r2, r3);
        this.l = false;
        super.callFailed(r6, r7);
        com.hiyo.netlibbase.stat.d r8 = this.c;
        if (r8 == null) goto L19;
        r8.onError(this.b.request().url().host(), this.g);
        return;
    L19:
        return;
    L12:
        r3 = r7;
        goto L13
    L8:
        r1 = n.a.a(r7);
        goto L9
    }

    @Override // okhttp3.EventListener
    public void callStart(@NotNull Call r4) {
        Intrinsics.checkNotNullParameter(r4, "call");
        if (r4 == this.b) goto L5;
        return;
    L5:
        g().put("reuse", "1");
        super.callStart(r4);
        com.hiyo.netlibbase.stat.d r5 = this.c;
        if (r5 == null) goto L9;
        r5.a(this.b.request().url().host());
        return;
    }

    @Override // okhttp3.EventListener
    public void connectEnd(@NotNull Call r4, @NotNull InetSocketAddress r5, @NotNull Proxy r6, @Nullable Protocol r7) {
        Intrinsics.checkNotNullParameter(r4, "call");
        Intrinsics.checkNotNullParameter(r5, "inetSocketAddress");
        Intrinsics.checkNotNullParameter(r6, "proxy");
        if (r4 == this.b) goto L5;
        return;
    L5:
        g().put("connend", String.valueOf(k()));
        if (r7 == null) goto L8;
        g().put("source", r7.toString());
    L8:
        g().put("reuse", "0");
        this.g = r5.getAddress().getHostAddress();
        super.connectEnd(r4, r5, r6, r7);
    }

    @Override // okhttp3.EventListener
    public void connectFailed(@NotNull Call r4, @NotNull InetSocketAddress r5, @NotNull Proxy r6, @Nullable Protocol r7, @NotNull IOException r8) {
        Intrinsics.checkNotNullParameter(r4, "call");
        Intrinsics.checkNotNullParameter(r5, "inetSocketAddress");
        Intrinsics.checkNotNullParameter(r6, "proxy");
        Intrinsics.checkNotNullParameter(r8, "ioe");
        if (r4 == this.b) goto L5;
        return;
    L5:
        if (r7 == null) goto L7;
        g().put("source", r7.toString());
    L7:
        this.g = r5.getAddress().getHostAddress();
        super.connectFailed(r4, r5, r6, r7, r8);
    }

    @Override // okhttp3.EventListener
    public void connectStart(@NotNull Call r4, @NotNull InetSocketAddress r5, @NotNull Proxy r6) {
        Intrinsics.checkNotNullParameter(r4, "call");
        Intrinsics.checkNotNullParameter(r5, "inetSocketAddress");
        Intrinsics.checkNotNullParameter(r6, "proxy");
        if (r4 == this.b) goto L5;
        return;
    L5:
        g().put("connstart", String.valueOf(k()));
        g().put("reuse", "0");
        this.g = r5.getAddress().getHostAddress();
        super.connectStart(r4, r5, r6);
    }

    @Override // okhttp3.EventListener
    public void connectionAcquired(@NotNull Call r4, @NotNull Connection r5) {
        Intrinsics.checkNotNullParameter(r4, "call");
        Intrinsics.checkNotNullParameter(r5, "connection");
        if (r4 == this.b) goto L5;
        return;
    L5:
        g().put("connacquired", String.valueOf(k()));
        g().put("source", r5.protocol().toString());
        this.g = r5.route().socketAddress().getAddress().getHostAddress();
        Handshake r0 = r5.handshake();
        if (r0 == null) goto L8;
        TlsVersion r1 = r0.tlsVersion();
        g().put("tls_ver", r1.javaName());
    L8:
        super.connectionAcquired(r4, r5);
    }

    @Override // okhttp3.EventListener
    public void connectionReleased(@NotNull Call r4, @NotNull Connection r5) {
        Intrinsics.checkNotNullParameter(r4, "call");
        Intrinsics.checkNotNullParameter(r5, "connection");
        if (r4 == this.b) goto L5;
        return;
    L5:
        g().put("source", r5.protocol().toString());
        this.g = r5.route().socketAddress().getAddress().getHostAddress();
        super.connectionReleased(r4, r5);
    }

    @Override // okhttp3.EventListener
    public void dnsEnd(@NotNull Call r4, @NotNull String r5, @NotNull List<? extends InetAddress> r6) {
        Intrinsics.checkNotNullParameter(r4, "call");
        Intrinsics.checkNotNullParameter(r5, "domainName");
        Intrinsics.checkNotNullParameter(r6, "inetAddressList");
        if (r4 == this.b) goto L5;
        return;
    L5:
        g().put("dnsend", String.valueOf(k()));
        super.dnsEnd(r4, r5, r6);
    }

    @Override // okhttp3.EventListener
    public void dnsStart(@NotNull Call r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "call");
        Intrinsics.checkNotNullParameter(r5, "domainName");
        if (r4 == this.b) goto L5;
        return;
    L5:
        g().put("dnsstart", String.valueOf(k()));
        super.dnsStart(r4, r5);
    }

    @Override // okhttp3.EventListener
    public void requestBodyEnd(@NotNull Call r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "call");
        if (r2 == this.b) goto L5;
        return;
    L5:
        super.requestBodyEnd(r2, r3);
    }

    @Override // okhttp3.EventListener
    public void requestBodyStart(@NotNull Call r2) {
        Intrinsics.checkNotNullParameter(r2, "call");
        if (r2 == this.b) goto L5;
        return;
    L5:
        super.requestBodyStart(r2);
    }

    @Override // okhttp3.EventListener
    public void requestHeadersEnd(@NotNull Call r4, @NotNull Request r5) {
        Intrinsics.checkNotNullParameter(r4, "call");
        Intrinsics.checkNotNullParameter(r5, "request");
        if (r4 == this.b) goto L5;
        return;
    L5:
        g().put("reqheaderend", String.valueOf(k()));
        super.requestHeadersEnd(r4, r5);
    }

    @Override // okhttp3.EventListener
    public void requestHeadersStart(@NotNull Call r4) {
        Intrinsics.checkNotNullParameter(r4, "call");
        if (r4 == this.b) goto L5;
        return;
    L5:
        g().put("reqheaderstart", String.valueOf(k()));
        super.requestHeadersStart(r4);
    }

    @Override // okhttp3.EventListener
    public void responseBodyEnd(@NotNull Call r4, long r5) {
        Intrinsics.checkNotNullParameter(r4, "call");
        if (r4 == this.b) goto L5;
        return;
    L5:
        g().put("reqend", String.valueOf(k()));
        g().put("bodylength", String.valueOf(r5));
        g().put("receivedbytecount", String.valueOf(r5));
        this.l = true;
        super.responseBodyEnd(r4, r5);
    }

    @Override // okhttp3.EventListener
    public void responseBodyStart(@NotNull Call r4) {
        Intrinsics.checkNotNullParameter(r4, "call");
        if (r4 == this.b) goto L5;
        return;
    L5:
        g().put("respbodystart", String.valueOf(k()));
        super.responseBodyStart(r4);
    }

    @Override // okhttp3.EventListener
    public void responseHeadersEnd(@NotNull Call r7, @NotNull Response r8) {
        Intrinsics.checkNotNullParameter(r7, "call");
        Intrinsics.checkNotNullParameter(r8, "response");
        if (r7 == this.b) goto L5;
        return;
    L5:
        g().put("respheaderend", String.valueOf(k()));
        if (r8.body() == null) goto L8;
        ResponseBody r0 = r8.body();
        Intrinsics.e(r0);
        long r1 = r0.contentLength();
        g().put("bodylength", String.valueOf(r1));
        g().put("receivedbytecount", String.valueOf(r1));
    L8:
        g().put("source", r8.protocol().toString());
        this.j = r8.code();
        g().put("contentencoding", Response.header$default(r8, "Content-Encoding", null, 2, null));
        if (j(r7.request().method(), this.j) == false) goto L11;
        this.k++;
    L11:
        g().put("ips_redirect", Response.header$default(r8, "X-Redirect-Ip", null, 2, null));
        g().put("cacheStatus", Response.header$default(r8, "x-cache-status", null, 2, null));
        g().put("temp_s_1", Response.header$default(r8, "X-Request-Id", null, 2, null));
        this.l = true;
        super.responseHeadersEnd(r7, r8);
    }

    @Override // okhttp3.EventListener
    public void responseHeadersStart(@NotNull Call r4) {
        Intrinsics.checkNotNullParameter(r4, "call");
        if (r4 == this.b) goto L5;
        return;
    L5:
        g().put("respheaderstart", String.valueOf(k()));
        super.responseHeadersStart(r4);
    }

    @Override // okhttp3.EventListener
    public void secureConnectEnd(@NotNull Call r4, @Nullable Handshake r5) {
        Intrinsics.checkNotNullParameter(r4, "call");
        if (r4 == this.b) goto L5;
        return;
    L5:
        g().put("secureconnend", String.valueOf(k()));
        g().put("reuse", "0");
        super.secureConnectEnd(r4, r5);
    }

    @Override // okhttp3.EventListener
    public void secureConnectStart(@NotNull Call r4) {
        Intrinsics.checkNotNullParameter(r4, "call");
        if (r4 == this.b) goto L5;
        return;
    L5:
        g().put("secureconnstart", String.valueOf(k()));
        g().put("reuse", "0");
        super.secureConnectStart(r4);
    }
}
