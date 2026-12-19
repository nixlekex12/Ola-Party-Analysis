package com.jobase;

import android.content.Context;
import android.util.Log;
import com.huawei.hms.android.HwBuildEx;
import com.yy.base.taskexecutor.hook.f;
import com.yy.base.taskexecutor.hook.g;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HttpsURLConnection;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public class JobaseNative {
    private static ExecutorService cachedThreadPool;

    private static class DefaultThreadFactory implements ThreadFactory {
        private static final AtomicInteger POOLNUMBER = null;
        private final ThreadGroup group;
        private final String namePrefix;
        private final AtomicInteger threadNumber;
        private final int threadPriority;

        static {
            POOLNUMBER = new AtomicInteger(1);
        }

        DefaultThreadFactory(int r3, String r4) {
            this.threadNumber = new AtomicInteger(1);
            this.threadPriority = r3;
            this.group = Thread.currentThread().getThreadGroup();
            this.namePrefix = r4 + POOLNUMBER.getAndIncrement() + "-thread-";
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r10) {
            f r8 = new f(this.group, r10, this.namePrefix + this.threadNumber.getAndIncrement(), 0, "\u200bcom.jobase.JobaseNative$DefaultThreadFactory", "com.jobase.JobaseNative$DefaultThreadFactory#newThread");
            if (r8.isDaemon() == false) goto L5;
            r8.setDaemon(false);
        L5:
            r8.setPriority(this.threadPriority);
            return r8;
        }
    }

    private static class InnerHttpResponse {
        public int code;
        public byte[] content;

        public InnerHttpResponse() {
        }
    }

    public JobaseNative() {
    }

    static /* synthetic */ void access$000(int r0, String r1, String r2, Map r3, String r4, InnerHttpResponse r5) {
        openTlsHttpsConnection(r0, r1, r2, r3, r4, r5);
    }

    static /* synthetic */ void access$100(int r0, String r1, String r2, Map r3, String r4, InnerHttpResponse r5) {
        openHttpConnection(r0, r1, r2, r3, r4, r5);
    }

    static /* synthetic */ void access$200(String r0, int r1, byte[] r2) {
        httpCallback(r0, r1, r2);
    }

    public static void executeHttp(Context r7, final int r8, final String r9, final String r10, final Map<String, String> r11, final String r12) {
        getCachedThreadPool().execute(new AnonymousClass1(r10, r8, r9, r11, r12));
    }

    private static byte[] getByteArrFromInputStream(InputStream r4) throws IOException {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        byte[] r1 = new byte[Segment.SHARE_MINIMUM];
    L3:
        int r2 = r4.read(r1);
        if (r2 == (-1)) goto L6;
        r0.write(r1, 0, r2);
        goto L3
    L6:
        byte[] r3 = r0.toByteArray();
        r4.close();
        r0.close();
        return r3;
    }

    private static ExecutorService getCachedThreadPool() {
        if (cachedThreadPool != null) goto L6;
        DefaultThreadFactory r8 = new DefaultThreadFactory(5, "jobase-pool-d-");
        cachedThreadPool = new g(5, 5, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), r8, "\u200bcom.jobase.JobaseNative", "com.jobase.JobaseNative#getCachedThreadPool");
    L6:
        return cachedThreadPool;
    }

    private static native void httpCallback(String r0, int r1, byte[] r2);

    private static void openHttpConnection(int r1, String r2, String r3, Map<String, String> r4, String r5, InnerHttpResponse r6) {
        HttpURLConnection r7 = null;
        HttpURLConnection r8 = (HttpURLConnection) new URL(r3).openConnection();     // Catch: Throwable -> L22
        if (r1 != 0) goto L10;
        String r9 = "GET";
    L7:
        r8.setRequestMethod(r9);     // Catch: Throwable -> L8
        r8.setReadTimeout(6000);     // Catch: Throwable -> L8
        r8.setConnectTimeout(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);     // Catch: Throwable -> L8
        r8.setDoOutput(true);     // Catch: Throwable -> L8
        Iterator<Map.Entry<String, String>> r10 = r4.entrySet().iterator();     // Catch: Throwable -> L8
    L14:
        if (r10.hasNext() == false) goto L16;
        Map.Entry<String, String> r11 = r10.next();     // Catch: Throwable -> L8
        r8.setRequestProperty(r11.getKey(), r11.getValue());     // Catch: Throwable -> L8
        goto L14
    L16:
        OutputStream r12 = r8.getOutputStream();     // Catch: Throwable -> L8
        r12.write(r5.getBytes());     // Catch: Throwable -> L8
        r12.flush();     // Catch: Throwable -> L8
        r12.close();     // Catch: Throwable -> L8
        r6.code = r8.getResponseCode();     // Catch: Throwable -> L8
        r6.content = getByteArrFromInputStream(r8.getInputStream());     // Catch: Throwable -> L8
        Log.i("JobaseNative", "openHttpConnection code: " + r6.code + " response: " + new String(r6.content));     // Catch: Throwable -> L8
        r8.disconnect();
        return;
    L10:
        if (1 != r1) goto L18;
        r9 = "POST";
        goto L7
    L18:
        Log.i("JobaseNative", "executeHttp method " + r1 + " not supported");     // Catch: Throwable -> L8
        if (r8 == null) goto L40;
        r8.disconnect();
        return;
    L40:
        return;
    L8:
        th = th;
        r7 = r8;
    L34:
        String r13 = th.getMessage();     // Catch: Throwable -> L30
        if (r13 != null) goto L26;
        r13 = "Unknown HTTP exception";
    L26:
        r6.code = -1000;     // Catch: Throwable -> L30
        r6.content = r13.getBytes();     // Catch: Throwable -> L30
        if (r7 == null) goto L42;
        r7.disconnect();
        return;
    L42:
        return;
    L30:
        th = move-exception;
        if (r7 == null) goto L33;
        r7.disconnect();
    L33:
        throw th;
    L22:
        th = th;
        goto L34
    }

    private static void openTlsHttpsConnection(int r3, String r4, String r5, Map<String, String> r6, String r7, InnerHttpResponse r8) {
        HttpsURLConnection r9 = null;
        final HttpsURLConnection r10 = (HttpsURLConnection) new URL(r5).openConnection();     // Catch: Throwable -> L25
        if (r3 != 0) goto L10;
        String r11 = "GET";
    L7:
        r10.setRequestMethod(r11);     // Catch: Throwable -> L8
        r10.setReadTimeout(6000);     // Catch: Throwable -> L8
        r10.setConnectTimeout(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);     // Catch: Throwable -> L8
        r10.setDoOutput(true);     // Catch: Throwable -> L8
        String r12 = "";
        Iterator<Map.Entry<String, String>> r13 = r6.entrySet().iterator();     // Catch: Throwable -> L8
    L15:
        if (r13.hasNext() == false) goto L19;
        Map.Entry<String, String> r0 = r13.next();     // Catch: Throwable -> L8
        String r2 = r0.getKey();     // Catch: Throwable -> L8
        String r1 = r0.getValue();     // Catch: Throwable -> L8
        r10.setRequestProperty(r2, r1);     // Catch: Throwable -> L8
        if (r2.equals("Host") == false) goto L15;
        r12 = r1;
        goto L15
    L19:
        TlsSniSocketFactory.HostnameVerifierEx r14 = new AnonymousClass2(r10);     // Catch: Throwable -> L8
        r10.setRequestProperty("Host", r12);     // Catch: Throwable -> L8
        r10.setSSLSocketFactory(new TlsOnlySocketFactory(r14));     // Catch: Throwable -> L8
        r10.setRequestProperty("Connection", "Close");     // Catch: Throwable -> L8
        r10.setHostnameVerifier(r14);     // Catch: Throwable -> L8
        r10.setDoInput(true);     // Catch: Throwable -> L8
        OutputStream r15 = r10.getOutputStream();     // Catch: Throwable -> L8
        r15.write(r7.getBytes("UTF-8"));     // Catch: Throwable -> L8
        r15.flush();     // Catch: Throwable -> L8
        r15.close();     // Catch: Throwable -> L8
        r8.code = r10.getResponseCode();     // Catch: Throwable -> L8
        r8.content = getByteArrFromInputStream(r10.getInputStream());     // Catch: Throwable -> L8
        r10.disconnect();
        return;
    L10:
        if (1 != r3) goto L21;
        r11 = "POST";
        goto L7
    L21:
        Log.i("JobaseNative", "executeHttp method " + r3 + " not supported");     // Catch: Throwable -> L8
        if (r10 == null) goto L47;
        r10.disconnect();
        return;
    L47:
        return;
    L8:
        th = th;
        r9 = r10;
    L38:
        String r16 = th.getMessage();     // Catch: Throwable -> L33
        if (r16 != null) goto L29;
        r16 = "Unknown HTTP exception";
    L29:
        r8.code = -1000;     // Catch: Throwable -> L33
        r8.content = r16.getBytes();     // Catch: Throwable -> L33
        if (r9 == null) goto L49;
        r9.disconnect();
        return;
    L49:
        return;
    L33:
        th = move-exception;
        if (r9 == null) goto L36;
        r9.disconnect();
    L36:
        throw th;
    L25:
        th = th;
        goto L38
    }
}
