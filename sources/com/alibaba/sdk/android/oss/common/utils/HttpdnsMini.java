package com.alibaba.sdk.android.oss.common.utils;

import com.alibaba.sdk.android.oss.common.OSSLog;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.taskexecutor.hook.a;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class HttpdnsMini {
    private static HttpdnsMini instance;
    private ConcurrentMap<String, HostObject> hostManager;
    private ExecutorService pool;

    class HostObject {
        private String hostName;
        private String ip;
        private long queryTime;
        final /* synthetic */ HttpdnsMini this$0;
        private long ttl;

        HostObject(HttpdnsMini r1) {
            this.this$0 = r1;
        }

        public String getHostName() {
            return this.hostName;
        }

        public String getIp() {
            return this.ip;
        }

        public long getQueryTime() {
            return this.queryTime;
        }

        public long getTtl() {
            return this.ttl;
        }

        public boolean isExpired() {
            if ((getQueryTime() + this.ttl) >= (System.currentTimeMillis() / 1000)) goto L5;
            return true;
        L5:
            return false;
        }

        public boolean isStillAvailable() {
            if (((getQueryTime() + this.ttl) + 600) <= (System.currentTimeMillis() / 1000)) goto L5;
            return true;
        L5:
            return false;
        }

        public void setHostName(String r1) {
            this.hostName = r1;
        }

        public void setIp(String r1) {
            this.ip = r1;
        }

        public void setQueryTime(long r1) {
            this.queryTime = r1;
        }

        public void setTtl(long r1) {
            this.ttl = r1;
        }

        public String toString() {
            return "[hostName=" + getHostName() + ", ip=" + this.ip + ", ttl=" + getTtl() + ", queryTime=" + this.queryTime + "]";
        }
    }

    class QueryHostTask implements Callable<String> {
        private boolean hasRetryed;
        private String hostName;
        final /* synthetic */ HttpdnsMini this$0;

        public QueryHostTask(HttpdnsMini r1, String r2) {
            this.this$0 = r1;
            this.hostName = r2;
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ String call() throws Exception {
            return call2();
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
        public String call2() {
            String r0 = "http://203.107.1.1/181345/d?host=" + this.hostName;
            OSSLog.logDebug("[httpdnsmini] - buildUrl: " + r0);
            InputStream r1 = null;
            HttpURLConnection r2 = (HttpURLConnection) new URL(r0).openConnection();     // Catch: Throwable -> L34 Exception -> L36
            r2.setConnectTimeout(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);     // Catch: Throwable -> L34 Exception -> L36
            r2.setReadTimeout(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);     // Catch: Throwable -> L34 Exception -> L36
            if (r2.getResponseCode() == 200) goto L6;
            OSSLog.logError("[httpdnsmini] - responseCodeNot 200, but: " + r2.getResponseCode());     // Catch: Throwable -> L34 Exception -> L36
            InputStream r3 = null;
        L27:
            if (r3 == null) goto L47;
            r3.close();     // Catch: IOException -> L44
        L61:
        L47:
            if (this.hasRetryed == true) goto L50;
            this.hasRetryed = true;
            return call2();
        L50:
            return null;
        L6:
            r3 = r2.getInputStream();     // Catch: Throwable -> L34 Exception -> L36
            BufferedReader r4 = new BufferedReader(new InputStreamReader(r3, "UTF-8"));     // Catch: Throwable -> L30 Exception -> L32
            StringBuilder r5 = new StringBuilder();     // Catch: Throwable -> L30 Exception -> L32
        L8:
            String r6 = r4.readLine();     // Catch: Throwable -> L30 Exception -> L32
            if (r6 == null) goto L11;
            r5.append(r6);     // Catch: Throwable -> L30 Exception -> L32
            goto L8
        L11:
            JSONObject r7 = new JSONObject(r5.toString());     // Catch: Throwable -> L30 Exception -> L32
            String r8 = r7.getString("host");     // Catch: Throwable -> L30 Exception -> L32
            long r9 = r7.getLong(RemoteMessageConst.TTL);     // Catch: Throwable -> L30 Exception -> L32
            JSONArray r10 = r7.getJSONArray("ips");     // Catch: Throwable -> L30 Exception -> L32
            OSSLog.logDebug("[httpdnsmini] - ips:" + r10.toString());     // Catch: Throwable -> L30 Exception -> L32
            if (r8 == null) goto L27;
            if (r10.length() <= 0) goto L27;
            if (r9 != 0) goto L18;
            r9 = 30;
        L18:
            HostObject r11 = new HostObject(this.this$0);     // Catch: Throwable -> L30 Exception -> L32
            String r12 = r10.getString(0);     // Catch: Throwable -> L30 Exception -> L32
            r11.setHostName(r8);     // Catch: Throwable -> L30 Exception -> L32
            r11.setTtl(r9);     // Catch: Throwable -> L30 Exception -> L32
            r11.setIp(r12);     // Catch: Throwable -> L30 Exception -> L32
            r11.setQueryTime(System.currentTimeMillis() / 1000);     // Catch: Throwable -> L30 Exception -> L32
            OSSLog.logDebug("[httpdnsmini] - resolve result:" + r11.toString());     // Catch: Throwable -> L30 Exception -> L32
            if (HttpdnsMini.access$000(this.this$0).size() >= 100) goto L21;
            HttpdnsMini.access$000(this.this$0).put(this.hostName, r11);     // Catch: Throwable -> L30 Exception -> L32
        L21:
            if (r3 != null) goto L59;
        L26:
            return r12;
        L59:
            r3.close();     // Catch: IOException -> L24
        L24:
            e = move-exception;
            e.printStackTrace();
        L32:
            e = move-exception;
            InputStream r13 = r3;
            e = e;
        L64:
        L51:
            th = th;
            r1 = r13;
        L53:
            if (r1 != null) goto L66;
        L58:
            throw th;
        L66:
            r1.close();     // Catch: IOException -> L56
        L56:
            e = move-exception;
            e.printStackTrace();
            goto L58
        L39:
            if (OSSLog.isEnableLog() == false) goto L41;
            e.printStackTrace();     // Catch: Throwable -> L51
            OSSLog.logThrowable2Local(e);     // Catch: Throwable -> L51
        L41:
            if (r13 == null) goto L47;
            r13.close();     // Catch: IOException -> L44
        L30:
            th = move-exception;
            r1 = r3;
            th = th;
        L44:
            e = move-exception;
            e.printStackTrace();
        L36:
            e = e;
            r13 = null;
        L34:
            th = th;
            goto L53
        }
    }

    private HttpdnsMini() {
        this.hostManager = new ConcurrentHashMap();
        this.pool = a.d(5, "\u200bcom.alibaba.sdk.android.oss.common.utils.HttpdnsMini", "com.alibaba.sdk.android.oss.common.utils.HttpdnsMini#<init>");
    }

    static /* synthetic */ ConcurrentMap access$000(HttpdnsMini r0) {
        return r0.hostManager;
    }

    public static HttpdnsMini getInstance() {
        if (instance != null) goto L15;
        monitor-enter(HttpdnsMini.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (instance != null) goto L9;
        instance = new HttpdnsMini();     // Catch: Throwable -> L11
    L9:
        monitor-exit(HttpdnsMini.class);     // Catch: Throwable -> L11
    L15:
        return instance;
    }

    public String getIpByHostAsync(String r4) {
        HostObject r0 = this.hostManager.get(r4);
        if (r0 != null) goto L5;
    L6:
        OSSLog.logDebug("[httpdnsmini] - refresh host: " + r4);
        this.pool.submit(new QueryHostTask(this, r4));
    L8:
        if (r0 != null) goto L10;
        return null;
    L10:
        if (r0.isStillAvailable() == true) goto L12;
        return null;
    L12:
        return r0.getIp();
    L5:
        if (r0.isExpired() == false) goto L8;
        goto L6
    }
}
