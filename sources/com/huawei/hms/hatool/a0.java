package com.huawei.hms.hatool;

import android.text.TextUtils;
import com.huawei.secure.android.common.ssl.SecureSSLSocketFactory;
import com.huawei.secure.android.common.ssl.hostname.StrictHostnameVerifier;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a0 {

    public static class a extends Exception {
        public a(String r1) {
            super(r1);
        }
    }

    public static b0 a(String r1, byte[] r2, Map<String, String> r3) {
        return a(r1, r2, r3, "POST");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v15, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.Map, java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v14, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v15, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v16, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25, types: [java.io.Closeable, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.io.Closeable] */
    public static b0 a(String r6, byte[] r7, Map<String, String> r8, String r9) {
        if (TextUtils.isEmpty(r6) == true) goto L5;
        int r1 = -102;
        BufferedOutputStream r4 = null;
        r6 = a(r6, r7.length, r8, r9);     // Catch: Throwable -> L46 IOException -> L48 UnknownHostException -> L54 ConnectException -> L60 SSLHandshakeException -> L66 SSLPeerUnverifiedException -> L72 SecurityException -> L78 a -> L84
        if (r6 != 0) goto L14;
        b0 r10 = new b0(-101, "");     // Catch: Throwable -> L37 IOException -> L39 UnknownHostException -> L40 ConnectException -> L41 SSLHandshakeException -> L42 SSLPeerUnverifiedException -> L43 SecurityException -> L44 a -> L45
        t0.a(null);
        t0.a(null);
        if (r6 == 0) goto L13;
        t0.a(r6);
    L13:
        return r10;
    L14:
        r8 = r6.getOutputStream();     // Catch: Throwable -> L37 IOException -> L39 UnknownHostException -> L40 ConnectException -> L41 SSLHandshakeException -> L42 SSLPeerUnverifiedException -> L43 SecurityException -> L44 a -> L45
        BufferedOutputStream r11 = new BufferedOutputStream(r8);     // Catch: Throwable -> L35 IOException -> L100 UnknownHostException -> L101 ConnectException -> L102 SSLHandshakeException -> L103 SSLPeerUnverifiedException -> L104 SecurityException -> L105 a -> L106
        r11.write(r7);     // Catch: Throwable -> L26 IOException -> L94 UnknownHostException -> L95 ConnectException -> L96 SSLHandshakeException -> L97 SSLPeerUnverifiedException -> L98 SecurityException -> L99 a -> L34
        r11.flush();     // Catch: Throwable -> L26 IOException -> L94 UnknownHostException -> L95 ConnectException -> L96 SSLHandshakeException -> L97 SSLPeerUnverifiedException -> L98 SecurityException -> L99 a -> L34
        int r12 = r6.getResponseCode();     // Catch: Throwable -> L26 IOException -> L94 UnknownHostException -> L95 ConnectException -> L96 SSLHandshakeException -> L97 SSLPeerUnverifiedException -> L98 SecurityException -> L99 a -> L34
        b0 r5 = new b0(r12, b(r6));     // Catch: IOException -> L20 UnknownHostException -> L21 ConnectException -> L22 SSLHandshakeException -> L23 SSLPeerUnverifiedException -> L24 SecurityException -> L25 Throwable -> L26 a -> L34
        t0.a(r11);
        t0.a(r8);
        t0.a(r6);
        return r5;
    L25:
        r1 = r12;
    L22:
        r1 = r12;
    L21:
        r1 = r12;
    L23:
        r1 = r12;
    L24:
        r1 = r12;
    L20:
        r1 = r12;
        goto L28
    L34:
        r4 = r11;
    L26:
        th = th;
        r4 = r11;
    L90:
        t0.a(r4);
        t0.a(r8);
        if (r6 == 0) goto L93;
        t0.a(r6);
    L93:
        throw th;
    L33:
        r4 = r11;
    L30:
        r4 = r11;
    L29:
        r4 = r11;
    L31:
        r4 = r11;
    L32:
        r4 = r11;
    L28:
        r4 = r11;
        goto L49
    L85:
        y.f("hmsSdk", "PostRequest(byte[]): No ssl socket factory set!");     // Catch: Throwable -> L35
        b0 r13 = new b0(-101, "");     // Catch: Throwable -> L35
        t0.a(r4);
        t0.a(r8);
        if (r6 == 0) goto L89;
        t0.a(r6);
    L89:
        return r13;
    L79:
        y.f("hmsSdk", "SecurityException with HttpClient. Please check INTERNET permission.");     // Catch: Throwable -> L35
        b0 r14 = new b0(r1, "");     // Catch: Throwable -> L35
        t0.a(r4);
        t0.a(r8);
        if (r6 == 0) goto L83;
        t0.a(r6);
    L83:
        return r14;
    L61:
        y.f("hmsSdk", "Network is unreachable or Connection refused");     // Catch: Throwable -> L35
        b0 r15 = new b0(r1, "");     // Catch: Throwable -> L35
        t0.a(r4);
        t0.a(r8);
        if (r6 == 0) goto L65;
        t0.a(r6);
    L65:
        return r15;
    L55:
        y.f("hmsSdk", "No address associated with hostname or No network");     // Catch: Throwable -> L35
        b0 r16 = new b0(r1, "");     // Catch: Throwable -> L35
        t0.a(r4);
        t0.a(r8);
        if (r6 == 0) goto L59;
        t0.a(r6);
    L59:
        return r16;
    L67:
        y.f("hmsSdk", "Chain validation failed,Certificate expired");     // Catch: Throwable -> L35
        b0 r17 = new b0(r1, "");     // Catch: Throwable -> L35
        t0.a(r4);
        t0.a(r8);
        if (r6 == 0) goto L71;
        t0.a(r6);
    L71:
        return r17;
    L73:
        y.f("hmsSdk", "Certificate has not been verified,Request is restricted!");     // Catch: Throwable -> L35
        b0 r18 = new b0(r1, "");     // Catch: Throwable -> L35
        t0.a(r4);
        t0.a(r8);
        if (r6 == 0) goto L77;
        t0.a(r6);
    L77:
        return r18;
    L49:
        y.f("hmsSdk", "events PostRequest(byte[]): IOException occurred.");     // Catch: Throwable -> L35
        b0 r19 = new b0(r1, "");     // Catch: Throwable -> L35
        t0.a(r4);
        t0.a(r8);
        if (r6 == 0) goto L53;
        t0.a(r6);
    L53:
        return r19;
    L45:
        r8 = 0;
    L44:
        r8 = 0;
    L41:
        r8 = 0;
    L40:
        r8 = 0;
    L42:
        r8 = 0;
    L43:
        r8 = 0;
    L39:
        r8 = 0;
    L37:
        th = th;
        r8 = 0;
        goto L90
    L35:
        th = th;
    L84:
        r6 = 0;
        r8 = 0;
    L78:
        r6 = 0;
        r8 = 0;
    L60:
        r6 = 0;
        r8 = 0;
    L54:
        r6 = 0;
        r8 = 0;
    L66:
        r6 = 0;
        r8 = 0;
    L72:
        r6 = 0;
        r8 = 0;
    L48:
        r6 = 0;
        r8 = 0;
    L46:
        th = th;
        r6 = 0;
        r8 = 0;
        goto L90
    L5:
        return new b0(-100, "");
    }

    public static HttpURLConnection a(String r2, int r3, Map<String, String> r4, String r5) {
        if (TextUtils.isEmpty(r2) == false) goto L6;
        y.b("hmsSdk", "CreateConnection: invalid urlPath.");
        return null;
    L6:
        HttpURLConnection r6 = (HttpURLConnection) new URL(r2).openConnection();
        a(r6);
        r6.setRequestMethod(r5);
        r6.setConnectTimeout(15000);
        r6.setReadTimeout(15000);
        r6.setDoOutput(true);
        r6.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
        r6.setRequestProperty("Content-Length", String.valueOf(r3));
        r6.setRequestProperty("Connection", "close");
        if (r4 != null) goto L9;
    L20:
        return r6;
    L9:
        if (r4.size() < 1) goto L20;
        Iterator<Map.Entry<String, String>> r7 = r4.entrySet().iterator();
    L13:
        if (r7.hasNext() == false) goto L20;
        Map.Entry<String, String> r8 = r7.next();
        String r9 = r8.getKey();
        if (r9 == null) goto L13;
        if (TextUtils.isEmpty(r9) == true) goto L13;
        r6.setRequestProperty(r9, r8.getValue());
        goto L13
    }

    public static void a(HttpURLConnection r3) {
        if ((r3 instanceof HttpsURLConnection) == false) goto L17;
        HttpsURLConnection r4 = (HttpsURLConnection) r3;
        SecureSSLSocketFactory r1 = null;
        r1 = SecureSSLSocketFactory.getInstance(b.i());     // Catch: IllegalAccessException -> L7 IOException -> L8 GeneralSecurityException -> L9 KeyStoreException -> L10 NoSuchAlgorithmException -> L11
    L13:
        if (r1 == null) goto L16;
        r4.setSSLSocketFactory(r1);
        r4.setHostnameVerifier(new StrictHostnameVerifier());
        return;
    L16:
        throw new a("No ssl socket factory set");
    L8:
        String r2 = "getSocketFactory(): IO Exception!";
    L12:
        y.f("hmsSdk", r2);
    L7:
        r2 = "getSocketFactory(): Illegal Access Exception ";
    L10:
        r2 = "getSocketFactory(): Key Store exception";
    L11:
        r2 = "getSocketFactory(): Algorithm Exception!";
    L9:
        r2 = "getSocketFactory(): General Security Exception";
        goto L12
    }

    public static String b(HttpURLConnection r4) {
        InputStream r0 = null;
        r0 = r4.getInputStream();     // Catch: Throwable -> L6 IOException -> L8
        String r5 = t0.a(r0);     // Catch: Throwable -> L6 IOException -> L8
        t0.a(r0);
        return r5;
    L6:
        th = move-exception;
        t0.a(r0);
        throw th;
    L10:
        y.f("hmsSdk", "When Response Content From Connection inputStream operation exception! " + r4.getResponseCode());     // Catch: Throwable -> L6
        t0.a(r0);
        return "";
    }
}
