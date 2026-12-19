package com.bytedance.sdk.openadsdk.Wyp.pvs;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.JProtect;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.component.utils.mnm;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.Wyp.pvs.Jd;
import com.bytedance.sdk.openadsdk.core.so;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Jd<T extends Jd> implements vG {
    private final String Jd;
    private String Mxy;
    private long NB;
    private String Wyp;
    private String icD;
    private String kj;
    private String pvs;
    private String qh;
    private int sUS;
    private int so;
    private String vG;
    private String yiw;

    public Jd() {
        this.Jd = BuildConfig.VERSION_NAME;
        this.NB = System.currentTimeMillis() / 1000;
        this.sUS = 0;
        this.so = 0;
    }

    @JProtect
    private JSONObject bNS() {
        JSONObject r0 = new JSONObject();
        r0.put("os", 1);     // Catch: Throwable -> L5
        r0.put("model", Build.MODEL);     // Catch: Throwable -> L5
        r0.put("vendor", Build.MANUFACTURER);     // Catch: Throwable -> L5
        r0.put("package_name", jlb.NB());     // Catch: Throwable -> L5
        r0.put("ua", jlb.vG());     // Catch: Throwable -> L5
        r0.put("gaid", com.com.bytedance.overseas.sdk.icD.pvs.pvs().icD());     // Catch: Throwable -> L5
    L4:
        return r0;
    }

    public static Jd<Jd> icD() {
        return new Jd();
    }

    private T mnm() {
        return this;
    }

    public String IP() {
        return this.kj;
    }

    public T Jd(String r1) {
        this.vG = r1;
        return (T) mnm();
    }

    public String Jd() {
        return this.qh;
    }

    public String Ju() {
        return this.Wyp;
    }

    public int Mxy() {
        return this.sUS;
    }

    public T NB(String r1) {
        this.yiw = r1;
        return (T) mnm();
    }

    public String NB() {
        return this.icD;
    }

    public String Wyp() {
        return this.yiw;
    }

    public T icD(int r1) {
        this.so = r1;
        return (T) mnm();
    }

    public T icD(String r1) {
        this.qh = r1;
        return (T) mnm();
    }

    public String kj() {
        return this.Mxy;
    }

    public T pvs(int r1) {
        this.sUS = r1;
        return (T) mnm();
    }

    public T pvs(String r1) {
        this.pvs = r1;
        return (T) mnm();
    }

    @Override // com.bytedance.sdk.openadsdk.Wyp.pvs.vG
    @JProtect
    public JSONObject pvs() {
        JSONObject r0 = new JSONObject();
        r0.put("ad_sdk_version", yiw());     // Catch: Throwable -> L46
        r0.put("app_version", jlb.yiw());     // Catch: Throwable -> L46
        r0.put("timestamp", so());     // Catch: Throwable -> L46
        r0.put("conn_type", mnm.icD(com.bytedance.sdk.openadsdk.core.mnm.pvs()));     // Catch: Throwable -> L46
        if (TextUtils.isEmpty(so.icD().Jd()) == false) goto L6;
        String r2 = "";
    L7:
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, r2);     // Catch: Throwable -> L46
        r0.put("device_info", bNS());     // Catch: Throwable -> L46
        if (TextUtils.isEmpty(vG()) == true) goto L10;
        r0.put("type", vG());     // Catch: Throwable -> L46
    L10:
        r0.put("error_code", qh());     // Catch: Throwable -> L46
        if (TextUtils.isEmpty(kj()) == true) goto L14;
        r0.put("error_msg", kj());     // Catch: Throwable -> L46
    L14:
        if (TextUtils.isEmpty(NB()) == true) goto L17;
        r0.put("rit", NB());     // Catch: Throwable -> L46
    L17:
        if (TextUtils.isEmpty(sUS()) == true) goto L20;
        r0.put("creative_id", sUS());     // Catch: Throwable -> L46
    L20:
        if (Mxy() <= 0) goto L23;
        r0.put("adtype", Mxy());     // Catch: Throwable -> L46
    L23:
        if (TextUtils.isEmpty(Wyp()) == true) goto L26;
        r0.put("req_id", Wyp());     // Catch: Throwable -> L46
    L26:
        if (TextUtils.isEmpty(Ju()) == true) goto L28;
        r0.put("extra", Ju());     // Catch: Throwable -> L46
    L28:
        String r1 = Jd();     // Catch: Throwable -> L46
        JSONObject r3 = null;
        if (TextUtils.isEmpty(r1) == false) goto L51;
        r3 = new JSONObject();     // Catch: Throwable -> L46
    L36:
        if (r3 == null) goto L40;
        r3.put("os_version_int", Build.VERSION.SDK_INT);     // Catch: Throwable -> L46
        r1 = r3.toString();     // Catch: Throwable -> L46
    L38:
        r0.put("event_extra", r1);     // Catch: Throwable -> L46
    L43:
        if (TextUtils.isEmpty(IP()) == true) goto L48;
        r0.put("duration", IP());     // Catch: Throwable -> L46
    L48:
        return r0;
    L40:
        if (TextUtils.isEmpty(r1) == true) goto L43;
    L51:
        r3 = new JSONObject(r1);     // Catch: Exception -> L34 Throwable -> L46
        goto L36
    L6:
        r2 = so.icD().Jd();     // Catch: Throwable -> L46
    L46:
        th = move-exception;
        Ju.pvs("LogStatsBase", th.getMessage());
        goto L48
    }

    public int qh() {
        return this.so;
    }

    public T sUS(String r1) {
        this.Mxy = r1;
        return (T) mnm();
    }

    public String sUS() {
        return this.vG;
    }

    public long so() {
        return this.NB;
    }

    public T so(String r1) {
        this.kj = r1;
        return (T) mnm();
    }

    public T vG(String r1) {
        this.icD = r1;
        return (T) mnm();
    }

    public String vG() {
        return this.pvs;
    }

    public T yiw(String r1) {
        this.Wyp = r1;
        return (T) mnm();
    }

    public String yiw() {
        if (TextUtils.isEmpty(BuildConfig.VERSION_NAME) == false) goto L6;
        return "";
    L6:
        return BuildConfig.VERSION_NAME;
    }
}
