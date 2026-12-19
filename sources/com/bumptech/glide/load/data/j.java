package com.bumptech.glide.load.data;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class j implements d<InputStream> {

    @VisibleForTesting
    static final b h = null;
    private final com.bumptech.glide.load.model.g a;
    private final int b;
    private final b c;
    private HttpURLConnection d;
    private InputStream f;
    private volatile boolean g;

    private static class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.load.data.j.b
        public HttpURLConnection a(URL r1) throws IOException {
            return (HttpURLConnection) r1.openConnection();
        }
    }

    interface b {
        HttpURLConnection a(URL r1) throws IOException;
    }

    static {
        h = new a();
    }

    public j(com.bumptech.glide.load.model.g r2, int r3) {
        this(r2, r3, h);
    }

    @VisibleForTesting
    j(com.bumptech.glide.load.model.g r1, int r2, b r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    private HttpURLConnection d(URL r4, Map<String, String> r5) throws HttpException {
        HttpURLConnection r6 = this.c.a(r4);     // Catch: IOException -> L10
        Iterator<Map.Entry<String, String>> r7 = r5.entrySet().iterator();
    L6:
        if (r7.hasNext() == false) goto L8;
        Map.Entry<String, String> r1 = r7.next();
        r6.addRequestProperty(r1.getKey(), r1.getValue());
        goto L6
    L8:
        r6.setConnectTimeout(this.b);
        r6.setReadTimeout(this.b);
        r6.setUseCaches(false);
        r6.setDoInput(true);
        r6.setInstanceFollowRedirects(false);
        return r6;
    L10:
        e = move-exception;
        throw new HttpException("URL.openConnection threw", 0, e);
    }

    private static int e(HttpURLConnection r1) {
        return r1.getResponseCode();
    L4:
        com.bumptech.glide.util.m.u("HttpUrlFetcher", 3);
        return -1;
    }

    private InputStream f(HttpURLConnection r5) throws HttpException {
    L10:
        e = move-exception;
        throw new HttpException("Failed to obtain InputStream", e(r5), e);
    L3:
        if (TextUtils.isEmpty(r5.getContentEncoding()) == false) goto L6;
        InputStream r0 = com.bumptech.glide.util.c.b(r5.getInputStream(), r5.getContentLength());     // Catch: IOException -> L10
    L5:
        this.f = r0;     // Catch: IOException -> L10
        return this.f;
    L6:
        com.bumptech.glide.util.m.u("HttpUrlFetcher", 3);     // Catch: IOException -> L10
        r0 = r5.getInputStream();     // Catch: IOException -> L10
        goto L5
    }

    private static boolean g(int r1) {
        if ((r1 / 100) != 2) goto L5;
        return true;
    L5:
        return false;
    }

    private static boolean h(int r1) {
        if ((r1 / 100) != 3) goto L5;
        return true;
    L5:
        return false;
    }

    private InputStream i(URL r3, int r4, URL r5, Map<String, String> r6) throws HttpException {
        if (r4 >= 5) goto L44;
        if (r5 != null) goto L50;
    L10:
        HttpURLConnection r7 = d(r3, r6);
        this.d = r7;
        r7.connect();     // Catch: IOException -> L40
        this.f = this.d.getInputStream();     // Catch: IOException -> L40
        if (this.g == false) goto L16;
        return null;
    L16:
        int r8 = e(this.d);
        if (g(r8) == false) goto L21;
        return f(this.d);
    L21:
        if (h(r8) == false) goto L32;
        String r0 = this.d.getHeaderField("Location");
        if (TextUtils.isEmpty(r0) == true) goto L31;
        URL r1 = new URL(r3, r0);     // Catch: MalformedURLException -> L27
        b();
        return i(r1, r4 + 1, r3, r6);
    L27:
        e = move-exception;
        throw new HttpException("Bad redirect url: " + r0, r8, e);
    L31:
        throw new HttpException("Received empty or null redirect url", r8);
    L32:
        if (r8 == (-1)) goto L34;
    L37:
        e = move-exception;
        throw new HttpException("Failed to get a response message", r8, e);
    L36:
        throw new HttpException(this.d.getResponseMessage(), r8);     // Catch: IOException -> L37
    L34:
        throw new HttpException(r8);
    L40:
        e = move-exception;
        throw new HttpException("Failed to connect or obtain data", e(this.d), e);
    L50:
        if (r3.toURI().equals(r5.toURI()) == false) goto L10;
        throw new HttpException("In re-direct loop", -1);     // Catch: URISyntaxException -> L45
    L44:
        throw new HttpException("Too many (> 5) redirects!", -1);
    }

    @Override // com.bumptech.glide.load.data.d
    @NonNull
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        InputStream r0 = this.f;
        if (r0 != null) goto L12;
    L7:
        HttpURLConnection r1 = this.d;
        if (r1 == null) goto L10;
        r1.disconnect();
    L10:
        this.d = null;
        return;
    L12:
        r0.close();     // Catch: IOException -> L6
        goto L7
    }

    @Override // com.bumptech.glide.load.data.d
    public void c(@NonNull Priority r6, @NonNull d.a<? super InputStream> r7) {
        com.bumptech.glide.util.g.b();
        r7.d(i(this.a.i(), 0, null, this.a.e()));     // Catch: Throwable -> L5 IOException -> L7
    L4:
        com.bumptech.glide.util.m.u("HttpUrlFetcher", 2);
        return;
    L7:
        e = move-exception;
        com.bumptech.glide.util.m.u("HttpUrlFetcher", 3);     // Catch: Throwable -> L5
        r7.onLoadFailed(e);     // Catch: Throwable -> L5
    L5:
        th = move-exception;
        com.bumptech.glide.util.m.u("HttpUrlFetcher", 2);
        throw th;
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
        this.g = true;
    }

    @Override // com.bumptech.glide.load.data.d
    @NonNull
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }
}
