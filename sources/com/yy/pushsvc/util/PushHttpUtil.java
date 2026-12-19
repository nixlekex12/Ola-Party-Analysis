package com.yy.pushsvc.util;

import android.content.Context;
import android.util.Log;
import com.huawei.hms.android.HwBuildEx;
import com.yy.hiidostatis.defs.e;
import com.yy.pushsvc.YYPush;
import com.yy.pushsvc.report.PushReporter;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import org.chromium.net.g;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public final class PushHttpUtil {
    private static volatile g mCronetEngine;

    public static class PushHttpResp {
        private boolean isTimeout;
        public String reason;
        public String result;
        public int statusCode;

        public PushHttpResp() {
            this.statusCode = -1;
        }

        public String getReason() {
            return this.reason;
        }

        public String getResult() {
            return this.result;
        }

        public int getStatusCode() {
            return this.statusCode;
        }

        public boolean isSucceed() {
            if (this.statusCode != 200) goto L5;
            return true;
        L5:
            return false;
        }

        public boolean isTimeout() {
            return this.isTimeout;
        }

        public void setReason(String r1) {
            this.reason = r1;
        }

        public void setResult(String r1) {
            this.result = r1;
        }

        public void setStatusCode(int r1) {
            this.statusCode = r1;
        }

        public void setTimeout(boolean r1) {
            this.isTimeout = r1;
        }

        public String toString() {
            return "PushHttpResp{statusCode=" + this.statusCode + ", reason='" + this.reason + "', isTimeout=" + this.isTimeout + ", result='" + this.result + "'}";
        }
    }

    private PushHttpUtil() {
    }

    public static /* synthetic */ boolean a(String r0, SSLSession r1) {
        return lambda$trustAllHosts$0(r0, r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r3v9 */
    public static PushHttpResp get(String r10, boolean r11) {
        String r0 = "call http get end, url: %s, result: %s";
        PushLog.inst().i("PushHttpUtil", String.format("call http get begin, url: %s", new Object[]{r10}));
        PushHttpResp r1 = new PushHttpResp();
        ?? r3 = 0;
        InputStream r4 = null;
        r4 = null;
        r4 = null;
        HttpsURLConnection r5 = null;
        HttpsURLConnection r6 = null;
        r3 = 0;
        HttpsURLConnection r7 = (HttpsURLConnection) new URL(r10).openConnection();     // Catch: Throwable -> L20 Exception -> L22 SocketTimeoutException -> L35
        if (r11 == true) goto L70;
    L6:
        r7.setRequestMethod("GET");     // Catch: Throwable -> L14 Exception -> L16 SocketTimeoutException -> L18
        r7.setConnectTimeout(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);     // Catch: Throwable -> L14 Exception -> L16 SocketTimeoutException -> L18
        r7.setReadTimeout(30000);     // Catch: Throwable -> L14 Exception -> L16 SocketTimeoutException -> L18
        r7.setUseCaches(false);     // Catch: Throwable -> L14 Exception -> L16 SocketTimeoutException -> L18
        r7.setRequestProperty("Content-type", "application/json");     // Catch: Throwable -> L14 Exception -> L16 SocketTimeoutException -> L18
        r7.setRequestProperty("User-Agent", "HttpUrlConnection/Android");     // Catch: Throwable -> L14 Exception -> L16 SocketTimeoutException -> L18
        r7.connect();     // Catch: Throwable -> L14 Exception -> L16 SocketTimeoutException -> L18
        r1.statusCode = r7.getResponseCode();     // Catch: Throwable -> L14 Exception -> L16 SocketTimeoutException -> L18
        r1.reason = r7.getResponseMessage();     // Catch: Throwable -> L14 Exception -> L16 SocketTimeoutException -> L18
        if (r1.isSucceed() == false) goto L68;
        r4 = r7.getInputStream();     // Catch: Throwable -> L14 Exception -> L16 SocketTimeoutException -> L18
        r1.result = StringUtil.inStream2String(r4);     // Catch: Throwable -> L14 Exception -> L16 SocketTimeoutException -> L18
        r4.close();     // Catch: Throwable -> L14 Exception -> L16 SocketTimeoutException -> L18
    L18:
        e = e;
        InputStream r8 = r4;
        r5 = r7;
    L37:
        r1.reason = Log.getStackTraceString(e);     // Catch: Throwable -> L48
        r1.setTimeout(true);     // Catch: Throwable -> L48
        if (r5 != null) goto L66;
    L42:
        if (r8 == null) goto L46;
        r8.close();     // Catch: Exception -> L40
    L40:
        e = move-exception;
        e.printStackTrace();
    L46:
        PushLog r12 = PushLog.inst();
        Object[] r9 = {r10, r1};
        r0 = String.format("call http get end, url: %s, result: %s", r9);
        r3 = r9;
    L59:
    L34:
        r12.i("PushHttpUtil", r0);
        PushReporter.getInstance().statHttpRequest(YYPush.getInstance().getContext(), r10);
        return r1;
    L66:
        r5.disconnect();     // Catch: Exception -> L40
    L16:
        e = e;
        r8 = r4;
        r6 = r7;
    L24:
        r1.reason = Log.getStackTraceString(e);     // Catch: Throwable -> L48
        if (r6 != null) goto L62;
    L29:
        if (r8 == null) goto L33;
        r8.close();     // Catch: Exception -> L27
    L27:
        e = move-exception;
        e.printStackTrace();
    L33:
        r12 = PushLog.inst();
        Object[] r13 = {r10, r1};
        r0 = String.format("call http get end, url: %s, result: %s", r13);
        r3 = r13;
        goto L59
    L62:
        r6.disconnect();     // Catch: Exception -> L27
    L14:
        th = th;
        r8 = r4;
        r3 = r7;
    L49:
        if (r3 != 0) goto L64;
    L53:
        if (r8 == null) goto L57;
        r8.close();     // Catch: Exception -> L51
    L51:
        e = move-exception;
        e.printStackTrace();
    L57:
        PushLog.inst().i("PushHttpUtil", String.format(r0, new Object[]{r10, r1}));
        PushReporter.getInstance().statHttpRequest(YYPush.getInstance().getContext(), r10);
        throw th;
    L64:
        r3.disconnect();     // Catch: Exception -> L51
    L68:
        r7.disconnect();     // Catch: Exception -> L11
    L13:
        r12 = PushLog.inst();
        r0 = String.format("call http get end, url: %s, result: %s", new Object[]{r10, r1});
    L11:
        e = move-exception;
        e.printStackTrace();
        goto L13
    L70:
        trustAllHosts(r7);     // Catch: Throwable -> L14 Exception -> L16 SocketTimeoutException -> L18
        goto L6
    L48:
        th = th;
    L35:
        e = e;
        r8 = null;
    L22:
        e = e;
        r8 = null;
    L20:
        th = th;
        r8 = null;
        goto L49
    }

    private static g getCronetEngine(Context r7, String r8) {
        if (mCronetEngine != null) goto L18;
        monitor-enter(PushHttpUtil.class);
    L14:
        th = move-exception;
        throw th;
    L7:
        if (mCronetEngine == null) goto L19;
    L12:
        monitor-exit(PushHttpUtil.class);     // Catch: Throwable -> L14
        goto L18
    L19:
        String r9 = new URL(r8).getHost();     // Catch: Throwable -> L10
        g.a r1 = new g.a(r7);     // Catch: Throwable -> L10
        r1.o(1, 102400).n(true).q(true).l(r9, 80, 80);     // Catch: Throwable -> L10
        r1.s(new JSONObject().put("QUIC", new JSONObject().put("connection_options", "PACE,IW10,FOO,DEADBEEF").put("host_whitelist", e.a(",", new CharSequence[]{r9})).put("max_server_configs_stored_in_properties", 2).put("delay_tcp_race", true).put("max_number_of_lossy_connections", 10).put("packet_loss_threshold", 0.5d).put("idle_connection_timeout_seconds", 300).put("close_sessions_on_ip_change", false).put("migrate_sessions_on_network_change", false).put("migrate_sessions_early", false).put("race_cert_verification", true)).toString());     // Catch: Throwable -> L10
        mCronetEngine = r1.m();     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        PushLog.inst().e("PushHttpUtil", "build cronet engine fail", th);     // Catch: Throwable -> L14
        mCronetEngine = null;     // Catch: Throwable -> L14
    L18:
        return mCronetEngine;
    }

    private static /* synthetic */ boolean lambda$trustAllHosts$0(String r0, SSLSession r1) {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10, types: [com.yy.pushsvc.util.PushLog] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v25, types: [com.yy.pushsvc.util.PushLog] */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r11v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v29, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.io.InputStream] */
    public static PushHttpResp post(String r9, String r10, boolean r11) {
        PushLog.inst().i("PushHttpUtil", String.format("call http post begin, url: %s, param: %s", new Object[]{r9, r10}));
        PushHttpResp r1 = new PushHttpResp();
        HttpsURLConnection r3 = null;
        InputStream r4 = null;
        r4 = null;
        r4 = null;
        r3 = null;
        r3 = null;
        r3 = null;
        HttpsURLConnection r7 = (HttpsURLConnection) new URL(r9).openConnection();     // Catch: Throwable -> L20 Exception -> L22 SocketTimeoutException -> L35
        if (r11 != 0) goto L71;
    L6:
        r7.setRequestMethod("POST");     // Catch: Throwable -> L14 Exception -> L16 SocketTimeoutException -> L18
        r7.setConnectTimeout(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);     // Catch: Throwable -> L14 Exception -> L16 SocketTimeoutException -> L18
        r7.setReadTimeout(30000);     // Catch: Throwable -> L14 Exception -> L16 SocketTimeoutException -> L18
        r7.setDoOutput(true);     // Catch: Throwable -> L14 Exception -> L16 SocketTimeoutException -> L18
        r7.setUseCaches(false);     // Catch: Throwable -> L14 Exception -> L16 SocketTimeoutException -> L18
        r7.setRequestProperty("Content-type", "application/x-www-form-urlencoded");     // Catch: Throwable -> L14 Exception -> L16 SocketTimeoutException -> L18
        r7.setRequestProperty("User-Agent", "HttpUrlConnection/Android");     // Catch: Throwable -> L14 Exception -> L16 SocketTimeoutException -> L18
        r7.connect();     // Catch: Throwable -> L14 Exception -> L16 SocketTimeoutException -> L18
        OutputStream r12 = r7.getOutputStream();     // Catch: Throwable -> L14 Exception -> L16 SocketTimeoutException -> L18
        r12.write(r10.getBytes(StandardCharsets.UTF_8));     // Catch: Throwable -> L14 Exception -> L16 SocketTimeoutException -> L18
        r12.flush();     // Catch: Throwable -> L14 Exception -> L16 SocketTimeoutException -> L18
        r12.close();     // Catch: Throwable -> L14 Exception -> L16 SocketTimeoutException -> L18
        r1.statusCode = r7.getResponseCode();     // Catch: Throwable -> L14 Exception -> L16 SocketTimeoutException -> L18
        r1.reason = r7.getResponseMessage();     // Catch: Throwable -> L14 Exception -> L16 SocketTimeoutException -> L18
        if (r1.isSucceed() == false) goto L63;
        r4 = r7.getInputStream();     // Catch: Throwable -> L14 Exception -> L16 SocketTimeoutException -> L18
        r1.result = StringUtil.inStream2String(r4);     // Catch: Throwable -> L14 Exception -> L16 SocketTimeoutException -> L18
        r4.close();     // Catch: Throwable -> L14 Exception -> L16 SocketTimeoutException -> L18
    L18:
        e = e;
        InputStream r13 = r4;
        r3 = r7;
    L37:
        r1.setTimeout(true);     // Catch: Throwable -> L48
        r1.reason = Log.getStackTraceString(e);     // Catch: Throwable -> L48
        if (r3 != null) goto L65;
    L42:
        if (r13 == null) goto L46;
        r13.close();     // Catch: Exception -> L40
    L40:
        e = move-exception;
        e.printStackTrace();
    L46:
        ?? r14 = PushLog.inst();
        r11 = String.format("call http post end, url: %s, result: %s", new Object[]{r9, r1});
    L67:
    L34:
        r14.i("PushHttpUtil", r11);
        PushReporter.getInstance().statHttpRequest(YYPush.getInstance().getContext(), r9);
        return r1;
    L65:
        r3.disconnect();     // Catch: Exception -> L40
    L16:
        e = e;
        InputStream r15 = r4;
        r3 = r7;
    L24:
        r1.reason = Log.getStackTraceString(e);     // Catch: Throwable -> L48
        if (r3 != null) goto L59;
    L29:
        if (r15 == null) goto L33;
        r15.close();     // Catch: Exception -> L27
    L27:
        e = move-exception;
        e.printStackTrace();
    L33:
        r14 = PushLog.inst();
        r11 = String.format("call http post end, url: %s, result: %s", new Object[]{r9, r1});
        goto L67
    L59:
        r3.disconnect();     // Catch: Exception -> L27
    L14:
        th = th;
        r11 = r4;
        r3 = r7;
    L49:
        if (r3 != null) goto L61;
    L53:
        if (r11 == 0) goto L57;
        r11.close();     // Catch: Exception -> L51
    L51:
        e = move-exception;
        e.printStackTrace();
    L57:
        PushLog.inst().i("PushHttpUtil", String.format("call http post end, url: %s, result: %s", new Object[]{r9, r1}));
        PushReporter.getInstance().statHttpRequest(YYPush.getInstance().getContext(), r9);
        throw th;
    L61:
        r3.disconnect();     // Catch: Exception -> L51
    L63:
        r7.disconnect();     // Catch: Exception -> L11
    L13:
        r14 = PushLog.inst();
        r11 = String.format("call http post end, url: %s, result: %s", new Object[]{r9, r1});
    L11:
        e = move-exception;
        e.printStackTrace();
        goto L13
    L71:
        trustAllHosts(r7);     // Catch: Throwable -> L14 Exception -> L16 SocketTimeoutException -> L18
        goto L6
    L48:
        th = th;
    L35:
        e = e;
        r13 = null;
    L22:
        e = e;
        r15 = null;
    L20:
        th = th;
        r11 = 0;
        goto L49
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v8 */
    public static PushHttpResp quic(Context r10, String r11, boolean r12) {
        String r0 = "call quic end, url: %s, result: %s";
        PushLog.inst().i("PushHttpUtil", String.format("call quic begin, url: %s", new Object[]{r11}));
        PushHttpResp r1 = new PushHttpResp();
        ?? r3 = 0;
        InputStream r4 = null;
        r4 = null;
        r4 = null;
        r4 = null;
        r4 = null;
        r4 = null;
        g r7 = getCronetEngine(r10, r11);     // Catch: Throwable -> L26 SocketTimeoutException -> L38
        if (r7 != null) goto L6;
        r1 = get(r11, r12);     // Catch: Throwable -> L26 SocketTimeoutException -> L38
        org.chromium.net.urlconnection.e r13 = null;
    L12:
        if (r4 != null) goto L64;
    L16:
        if (r13 == null) goto L20;
        r13.disconnect();     // Catch: Exception -> L14
    L14:
        e = move-exception;
        e.printStackTrace();
    L20:
        PushLog r14 = PushLog.inst();
        r0 = String.format("call quic end, url: %s, result: %s", new Object[]{r11, r1});
    L21:
        r14.i("PushHttpUtil", r0);
        PushReporter.getInstance().statHttpRequest(r10, r11);
        return r1;
    L64:
        r4.close();     // Catch: Exception -> L14
        goto L16
    L6:
        r13 = new org.chromium.net.urlconnection.e(new URL(r11), r7);     // Catch: Throwable -> L26 SocketTimeoutException -> L38
        r13.setConnectTimeout(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);     // Catch: Throwable -> L22 SocketTimeoutException -> L24
        r13.setRequestProperty("Content-Type", "application/json");     // Catch: Throwable -> L22 SocketTimeoutException -> L24
        r13.addRequestProperty("Connection", "Keep-Alive");     // Catch: Throwable -> L22 SocketTimeoutException -> L24
        r13.setRequestProperty("User-Agent", "HttpUrlConnection/Android");     // Catch: Throwable -> L22 SocketTimeoutException -> L24
        r13.connect();     // Catch: Throwable -> L22 SocketTimeoutException -> L24
        int r8 = r13.getResponseCode();     // Catch: Throwable -> L22 SocketTimeoutException -> L24
        r1.setStatusCode(r8);     // Catch: Throwable -> L22 SocketTimeoutException -> L24
        if (r8 != 200) goto L11;
        r4 = r13.getInputStream();     // Catch: Throwable -> L22 SocketTimeoutException -> L24
        r1.setResult(StringUtil.inStream2String(r4));     // Catch: Throwable -> L22 SocketTimeoutException -> L24
    L73:
    L11:
        r1.setReason(r13.getResponseMessage());     // Catch: Throwable -> L22 SocketTimeoutException -> L24
    L24:
        e = move-exception;
        org.chromium.net.urlconnection.e r9 = r13;
        e = e;
    L40:
        r1.setTimeout(true);     // Catch: Throwable -> L51
        r1.setReason(Log.getStackTraceString(e));     // Catch: Throwable -> L51
        if (r4 != null) goto L62;
    L45:
        if (r9 == null) goto L49;
        r9.disconnect();     // Catch: Exception -> L43
    L43:
        e = move-exception;
        e.printStackTrace();
    L49:
        r14 = PushLog.inst();
        Object[] r5 = {r11, r1};
        r0 = String.format("call quic end, url: %s, result: %s", r5);
        r3 = r5;
    L66:
        goto L21
    L62:
        r4.close();     // Catch: Exception -> L43
    L22:
        th = move-exception;
        r9 = r13;
        th = th;
    L28:
        r1.setReason(Log.getStackTraceString(th));     // Catch: Throwable -> L51
        if (r4 != null) goto L69;
    L33:
        if (r9 == null) goto L37;
        r9.disconnect();     // Catch: Exception -> L31
    L31:
        e = move-exception;
        e.printStackTrace();
    L37:
        r14 = PushLog.inst();
        Object[] r6 = {r11, r1};
        r0 = String.format("call quic end, url: %s, result: %s", r6);
        r3 = r6;
        goto L66
    L69:
        r4.close();     // Catch: Exception -> L31
    L51:
        th = move-exception;
        if (r3 != 0) goto L71;
    L56:
        if (r9 == null) goto L60;
        r9.disconnect();     // Catch: Exception -> L54
    L54:
        e = move-exception;
        e.printStackTrace();
    L60:
        PushLog.inst().i("PushHttpUtil", String.format(r0, new Object[]{r11, r1}));
        PushReporter.getInstance().statHttpRequest(r10, r11);
        throw th;
    L71:
        r3.close();     // Catch: Exception -> L54
    L38:
        e = e;
        r9 = null;
    L26:
        th = th;
        r9 = null;
        goto L28
    }

    private static void trustAllHosts(HttpsURLConnection r5) {
        PushLog.inst().log("PushHttpUtil.trustAllHosts");     // Catch: Exception -> L4
        SSLContext r0 = SSLContext.getInstance("TLS");     // Catch: Exception -> L4
        r0.init(null, new TrustManager[]{new AnonymousClass1()}, new SecureRandom());     // Catch: Exception -> L4
        r5.setSSLSocketFactory(r0.getSocketFactory());     // Catch: Exception -> L4
        r5.setHostnameVerifier(new b());     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }
}
