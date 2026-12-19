package com.thunder.livesdk.helper;

import com.inmobi.commons.core.configs.AdConfig;
import com.thunder.livesdk.log.ThunderLog;
import com.yy.base.taskexecutor.hook.g;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes4.dex */
public class f {
    private ExecutorService a;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ f c;

        a(f r1, String r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            HttpsURLConnection r1 = null;
            HttpsURLConnection r2 = (HttpsURLConnection) new URL(this.a).openConnection();     // Catch: Throwable -> L17 Exception -> L19 IOException -> L24 ProtocolException -> L29 MalformedURLException -> L34
        L49:
            r2.setRequestMethod("GET");     // Catch: Exception -> L9 IOException -> L11 ProtocolException -> L13 MalformedURLException -> L15 Throwable -> L40
            r2.setConnectTimeout(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);     // Catch: Exception -> L9 IOException -> L11 ProtocolException -> L13 MalformedURLException -> L15 Throwable -> L40
            r2.setReadTimeout(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);     // Catch: Exception -> L9 IOException -> L11 ProtocolException -> L13 MalformedURLException -> L15 Throwable -> L40
            int r3 = r2.getResponseCode();     // Catch: Exception -> L9 IOException -> L11 ProtocolException -> L13 MalformedURLException -> L15 Throwable -> L40
            if (r3 != 200) goto L7;
            f.a(this.c, r2, this.a, r3, this.b);     // Catch: Exception -> L9 IOException -> L11 ProtocolException -> L13 MalformedURLException -> L15 Throwable -> L40
        L48:
        L38:
            r2.disconnect();
            return;
        L7:
            f.b(this.c, this.a, r3, 0, this.b);     // Catch: Exception -> L9 IOException -> L11 ProtocolException -> L13 MalformedURLException -> L15 Throwable -> L40
        L15:
            MalformedURLException e = e;
        L36:
            f.b(this.c, this.a, 0, 10, this.b);     // Catch: Throwable -> L40
            e.printStackTrace();     // Catch: Throwable -> L40
            if (r2 != null) goto L38;
            return;
        L13:
            ProtocolException e2 = e;
        L31:
            f.b(this.c, this.a, 0, 11, this.b);     // Catch: Throwable -> L40
            e2.printStackTrace();     // Catch: Throwable -> L40
            if (r2 != null) goto L38;
            return;
        L11:
            IOException e3 = e;
        L26:
            f.b(this.c, this.a, 0, 12, this.b);     // Catch: Throwable -> L40
            e3.printStackTrace();     // Catch: Throwable -> L40
            if (r2 != null) goto L38;
            return;
        L9:
            Exception e4 = e;
        L21:
            f.b(this.c, this.a, 0, 13, this.b);     // Catch: Throwable -> L40
            e4.printStackTrace();     // Catch: Throwable -> L40
            if (r2 != null) goto L38;
            return;
        L40:
            th = th;
            r1 = r2;
        L42:
            if (r1 == null) goto L44;
            r1.disconnect();
        L44:
            throw th;
        L34:
            e = move-exception;
            r2 = null;
            e = e;
        L29:
            e = move-exception;
            r2 = null;
            e2 = e;
        L24:
            e = move-exception;
            r2 = null;
            e3 = e;
        L19:
            e = move-exception;
            r2 = null;
            e4 = e;
        L17:
            th = th;
            goto L42
        }
    }

    public f() {
        if (this.a != null) goto L6;
        this.a = new g(1, Runtime.getRuntime().availableProcessors(), 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), "\u200bcom.thunder.livesdk.helper.ThunderHttpsRequestHandler", "com.thunder.livesdk.helper.ThunderHttpsRequestHandler#<init>");
        return;
    }

    static /* synthetic */ void a(f r0, HttpsURLConnection r1, String r2, int r3, int r4) {
        r0.d(r1, r2, r3, r4);
    }

    static /* synthetic */ void b(f r0, String r1, int r2, int r3, int r4) {
        r0.c(r1, r2, r3, r4);
    }

    private void c(String r3, int r4, int r5, int r6) {
        ThunderLog.warn("HttpsRequestHandler", "onHttpsFailed statusCode=" + r4 + " errCode=" + r5 + " target=" + r6);
        ThunderNative.setHttpsTextResponse(r3, "", r4, r5, r6);
    }

    private void d(HttpsURLConnection r7, String r8, int r9, int r10) {
        String r0 = r7.getContentType();
        int r1 = r7.getContentLength();
        if (ThunderLog.isInfoValid() == false) goto L6;
        ThunderLog.info("HttpsRequestHandler", "contentType=" + r0 + " contentLength=" + r1 + " code=" + r9 + " target=" + r10);
    L6:
        if (r1 == 0) goto L22;
        if (r0 == null) goto L22;
        if (r0.indexOf("text") == (-1)) goto L15;
        StringBuffer r2 = new StringBuffer();     // Catch: IOException -> L21
        BufferedReader r3 = new BufferedReader(new InputStreamReader(r7.getInputStream()));     // Catch: IOException -> L21
    L11:
        String r11 = r3.readLine();     // Catch: IOException -> L21
        if (r11 == null) goto L14;
        r2.append(r11);     // Catch: IOException -> L21
        goto L11
    L14:
        r3.close();     // Catch: IOException -> L21
        ThunderNative.setHttpsTextResponse(r8, r2.toString(), r9, 0, r10);     // Catch: IOException -> L21
        return;
    L15:
        InputStream r12 = r7.getInputStream();     // Catch: IOException -> L21
        ByteArrayOutputStream r4 = new ByteArrayOutputStream();     // Catch: IOException -> L21
        byte[] r5 = new byte[r1];     // Catch: IOException -> L21
    L16:
        int r6 = r12.read(r5);     // Catch: IOException -> L21
        if (r6 == (-1)) goto L19;
        r4.write(r5, 0, r6);     // Catch: IOException -> L21
        goto L16
    L19:
        r12.close();     // Catch: IOException -> L21
        r4.close();     // Catch: IOException -> L21
        ThunderNative.setHttpsBinaryResponse(r8, r4.toByteArray(), r9, 0, r10);     // Catch: IOException -> L21
        return;
    L21:
        c(r8, 0, 12, r10);
        return;
    L22:
        ThunderNative.setHttpsBinaryResponse(r8, null, r9, 0, r10);
    }

    public void e(String r3, int r4) {
        this.a.execute(new a(this, r3, r4));
    }

    public void f() {
        ExecutorService r0 = this.a;
        if (r0 == null) goto L6;
        r0.shutdown();
        this.a = null;
        return;
    }
}
