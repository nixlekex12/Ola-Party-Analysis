package com.tp.adx.common;

import com.inmobi.commons.core.configs.AdConfig;
import com.tp.adx.sdk.common.InnerTaskManager;
import com.tp.adx.sdk.tracking.InnerTrackingManager;
import com.tp.adx.sdk.util.InnerLog;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.zip.GZIPInputStream;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class e {
    public a a;

    public interface a<T> {
    }

    public e() {
    }

    public static /* synthetic */ void a(e r0) {
        r0.c();
    }

    private void c() {
        e(((o) this).b);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        String r0 = th.getMessage();
        if (this.a == null) goto L13;
        InnerLog.d("request start error");
        InnerTrackingManager.InnerTrackingListener r1 = ((InnerTrackingManager.a) this.a).a;
        if (r1 == null) goto L14;
        r1.onFailed(2, r0);
        return;
    L14:
        return;
    }

    public InputStream b(HttpURLConnection r6) {
        InputStream r0 = r6.getInputStream();     // Catch: Exception -> L4
    L6:
        if ("gzip".equalsIgnoreCase(r6.getHeaderField("Content-Encoding")) == true) goto L19;
        return r0;
    L19:
        byte[] r1 = new byte[2];     // Catch: Exception -> L16
        BufferedInputStream r2 = new BufferedInputStream(r0);     // Catch: Exception -> L16
        r2.mark(2);     // Catch: Exception -> L16
        int r7 = r2.read(r1);     // Catch: Exception -> L16
        r2.reset();     // Catch: Exception -> L16
        int r3 = r1[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;     // Catch: Exception -> L16
        int r4 = ((r1[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r3;     // Catch: Exception -> L16
        if (r7 == (-1)) goto L15;
        if (r4 != 35615) goto L15;
        return new GZIPInputStream(r2);
    L15:
        return r2;
    L23:
        return r0;
    L4:
        r0 = null;
        goto L6
    }

    public final void d(int r3, String r4) {
        InnerLog.d("base http request error msg : " + r4);
        a r0 = this.a;
        if (r0 == null) goto L8;
        InnerTrackingManager.InnerTrackingListener r1 = ((InnerTrackingManager.a) r0).a;
        if (r1 == null) goto L9;
        r1.onFailed(r3, r4);
        return;
    L9:
        return;
    }

    public final void e(String r8) {
        HttpURLConnection r1 = null;
        HttpURLConnection r2 = (HttpURLConnection) new URL(r8).openConnection();     // Catch: Throwable -> L49 SocketTimeoutException -> L53 ConnectException -> L57 UnknownHostException -> L61 ConnectTimeoutException -> L65
    L79:
        r2.setInstanceFollowRedirects(false);     // Catch: Throwable -> L39 SocketTimeoutException -> L41 ConnectException -> L43 UnknownHostException -> L45 ConnectTimeoutException -> L47
        r2.setConnectTimeout(20000);     // Catch: Throwable -> L39 SocketTimeoutException -> L41 ConnectException -> L43 UnknownHostException -> L45 ConnectTimeoutException -> L47
        r2.setReadTimeout(20000);     // Catch: Throwable -> L39 SocketTimeoutException -> L41 ConnectException -> L43 UnknownHostException -> L45 ConnectTimeoutException -> L47
        r2.connect();     // Catch: Throwable -> L39 SocketTimeoutException -> L41 ConnectException -> L43 UnknownHostException -> L45 ConnectTimeoutException -> L47
        int r3 = r2.getResponseCode();     // Catch: Throwable -> L39 SocketTimeoutException -> L41 ConnectException -> L43 UnknownHostException -> L45 ConnectTimeoutException -> L47
        if (r3 != 200) goto L8;
        InputStream r4 = b(r2);     // Catch: Throwable -> L39 SocketTimeoutException -> L41 ConnectException -> L43 UnknownHostException -> L45 ConnectTimeoutException -> L47
        InputStreamReader r5 = new InputStreamReader(r4);     // Catch: Throwable -> L39 SocketTimeoutException -> L41 ConnectException -> L43 UnknownHostException -> L45 ConnectTimeoutException -> L47
        BufferedReader r6 = new BufferedReader(r5);     // Catch: Throwable -> L39 SocketTimeoutException -> L41 ConnectException -> L43 UnknownHostException -> L45 ConnectTimeoutException -> L47
        StringBuilder r7 = new StringBuilder();     // Catch: Throwable -> L39 SocketTimeoutException -> L41 ConnectException -> L43 UnknownHostException -> L45 ConnectTimeoutException -> L47
    L24:
        String r9 = r6.readLine();     // Catch: Throwable -> L39 SocketTimeoutException -> L41 ConnectException -> L43 UnknownHostException -> L45 ConnectTimeoutException -> L47
        if (r9 == null) goto L27;
        r7.append(r9);     // Catch: Throwable -> L39 SocketTimeoutException -> L41 ConnectException -> L43 UnknownHostException -> L45 ConnectTimeoutException -> L47
        goto L24
    L27:
        r6.close();     // Catch: Throwable -> L39 SocketTimeoutException -> L41 ConnectException -> L43 UnknownHostException -> L45 ConnectTimeoutException -> L47
        r5.close();     // Catch: Throwable -> L39 SocketTimeoutException -> L41 ConnectException -> L43 UnknownHostException -> L45 ConnectTimeoutException -> L47
        if (r4 == null) goto L30;
        r4.close();     // Catch: Throwable -> L39 SocketTimeoutException -> L41 ConnectException -> L43 UnknownHostException -> L45 ConnectTimeoutException -> L47
    L30:
        String r10 = r7.toString();     // Catch: Throwable -> L39 SocketTimeoutException -> L41 ConnectException -> L43 UnknownHostException -> L45 ConnectTimeoutException -> L47
        if (r10 != null) goto L36;
        d(10, "result parse error! resultStr=" + r7.toString());     // Catch: Throwable -> L39 SocketTimeoutException -> L41 ConnectException -> L43 UnknownHostException -> L45 ConnectTimeoutException -> L47
        r2.disconnect();
        return;
    L36:
        if (this.a == null) goto L69;
        InnerLog.d("request success = " + r8);     // Catch: Throwable -> L39 SocketTimeoutException -> L41 ConnectException -> L43 UnknownHostException -> L45 ConnectTimeoutException -> L47
        ((InnerTrackingManager.a) this.a).a(r10);     // Catch: Throwable -> L39 SocketTimeoutException -> L41 ConnectException -> L43 UnknownHostException -> L45 ConnectTimeoutException -> L47
    L69:
        r2.disconnect();
        return;
    L8:
        if (r3 == 302) goto L12;
        d(r3, "http failed!");     // Catch: Throwable -> L39 SocketTimeoutException -> L41 ConnectException -> L43 UnknownHostException -> L45 ConnectTimeoutException -> L47
        r2.disconnect();
        return;
    L12:
        String r11 = r2.getHeaderField("Location");     // Catch: Throwable -> L39 SocketTimeoutException -> L41 ConnectException -> L43 UnknownHostException -> L45 ConnectTimeoutException -> L47
        if (r11 != null) goto L18;
        d(r3, "302 but Location is null");     // Catch: Throwable -> L39 SocketTimeoutException -> L41 ConnectException -> L43 UnknownHostException -> L45 ConnectTimeoutException -> L47
        r2.disconnect();
        return;
    L18:
        if (r11.startsWith("http") == true) goto L20;
        r11 = r8 + r11;     // Catch: Throwable -> L39 SocketTimeoutException -> L41 ConnectException -> L43 UnknownHostException -> L45 ConnectTimeoutException -> L47
    L20:
        e(r11);     // Catch: Throwable -> L39 SocketTimeoutException -> L41 ConnectException -> L43 UnknownHostException -> L45 ConnectTimeoutException -> L47
        r2.disconnect();
        return;
    L43:
        e = e;
        r1 = r2;
    L58:
        d(7, e.getMessage());     // Catch: Throwable -> L71
        if (r1 != null) goto L68;
        return;
    L68:
        r2 = r1;
    L41:
        e = e;
        r1 = r2;
    L54:
        d(7, e.getMessage());     // Catch: Throwable -> L71
        if (r1 != null) goto L68;
        return;
    L45:
        e = e;
        r1 = r2;
    L62:
        d(7, e.getMessage());     // Catch: Throwable -> L71
        if (r1 != null) goto L68;
        return;
    L47:
        e = e;
        r1 = r2;
    L66:
        d(3, e.getMessage());     // Catch: Throwable -> L71
        if (r1 != null) goto L68;
        return;
    L39:
        th = th;
        r1 = r2;
    L50:
        d(48, th.getMessage());     // Catch: Throwable -> L71
        if (r1 != null) goto L68;
        return;
    L71:
        th = move-exception;
        if (r1 == null) goto L74;
        r1.disconnect();
    L74:
        throw th;
    L57:
        e = e;
    L53:
        e = e;
    L61:
        e = e;
    L65:
        e = e;
    L49:
        th = th;
        goto L50
    }

    public final void f() {
        Runnable r0 = new d(this);
        InnerTaskManager.getInstance().runHttpPool(r0);
    }
}
