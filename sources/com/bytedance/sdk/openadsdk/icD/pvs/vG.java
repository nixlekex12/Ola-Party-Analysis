package com.bytedance.sdk.openadsdk.icD.pvs;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.bytedance.JProtect;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.ZhG;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.bytedance.sdk.openadsdk.utils.ny;
import com.bytedance.sdk.openadsdk.utils.uc;
import com.huawei.hms.adapter.internal.CommonCode;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class vG {
    private final boolean Jd;
    private final String NB;
    private int icD;
    private long pvs;
    private final Context vG;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.icD.pvs.vG$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class pvs {
        private static final vG pvs = null;

        static {
            pvs = new vG(null);
        }

        static /* synthetic */ vG pvs() {
            return pvs;
        }
    }

    private vG() {
        this.Jd = vG();
        this.vG = mnm.pvs().getApplicationContext();
        this.NB = NB();
    }

    /* synthetic */ vG(AnonymousClass1 r1) {
        this();
    }

    private int Jd() {
        int r0 = TimeZone.getDefault().getRawOffset() / 3600000;
        if (r0 >= (-12)) goto L6;
        r0 = -12;
    L6:
        if (r0 <= 12) goto L9;
        return 12;
    L9:
        return r0;
    }

    private String NB() {
        if (DeviceUtils.vG(this.vG) == false) goto L7;
        return "tv";
    L7:
        if (DeviceUtils.icD(this.vG) == false) goto L10;
        return "android_pad";
    L10:
        return "android";
    }

    public static vG pvs() {
        return pvs.pvs();
    }

    private String pvs(int r3) {
        if (r3 != 120) goto L5;
        return "ldpi";
    L5:
        if (r3 != 160) goto L7;
        return "mdpi";
    L7:
        if (r3 != 240) goto L9;
        return "hdpi";
    L9:
        if (r3 != 320) goto L11;
        return "xhdpi";
    L11:
        if (r3 != 480) goto L13;
        return "xxhdpi";
    L13:
        if (r3 != 640) goto L26;
        return "xxxhdpi";
    L26:
        return "mdpi";
    }

    private String pvs(Context r3) {
        TelephonyManager r4 = (TelephonyManager) r3.getSystemService("phone");     // Catch: Throwable -> L8
        if (r4 != null) goto L6;
        return "";
    L6:
        return r4.getSimOperator();
    L8:
        return "";
    }

    private void pvs(com.bytedance.sdk.openadsdk.icD.pvs r5, boolean r6) {
        if (r5 != null) goto L20;
        return;
    L20:
        if (r6 == false) goto L8;
        JSONObject r7 = r5.vG().optJSONObject("params");     // Catch: Exception -> L17
    L7:
        String r8 = r7.optString("log_extra", "");     // Catch: Exception -> L17
        long r0 = cR.pvs(r8);     // Catch: Exception -> L17
        int r9 = cR.Jd(r8);     // Catch: Exception -> L17
        if (r0 != 0) goto L12;
        r0 = this.pvs;     // Catch: Exception -> L17
    L12:
        this.pvs = r0;     // Catch: Exception -> L17
        if (r9 != 0) goto L15;
        r9 = this.icD;     // Catch: Exception -> L17
    L15:
        this.icD = r9;     // Catch: Exception -> L17
        return;
    L8:
        r7 = r5.vG();     // Catch: Exception -> L17
    L17:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("AdLogParamsGenerate", new Object[]{"getInfoFromLogExtra exception", e.getMessage()});
    }

    @JProtect
    private String sUS() {
        StringBuilder r0 = new StringBuilder();
        if (ny.NB() == false) goto L8;
        String r1 = "MIUI-";
    L6:
        r0.append(r1);     // Catch: Throwable -> L19
    L16:
        r0.append(Build.VERSION.INCREMENTAL);     // Catch: Throwable -> L19
        goto L18
    L8:
        if (ny.icD() == false) goto L10;
        r1 = "FLYME-";
        goto L6
    L10:
        String r2 = ny.IP();     // Catch: Throwable -> L19
        if (ny.pvs(r2) == false) goto L14;
        r0.append("EMUI-");     // Catch: Throwable -> L19
    L14:
        if (TextUtils.isEmpty(r2) == true) goto L16;
        r0.append(r2);     // Catch: Throwable -> L19
        r1 = "-";
    L18:
        return r0.toString();
    }

    private boolean vG() {
        if (new File("/system/bin/su").exists() == true) goto L7;
        if (new File("/system/xbin/su").exists() == true) goto L7;
        return false;
    L7:
        return true;
    L13:
        return false;
    }

    public List<com.bytedance.sdk.openadsdk.icD.pvs> icD(List<com.bytedance.sdk.openadsdk.icD.pvs> r6) {
        ArrayList r0 = new ArrayList();
        Iterator<com.bytedance.sdk.openadsdk.icD.pvs> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L10;
        com.bytedance.sdk.openadsdk.icD.pvs r1 = r7.next();
        JSONObject r2 = r1.vG();     // Catch: Exception -> L8
        r2.putOpt("_ad_staging_flag", 1);     // Catch: Exception -> L8
        r0.add(new com.bytedance.sdk.openadsdk.icD.pvs(r1.pvs, r2));     // Catch: Exception -> L8
    L8:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("AdLogParamsGenerate", e.getMessage());
        goto L4
    L10:
        return r0;
    }

    @SuppressLint({"HardwareIds"})
    @JProtect
    public JSONObject icD() {
        JSONObject r2 = new JSONObject();
        r2.put("ua", jlb.vG());     // Catch: Exception -> L17
        r2.put("ad_sdk_version", BuildConfig.VERSION_NAME);     // Catch: Exception -> L17
        r2.put("app_version", jlb.yiw());     // Catch: Exception -> L17
        r2.put("sim_op", pvs(this.vG));     // Catch: Exception -> L17
        int r5 = 1;
        if (this.Jd == false) goto L6;
        int r4 = 1;
    L7:
        r2.put("root", r4);     // Catch: Exception -> L17
        r2.put("timezone", Jd());     // Catch: Exception -> L17
        r2.put("access", uc.pvs(this.vG));     // Catch: Exception -> L17
        r2.put("os", "Android");     // Catch: Exception -> L17
        r2.put("os_version", Build.VERSION.RELEASE);     // Catch: Exception -> L17
        r2.put("os_api", Build.VERSION.SDK_INT);     // Catch: Exception -> L17
        r2.put("device_type", this.NB);     // Catch: Exception -> L17
        r2.put("device_model", Build.MODEL);     // Catch: Exception -> L17
        r2.put("device_brand", Build.BRAND);     // Catch: Exception -> L17
        r2.put("device_manufacturer", Build.MANUFACTURER);     // Catch: Exception -> L17
        r2.put("language", Locale.getDefault().getLanguage());     // Catch: Exception -> L17
        r2.put(CommonCode.MapKey.HAS_RESOLUTION, Pj.Jd(this.vG) + "x" + Pj.vG(this.vG));     // Catch: Exception -> L17
        r2.put("display_density", pvs(Pj.yiw(this.vG)));     // Catch: Exception -> L17
        r2.put("density_dpi", Pj.yiw(this.vG));     // Catch: Exception -> L17
        r2.put("aid", "1371");     // Catch: Exception -> L17
        r2.put("device_id", com.bytedance.sdk.openadsdk.core.qh.pvs(this.vG));     // Catch: Exception -> L17
        r2.put("rom", sUS());     // Catch: Exception -> L17
        r2.put("cpu_abi", Build.CPU_ABI);     // Catch: Exception -> L17
        r2.put("ut", this.icD);     // Catch: Exception -> L17
        r2.put("uid", this.pvs);     // Catch: Exception -> L17
        r2.put("google_aid", com.com.bytedance.overseas.sdk.icD.pvs.pvs().icD());     // Catch: Exception -> L17
        r2.put("locale_language", DeviceUtils.Jd());     // Catch: Exception -> L17
        r2.put("screen_bright", Math.ceil(DeviceUtils.NB() * 10.0f) / 10.0d);     // Catch: Exception -> L17
        if (DeviceUtils.icD() == false) goto L10;
        r5 = 0;
    L10:
        r2.put("is_screen_off", r5);     // Catch: Exception -> L17
        com.bytedance.sdk.openadsdk.core.settings.sUS r3 = mnm.Jd();     // Catch: Exception -> L17
        r2.put("force_language", com.bytedance.sdk.component.utils.uc.pvs(this.vG, "tt_choose_language"));     // Catch: Exception -> L17
        if (r3.ae("mnc") == false) goto L14;
        r2.put("mnc", ZhG.vG());     // Catch: Exception -> L17
    L14:
        if (r3.ae("mcc") == false) goto L16;
        r2.put("mcc", ZhG.icD());     // Catch: Exception -> L17
        goto L16
    L6:
        r4 = 0;
    L16:
        return r2;
    }

    public String pvs(List<com.bytedance.sdk.openadsdk.icD.pvs> r3) {
        if (r3.size() > 0) goto L5;
    L9:
        String r4 = "";
    L11:
        return jlb.NB(r4);
    L5:
        if (r3.get(0) == null) goto L9;
        if (r3.get(0).vG() == null) goto L9;
        r4 = r3.get(0).vG().optString("app_log_url");
        goto L11
    }

    public List<com.bytedance.sdk.openadsdk.icD.pvs> pvs(List<com.bytedance.sdk.openadsdk.icD.pvs> r11, boolean r12) {
        ArrayList r1 = new ArrayList();
        Iterator<com.bytedance.sdk.openadsdk.icD.pvs> r13 = r11.iterator();
    L4:
        if (r13.hasNext() == false) goto L18;
        com.bytedance.sdk.openadsdk.icD.pvs r2 = r13.next();
        JSONObject r3 = new JSONObject();     // Catch: Exception -> L16
        JSONObject r4 = r2.vG();     // Catch: Exception -> L16
        r3.putOpt("event", r4.optString("label"));     // Catch: Exception -> L16
        long r5 = r4.optLong("event_ts", System.currentTimeMillis());     // Catch: Exception -> L16
        r3.putOpt("local_time_ms", Long.valueOf(r5));     // Catch: Exception -> L16
        r3.putOpt("datetime", com.bytedance.sdk.openadsdk.icD.sUS.vG.format(new Date(r5)));     // Catch: Exception -> L16
        JSONObject r6 = new JSONObject();     // Catch: Exception -> L16
        Iterator<String> r7 = r4.keys();     // Catch: Exception -> L16
    L8:
        if (r7.hasNext() == false) goto L12;
        String r8 = r7.next();     // Catch: Exception -> L16
        if (TextUtils.equals(r8, "label") == true) goto L8;
        r6.putOpt(r8, r4.opt(r8));     // Catch: Exception -> L16
        goto L8
    L12:
        if (r12 == false) goto L14;
        r6.putOpt("_ad_staging_flag", 3);     // Catch: Exception -> L16
    L14:
        r3.putOpt("params", r6);     // Catch: Exception -> L16
        r1.add(new com.bytedance.sdk.openadsdk.icD.sUS(r2.pvs, r3));     // Catch: Exception -> L16
    L16:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("AdLogParamsGenerate", e.getMessage());
        goto L4
    L18:
        return r1;
    }

    public JSONObject pvs(List<com.bytedance.sdk.openadsdk.icD.pvs> r3, long r4, JSONObject r6, boolean r7) {
        JSONObject r0 = new JSONObject();
        pvs(r3.get(0), r7);     // Catch: JSONException -> L13
        r0.put("header", r6);     // Catch: JSONException -> L13
        JSONArray r8 = new JSONArray();     // Catch: JSONException -> L13
        Iterator<com.bytedance.sdk.openadsdk.icD.pvs> r5 = r3.iterator();     // Catch: JSONException -> L13
    L5:
        if (r5.hasNext() == false) goto L7;
        r8.put(r5.next().pvs(r7));     // Catch: JSONException -> L13
        goto L5
    L7:
        if (r7 == false) goto L10;
        r0.put("event_v3", r8);     // Catch: JSONException -> L13
        String r9 = "magic_tag";
        Object r10 = "ss_app_log";
    L9:
        r0.put(r9, r10);     // Catch: JSONException -> L13
        r0.put("_gen_time", r4);     // Catch: JSONException -> L13
        r0.put("local_time", r4 / 1000);     // Catch: JSONException -> L13
        goto L12
    L10:
        r9 = "event";
        r10 = r8;
    L12:
        return r0;
    }
}
