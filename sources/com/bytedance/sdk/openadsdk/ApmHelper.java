package com.bytedance.sdk.openadsdk;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.apm.insight.CrashType;
import com.apm.insight.MonitorCrash;
import com.bytedance.sdk.component.so.so;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.qh;
import com.bytedance.sdk.openadsdk.core.settings.sUS;
import com.bytedance.sdk.openadsdk.icD.vG;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ApmHelper {
    private static boolean Jd;
    private static boolean NB;
    private static final AtomicBoolean icD = null;
    private static volatile boolean pvs;
    private static icD sUS;
    private static String vG;
    private static pvs yiw;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.ApmHelper$1, reason: invalid class name */
    static class AnonymousClass1 extends so {
        final /* synthetic */ InitConfig icD;
        final /* synthetic */ Context pvs;

        AnonymousClass1(String r1, Context r2, InitConfig r3) {
            this.pvs = r2;
            this.icD = r3;
            super(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ApmHelper.pvs() == true) goto L17;
            sUS r1 = mnm.Jd();
            ApmHelper.pvs(r1.ea());
            if (ApmHelper.icD() == false) goto L17;
            if (TextUtils.isEmpty(r1.sP()) == true) goto L17;
            ApmHelper.pvs(this.icD.getAppId());
            String[] r17 = {"com.bytedance.sdk.component", "com.bytedance.sdk.mediation", "com.bytedance.sdk.openadsdk", "com.com.bytedance.overseas.sdk", "com.pgl.ssdk", "com.bykv.vk", "com.iab.omid.library.bytedance2", "com.bytedance.adsdk"};
            String r3 = qh.pvs(this.pvs);
            String r4 = r1.sP();
            final MonitorCrash r5 = MonitorCrash.initSDK(this.pvs, "10000001", 6109, BuildConfig.VERSION_NAME, r17);     // Catch: Throwable -> L16
            r5.setCustomDataCallback(new C02251(this, r5));     // Catch: Throwable -> L16
            if (r1.Ayu() == false) goto L12;
            r5.config().setSoList(new String[]{"libnms.so", "libtobEmbedPagEncrypt.so"});     // Catch: Throwable -> L16
        L12:
            r5.config().setDeviceId(r3);     // Catch: Throwable -> L16
            r5.setReportUrl(r4);     // Catch: Throwable -> L16
            r5.addTags("host_appid", ApmHelper.Jd());     // Catch: Throwable -> L16
            r5.addTags(HianalyticsBaseData.SDK_VERSION, BuildConfig.VERSION_NAME);     // Catch: Throwable -> L16
            r5.config().setChannel(ApmHelper.NB());     // Catch: Throwable -> L16
            ApmHelper.pvs(new AnonymousClass2(this, r5));     // Catch: Throwable -> L16
            ApmHelper.icD(true);     // Catch: Throwable -> L16
            ApmHelper.pvs(r3, r4);     // Catch: Throwable -> L16
            r5.registerCrashCallback(new AnonymousClass3(this), CrashType.ALL);     // Catch: Throwable -> L16
            pvs r2 = ApmHelper.yiw();     // Catch: Throwable -> L16
            ApmHelper.pvs(null);     // Catch: Throwable -> L16
            if (r2 == null) goto L17;
            ApmHelper.so().pvs(r2.pvs, r2.icD, r2.vG);     // Catch: Throwable -> L16
        L16:
            ApmHelper.icD(false);
        L17:
            ApmHelper.Mxy().set(false);
        }
    }

    private interface icD {
        void pvs(String r1, String r2, Throwable r3);
    }

    private static class pvs {
        public final String icD;
        public final String pvs;
        public final Throwable vG;

        public pvs(String r1, String r2, Throwable r3) {
            this.pvs = r1;
            this.icD = r2;
            this.vG = r3;
        }
    }

    static {
        icD = new AtomicBoolean(false);
        NB = false;
    }

    public ApmHelper() {
    }

    static /* synthetic */ String Jd() {
        return vG;
    }

    private static void Jd(final String r6) {
        final cR r2 = com.bytedance.sdk.openadsdk.utils.icD.pvs();
        if (r2 == null) goto L9;
        String r3 = jlb.pvs(r2);
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return;
    L7:
        vG.pvs(System.currentTimeMillis(), r2, r3, "sdk_crash_info", new AnonymousClass2(r6, r2));
        return;
    }

    static /* synthetic */ AtomicBoolean Mxy() {
        return icD;
    }

    static /* synthetic */ String NB() {
        return qh();
    }

    private static Map<String, String> Wyp() {
        HashMap r0 = new HashMap();
        cR r1 = com.bytedance.sdk.openadsdk.utils.icD.pvs();
        if (r1 == null) goto L8;
        r0.put("adType", String.valueOf(r1.LDD()));
        r0.put("aid", String.valueOf(r1.cUm()));
        r0.put("cid", r1.neB());
        r0.put("reqId", r1.Yjw());
        r0.put("rit", r1.dyT("-1"));
        int r2 = r1.dyT();
        if (r1.OT() == 2) goto L7;
        r2 = -1;
    L7:
        r0.put("render_type", String.valueOf(r2));
    L8:
        return r0;
    }

    static /* synthetic */ void icD(String r0) {
        Jd(r0);
    }

    private static void icD(String r2, String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L6;
        JSONObject r4 = vG(r2);
        mnm.vG().pvs(r4, "https://" + r3 + "/monitor/collect/c/session?version_code=6109&device_platform=android&aid=10000001");
        return;
    }

    static /* synthetic */ boolean icD() {
        return Jd;
    }

    static /* synthetic */ boolean icD(boolean r0) {
        pvs = r0;
        return r0;
    }

    public static void initApm(Context r0, InitConfig r1) {
        System.out.println("Disable ByteDance APM init due to conflict with Crash SDK");
    }

    public static boolean isIsInit() {
        return pvs;
    }

    static /* synthetic */ icD pvs(icD r0) {
        sUS = r0;
        return r0;
    }

    static /* synthetic */ pvs pvs(pvs r0) {
        yiw = r0;
        return r0;
    }

    static /* synthetic */ String pvs(String r0) {
        vG = r0;
        return r0;
    }

    static /* synthetic */ void pvs(String r0, String r1) {
        vG(r0, r1);
    }

    static /* synthetic */ boolean pvs() {
        return pvs;
    }

    static /* synthetic */ boolean pvs(boolean r0) {
        Jd = r0;
        return r0;
    }

    private static String qh() {
        sUS r0 = mnm.Jd();
        if (r0 != null) goto L5;
        return "release";
    L5:
        if (r0.Ju() == false) goto L8;
        return "support_mem_dynamic_1";
    L8:
        return "support_mem_dynamic_0";
    }

    public static void reportCustomError(String r1, String r2, Throwable r3) {
        icD r0 = sUS;
        if (r0 == null) goto L6;
        r0.pvs(r1, r2, r3);
        return;
    L6:
        yiw = new pvs(r1, r2, r3);
    }

    public static void reportPvFromBackGround() {
        if (Jd == false) goto L6;
        sUS r0 = mnm.Jd();
        icD(qh.pvs(mnm.pvs()), r0.sP());
        return;
    }

    static /* synthetic */ boolean sUS() {
        return NB;
    }

    static /* synthetic */ icD so() {
        return sUS;
    }

    static /* synthetic */ Map vG() {
        return Wyp();
    }

    private static JSONObject vG(String r5) {
        JSONObject r0 = new JSONObject();
        JSONObject r1 = new JSONObject();
        JSONObject r2 = new JSONObject();
        r2.put(HianalyticsBaseData.SDK_VERSION, BuildConfig.VERSION_NAME);     // Catch: JSONException -> L5
        r2.put("host_app_id", vG);     // Catch: JSONException -> L5
        r1.putOpt("custom", r2);     // Catch: JSONException -> L5
        r1.put("os", "Android");     // Catch: JSONException -> L5
        r1.put("os_version", Build.VERSION.RELEASE);     // Catch: JSONException -> L5
        r1.put("device_model", Build.MODEL);     // Catch: JSONException -> L5
        r1.put("device_brand", Build.BRAND);     // Catch: JSONException -> L5
        r1.put("sdk_version_name", "0.0.5");     // Catch: JSONException -> L5
        r1.put("channel", qh());     // Catch: JSONException -> L5
        r1.put("aid", "10000001");     // Catch: JSONException -> L5
        r1.put("update_version_code", BuildConfig.VERSION_CODE);     // Catch: JSONException -> L5
        r1.put("bd_did", r5);     // Catch: JSONException -> L5
        r0.putOpt("header", r1);     // Catch: JSONException -> L5
        r0.putOpt("local_time", Long.valueOf(System.currentTimeMillis()));     // Catch: JSONException -> L5
        JSONArray r6 = new JSONArray();     // Catch: JSONException -> L5
        r6.put(new JSONObject().put("local_time_ms", System.currentTimeMillis()));     // Catch: JSONException -> L5
        r0.putOpt("launch", r6);     // Catch: JSONException -> L5
    L7:
        return r0;
    L5:
        e = move-exception;
        Ju.pvs("ApmHelper", e.getMessage());
        goto L7
    }

    private static void vG(String r0, String r1) {
        icD(r0, r1);
    }

    static /* synthetic */ boolean vG(boolean r0) {
        NB = r0;
        return r0;
    }

    static /* synthetic */ pvs yiw() {
        return yiw;
    }
}
