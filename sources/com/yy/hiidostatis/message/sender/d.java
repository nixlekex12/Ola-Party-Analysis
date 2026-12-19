package com.yy.hiidostatis.message.sender;

import com.yy.base.taskexecutor.hook.g;
import java.io.IOException;
import java.net.InetAddress;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Dispatcher;
import okhttp3.Dns;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.internal.Util;

/* JADX INFO: loaded from: classes5.dex */
public class d implements com.yy.hiidostatis.message.e {
    private com.yy.hiidostatis.message.b a;
    private c b;
    private b c;
    private com.yy.hiidostatis.message.e.a d;
    private MediaType e;
    private com.yy.hiidostatis.message.a f;
    private ExecutorService g;
    private final OkHttpClient h;

    static /* synthetic */ class a {
    }

    private class b implements Callback {
        final /* synthetic */ d a;

        static {
        }

        private b(d r1) {
            this.a = r1;
        }

        /* synthetic */ b(d r1, a r2) {
            this(r1);
        }

        @Override // okhttp3.Callback
        public void onFailure(Call r3, IOException r4) {
            d.d(this.a).onFailure(r3, r4);
            C1027d r5 = (C1027d) r3.request().tag();
            if (r5 == null) goto L6;
            d.e(this.a).a(1000, r5.a(), r4.getMessage());
            return;
        }

        @Override // okhttp3.Callback
        public void onResponse(Call r6, Response r7) {
            C1027d r0 = (C1027d) r6.request().tag();     // Catch: Throwable -> L10 Exception -> L12
            if (r7.isSuccessful() == false) goto L7;
            d.d(this.a).a(r6);     // Catch: Throwable -> L10 Exception -> L12
            if (d.e(this.a) == null) goto L8;
            d.e(this.a).a(0, r0.a(), null);     // Catch: Throwable -> L10 Exception -> L12
        L8:
            r7.close();     // Catch: Exception -> L16
            return;
        L7:
            d.e(this.a).a(r7.code(), r0.a(), r7.message());     // Catch: Throwable -> L10 Exception -> L12
            d.d(this.a).onFailure(r6, null);     // Catch: Throwable -> L10 Exception -> L12
        L16:
            e = move-exception;
            e.printStackTrace();
            return;
        L12:
            e = move-exception;
            e.printStackTrace();     // Catch: Throwable -> L10
            r7.close();     // Catch: Exception -> L16
            return;
        L10:
            th = move-exception;
            r7.close();     // Catch: Exception -> L21
        L23:
            throw th;
        L21:
            e = move-exception;
            e.printStackTrace();
            goto L23
        }
    }

    private class c implements Dns {
        final /* synthetic */ d a;

        private c(d r1) {
            this.a = r1;
        }

        /* synthetic */ c(d r1, a r2) {
            this(r1);
        }

        @Override // okhttp3.Dns
        public List<InetAddress> lookup(String r2) throws UnknownHostException {
            return d.d(this.a).lookup(r2);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiidostatis.message.sender.d$d, reason: collision with other inner class name */
    private static class C1027d {
        private com.yy.hiidostatis.message.bean.a a;

        C1027d(com.yy.hiidostatis.message.bean.a r1) {
            this.a = r1;
        }

        public com.yy.hiidostatis.message.bean.a a() {
            return this.a;
        }
    }

    public d(com.yy.hiidostatis.message.b r15, com.yy.hiidostatis.message.a r16, boolean r17) {
        a r2 = null;
        this.b = new c(this, r2);
        this.c = new b(this, r2);
        TimeUnit r3 = TimeUnit.SECONDS;
        this.g = new g(0, Integer.MAX_VALUE, 60, r3, new SynchronousQueue(), Util.threadFactory("OkHttp-HiidoSdk", false), "\u200bcom.yy.hiidostatis.message.sender.OKSender", "com.yy.hiidostatis.message.sender.OKSender#<init>");
        this.a = r15;
        this.f = r16;
        OkHttpClient.Builder r1 = new OkHttpClient.Builder().protocols(Collections.unmodifiableList(Arrays.asList(new Protocol[]{Protocol.HTTP_1_1, Protocol.HTTP_2}))).connectTimeout(5, r3).retryOnConnectionFailure(true).dns(this.b).readTimeout(30, r3).dispatcher(new Dispatcher(this.g));
        if (r17 == false) goto L5;
        com.yy.hiidostatis.inner.util.log.c.m(this, "requestTrustAllCerts enable", new Object[0]);
        h(r1);
    L5:
        this.h = r1.build();
    }

    public static /* synthetic */ boolean c(String r0, SSLSession r1) {
        return f(r0, r1);
    }

    static /* synthetic */ com.yy.hiidostatis.message.b d(d r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiidostatis.message.e.a e(d r0) {
        return r0.d;
    }

    private static /* synthetic */ boolean f(String r0, SSLSession r1) {
        return true;
    }

    private String g(com.yy.hiidostatis.message.bean.a r9) {
        String r1 = "";
        String r2 = URLEncoder.encode(com.yy.hiidostatis.message.utils.b.c(this.f.b()), "UTF-8");     // Catch: Exception -> L8
        r1 = URLEncoder.encode(com.yy.hiidostatis.message.utils.b.c(this.f.c()), "UTF-8");     // Catch: Exception -> L6
    L12:
        if (r9.f() == false) goto L16;
        return String.format("https://%s/n.gif?%s&host_appkey=%s&host_ver=%s", new Object[]{this.a.b(r9), r9.e(), r2, r1});
    L16:
        return String.format("https://%s/o.gif?%s&host_appkey=%s&host_ver=%s", new Object[]{this.a.b(r9), r9.e(), r2, r1});
    L6:
        e = e;
    L10:
        e.printStackTrace();
    L8:
        e = e;
        r2 = "";
        goto L10
    }

    private void h(OkHttpClient.Builder r4) {
        X509TrustManager r0 = com.yy.hiidostatis.inner.util.http.e.k();
        SSLSocketFactory r1 = com.yy.hiidostatis.inner.util.http.e.j(r0);
        if (r1 == null) goto L6;
        r4.hostnameVerifier(new com.yy.hiidostatis.message.sender.c());
        r4.sslSocketFactory(r1, r0);
        return;
    }

    @Override // com.yy.hiidostatis.message.e
    public void a(com.yy.hiidostatis.message.bean.a r5) {
        if (this.e == null) goto L10;
    L8:
        RequestBody r0 = RequestBody.create(this.e, r5.b());
        String r1 = g(r5);
        com.yy.hiidostatis.inner.util.log.c.b(this, "send url: %s", new Object[]{r1});
        this.h.newCall(new Request.Builder().url(r1).post(r0).tag(new C1027d(r5)).build()).enqueue(this.c);
        return;
    L10:
        this.e = MediaType.parse("text/plain");     // Catch: Exception -> L6
    L6:
        e = move-exception;
        e.printStackTrace();
        goto L8
    }

    @Override // com.yy.hiidostatis.message.e
    public void b(com.yy.hiidostatis.message.e.a r1) {
        this.d = r1;
    }
}
