package com.android.volley.toolbox;

import androidx.annotation.VisibleForTesting;
import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes.dex */
public class h extends com.android.volley.toolbox.a {
    private final b a;
    private final SSLSocketFactory b;

    static class a extends FilterInputStream {
        private final HttpURLConnection a;

        a(HttpURLConnection r2) {
            super(h.b(r2));
            this.a = r2;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            this.a.disconnect();
        }
    }

    public interface b extends o {
    }

    public h() {
        this(null);
    }

    public h(b r2) {
        this(r2, null);
    }

    public h(b r1, SSLSocketFactory r2) {
        this.a = r1;
        this.b = r2;
    }

    static /* synthetic */ InputStream b(HttpURLConnection r0) {
        return j(r0);
    }

    private void c(HttpURLConnection r3, Request<?> r4, byte[] r5) throws IOException {
        r3.setDoOutput(true);
        if (r3.getRequestProperties().containsKey("Content-Type") == true) goto L5;
        r3.setRequestProperty("Content-Type", r4.getBodyContentType());
    L5:
        DataOutputStream r0 = new DataOutputStream(h(r4, r3, r5.length));
        r0.write(r5);
        r0.close();
    }

    private void d(HttpURLConnection r2, Request<?> r3) throws IOException, AuthFailureError {
        byte[] r0 = r3.getBody();
        if (r0 == null) goto L6;
        c(r2, r3, r0);
        return;
    }

    @VisibleForTesting
    static List<com.android.volley.e> e(Map<String, List<String>> r6) {
        ArrayList r0 = new ArrayList(r6.size());
        Iterator<Map.Entry<String, List<String>>> r7 = r6.entrySet().iterator();
    L4:
        if (r7.hasNext() == false) goto L11;
        Map.Entry<String, List<String>> r1 = r7.next();
        if (r1.getKey() == null) goto L4;
        Iterator<String> r2 = r1.getValue().iterator();
    L9:
        if (r2.hasNext() == false) goto L4;
        String r3 = r2.next();
        r0.add(new com.android.volley.e(r1.getKey(), r3));
        goto L9
    L11:
        return r0;
    }

    private static boolean i(int r1, int r2) {
        if (r1 != 4) goto L5;
    L13:
        return false;
    L5:
        if (100 > r2) goto L9;
        if (r2 < 200) goto L13;
    L9:
        if (r2 == 204) goto L13;
        if (r2 == 304) goto L13;
        return true;
    }

    private static InputStream j(HttpURLConnection r0) {
        return r0.getInputStream();
    L5:
        return r0.getErrorStream();
    }

    private HttpURLConnection k(URL r2, Request<?> r3) throws IOException {
        HttpURLConnection r0 = f(r2);
        int r4 = r3.getTimeoutMs();
        r0.setConnectTimeout(r4);
        r0.setReadTimeout(r4);
        r0.setUseCaches(false);
        r0.setDoInput(true);
        if ("https".equals(r2.getProtocol()) == false) goto L7;
        SSLSocketFactory r5 = this.b;
        if (r5 == null) goto L7;
        ((HttpsURLConnection) r0).setSSLSocketFactory(r5);
    L7:
        return r0;
    }

    @Override // com.android.volley.toolbox.a
    public f a(Request<?> r6, Map<String, String> r7) throws IOException, AuthFailureError {
        String r0 = r6.getUrl();
        HashMap r1 = new HashMap();
        r1.putAll(r7);
        r1.putAll(r6.getHeaders());
        b r8 = this.a;
        if (r8 == null) goto L9;
        String r9 = r8.a(r0);
        if (r9 == null) goto L8;
        r0 = r9;
        goto L9
    L8:
        throw new IOException("URL blocked by rewriter: " + r0);
    L9:
        HttpURLConnection r10 = k(new URL(r0), r6);
        Iterator r2 = r1.keySet().iterator();     // Catch: Throwable -> L26
    L12:
        if (r2.hasNext() == false) goto L14;
        String r3 = (String) r2.next();     // Catch: Throwable -> L26
        r10.setRequestProperty(r3, (String) r1.get(r3));     // Catch: Throwable -> L26
        goto L12
    L14:
        l(r10, r6);     // Catch: Throwable -> L26
        int r4 = r10.getResponseCode();     // Catch: Throwable -> L26
        if (r4 == (-1)) goto L25;
        if (i(r6.getMethod(), r4) == true) goto L23;
        f r11 = new f(r4, e(r10.getHeaderFields()));     // Catch: Throwable -> L26
        r10.disconnect();
        return r11;
    L23:
        return new f(r4, e(r10.getHeaderFields()), r10.getContentLength(), g(r6, r10));
    L25:
        throw new IOException("Could not retrieve response code from HttpUrlConnection.");     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        if (0 != 0) goto L29;
        r10.disconnect();
    L29:
        throw th;
    }

    protected HttpURLConnection f(URL r2) throws IOException {
        HttpURLConnection r3 = (HttpURLConnection) r2.openConnection();
        r3.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
        return r3;
    }

    protected InputStream g(Request<?> r1, HttpURLConnection r2) {
        return new a(r2);
    }

    protected OutputStream h(Request<?> r1, HttpURLConnection r2, int r3) throws IOException {
        return r2.getOutputStream();
    }

    void l(HttpURLConnection r3, Request<?> r4) throws IOException, AuthFailureError {
        switch(r4.getMethod()) {
            case -1: goto L17;
            case 0: goto L15;
            case 1: goto L13;
            case 2: goto L11;
            case 3: goto L10;
            case 4: goto L9;
            case 5: goto L8;
            case 6: goto L7;
            case 7: goto L6;
            default: goto L5;
        };
    L6:
        String r0 = "PATCH";
    L12:
        r3.setRequestMethod(r0);
    L14:
        d(r3, r4);
        return;
    L7:
        String r5 = "TRACE";
    L16:
        r3.setRequestMethod(r5);
        return;
    L8:
        r5 = "OPTIONS";
        goto L16
    L9:
        r5 = "HEAD";
        goto L16
    L10:
        r5 = "DELETE";
        goto L16
    L11:
        r0 = "PUT";
        goto L12
    L13:
        r3.setRequestMethod("POST");
        goto L14
    L15:
        r5 = "GET";
        goto L16
    L17:
        byte[] r1 = r4.getPostBody();
        if (r1 == null) goto L23;
        r3.setRequestMethod("POST");
        c(r3, r4, r1);
        return;
    L23:
        return;
    L5:
        throw new IllegalStateException("Unknown method type.");
    }
}
