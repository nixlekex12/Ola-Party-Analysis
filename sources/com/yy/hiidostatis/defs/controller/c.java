package com.yy.hiidostatis.defs.controller;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLEncoder;
import javax.net.ssl.HttpsURLConnection;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    static class a implements Runnable {
        final /* synthetic */ String a;

        a(String r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.b(this.a);
        }
    }

    public static void a(String r5, Context r6) {
        int r1 = r5.indexOf(":");
        if (r1 >= 0) goto L5;
        return;
    L5:
        StringBuilder r2 = new StringBuilder();
        String r3 = r5.substring(r1 + 3);
        if (r3.toLowerCase().startsWith("https://") == true) goto L8;
        r2.append("https://");
    L8:
        r2.append(r3);
        if (r5.indexOf("?") <= 0) goto L11;
        String r7 = "&hdid=";
    L12:
        r2.append(r7);
        r2.append(com.yy.hiidostatis.inner.util.hdid.f.d(r6));
        r2.append("&sjp=");     // Catch: UnsupportedEncodingException -> L15
        r2.append(URLEncoder.encode(com.yy.hiidostatis.inner.util.a.B(r6), "UTF-8"));     // Catch: UnsupportedEncodingException -> L15
    L36:
        r2.append("&sjm=");     // Catch: UnsupportedEncodingException -> L19
        r2.append(URLEncoder.encode(com.yy.hiidostatis.inner.util.a.A(r6), "UTF-8"));     // Catch: UnsupportedEncodingException -> L19
    L21:
        r2.append("&sys=");
        r2.append(2);
        r2.append("&mbos=");     // Catch: UnsupportedEncodingException -> L24
        r2.append(URLEncoder.encode(com.yy.hiidostatis.inner.util.a.v(), "UTF-8"));     // Catch: UnsupportedEncodingException -> L24
    L34:
        r2.append("&name=");     // Catch: UnsupportedEncodingException -> L28
        r2.append(URLEncoder.encode(com.yy.hiidostatis.inner.util.a.j(r6), "UTF-8"));     // Catch: UnsupportedEncodingException -> L28
    L30:
        String r8 = r2.toString();
        com.yy.hiidostatis.inner.util.l.d().a(new a(r8));
        return;
    L28:
        e = move-exception;
        e.printStackTrace();
    L24:
        e = move-exception;
        e.printStackTrace();
    L19:
        e = move-exception;
        e.printStackTrace();
    L15:
        e = move-exception;
        e.printStackTrace();
        goto L36
    L11:
        r7 = "?hdid=";
        goto L12
    }

    public static void b(String r9) {
        HttpsURLConnection r2 = null;
        InputStream r3 = null;
        HttpsURLConnection r4 = (HttpsURLConnection) new URL(r9).openConnection();     // Catch: Throwable -> L21
        r4.setConnectTimeout(30000);     // Catch: Throwable -> L19
        r4.setReadTimeout(60000);     // Catch: Throwable -> L19
        r4.setUseCaches(false);     // Catch: Throwable -> L19
        r4.setRequestMethod("GET");     // Catch: Throwable -> L19
        r4.setInstanceFollowRedirects(true);     // Catch: Throwable -> L19
        r4.setRequestProperty("User-Agent", "Hiido");     // Catch: Throwable -> L19
        r4.connect();     // Catch: Throwable -> L19
        if (r4.getResponseCode() != 200) goto L12;
        com.yy.hiidostatis.inner.util.log.c.x(com.yy.hiidostatis.inner.util.http.e.class, "get url=[%s] is ok", new Object[]{r9});     // Catch: Throwable -> L19
        r3 = r4.getInputStream();     // Catch: Throwable -> L19
        ByteArrayOutputStream r10 = new ByteArrayOutputStream();     // Catch: Throwable -> L19
        byte[] r6 = new byte[Segment.SHARE_MINIMUM];     // Catch: Throwable -> L19
    L8:
        int r7 = r3.read(r6);     // Catch: Throwable -> L19
        if (r7 == (-1)) goto L11;
        r10.write(r6, 0, r7);     // Catch: Throwable -> L19
        goto L8
    L11:
        com.yy.hiidostatis.inner.util.log.c.x(com.yy.hiidostatis.inner.util.http.e.class, "the result is %s", new Object[]{new String(r10.toByteArray(), "UTF-8")});     // Catch: Throwable -> L19
        r10.close();     // Catch: Throwable -> L19
    L45:
        r4.disconnect();     // Catch: Throwable -> L17
        if (r3 == null) goto L55;
        r3.close();     // Catch: Throwable -> L17
        return;
    L55:
        return;
    L17:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c("BindTestPhoneController", th.getMessage(), new Object[0]);
        return;
    L12:
        com.yy.hiidostatis.inner.util.log.c.y(com.yy.hiidostatis.inner.util.http.e.class, "http get [%s] error! status:%d", new Object[]{r9, Integer.valueOf(r4.getResponseCode())});     // Catch: Throwable -> L19
    L19:
        th = th;
        r2 = r4;
    L47:
        com.yy.hiidostatis.inner.util.log.c.c("BindTestPhoneController", th.getMessage(), new Object[0]);     // Catch: Throwable -> L33
        if (r2 != null) goto L43;
    L28:
        if (r2 == 0) goto L57;
        r2.close();     // Catch: Throwable -> L26
        return;
    L26:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c("BindTestPhoneController", th.getMessage(), new Object[0]);
        return;
    L57:
        return;
    L43:
        r2.disconnect();     // Catch: Throwable -> L26
    L33:
        th = move-exception;
        if (r2 != null) goto L49;
    L38:
        if (r2 == 0) goto L42;
        r2.close();     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c("BindTestPhoneController", th.getMessage(), new Object[0]);
    L42:
        throw th;
    L49:
        r2.disconnect();     // Catch: Throwable -> L36
    L21:
        th = th;
        goto L47
    }
}
