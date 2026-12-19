package com.bytedance.sdk.component.yiw.vG;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class NB {
    private static final Object Jd = null;
    private int NB;
    private Jd icD;
    private Context pvs;
    private boolean vG;

    static {
        Jd = new Object();
    }

    public NB(Context r1, boolean r2, int r3) {
        this.pvs = r1;
        this.vG = r2;
        this.NB = r3;
        this.icD = new Jd();
    }

    private Jd icD(JSONObject r10) {
        Jd r5 = new Jd();     // Catch: Throwable -> L45
        boolean r7 = true;
        if (r10.has("local_enable") == false) goto L11;
        if (r10.getInt("local_enable") != 0) goto L8;
        boolean r3 = false;
    L9:
        r5.pvs = r3;     // Catch: Throwable -> L45
        goto L11
    L8:
        r3 = true;
    L11:
        if (r10.has("probe_enable") == false) goto L17;
        if (r10.getInt("probe_enable") != 0) goto L15;
        r7 = false;
    L15:
        r5.icD = r7;     // Catch: Throwable -> L45
    L17:
        if (r10.has("local_host_filter") == false) goto L28;
        JSONArray r1 = r10.getJSONArray("local_host_filter");     // Catch: Throwable -> L45
        HashMap r2 = new HashMap();     // Catch: Throwable -> L45
        if (r1.length() <= 0) goto L27;
        int r4 = 0;
    L22:
        if (r4 >= r1.length()) goto L27;
        String r6 = r1.getString(r4);     // Catch: Throwable -> L45
        if (TextUtils.isEmpty(r6) == true) goto L26;
        r2.put(r6, 0);     // Catch: Throwable -> L45
    L26:
        r4 = r4 + 1;     // Catch: Throwable -> L45
    L27:
        r5.vG = r2;     // Catch: Throwable -> L45
    L30:
        if (r10.has("host_replace_map") == false) goto L42;
        JSONObject r0 = r10.getJSONObject("host_replace_map");     // Catch: Throwable -> L45
        HashMap r8 = new HashMap();     // Catch: Throwable -> L45
        if (r0.length() <= 0) goto L41;
        Iterator<String> r9 = r0.keys();     // Catch: Throwable -> L45
    L35:
        if (r9.hasNext() == false) goto L41;
        String r11 = r9.next();     // Catch: Throwable -> L45
        String r12 = r0.getString(r11);     // Catch: Throwable -> L45
        if (TextUtils.isEmpty(r11) == true) goto L35;
        if (TextUtils.isEmpty(r12) == true) goto L35;
        r8.put(r11, r12);     // Catch: Throwable -> L45
    L41:
        r5.Jd = r8;     // Catch: Throwable -> L45
    L43:
        r5.NB = r10.optInt("req_to_cnt", r5.NB);     // Catch: Throwable -> L45
        r5.sUS = r10.optInt("req_to_api_cnt", r5.sUS);     // Catch: Throwable -> L45
        r5.yiw = r10.optInt("req_to_ip_cnt", r5.yiw);     // Catch: Throwable -> L45
        r5.so = r10.optInt("req_err_cnt", r5.so);     // Catch: Throwable -> L45
        r5.Mxy = r10.optInt("req_err_api_cnt", r5.Mxy);     // Catch: Throwable -> L45
        r5.Wyp = r10.optInt("req_err_ip_cnt", r5.Wyp);     // Catch: Throwable -> L45
        r5.qh = r10.optInt("update_interval", r5.qh);     // Catch: Throwable -> L45
        r5.kj = r10.optInt("update_random_range", r5.kj);     // Catch: Throwable -> L45
        r5.Ju = r10.optString("http_code_black", r5.Ju);     // Catch: Throwable -> L45
        return r5;
    L42:
        r5.Jd = null;     // Catch: Throwable -> L45
        goto L43
    L28:
        r5.vG = null;     // Catch: Throwable -> L45
    L45:
        return null;
    }

    public void icD() {
        String r0 = com.bytedance.sdk.component.yiw.Jd.Jd.pvs(this.pvs, 1, this.NB);     // Catch: Throwable -> L12
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return;
    L5:
        Jd r1 = icD(new JSONObject(r0));     // Catch: Throwable -> L12
        if (r1 == null) goto L9;
        r1.toString();     // Catch: Throwable -> L12
    L9:
        if (r1 == null) goto L17;
        this.icD = r1;     // Catch: Throwable -> L12
        return;
    L17:
        return;
    L12:
        th = move-exception;
        th.getMessage();
    }

    public void pvs() {
        if (this.vG == true) goto L5;
        return;
    L5:
        String r0 = this.pvs.getSharedPreferences(so.pvs().pvs(this.NB).pvs(), 0).getString("tnc_config_str", null);
        if (TextUtils.isEmpty(r0) == false) goto L18;
        return;
    L18:
        Jd r1 = icD(new JSONObject(r0));     // Catch: Throwable -> L15
        if (r1 == null) goto L11;
        this.icD = r1;     // Catch: Throwable -> L15
    L11:
        if (r1 == null) goto L20;
        r1.toString();     // Catch: Throwable -> L15
        return;
    L20:
        return;
    L15:
        th = move-exception;
        th.getMessage();
    }

    public void pvs(JSONObject r11) {
        if (this.vG == true) goto L5;
        return;
    L5:
        so.pvs().pvs(this.NB).NB();
    L60:
        this.icD = new Jd();     // Catch: Throwable -> L69
        monitor-enter(Jd);
        this.pvs.getSharedPreferences(so.pvs().pvs(this.NB).pvs(), 0).edit().putString("tnc_config_str", "").apply();     // Catch: Throwable -> L66
        com.bytedance.sdk.component.yiw.Jd.Jd.pvs(this.pvs, 1, "", this.NB);     // Catch: Throwable -> L66
        return;
    L66:
        th = move-exception;
        throw th;
    L69:
        th = move-exception;
        monitor-enter(Jd);
        this.pvs.getSharedPreferences(so.pvs().pvs(this.NB).pvs(), 0).edit().putString("tnc_config_str", "").apply();     // Catch: Throwable -> L75
        com.bytedance.sdk.component.yiw.Jd.Jd.pvs(this.pvs, 1, "", this.NB);     // Catch: Throwable -> L75
        throw th;
    L75:
        th = move-exception;
        throw th;
    L7:
        if (r11.optInt("ttnet_url_dispatcher_enabled", 0) <= 0) goto L9;
        boolean r3 = true;
    L10:
        JSONArray r4 = r11.optJSONArray("ttnet_dispatch_actions");     // Catch: Throwable -> L60
        JSONObject r5 = null;
        if (so.pvs().pvs(this.NB).vG() == false) goto L30;
        if (r3 == false) goto L30;
        if (r4 == null) goto L30;
        ArrayList r6 = new ArrayList();     // Catch: Throwable -> L60
        int r7 = 0;
    L16:
        if (r7 >= r4.length()) goto L22;
        JSONObject r8 = ((JSONObject) r4.get(r7)).getJSONObject(RemoteMessageConst.MessageBody.PARAM);     // Catch: Throwable -> L60
        if (r8.optString("service_name", "").equals("idc_selection") == false) goto L20;
        r6.add(r8.getJSONObject("strategy_info"));     // Catch: Throwable -> L60
    L20:
        r7 = r7 + 1;     // Catch: Throwable -> L60
        goto L16
    L22:
        if (r6.isEmpty() == true) goto L30;
        r5 = new JSONObject();     // Catch: Throwable -> L60
        Iterator r9 = r6.iterator();     // Catch: Throwable -> L60
    L25:
        if (r9.hasNext() == false) goto L30;
        JSONObject r10 = (JSONObject) r9.next();     // Catch: Throwable -> L60
        Iterator<String> r12 = r10.keys();     // Catch: Throwable -> L60
    L28:
        if (r12.hasNext() == false) goto L25;
        String r13 = r12.next();     // Catch: Throwable -> L60
        r5.put(r13, r10.getString(r13));     // Catch: Throwable -> L60
    L30:
        JSONObject r14 = r11.optJSONObject("tnc_config");     // Catch: Throwable -> L60
        if (r14 != null) goto L33;
        if (r5 != null) goto L33;
    L38:
        Jd r15 = icD(r14);     // Catch: Throwable -> L60
        if (r15 == null) goto L42;
        r15.toString();     // Catch: Throwable -> L60
    L42:
        if (r15 != null) goto L51;
        Object r16 = Jd;
        monitor-enter(r16);
        this.pvs.getSharedPreferences(so.pvs().pvs(this.NB).pvs(), 0).edit().putString("tnc_config_str", "").apply();     // Catch: Throwable -> L48
        com.bytedance.sdk.component.yiw.Jd.Jd.pvs(this.pvs, 1, "", this.NB);     // Catch: Throwable -> L48
        monitor-exit(r16);     // Catch: Throwable -> L48
        return;
    L48:
        th = move-exception;
        throw th;
    L51:
        this.icD = r15;     // Catch: Throwable -> L60
        String r17 = r14.toString();     // Catch: Throwable -> L60
        Object r0 = Jd;
        monitor-enter(r0);
        this.pvs.getSharedPreferences(so.pvs().pvs(this.NB).pvs(), 0).edit().putString("tnc_config_str", r17).apply();     // Catch: Throwable -> L57
        com.bytedance.sdk.component.yiw.Jd.Jd.pvs(this.pvs, 1, r17, this.NB);     // Catch: Throwable -> L57
        monitor-exit(r0);     // Catch: Throwable -> L57
        return;
    L57:
        th = move-exception;
        throw th;
    L33:
        if (r14 != null) goto L36;
        r14 = new JSONObject();     // Catch: Throwable -> L60
    L35:
        r14.put("host_replace_map", r5);     // Catch: Throwable -> L60
        goto L38
    L36:
        if (r5 == null) goto L38;
    L9:
        r3 = false;
        goto L10
    }

    public Jd vG() {
        return this.icD;
    }
}
