package com.linecorp.linesdk.a.a.a;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.linecorp.linesdk.LineApiError;
import com.linecorp.linesdk.LineApiResponseCode;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    private static final byte[] e = null;

    @NonNull
    private final e a;

    @NonNull
    private final d b;
    private int c;
    private int d;

    static {
        e = new byte[0];
    }

    public a(@NonNull Context r2, @NonNull String r3) {
        this(new e(r2, r3));
    }

    @VisibleForTesting
    private a(@NonNull e r2) {
        this.a = r2;
        this.b = new d("UTF-8");
        this.c = 90000;
        this.d = 90000;
    }

    @NonNull
    private static <T> com.linecorp.linesdk.a<T> b(@NonNull HttpURLConnection r6, @NonNull c<T> r7, @NonNull c<String> r8) {
        if (r6.getResponseCode() >= 400) goto L5;
        InputStream r0 = r6.getInputStream();
    L6:
        List<String> r1 = r6.getHeaderFields().get("Content-Encoding");
        boolean r2 = false;
        if (r1 != null) goto L9;
    L18:
        if (r2 == false) goto L20;
        r0 = new GZIPInputStream(r0);
    L20:
        int r9 = r6.getResponseCode();
        if (r9 == 200) goto L25;
        return com.linecorp.linesdk.a.a(LineApiResponseCode.SERVER_ERROR, new LineApiError(r9, r8.a(r0)));
    L25:
        return com.linecorp.linesdk.a.b(r7.a(r0));
    L26:
        e = move-exception;
        return com.linecorp.linesdk.a.a(LineApiResponseCode.INTERNAL_ERROR, new LineApiError(r9, e));
    L9:
        if (r1.isEmpty() == true) goto L18;
        int r3 = 0;
    L13:
        if (r3 >= r1.size()) goto L18;
        if (r1.get(r3).equalsIgnoreCase("gzip") == true) goto L16;
        r3 = r3 + 1;
        goto L13
    L16:
        r2 = true;
        goto L18
    L5:
        r0 = r6.getErrorStream();
        goto L6
    }

    @NonNull
    @VisibleForTesting
    private static HttpURLConnection c(@NonNull Uri r3) {
        URLConnection r0 = new URL(r3.toString()).openConnection();
        if ((r0 instanceof HttpsURLConnection) == false) goto L11;
        if (Build.VERSION.SDK_INT >= 24) goto L7;
        HttpsURLConnection r1 = (HttpsURLConnection) r0;
        r1.setSSLSocketFactory(new com.linecorp.a.a.a(r1.getSSLSocketFactory()));
        return r1;
    L7:
        return (HttpURLConnection) r0;
    L11:
        throw new IllegalArgumentException("The scheme of the server url must be https." + r3);
    }

    private static void d(@NonNull HttpURLConnection r2, @NonNull Map<String, String> r3) {
        Iterator<Map.Entry<String, String>> r4 = r3.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Map.Entry<String, String> r0 = r4.next();
        r2.setRequestProperty(r0.getKey(), r0.getValue());
        goto L4
    }

    @NonNull
    private static byte[] e(@NonNull Map<String, String> r3) {
        if (r3.isEmpty() == true) goto L5;
        Uri.Builder r0 = new Uri.Builder();
        Iterator<Map.Entry<String, String>> r4 = r3.entrySet().iterator();
    L8:
        if (r4.hasNext() == false) goto L15;
        Map.Entry<String, String> r1 = r4.next();
        r0.appendQueryParameter(r1.getKey(), r1.getValue());
        goto L8
    L15:
        return r0.build().getEncodedQuery().getBytes("UTF-8");
    L12:
        e = move-exception;
        throw new RuntimeException(e);
    L5:
        return e;
    }

    @NonNull
    @WorkerThread
    public final <T> com.linecorp.linesdk.a<T> a(@NonNull Uri r6, @NonNull Map<String, String> r7, @NonNull Map<String, String> r8, @NonNull c<T> r9) {
        byte[] r10 = e(r8);
        HttpURLConnection r0 = null;
        int r1 = r10.length;     // Catch: Throwable -> L11 IOException -> L13
        HttpURLConnection r11 = c(r6);     // Catch: Throwable -> L11 IOException -> L13
        r11.setInstanceFollowRedirects(true);     // Catch: Throwable -> L11 IOException -> L13
        r11.setRequestProperty("User-Agent", this.a.b());     // Catch: Throwable -> L11 IOException -> L13
        r11.setRequestProperty("Accept-Encoding", "gzip");     // Catch: Throwable -> L11 IOException -> L13
        r11.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");     // Catch: Throwable -> L11 IOException -> L13
        r11.setRequestProperty("Content-Length", String.valueOf(r1));     // Catch: Throwable -> L11 IOException -> L13
        r11.setConnectTimeout(this.c);     // Catch: Throwable -> L11 IOException -> L13
        r11.setReadTimeout(this.d);     // Catch: Throwable -> L11 IOException -> L13
        r11.setRequestMethod("POST");     // Catch: Throwable -> L11 IOException -> L13
        r11.setDoOutput(true);     // Catch: Throwable -> L11 IOException -> L13
        d(r11, r7);     // Catch: Throwable -> L7 IOException -> L9
        r11.connect();     // Catch: Throwable -> L7 IOException -> L9
        OutputStream r12 = r11.getOutputStream();     // Catch: Throwable -> L7 IOException -> L9
        r12.write(r10);     // Catch: Throwable -> L7 IOException -> L9
        r12.flush();     // Catch: Throwable -> L7 IOException -> L9
        com.linecorp.linesdk.a<T> r13 = b(r11, r9, this.b);     // Catch: Throwable -> L7 IOException -> L9
        r11.disconnect();
        return r13;
    L9:
        e = e;
        r0 = r11;
    L14:
        com.linecorp.linesdk.a<T> r14 = com.linecorp.linesdk.a.a(LineApiResponseCode.NETWORK_ERROR, new LineApiError(e));     // Catch: Throwable -> L11
        if (r0 == null) goto L17;
        r0.disconnect();
    L17:
        return r14;
    L7:
        th = th;
        r0 = r11;
    L18:
        if (r0 == null) goto L20;
        r0.disconnect();
    L20:
        throw th;
    L11:
        th = th;
    L13:
        e = e;
        goto L14
    }

    @NonNull
    @WorkerThread
    public final <T> com.linecorp.linesdk.a<T> f(@NonNull Uri r3, @NonNull Map<String, String> r4, @NonNull Map<String, String> r5, @NonNull c<T> r6) {
        Uri.Builder r7 = r3.buildUpon();
        Iterator<Map.Entry<String, String>> r8 = r5.entrySet().iterator();
    L4:
        if (r8.hasNext() == false) goto L6;
        Map.Entry<String, String> r0 = r8.next();
        r7.appendQueryParameter(r0.getKey(), r0.getValue());
        goto L4
    L6:
        HttpURLConnection r9 = null;
        HttpURLConnection r10 = c(r7.build());     // Catch: Throwable -> L15 IOException -> L17
        r10.setInstanceFollowRedirects(true);     // Catch: Throwable -> L15 IOException -> L17
        r10.setRequestProperty("User-Agent", this.a.b());     // Catch: Throwable -> L15 IOException -> L17
        r10.setRequestProperty("Accept-Encoding", "gzip");     // Catch: Throwable -> L15 IOException -> L17
        r10.setConnectTimeout(this.c);     // Catch: Throwable -> L15 IOException -> L17
        r10.setReadTimeout(this.d);     // Catch: Throwable -> L15 IOException -> L17
        r10.setRequestMethod("GET");     // Catch: Throwable -> L15 IOException -> L17
        d(r10, r4);     // Catch: Throwable -> L11 IOException -> L13
        r10.connect();     // Catch: Throwable -> L11 IOException -> L13
        com.linecorp.linesdk.a<T> r11 = b(r10, r6, this.b);     // Catch: Throwable -> L11 IOException -> L13
        r10.disconnect();
        return r11;
    L13:
        e = e;
        r9 = r10;
    L18:
        com.linecorp.linesdk.a<T> r12 = com.linecorp.linesdk.a.a(LineApiResponseCode.NETWORK_ERROR, new LineApiError(e));     // Catch: Throwable -> L15
        if (r9 == null) goto L21;
        r9.disconnect();
    L21:
        return r12;
    L11:
        th = th;
        r9 = r10;
    L22:
        if (r9 == null) goto L24;
        r9.disconnect();
    L24:
        throw th;
    L15:
        th = th;
    L17:
        e = e;
        goto L18
    }
}
