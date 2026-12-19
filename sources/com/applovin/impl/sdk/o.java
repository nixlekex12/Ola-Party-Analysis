package com.applovin.impl.sdk;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.applovin.impl.be;
import com.applovin.impl.oj;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.tr;
import com.applovin.impl.ve;
import com.applovin.impl.zp;
import com.applovin.sdk.AppLovinSdk;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class o {
    private static final int f = 0;
    private final ExecutorService a;
    private final Map b;
    private final Set c;
    protected final k d;
    protected final t e;

    class a implements ThreadFactory {
        final /* synthetic */ k a;
        final /* synthetic */ o b;

        /* JADX INFO: renamed from: com.applovin.impl.sdk.o$a$a, reason: collision with other inner class name */
        class C0142a implements Thread.UncaughtExceptionHandler {
            final /* synthetic */ a a;

            C0142a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread r3, Throwable r4) {
                this.a.a.L();
                if (t.a() == false) goto L6;
                this.a.a.L().a("ErrorReporter", "Caught unhandled exception", r4);
                return;
            }
        }

        a(o r1, k r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r5) {
            com.yy.base.taskexecutor.hook.f r0 = new com.yy.base.taskexecutor.hook.f(r5, "AppLovinSdk:error_reporter", "\u200bcom.applovin.impl.sdk.o$a", "com.applovin.impl.sdk.o$a#newThread");
            r0.setDaemon(true);
            r0.setPriority(((Integer) this.a.a(oj.T)).intValue());
            r0.setUncaughtExceptionHandler(new C0142a(this));
            return r0;
        }
    }

    public static final enum b extends Enum {
        public static final b b = null;
        public static final b c = null;
        public static final b d = null;
        public static final b f = null;
        public static final b g = null;
        public static final b h = null;
        public static final b i = null;
        public static final b j = null;
        public static final b k = null;
        public static final b l = null;
        public static final b m = null;
        public static final b n = null;
        public static final b o = null;
        public static final b p = null;
        public static final b q = null;
        public static final b r = null;
        public static final b s = null;
        private static final /* synthetic */ b[] t = null;
        private final String a;

        static {
            b = new b("ANR", 0, "anr");
            c = new b("BLACK_VIEW", 1, "black_view");
            d = new b("CACHE_ERROR", 2, "cache_error");
            f = new b("CAUGHT_EXCEPTION", 3, "caught_exception");
            g = new b("CONSENT_FLOW_ERROR", 4, "consent_flow_error");
            h = new b("CRASH", 5, CrashHianalyticsData.EVENT_ID_CRASH);
            i = new b("DISPLAY_ERROR", 6, "display_error");
            j = new b("FILE_ERROR", 7, "file_error");
            k = new b("GENERIC", 8, "generic");
            l = new b("INTEGRATION_ERROR", 9, "integration_error");
            m = new b("MEDIA_ERROR", 10, "media_error");
            n = new b("NATIVE_ERROR", 11, "native_error");
            o = new b("NETWORK_ERROR", 12, "network_error");
            p = new b("TASK_EXCEPTION", 13, "task_exception");
            q = new b("TASK_LATENCY_ALERT", 14, "task_latency_alert");
            r = new b("TEMPLATE_ERROR", 15, "template_error");
            s = new b("WEB_VIEW_ERROR", 16, "web_view_error");
            t = a();
        }

        private b(String r1, int r2, String r3) {
            super(r1, r2);
            this.a = r3;
        }

        private static /* synthetic */ b[] a() {
            return new b[]{b, c, d, f, g, h, i, j, k, l, m, n, o, p, q, r, s};
        }

        public static b valueOf(String r1) {
            return (b) Enum.valueOf(b.class, r1);
        }

        public static b[] values() {
            return (b[]) t.clone();
        }

        public String b() {
            return this.a;
        }
    }

    static {
        f = (int) TimeUnit.SECONDS.toMillis(30);
    }

    public o(k r4) {
        this.b = Collections.synchronizedMap(new HashMap());
        this.c = Collections.synchronizedSet(new HashSet());
        this.d = r4;
        this.e = r4.L();
        this.a = com.yy.base.taskexecutor.hook.a.e(1, new a(this, r4), "\u200bcom.applovin.impl.sdk.o", "com.applovin.impl.sdk.o#<init>");
    }

    private URL a(b r3, Object r4, Map r5) {
        StringBuilder r0 = new StringBuilder("https://ms.applovin.com/1.0/sdk/error");
        r0.append("?");
        Iterator r6 = c(r3, r4, r5).entrySet().iterator();
    L4:
        if (r6.hasNext() == false) goto L9;
        Map.Entry r7 = (Map.Entry) r6.next();
        String r8 = URLEncoder.encode((String) r7.getKey(), "UTF-8");
        String r9 = URLEncoder.encode((String) r7.getValue(), "UTF-8");
        r0.append(r8);
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r0.append(r9);
        if (r6.hasNext() == false) goto L4;
        r0.append(ContainerUtils.FIELD_DELIMITER);
        goto L4
    L9:
        return new URL(r0.toString());
    }

    public static /* synthetic */ void a(o r0, b r1, Object r2, Map r3) {
        r0.d(r1, r2, r3);
    }

    private void a(Object r5, Map r6) {
        if (r5 != null) goto L6;
        r5 = this.d.E().a();
    L6:
        if ((r5 instanceof com.applovin.impl.sdk.ad.b) == false) goto L10;
        r6.put("fs_ad_network", "AppLovin");
        String r7 = Long.toString(((com.applovin.impl.sdk.ad.b) r5).getAdIdNumber());
    L8:
        r6.put("fs_ad_creative_id", r7);
        return;
    L10:
        if ((r5 instanceof be) == false) goto L12;
        be r8 = (be) r5;
        r6.put("fs_ad_network", r8.getNetworkName());
        r7 = r8.getCreativeId();
        goto L8
    L12:
        r7 = "None";
        r6.put("fs_ad_network", "None");
        goto L8
    }

    private void a(Map r6) {
        String r0 = "";
        int r1 = 0;
        PackageManager r2 = k.k().getPackageManager();     // Catch: Throwable -> L6
        String r3 = k.k().getPackageName();     // Catch: Throwable -> L6
        PackageInfo r4 = r2.getPackageInfo(r3, 0);     // Catch: Throwable -> L16
    L8:
        r6.put("package_name", r3);
        if (r4 == null) goto L11;
        r0 = r4.versionName;
    L11:
        r6.put("app_version", r0);
        if (r4 == null) goto L14;
        r1 = r4.versionCode;
    L14:
        r6.put("app_version_code", String.valueOf(r1));
        return;
    L7:
        r4 = null;
    L6:
        r3 = "";
        goto L7
    }

    private boolean a(b r5, long r6) {
        Long r7 = (Long) this.b.get(r5);
        if (r7 == null) goto L5;
        long r0 = r7.longValue();
    L7:
        if ((System.currentTimeMillis() - r0) >= r6) goto L9;
        return true;
    L9:
        return false;
    L5:
        r0 = -1;
        goto L7
    }

    private JSONObject b(b r4, Object r5, Map r6) {
        JSONObject r0 = new JSONObject();
        JsonUtils.putStringIfValid(r0, "event_type", r4.b());
        if (r4 == b.c) goto L9;
        if (r4 == b.s) goto L9;
        if (r4 == b.r) goto L9;
    L17:
        if (this.d.y() == null) goto L19;
        JsonUtils.putStringIfValid(r0, "platform", this.d.z().u());
        Map r7 = this.d.y().b();
    L20:
        JsonUtils.putObject(r0, "first_install", r7.get("first_install_v2"));
        JsonUtils.putStringIfValid(r0, "rid", UUID.randomUUID().toString());
        JsonUtils.putStringIfValid(r0, "applovin_random_token", this.d.c0());
        JsonUtils.putStringIfValid(r0, "compass_random_token", this.d.p());
        JsonUtils.putStringIfValid(r0, "ts_ms", String.valueOf(System.currentTimeMillis()));
        JsonUtils.putStringIfValid(r0, "cfug", String.valueOf(this.d.q().getConsentFlowUserGeography()));
        a(r5, r6);
        JsonUtils.putObject(r0, "extra_parameters", r6);
        JsonUtils.putStringIfValid(r0, HianalyticsBaseData.SDK_VERSION, String.valueOf(AppLovinSdk.VERSION));
        JsonUtils.putStringIfValid(r0, "os", Build.VERSION.RELEASE);
        JsonUtils.putStringIfValid(r0, "api_level", String.valueOf(Build.VERSION.SDK_INT));
        JsonUtils.putStringIfValid(r0, "brand", Build.MANUFACTURER);
        JsonUtils.putStringIfValid(r0, "brand_name", Build.BRAND);
        JsonUtils.putStringIfValid(r0, "hardware", Build.HARDWARE);
        JsonUtils.putStringIfValid(r0, "revision", Build.DEVICE);
        JsonUtils.putStringIfValid(r0, "model", Build.MODEL);
        JsonUtils.putStringIfValid(r0, "country", this.d.q().getCountryCode());
        JsonUtils.putStringIfValid(r0, "aei", String.valueOf(this.d.a(oj.z)));
        JsonUtils.putStringIfValid(r0, "mei", String.valueOf(this.d.a(oj.A)));
        JsonUtils.putStringIfValid(r0, "md", (String) this.d.a(oj.B));
        JsonUtils.putObject(r0, "package_name", r7.get("package_name"));
        JsonUtils.putObject(r0, "app_version", r7.get("app_version"));
        JsonUtils.putStringIfValid(r0, "mediation_provider", this.d.Q());
        JsonUtils.putInt(r0, "installed_mediation_adapters_count", ve.a(this.d).length());
        JsonUtils.putStringIfValid(r0, "ad_review_sdk_version", com.applovin.impl.v.b());
        return r0;
    L19:
        JsonUtils.putStringIfValid(r0, "platform", this.d.x().v());
        r7 = this.d.x().A();
    L9:
        if (((Boolean) this.d.a(oj.x4)).booleanValue() == false) goto L12;
        JsonUtils.putStringIfValid(r0, "wvvc", String.valueOf(tr.d()));
        JsonUtils.putStringIfValid(r0, "wvv", tr.c());
        JsonUtils.putStringIfValid(r0, "wvpn", tr.b());
    L12:
        if (this.d.y() == null) goto L14;
        String r8 = this.d.z().s();
    L15:
        JsonUtils.putStringIfValid(r0, "oglv", r8);
        goto L17
    L14:
        r8 = this.d.x().D();
        goto L15
    }

    private Map c(b r4, Object r5, Map r6) {
        HashMap r0 = new HashMap();
        r0.put("type", r4.b());
        if (r4 == b.c) goto L9;
        if (r4 == b.s) goto L9;
        if (r4 == b.r) goto L9;
    L17:
        if (this.d.y() == null) goto L19;
        String r7 = this.d.z().u();
    L20:
        r0.put("platform", r7);
        r0.put("applovin_random_token", this.d.c0());
        r0.put("compass_random_token", this.d.p());
        r0.put("model", Build.MODEL);
        r0.put("brand", Build.MANUFACTURER);
        r0.put("brand_name", Build.BRAND);
        r0.put("hardware", Build.HARDWARE);
        r0.put("revision", Build.DEVICE);
        r0.put("os", Build.VERSION.RELEASE);
        r0.put("api_level", String.valueOf(Build.VERSION.SDK_INT));
        r0.put(HianalyticsBaseData.SDK_VERSION, String.valueOf(AppLovinSdk.VERSION));
        CollectionUtils.putStringIfValid("ad_review_sdk_version", com.applovin.impl.v.b(), r0);
        r0.put("aei", String.valueOf(this.d.a(oj.z)));
        r0.put("mei", String.valueOf(this.d.a(oj.A)));
        r0.put("md", (String) this.d.a(oj.B));
        a(r0);
        a(r5, r0);
        if (r6 == null) goto L23;
        r0.putAll(r6);
    L23:
        return r0;
    L19:
        r7 = this.d.x().v();
    L9:
        if (((Boolean) this.d.a(oj.x4)).booleanValue() == false) goto L12;
        CollectionUtils.putStringIfValid("wvvc", String.valueOf(tr.d()), r0);
        CollectionUtils.putStringIfValid("wvv", tr.c(), r0);
        CollectionUtils.putStringIfValid("wvpn", tr.b(), r0);
    L12:
        if (this.d.y() == null) goto L14;
        String r8 = this.d.z().s();
    L15:
        CollectionUtils.putStringIfValid("oglv", r8, r0);
        goto L17
    L14:
        r8 = this.d.x().D();
        goto L15
    }

    private /* synthetic */ void d(b r1, Object r2, Map r3) {
        e(r1, r2, r3);
    }

    private void e(b r4, Object r5, Map r6) {
        if (t.a() == false) goto L6;
        this.e.a("ErrorReporter", "Reporting " + r4.b() + " with extra parameters " + r6);
    L6:
        if (zp.a((Integer) this.d.a(oj.m)) == false) goto L9;
        f(r4, r5, r6);
    L9:
        if (((Boolean) this.d.a(oj.n)).booleanValue() == false) goto L12;
        g(r4, r5, r6);
        return;
    }

    private void f(b r7, Object r8, Map r9) {
        HttpURLConnection r10 = (HttpURLConnection) a(r7, r8, r9).openConnection();     // Catch: Throwable -> L11
        int r1 = f;     // Catch: Throwable -> L9
        r10.setConnectTimeout(r1);     // Catch: Throwable -> L9
        r10.setReadTimeout(r1);     // Catch: Throwable -> L9
        r10.setDefaultUseCaches(false);     // Catch: Throwable -> L9
        r10.setAllowUserInteraction(false);     // Catch: Throwable -> L9
        r10.setUseCaches(false);     // Catch: Throwable -> L9
        r10.setInstanceFollowRedirects(true);     // Catch: Throwable -> L9
        r10.setDoOutput(false);     // Catch: Throwable -> L9
        r10.setRequestMethod("POST");     // Catch: Throwable -> L9
        int r2 = r10.getResponseCode();     // Catch: Throwable -> L9
        if (t.a() == false) goto L7;
        this.e.a("ErrorReporter", r7.b() + " reported with code " + r2 + " and extra parameters " + r9);     // Catch: Throwable -> L9
    L7:
        this.b.put(r7, Long.valueOf(System.currentTimeMillis()));     // Catch: Throwable -> L9
    L16:
        zp.a(r10, this.d);
        return;
    L9:
        Throwable th = th;
    L25:
    L18:
        th = move-exception;
        zp.a(r10, this.d);
        throw th;
    L14:
        if (t.a() == false) goto L16;
        this.e.d("ErrorReporter", "Failed to report " + r7.b() + " with extra parameters " + r9, th);     // Catch: Throwable -> L18
    L11:
        th = move-exception;
        th = th;
        r10 = null;
        goto L25
    }

    private void g(b r6, Object r7, Map r8) {
        String r1 = (String) this.d.a(oj.p);
        if (StringUtils.isValidString(r1) == true) goto L6;
        return;
    L6:
        if (zp.a((Integer) this.d.a(oj.o)) == true) goto L8;
        return;
    L8:
        HttpURLConnection r2 = null;
        URL r3 = new URL(r1);     // Catch: Throwable -> L17
        byte[] r9 = b(r6, r7, r8).toString().getBytes("UTF-8");     // Catch: Throwable -> L17
        HttpURLConnection r4 = (HttpURLConnection) r3.openConnection();     // Catch: Throwable -> L17
        int r5 = f;     // Catch: Throwable -> L15
        r4.setConnectTimeout(r5);     // Catch: Throwable -> L15
        r4.setReadTimeout(r5);     // Catch: Throwable -> L15
        r4.setRequestProperty("Content-Type", "application/json; charset=utf-8");     // Catch: Throwable -> L15
        r4.setDefaultUseCaches(false);     // Catch: Throwable -> L15
        r4.setAllowUserInteraction(false);     // Catch: Throwable -> L15
        r4.setUseCaches(false);     // Catch: Throwable -> L15
        r4.setInstanceFollowRedirects(true);     // Catch: Throwable -> L15
        r4.setDoOutput(true);     // Catch: Throwable -> L15
        r4.setFixedLengthStreamingMode(r9.length);     // Catch: Throwable -> L15
        r4.setRequestMethod("POST");     // Catch: Throwable -> L15
        OutputStream r10 = r4.getOutputStream();     // Catch: Throwable -> L15
        r10.write(r9);     // Catch: Throwable -> L15
        r10.close();     // Catch: Throwable -> L15
        int r11 = r4.getResponseCode();     // Catch: Throwable -> L15
        if (t.a() == false) goto L13;
        this.e.a("ErrorReporter", r6.b() + " reported with code " + r11 + " and extra parameters " + r8);     // Catch: Throwable -> L15
    L13:
        this.b.put(r6, Long.valueOf(System.currentTimeMillis()));     // Catch: Throwable -> L15
        zp.a(r4, this.d);
        return;
    L15:
        th = th;
        r2 = r4;
    L28:
    L23:
        th = move-exception;
        zp.a(r2, this.d);
        throw th;
    L19:
        if (t.a() == false) goto L21;
        this.e.d("ErrorReporter", "Failed to report " + r6.b() + " with extra parameters " + r8, th);     // Catch: Throwable -> L23
    L21:
        zp.a(r2, this.d);
        return;
    L17:
        th = th;
        goto L28
    }

    public void a(final b r2, final Object r3, final Map r4, long r5) {
        if (a(r2, r5) == false) goto L16;
        return;
    L16:
    L10:
        th = move-exception;
        if (t.a() == false) goto L19;
        this.e.d("ErrorReporter", "Failed to report " + r2.b() + " with extra parameters " + r4, th);
        return;
    L19:
        return;
    L6:
        if (zp.h() == false) goto L8;
        this.a.execute(new r1(this, r2, r3, r4));     // Catch: Throwable -> L10
    L15:
        return;
    L8:
        e(r2, r3, r4);     // Catch: Throwable -> L10
        goto L15
    }

    public void a(b r2, String r3) {
        a(r2, r3, new HashMap());
    }

    public void a(b r2, String r3, Map r4) {
        r4.put("source", r3);
        a(r2, r4);
    }

    public void a(b r2, String r3, Map r4, String r5) {
        if (StringUtils.isValidString(r5) == true) goto L5;
    L7:
        r4.put("source", r3);
        a(r2, r3, r4);
        return;
    L5:
        if (this.c.add(r5) == true) goto L7;
    }

    public void a(b r7, Map r8) {
        a(r7, null, r8, 0);
    }

    public void a(b r7, Map r8, long r9) {
        a(r7, null, r8, r9);
    }

    public void a(String r2, String r3, int r4) {
        a(r2, r3, r4, new HashMap());
    }

    public void a(String r2, String r3, int r4, HashMap r5) {
        if (r4 >= 400) goto L5;
        return;
    L5:
        r5.put("source", r2);
        r5.put(RemoteMessageConst.Notification.URL, StringUtils.emptyIfNull(r3));
        r5.put("code", String.valueOf(r4));
        a(b.o, r5);
    }

    public void a(String r4, String r5, com.applovin.impl.sdk.ad.b r6) {
        HashMap r0 = new HashMap();
        if (r6 == null) goto L5;
        CollectionUtils.putStringIfValid("ad_size", r6.getSize().toString(), r0);
        CollectionUtils.putStringIfValid("ad_id", String.valueOf(r6.getAdIdNumber()), r0);
        CollectionUtils.putStringIfValid("dsp_name", r6.getDspName(), r0);
        CollectionUtils.putStringIfValid("dsp_id", r6.getDspId(), r0);
        CollectionUtils.putStringIfValid("ad_domain", r6.getAdDomain(), r0);
        CollectionUtils.putStringIfValid("video_url", r6.P(), r0);
    L5:
        r0.put("source", r4);
        r0.put("top_main_method", r5);
        a(b.m, r0);
    }

    public void a(String r2, String r3, Throwable r4) {
        a(r2, r3, r4, new HashMap());
    }

    public void a(String r2, String r3, Throwable r4, Map r5) {
        a(r2 + ":" + r3, r4, r5);
    }

    public void a(String r2, Throwable r3) {
        a(r2, r3, new HashMap());
    }

    public void a(String r2, Throwable r3, Map r4) {
        r4.put("source", r2);
        r4.put("top_main_method", r3.toString());
        a(b.f, r4);
    }
}
