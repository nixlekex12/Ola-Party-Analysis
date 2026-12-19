package com.tradplus.ads.base.network;

import com.inmobi.commons.core.configs.AdConfig;
import com.tradplus.ads.base.common.TPTaskManager;
import com.tradplus.ads.base.util.PrivacyDataInfo;
import com.tradplus.ads.common.util.LogUtil;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseHttpRequest {
    protected int connectTimeout;
    protected boolean mCanceled;
    protected OnHttpLoaderListener mListener;

    public interface OnHttpLoaderListener<T> {
        void loadCanceled();

        void loadError(int r1, String r2);

        void loadSuccess(T r1);
    }

    public BaseHttpRequest() {
        this.connectTimeout = 20000;
    }

    public static /* synthetic */ void a(BaseHttpRequest r0) {
        r0.lambda$load$0();
    }

    private /* synthetic */ void lambda$load$0() {
        requestWithUrl(generateURL());     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        String r0 = th.getMessage();
        OnHttpLoaderListener r1 = this.mListener;
        if (r1 == null) goto L11;
        r1.loadError(2, r0);
        return;
    }

    private void load(int r3) {
        Runnable r0 = new a(this);
        TPTaskManager.getInstance().runHttpOrCoreThread(r3, r0);
    }

    private void onCancelCallback() {
        OnHttpLoaderListener r0 = this.mListener;
        if (r0 == null) goto L6;
        r0.loadCanceled();
        return;
    }

    private void onErrorCallback(int r3, String r4) {
        LogUtil.ownShow("base http request error msg : " + r4);
        OnHttpLoaderListener r0 = this.mListener;
        if (r0 == null) goto L6;
        r0.loadError(r3, r4);
        return;
    }

    private void requestWithUrl(String r9) {
        HttpURLConnection r1 = null;
        HttpURLConnection r2 = (HttpURLConnection) new URL(r9).openConnection();     // Catch: Throwable -> L86 SocketTimeoutException -> L90 ConnectException -> L94 UnknownHostException -> L98 ConnectTimeoutException -> L102
    L116:
        int r3 = requestType();     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        if (r3 != 1) goto L7;
        r2.setDoInput(true);     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        r2.setDoOutput(true);     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        r2.setRequestMethod("POST");     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        r2.setUseCaches(false);     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
    L8:
        Map<String, String> r4 = addHeaders();     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        if (r4 == null) goto L17;
        if (r4.size() <= 0) goto L17;
        Iterator<String> r5 = r4.keySet().iterator();     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
    L14:
        if (r5.hasNext() == false) goto L17;
        String r6 = r5.next();     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        r2.addRequestProperty(r6, r4.get(r6));     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
    L17:
        if (this.mCanceled == false) goto L22;
        onCancelCallback();     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        if (r2 == null) goto L119;
        r2.disconnect();
        return;
    L119:
        return;
    L22:
        HashMap<String, Boolean> r7 = PrivacyDataInfo.getInstance().getPrivacyDeviceParam();     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        if (r7 != null) goto L25;
    L27:
        r2.setConnectTimeout(this.connectTimeout);     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        r2.setReadTimeout(20000);     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        r2.connect();     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        if (r3 != 1) goto L32;
        byte[] r8 = postContent();     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        if (r8 == null) goto L32;
        OutputStream r10 = r2.getOutputStream();     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        r10.write(r8);     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        r10.flush();     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        r10.close();     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
    L32:
        int r11 = r2.getResponseCode();     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        if (r11 == 200) goto L56;
        if (r11 == 302) goto L40;
        onErrorCallback(r11, "http failed!");     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        r2.disconnect();
        return;
    L40:
        if (this.mCanceled == false) goto L44;
        onCancelCallback();     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        r2.disconnect();
        return;
    L44:
        String r12 = r2.getHeaderField("Location");     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        if (r12 != null) goto L50;
        onErrorCallback(r11, "302 but Location is null");     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        r2.disconnect();
        return;
    L50:
        if (r12.startsWith("http") == true) goto L52;
        r12 = r9 + r12;     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
    L52:
        requestWithUrl(r12);     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        r2.disconnect();
        return;
    L56:
        if (this.mCanceled == false) goto L60;
        onCancelCallback();     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        r2.disconnect();
        return;
    L60:
        InputStream r13 = getGzipInputStream(r2);     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        InputStreamReader r14 = new InputStreamReader(r13);     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        BufferedReader r15 = new BufferedReader(r14);     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        StringBuilder r16 = new StringBuilder();     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
    L61:
        String r17 = r15.readLine();     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        if (r17 == null) goto L64;
        r16.append(r17);     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        goto L61
    L64:
        r15.close();     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        r14.close();     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        if (r13 == null) goto L67;
        r13.close();     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
    L67:
        Object r18 = parseResult(r16.toString());     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        if (r18 != null) goto L72;
        onErrorCallback(10, "result parse error! resultStr=" + r16.toString());     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        r2.disconnect();
        return;
    L72:
        OnHttpLoaderListener r19 = this.mListener;     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        if (r19 == null) goto L106;
        r19.loadSuccess(r18);     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
    L106:
        r2.disconnect();
        return;
    L25:
        if (r7.containsKey("ua") == false) goto L27;
        r2.setRequestProperty("User-Agent", "");     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
        goto L27
    L7:
        r2.setInstanceFollowRedirects(false);     // Catch: Throwable -> L76 SocketTimeoutException -> L78 ConnectException -> L80 UnknownHostException -> L82 ConnectTimeoutException -> L84
    L80:
        e = e;
        r1 = r2;
    L95:
        onErrorCallback(7, e.getMessage());     // Catch: Throwable -> L108
        if (r1 != null) goto L105;
        return;
    L105:
        r2 = r1;
    L78:
        e = e;
        r1 = r2;
    L91:
        onErrorCallback(7, e.getMessage());     // Catch: Throwable -> L108
        if (r1 != null) goto L105;
        return;
    L82:
        e = e;
        r1 = r2;
    L99:
        onErrorCallback(7, e.getMessage());     // Catch: Throwable -> L108
        if (r1 != null) goto L105;
        return;
    L84:
        e = e;
        r1 = r2;
    L103:
        onErrorCallback(3, e.getMessage());     // Catch: Throwable -> L108
        if (r1 != null) goto L105;
        return;
    L76:
        th = th;
        r1 = r2;
    L87:
        onErrorCallback(48, th.getMessage());     // Catch: Throwable -> L108
        if (r1 != null) goto L105;
        return;
    L108:
        th = move-exception;
        if (r1 == null) goto L111;
        r1.disconnect();
    L111:
        throw th;
    L94:
        e = e;
    L90:
        e = e;
    L98:
        e = e;
    L102:
        e = e;
    L86:
        th = th;
        goto L87
    }

    protected abstract Map<String, String> addHeaders();

    public void canceled() {
        this.mCanceled = true;
    }

    protected byte[] compress(String r4) {
        if (r4 != null) goto L4;
        return null;
    L4:
        if (r4.length() == 0) goto L17;
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        GZIPOutputStream r1 = new GZIPOutputStream(r0);     // Catch: Exception -> L9
        r1.write(r4.getBytes("utf-8"));     // Catch: Exception -> L9
        r1.close();     // Catch: Exception -> L9
    L12:
        return r0.toByteArray();
    L9:
        e = move-exception;
        e.printStackTrace();
        goto L12
    L17:
        return null;
    }

    protected abstract String generateURL();

    public InputStream getGzipInputStream(HttpURLConnection r6) {
        InputStream r0 = null;
        if (r6 != null) goto L20;
        return null;
    L20:
        r0 = r6.getInputStream();     // Catch: Exception -> L7
    L9:
        if ("gzip".equalsIgnoreCase(r6.getHeaderField("Content-Encoding")) == true) goto L22;
        return r0;
    L22:
        byte[] r1 = new byte[2];     // Catch: Exception -> L19
        BufferedInputStream r2 = new BufferedInputStream(r0);     // Catch: Exception -> L19
        r2.mark(2);     // Catch: Exception -> L19
        int r7 = r2.read(r1);     // Catch: Exception -> L19
        r2.reset();     // Catch: Exception -> L19
        int r3 = r1[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;     // Catch: Exception -> L19
        int r4 = ((r1[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r3;     // Catch: Exception -> L19
        if (r7 == (-1)) goto L18;
        if (r4 != 35615) goto L18;
        return new GZIPInputStream(r2);
    L18:
        return r2;
    L26:
        return r0;
    }

    protected abstract Object parseResult(String r1);

    protected abstract byte[] postContent();

    public void request(OnHttpLoaderListener r2) {
        request(r2, 1);
    }

    public void request(OnHttpLoaderListener r2, int r3) {
        this.mCanceled = false;
        this.mListener = r2;
        load(r3);
    }

    protected abstract int requestType();
}
