package com.yy.abtest.http;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes5.dex */
public class a implements c {
    private static a a;
    private static OkHttpClient b;

    /* JADX INFO: renamed from: com.yy.abtest.http.a$a, reason: collision with other inner class name */
    class C0723a implements Callback {
        final /* synthetic */ b a;
        final /* synthetic */ a b;

        /* JADX INFO: renamed from: com.yy.abtest.http.a$a$a, reason: collision with other inner class name */
        class C0724a implements e {
            final String a;
            final /* synthetic */ Response b;
            final /* synthetic */ C0723a c;

            C0724a(C0723a r1, Response r2) throws IOException {
                this.c = r1;
                this.b = r2;
                this.a = r2.body().string();
            }

            @Override // com.yy.abtest.http.e
            public String getBody() {
                return this.a;
            }
        }

        C0723a(a r1, b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call r2, IOException r3) {
            com.yy.abtest.utils.d.b("HttpClientonFailure: " + r3.getMessage());
            b r4 = this.a;
            if (r4 == null) goto L6;
            r4.onFail(r3.getMessage());
            return;
        }

        @Override // okhttp3.Callback
        public void onResponse(Call r2, Response r3) throws IOException {
            this.a.a(new C0724a(this, r3));
        }
    }

    static {
        a = new a();
        b = c();
    }

    public a() {
    }

    public static a b() {
        return a;
    }

    private static OkHttpClient c() {
        OkHttpClient.Builder r0 = new OkHttpClient.Builder();     // Catch: Exception -> L4
        TimeUnit r1 = TimeUnit.MILLISECONDS;     // Catch: Exception -> L4
        r0.connectTimeout(10000, r1);     // Catch: Exception -> L4
        r0.readTimeout(10000, r1);     // Catch: Exception -> L4
        r0.writeTimeout(10000, r1);     // Catch: Exception -> L4
        r0.retryOnConnectionFailure(true);     // Catch: Exception -> L4
        return r0.dns(com.yy.abtest.http.dns.b.a()).build();
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @Override // com.yy.abtest.http.c
    public void a(d r2, b r3) {
        Request r4 = new Request.Builder().url(r2.getUrl()).build();
        b.newCall(r4).enqueue(new C0723a(this, r3));
    }
}
