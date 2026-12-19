package com.facebook.ads.internal.dynamicloading;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import com.facebook.ads.AudienceNetworkAds;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.taskexecutor.hook.f;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class DexLoadErrorReporter {
    private static final AtomicBoolean a = null;

    class a extends Thread {
        final /* synthetic */ Context a;
        final /* synthetic */ String b;

        a(Context r1, String r2) {
            this.a = r1;
            this.b = r2;
            super("\u200bcom.facebook.ads.internal.dynamicloading.DexLoadErrorReporter$1");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            HttpURLConnection r9 = (HttpURLConnection) new URL("https://www.facebook.com/adnw_logging/").openConnection();     // Catch: Throwable -> L30
            r9.setRequestMethod("POST");     // Catch: Throwable -> L26
            r9.setRequestProperty("Content-Type", "application/x-www-form-urlencoded;charset=UTF-8");     // Catch: Throwable -> L26
            r9.setRequestProperty("Accept", "application/json");     // Catch: Throwable -> L26
            r9.setRequestProperty("Accept-Charset", "UTF-8");     // Catch: Throwable -> L26
            r9.setRequestProperty("user-agent", "[FBAN/AudienceNetworkForAndroid;FBSN/Android]");     // Catch: Throwable -> L26
            r9.setDoOutput(true);     // Catch: Throwable -> L26
            r9.setDoInput(true);     // Catch: Throwable -> L26
            r9.connect();     // Catch: Throwable -> L26
            String r10 = UUID.randomUUID().toString();     // Catch: Throwable -> L26
            JSONObject r11 = new JSONObject();     // Catch: Throwable -> L26
            r11.put("attempt", "0");     // Catch: Throwable -> L26
            DexLoadErrorReporter.a(this.a, r11, r10);     // Catch: Throwable -> L26
            JSONObject r12 = new JSONObject();     // Catch: Throwable -> L26
            r12.put("subtype", "generic");     // Catch: Throwable -> L26
            r12.put("subtype_code", "1320");     // Catch: Throwable -> L26
            r12.put("caught_exception", "1");     // Catch: Throwable -> L26
            r12.put("stacktrace", this.b);     // Catch: Throwable -> L26
            JSONObject r13 = new JSONObject();     // Catch: Throwable -> L26
            r13.put("id", UUID.randomUUID().toString());     // Catch: Throwable -> L26
            r13.put("type", "debug");     // Catch: Throwable -> L26
            StringBuilder r15 = new StringBuilder();     // Catch: Throwable -> L26
            r15.append("");     // Catch: Throwable -> L26
            HttpURLConnection r21 = r9;
            r15.append(System.currentTimeMillis() / 1000);     // Catch: Throwable -> L24
            r13.put("session_time", r15.toString());     // Catch: Throwable -> L24
            r13.put(CrashHianalyticsData.TIME, "" + (System.currentTimeMillis() / 1000));     // Catch: Throwable -> L24
            r13.put("session_id", r10);     // Catch: Throwable -> L24
            r13.put(RemoteMessageConst.DATA, r12);     // Catch: Throwable -> L24
            r13.put("attempt", "0");     // Catch: Throwable -> L24
            DexLoadErrorReporter.a(this.a, r12, r10);     // Catch: Throwable -> L24
            JSONArray r2 = new JSONArray();     // Catch: Throwable -> L24
            r2.put(r13);     // Catch: Throwable -> L24
            JSONObject r3 = new JSONObject();     // Catch: Throwable -> L24
            r3.put(RemoteMessageConst.DATA, r11);     // Catch: Throwable -> L24
            r3.put("events", r2);     // Catch: Throwable -> L24
            String r0 = r3.toString();     // Catch: Throwable -> L24
            DataOutputStream r4 = new DataOutputStream(r21.getOutputStream());     // Catch: Throwable -> L24
            r4.writeBytes("payload=" + URLEncoder.encode(r0, "UTF-8"));     // Catch: Throwable -> L22
            r4.flush();     // Catch: Throwable -> L22
            byte[] r1 = new byte[16384];     // Catch: Throwable -> L22
            ByteArrayOutputStream r5 = new ByteArrayOutputStream();     // Catch: Throwable -> L22
            InputStream r8 = r21.getInputStream();     // Catch: Throwable -> L22
        L81:
            int r6 = r8.read(r1);     // Catch: Throwable -> L20
            if (r6 == (-1)) goto L11;
            r5.write(r1, 0, r6);     // Catch: Throwable -> L20
            goto L81
        L11:
            r5.flush();     // Catch: Throwable -> L20
            r4.close();     // Catch: Exception -> L14
        L79:
            r8.close();     // Catch: Exception -> L18
        L44:
            r21.disconnect();
            return;
        L18:
            e = move-exception;
            Log.e(AudienceNetworkAds.TAG, "Can't close connection.", e);
        L14:
            e = move-exception;
            Log.e(AudienceNetworkAds.TAG, "Can't close connection.", e);
        L20:
            th = th;
            InputStream r20 = r8;
            DataOutputStream r14 = r4;
        L69:
            Log.e(AudienceNetworkAds.TAG, "Can't send error.", th);     // Catch: Throwable -> L46
            if (r14 != null) goto L63;
        L38:
            if (r20 != null) goto L75;
        L43:
            if (r21 != null) goto L44;
            return;
        L75:
            r20.close();     // Catch: Exception -> L41
        L41:
            e = move-exception;
            Log.e(AudienceNetworkAds.TAG, "Can't close connection.", e);
            goto L43
        L63:
            r14.close();     // Catch: Exception -> L36
        L36:
            e = move-exception;
            Log.e(AudienceNetworkAds.TAG, "Can't close connection.", e);
        L46:
            th = move-exception;
            if (r14 != null) goto L67;
        L53:
            if (r20 != null) goto L77;
        L58:
            if (r21 == null) goto L87;
            r21.disconnect();
            throw th;
        L87:
            throw th;
        L77:
            r20.close();     // Catch: Exception -> L56
        L56:
            e = move-exception;
            Log.e(AudienceNetworkAds.TAG, "Can't close connection.", e);
            goto L58
        L67:
            r14.close();     // Catch: Exception -> L51
        L51:
            e = move-exception;
            Log.e(AudienceNetworkAds.TAG, "Can't close connection.", e);
        L22:
            th = th;
            r14 = r4;
        L29:
            r20 = null;
        L24:
            th = th;
        L28:
            r14 = null;
        L26:
            th = th;
            r21 = r9;
        L30:
            th = th;
            r14 = null;
            r20 = null;
            r21 = null;
            goto L69
        }
    }

    static {
        a = new AtomicBoolean();
    }

    public DexLoadErrorReporter() {
    }

    static /* synthetic */ void a(Context r0, JSONObject r1, String r2) throws JSONException, PackageManager.NameNotFoundException {
        b(r0, r1, r2);
    }

    private static void b(Context r4, JSONObject r5, String r6) throws JSONException, PackageManager.NameNotFoundException {
        String r0 = r4.getPackageName();
        r5.put("APPBUILD", r4.getPackageManager().getPackageInfo(r0, 0).versionCode);
        ApplicationInfo r1 = r4.getPackageManager().getApplicationInfo(r0, 0);
        r5.put("APPNAME", r4.getPackageManager().getApplicationLabel(r1));
        r5.put("APPVERS", r4.getPackageManager().getPackageInfo(r0, 0).versionName);
        r5.put("OSVERS", Build.VERSION.RELEASE);
        r5.put("SDK", "android");
        r5.put("SESSION_ID", r6);
        r5.put("MODEL", Build.MODEL);
        r5.put("BUNDLE", r0);
        r5.put("SDK_VERSION", BuildConfigApi.getVersionName(r4));
        r5.put("OS", "Android");
    }

    @SuppressLint({"CatchGeneralException"})
    public static void reportDexLoadingIssue(Context r4, String r5, double r6) {
        AtomicBoolean r0 = a;
        if (r0.get() == false) goto L5;
        return;
    L5:
        if (Math.random() >= r6) goto L9;
        r0.set(true);
        f.h(new a(r4, r5), "\u200bcom.facebook.ads.internal.dynamicloading.DexLoadErrorReporter").start();
        return;
    }
}
