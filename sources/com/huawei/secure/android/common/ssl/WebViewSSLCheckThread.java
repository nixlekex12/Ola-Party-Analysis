package com.huawei.secure.android.common.ssl;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.secure.android.common.ssl.hostname.StrictHostnameVerifier;
import com.huawei.secure.android.common.ssl.util.f;
import com.huawei.secure.android.common.ssl.util.g;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.conn.scheme.PlainSocketFactory;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.conn.ssl.X509HostnameVerifier;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpConnectionParams;

/* JADX INFO: loaded from: classes4.dex */
public class WebViewSSLCheckThread extends Thread {
    private static final String i = null;
    private SSLSocketFactory a;
    private HostnameVerifier b;
    private org.apache.http.conn.ssl.SSLSocketFactory c;
    private X509HostnameVerifier d;
    private SslErrorHandler e;
    private String f;
    private Callback g;
    private Context h;

    public interface Callback {
        void onCancel(Context r1, String r2);

        void onProceed(Context r1, String r2);
    }

    static class a implements okhttp3.Callback {
        final /* synthetic */ Callback a;
        final /* synthetic */ Context b;
        final /* synthetic */ String c;
        final /* synthetic */ SslErrorHandler d;

        a(Callback r1, Context r2, String r3, SslErrorHandler r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call r3, IOException r4) {
            g.b(WebViewSSLCheckThread.a(), "onFailure , IO Exception : " + r4.getMessage());
            Callback r5 = this.a;
            if (r5 == null) goto L5;
            r5.onCancel(this.b, this.c);
            return;
        L5:
            this.d.cancel();
        }

        @Override // okhttp3.Callback
        public void onResponse(Call r2, Response r3) throws IOException {
            g.b(WebViewSSLCheckThread.a(), "onResponse . proceed");
            Callback r4 = this.a;
            if (r4 == null) goto L5;
            r4.onProceed(this.b, this.c);
            return;
        L5:
            this.d.proceed();
        }
    }

    static {
        i = WebViewSSLCheckThread.class.getSimpleName();
    }

    public WebViewSSLCheckThread() {
        super("\u200bcom.huawei.secure.android.common.ssl.WebViewSSLCheckThread");
    }

    public WebViewSSLCheckThread(SslErrorHandler r2, String r3, Context r4) throws CertificateException, NoSuchAlgorithmException, IOException, KeyManagementException, KeyStoreException, IllegalAccessException {
        super("\u200bcom.huawei.secure.android.common.ssl.WebViewSSLCheckThread");
        setSslErrorHandler(r2);
        setUrl(r3);
        setContext(r4);
        setSslSocketFactory(new SecureSSLSocketFactoryNew(new c(r4)));
        setHostnameVerifier(new StrictHostnameVerifier());
        setApacheSSLSocketFactory(new SecureApacheSSLSocketFactory(null, new c(r4)));     // Catch: UnrecoverableKeyException -> L5
    L7:
        setApacheHostnameVerifier(SecureApacheSSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
        return;
    L5:
        e = move-exception;
        g.b(i, "WebViewSSLCheckThread: UnrecoverableKeyException : " + e.getMessage());
        goto L7
    }

    @Deprecated
    public WebViewSSLCheckThread(SslErrorHandler r2, String r3, SSLSocketFactory r4, HostnameVerifier r5) {
        super("\u200bcom.huawei.secure.android.common.ssl.WebViewSSLCheckThread");
        setSslErrorHandler(r2);
        setUrl(r3);
        setSslSocketFactory(r4);
        setHostnameVerifier(r5);
    }

    @Deprecated
    public WebViewSSLCheckThread(SslErrorHandler r2, String r3, org.apache.http.conn.ssl.SSLSocketFactory r4, X509HostnameVerifier r5) {
        super("\u200bcom.huawei.secure.android.common.ssl.WebViewSSLCheckThread");
        setSslErrorHandler(r2);
        setUrl(r3);
        setApacheSSLSocketFactory(r4);
        setApacheHostnameVerifier(r5);
    }

    @Deprecated
    public WebViewSSLCheckThread(SslErrorHandler r2, String r3, org.apache.http.conn.ssl.SSLSocketFactory r4, X509HostnameVerifier r5, Callback r6, Context r7) {
        super("\u200bcom.huawei.secure.android.common.ssl.WebViewSSLCheckThread");
        this.e = r2;
        this.f = r3;
        this.c = r4;
        this.d = r5;
        this.g = r6;
        this.h = r7;
    }

    static /* synthetic */ String a() {
        return i;
    }

    private void b() {
        String r0 = i;
        g.c(r0, "callbackCancel: ");
        Callback r1 = this.g;
        if (r1 == null) goto L7;
        r1.onCancel(this.h, this.f);
        return;
    L7:
        if (this.e == null) goto L10;
        g.c(r0, "callbackCancel 2: ");
        this.e.cancel();
        return;
    }

    private void c() {
        g.c(i, "callbackProceed: ");
        Callback r0 = this.g;
        if (r0 == null) goto L6;
        r0.onProceed(this.h, this.f);
        return;
    L6:
        SslErrorHandler r1 = this.e;
        if (r1 == null) goto L10;
        r1.proceed();
        return;
    }

    public static void checkServerCertificateWithOK(SslErrorHandler r1, String r2, Context r3) {
        checkServerCertificateWithOK(r1, r2, r3, null);
    }

    public static void checkServerCertificateWithOK(SslErrorHandler r3, String r4, Context r5, Callback r6) {
        if (r3 != null) goto L4;
    L13:
        g.b(i, "checkServerCertificateWithOK: handler or url or context is null");
        return;
    L4:
        if (TextUtils.isEmpty(r4) == true) goto L13;
        if (r5 == null) goto L13;
        OkHttpClient.Builder r0 = new OkHttpClient.Builder();
        SecureSSLSocketFactoryNew r1 = new SecureSSLSocketFactoryNew(new c(r5));     // Catch: Exception -> L10
        r1.setContext(r5);     // Catch: Exception -> L10
        r0.sslSocketFactory(r1, new c(r5));     // Catch: Exception -> L10
        r0.hostnameVerifier(new StrictHostnameVerifier());     // Catch: Exception -> L10
        r0.build().newCall(new Request.Builder().url(r4).build()).enqueue(new a(r6, r5, r4, r3));     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        g.b(i, "checkServerCertificateWithOK: exception : " + e.getMessage());
        r3.cancel();
    }

    public X509HostnameVerifier getApacheHostnameVerifier() {
        return this.d;
    }

    public org.apache.http.conn.ssl.SSLSocketFactory getApacheSSLSocketFactory() {
        return this.c;
    }

    public Callback getCallback() {
        return this.g;
    }

    public Context getContext() {
        return this.h;
    }

    public HostnameVerifier getHostnameVerifier() {
        return this.b;
    }

    public SslErrorHandler getSslErrorHandler() {
        return this.e;
    }

    public SSLSocketFactory getSslSocketFactory() {
        return this.a;
    }

    public String getUrl() {
        return this.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [javax.net.ssl.HostnameVerifier] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r0v5 */
    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        super.run();
        HttpsURLConnection r1 = null;
        if (this.c == null) goto L32;
        if (this.d == null) goto L32;
        if (this.e != null) goto L60;
    L29:
        g.b(i, "sslErrorHandler or url is null");
        b();
        return;
    L60:
        if (TextUtils.isEmpty(this.f) == true) goto L29;
        this.c.setHostnameVerifier(this.d);     // Catch: Throwable -> L21 Exception -> L23
        org.apache.http.conn.ssl.SSLSocketFactory r0 = this.c;     // Catch: Throwable -> L21 Exception -> L23
        if ((r0 instanceof SecureApacheSSLSocketFactory) == false) goto L14;
        ((SecureApacheSSLSocketFactory) r0).setContext(this.h);     // Catch: Throwable -> L21 Exception -> L23
    L14:
        BasicHttpParams r2 = new BasicHttpParams();     // Catch: Throwable -> L21 Exception -> L23
        HttpConnectionParams.setConnectionTimeout(r2, 30000);     // Catch: Throwable -> L21 Exception -> L23
        HttpConnectionParams.setSoTimeout(r2, 30000);     // Catch: Throwable -> L21 Exception -> L23
        SchemeRegistry r3 = new SchemeRegistry();     // Catch: Throwable -> L21 Exception -> L23
        r3.register(new Scheme("https", this.c, 443));     // Catch: Throwable -> L21 Exception -> L23
        r3.register(new Scheme("http", PlainSocketFactory.getSocketFactory(), 80));     // Catch: Throwable -> L21 Exception -> L23
        DefaultHttpClient r4 = new DefaultHttpClient(new ThreadSafeClientConnManager(r2, r3), r2);     // Catch: Throwable -> L21 Exception -> L23
        HttpGet r5 = new HttpGet();     // Catch: Throwable -> L21 Exception -> L23
        r5.setURI(new URI(this.f));     // Catch: Throwable -> L21 Exception -> L23
        HttpResponse r6 = r4.execute(r5);     // Catch: Throwable -> L21 Exception -> L23
        g.c(i, "status code is : " + r6.getStatusLine().getStatusCode());     // Catch: Throwable -> L21 Exception -> L23
        f.a(null);
        c();
        return;
    L23:
        e = move-exception;
        g.b(i, "run: exception : " + e.getMessage());     // Catch: Throwable -> L21
        b();     // Catch: Throwable -> L21
        f.a(null);
        return;
    L21:
        th = move-exception;
        f.a(null);
        throw th;
    L32:
        if (this.a == null) goto L58;
        ?? r7 = this.b;
        if (r7 == 0) goto L58;
        URLConnection r8 = new URL(this.f).openConnection();     // Catch: Throwable -> L46 Exception -> L48
        if ((r8 instanceof HttpsURLConnection) == false) goto L42;
        HttpsURLConnection r9 = (HttpsURLConnection) r8;     // Catch: Throwable -> L46 Exception -> L48
        r9.setSSLSocketFactory(this.a);     // Catch: Exception -> L40 Throwable -> L54
        r9.setHostnameVerifier(this.b);     // Catch: Exception -> L40 Throwable -> L54
        r9.setRequestMethod("GET");     // Catch: Exception -> L40 Throwable -> L54
        r9.setConnectTimeout(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);     // Catch: Exception -> L40 Throwable -> L54
        r9.setReadTimeout(20000);     // Catch: Exception -> L40 Throwable -> L54
        r9.connect();     // Catch: Exception -> L40 Throwable -> L54
        r1 = r9;
    L40:
        Exception e = e;
    L50:
        g.b(i, "exception : " + e.getMessage());     // Catch: Throwable -> L54
        b();     // Catch: Throwable -> L54
        if (r9 == null) goto L68;
        r9.disconnect();
        return;
    L68:
        return;
    L42:
        if (r1 == null) goto L44;
        r1.disconnect();
    L44:
        c();
        return;
    L48:
        e = move-exception;
        e = e;
        r9 = null;
    L46:
        th = move-exception;
        th = th;
        r7 = 0;
    L55:
        if (r7 == 0) goto L57;
        r7.disconnect();
    L57:
        throw th;
    L54:
        th = th;
    L58:
        b();
    }

    public void setApacheHostnameVerifier(X509HostnameVerifier r1) {
        this.d = r1;
    }

    public void setApacheSSLSocketFactory(org.apache.http.conn.ssl.SSLSocketFactory r1) {
        this.c = r1;
    }

    public void setCallback(Callback r1) {
        this.g = r1;
    }

    public void setContext(Context r1) {
        this.h = r1;
    }

    public void setHostnameVerifier(HostnameVerifier r1) {
        this.b = r1;
    }

    public void setSslErrorHandler(SslErrorHandler r1) {
        this.e = r1;
    }

    public void setSslSocketFactory(SSLSocketFactory r1) {
        this.a = r1;
    }

    public void setUrl(String r1) {
        this.f = r1;
    }
}
