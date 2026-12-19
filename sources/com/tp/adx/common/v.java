package com.tp.adx.common;

import com.tp.adx.sdk.common.task.InnerWorker;
import com.tp.adx.sdk.util.ResourceDownloadBaseUrlLoader;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.Iterator;
import java.util.Map;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: loaded from: classes4.dex */
public class v extends InnerWorker {
    public final /* synthetic */ ResourceDownloadBaseUrlLoader b;

    public v(ResourceDownloadBaseUrlLoader r1) {
        this.b = r1;
    }

    public final void a(String r7) {
        this.b.downloadStartTime = System.currentTimeMillis();
        HttpURLConnection r1 = null;
        HttpURLConnection r2 = (HttpURLConnection) new URL(r7).openConnection();     // Catch: Throwable -> L64 Exception -> L66 Error -> L70 StackOverflowError -> L74 OutOfMemoryError -> L78 ConnectTimeoutException -> L82 SocketTimeoutException -> L86
    L96:
        r2.setInstanceFollowRedirects(false);     // Catch: Throwable -> L50 Exception -> L52 Error -> L54 StackOverflowError -> L56 OutOfMemoryError -> L58 ConnectTimeoutException -> L60 SocketTimeoutException -> L62
        Map<String, String> r3 = this.b.onPrepareHeaders();     // Catch: Throwable -> L50 Exception -> L52 Error -> L54 StackOverflowError -> L56 OutOfMemoryError -> L58 ConnectTimeoutException -> L60 SocketTimeoutException -> L62
        if (r3 != null) goto L8;
    L13:
        ResourceDownloadBaseUrlLoader r4 = this.b;     // Catch: Throwable -> L50 Exception -> L52 Error -> L54 StackOverflowError -> L56 OutOfMemoryError -> L58 ConnectTimeoutException -> L60 SocketTimeoutException -> L62
        if (r4.mIsStop == false) goto L19;
        r4.onLoadFailedCallback("-10001", "Task had been canceled.");     // Catch: Throwable -> L50 Exception -> L52 Error -> L54 StackOverflowError -> L56 OutOfMemoryError -> L58 ConnectTimeoutException -> L60 SocketTimeoutException -> L62
        r2.disconnect();
        return;
    L19:
        r2.setConnectTimeout(r4.getConnectTimeout());     // Catch: Throwable -> L50 Exception -> L52 Error -> L54 StackOverflowError -> L56 OutOfMemoryError -> L58 ConnectTimeoutException -> L60 SocketTimeoutException -> L62
        r2.connect();     // Catch: Throwable -> L50 Exception -> L52 Error -> L54 StackOverflowError -> L56 OutOfMemoryError -> L58 ConnectTimeoutException -> L60 SocketTimeoutException -> L62
        int r5 = r2.getResponseCode();     // Catch: Throwable -> L50 Exception -> L52 Error -> L54 StackOverflowError -> L56 OutOfMemoryError -> L58 ConnectTimeoutException -> L60 SocketTimeoutException -> L62
        if (r5 != 200) goto L22;
        ResourceDownloadBaseUrlLoader r8 = this.b;     // Catch: Throwable -> L50 Exception -> L52 Error -> L54 StackOverflowError -> L56 OutOfMemoryError -> L58 ConnectTimeoutException -> L60 SocketTimeoutException -> L62
        if (r8.mIsStop == false) goto L42;
        r8.onLoadFailedCallback("-10001", "Task had been canceled.");     // Catch: Throwable -> L50 Exception -> L52 Error -> L54 StackOverflowError -> L56 OutOfMemoryError -> L58 ConnectTimeoutException -> L60 SocketTimeoutException -> L62
        r2.disconnect();
        return;
    L42:
        r8.downloadSize = r2.getContentLength();     // Catch: Throwable -> L50 Exception -> L52 Error -> L54 StackOverflowError -> L56 OutOfMemoryError -> L58 ConnectTimeoutException -> L60 SocketTimeoutException -> L62
        InputStream r9 = r2.getInputStream();     // Catch: Throwable -> L50 Exception -> L52 Error -> L54 StackOverflowError -> L56 OutOfMemoryError -> L58 ConnectTimeoutException -> L60 SocketTimeoutException -> L62
        boolean r6 = this.b.saveHttpResource(r9);     // Catch: Throwable -> L50 Exception -> L52 Error -> L54 StackOverflowError -> L56 OutOfMemoryError -> L58 ConnectTimeoutException -> L60 SocketTimeoutException -> L62
        if (r9 == null) goto L45;
        r9.close();     // Catch: Throwable -> L50 Exception -> L52 Error -> L54 StackOverflowError -> L56 OutOfMemoryError -> L58 ConnectTimeoutException -> L60 SocketTimeoutException -> L62
    L45:
        this.b.downloadEndTime = System.currentTimeMillis();     // Catch: Throwable -> L50 Exception -> L52 Error -> L54 StackOverflowError -> L56 OutOfMemoryError -> L58 ConnectTimeoutException -> L60 SocketTimeoutException -> L62
        if (r6 == false) goto L48;
        this.b.onLoadFinishCallback();     // Catch: Throwable -> L50 Exception -> L52 Error -> L54 StackOverflowError -> L56 OutOfMemoryError -> L58 ConnectTimeoutException -> L60 SocketTimeoutException -> L62
    L90:
        r2.disconnect();
        return;
    L48:
        this.b.onLoadFailedCallback("-10000", "Save fail!");     // Catch: Throwable -> L50 Exception -> L52 Error -> L54 StackOverflowError -> L56 OutOfMemoryError -> L58 ConnectTimeoutException -> L60 SocketTimeoutException -> L62
        goto L90
    L22:
        if (r5 != 302) goto L34;
        ResourceDownloadBaseUrlLoader r10 = this.b;     // Catch: Throwable -> L50 Exception -> L52 Error -> L54 StackOverflowError -> L56 OutOfMemoryError -> L58 ConnectTimeoutException -> L60 SocketTimeoutException -> L62
        if (r10.mIsStop == true) goto L31;
        String r11 = r2.getHeaderField("Location");     // Catch: Throwable -> L50 Exception -> L52 Error -> L54 StackOverflowError -> L56 OutOfMemoryError -> L58 ConnectTimeoutException -> L60 SocketTimeoutException -> L62
        if (r11 != null) goto L28;
    L32:
        r2.disconnect();
        return;
    L28:
        if (r11.startsWith("http") == true) goto L30;
        r11 = r7 + r11;     // Catch: Throwable -> L50 Exception -> L52 Error -> L54 StackOverflowError -> L56 OutOfMemoryError -> L58 ConnectTimeoutException -> L60 SocketTimeoutException -> L62
    L30:
        a(r11);     // Catch: Throwable -> L50 Exception -> L52 Error -> L54 StackOverflowError -> L56 OutOfMemoryError -> L58 ConnectTimeoutException -> L60 SocketTimeoutException -> L62
        goto L32
    L31:
        r10.onLoadFailedCallback("-10001", "Task had been canceled.");     // Catch: Throwable -> L50 Exception -> L52 Error -> L54 StackOverflowError -> L56 OutOfMemoryError -> L58 ConnectTimeoutException -> L60 SocketTimeoutException -> L62
        goto L32
    L34:
        this.b.onLoadFailedCallback("-10000", r2.getResponseMessage());     // Catch: Throwable -> L50 Exception -> L52 Error -> L54 StackOverflowError -> L56 OutOfMemoryError -> L58 ConnectTimeoutException -> L60 SocketTimeoutException -> L62
        r2.disconnect();
        return;
    L8:
        if (r3.size() <= 0) goto L13;
        Iterator<String> r12 = r3.keySet().iterator();     // Catch: Throwable -> L50 Exception -> L52 Error -> L54 StackOverflowError -> L56 OutOfMemoryError -> L58 ConnectTimeoutException -> L60 SocketTimeoutException -> L62
    L11:
        if (r12.hasNext() == false) goto L13;
        String r13 = r12.next();     // Catch: Throwable -> L50 Exception -> L52 Error -> L54 StackOverflowError -> L56 OutOfMemoryError -> L58 ConnectTimeoutException -> L60 SocketTimeoutException -> L62
        r2.addRequestProperty(r13, r3.get(r13));     // Catch: Throwable -> L50 Exception -> L52 Error -> L54 StackOverflowError -> L56 OutOfMemoryError -> L58 ConnectTimeoutException -> L60 SocketTimeoutException -> L62
    L54:
        e = e;
        r1 = r2;
    L71:
        System.gc();     // Catch: Throwable -> L64
        this.b.onLoadFailedCallback("-10000", e.getMessage());     // Catch: Throwable -> L64
        if (r1 != null) goto L89;
        return;
    L89:
        r2 = r1;
    L62:
        e = e;
        r1 = r2;
    L87:
        this.b.onLoadFailedCallback("-10000", e.getMessage());     // Catch: Throwable -> L64
        if (r1 != null) goto L89;
        return;
    L52:
        e = e;
        r1 = r2;
    L67:
        this.b.onLoadFailedCallback("-10000", e.getMessage());     // Catch: Throwable -> L64
        if (r1 != null) goto L89;
        return;
    L58:
        e = e;
        r1 = r2;
    L79:
        System.gc();     // Catch: Throwable -> L64
        this.b.onLoadFailedCallback("-10000", e.getMessage());     // Catch: Throwable -> L64
        if (r1 != null) goto L89;
        return;
    L56:
        e = e;
        r1 = r2;
    L75:
        System.gc();     // Catch: Throwable -> L64
        this.b.onLoadFailedCallback("-10000", e.getMessage());     // Catch: Throwable -> L64
        if (r1 != null) goto L89;
        return;
    L60:
        e = e;
        r1 = r2;
    L83:
        this.b.onLoadFailedCallback("-10000", e.getMessage());     // Catch: Throwable -> L64
        if (r1 != null) goto L89;
        return;
    L50:
        th = th;
        r1 = r2;
    L92:
        if (r1 == null) goto L94;
        r1.disconnect();
    L94:
        throw th;
    L64:
        th = th;
    L78:
        e = e;
    L74:
        e = e;
    L70:
        e = e;
    L86:
        e = e;
    L82:
        e = e;
    L66:
        e = e;
        goto L67
    }

    @Override // com.tp.adx.sdk.common.task.InnerWorker
    public void work() {
        a(this.b.mURL);     // Catch: Exception -> L5 StackOverflowError -> L7 OutOfMemoryError -> L9
    L14:
        return;
    L5:
        e = e;
    L6:
        this.b.onLoadFailedCallback("-10000", e.getMessage());
        return;
    L9:
        e = e;
    L10:
        System.gc();
    L7:
        e = e;
        goto L10
    }
}
