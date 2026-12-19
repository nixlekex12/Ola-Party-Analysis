package com.bytedance.sdk.openadsdk.core.settings;

import com.facebook.ads.AdError;
import com.google.android.gms.common.ConnectionResult;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class icD {
    public int CvL;
    public int Gp;
    public int IP;
    public int Jd;
    public int Ju;
    public int Mxy;
    public int NB;
    public int OT;
    public long OhP;
    public int Pj;
    public String SE;
    public int Wyp;
    public int ZhG;
    public boolean ae;
    public int bNS;
    public int cR;
    public boolean cRf;
    public int dX;
    public int dx;
    public int dyT;
    public JSONObject ea;
    public boolean gA;
    public int gSd;
    public int icD;
    public String jhZ;
    public boolean jlb;
    public int kj;
    public int mnm;
    public List<String> ny;
    public int od;
    public String pvs;
    public int qD;
    public int qh;
    public boolean rCZ;
    public int sP;
    public int sUS;
    public int so;
    public List<so> sq;
    public int uc;
    public int vA;
    public int vG;
    public List<so> yWX;
    public int yiw;
    public int zM;

    public icD(String r5, int r6) {
        this.icD = 1;
        this.vG = 1;
        this.Jd = 2;
        this.NB = 1;
        this.sUS = 100;
        this.so = 2;
        this.Mxy = 1;
        this.Wyp = 3;
        this.qh = 30;
        this.kj = 30;
        this.Ju = 1;
        this.IP = 1;
        this.bNS = 2;
        this.mnm = ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED;
        this.vA = 2;
        this.cR = 3500;
        this.uc = 5;
        this.ZhG = 2;
        this.dyT = -1;
        this.Gp = 5;
        this.ae = true;
        this.Pj = -1;
        this.sP = 60000;
        this.gSd = 2;
        this.qD = 1000;
        this.od = 1;
        this.yWX = new ArrayList();
        this.sq = new ArrayList();
        this.ea = new JSONObject();
        this.pvs = r5;
        this.vG = r6;
    }

    public icD(JSONObject r25) {
        this.icD = 1;
        this.vG = 1;
        this.Jd = 2;
        this.NB = 1;
        this.sUS = 100;
        this.so = 2;
        this.Mxy = 1;
        this.Wyp = 3;
        this.qh = 30;
        this.kj = 30;
        this.Ju = 1;
        this.IP = 1;
        this.bNS = 2;
        this.mnm = ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED;
        this.vA = 2;
        this.cR = 3500;
        this.uc = 5;
        this.ZhG = 2;
        this.dyT = -1;
        this.Gp = 5;
        this.ae = true;
        this.Pj = -1;
        this.sP = 60000;
        this.gSd = 2;
        this.qD = 1000;
        this.od = 1;
        this.yWX = new ArrayList();
        this.sq = new ArrayList();
        new JSONObject();
        this.ea = r25;
        if (r25 != null) goto L5;
        return;
    L5:
        this.pvs = r25.optString("code_id");
        this.icD = r25.optInt("auto_play", 1);
        this.Pj = r25.optInt("endcard_close_time", -1);
        this.vG = r25.optInt("voice_control", 1);
        this.Jd = r25.optInt("rv_preload", 2);
        this.NB = r25.optInt("nv_preload", 1);
        int r14 = 0;
        this.sUS = Math.min(100, Math.max(0, r25.optInt("proportion_watching", 100)));
        this.yiw = r25.optInt("skip_time_displayed", 0);
        this.so = r25.optInt("video_skip_result", 2);
        this.Mxy = r25.optInt("reg_creative_control", 1);
        this.Wyp = r25.optInt("play_bar_show_time", 3);
        int r4 = r25.optInt("rv_skip_time", 30);
        this.qh = r4;
        if (r4 >= 0) goto L8;
        this.qh = 30;
    L8:
        this.Ju = r25.optInt("voice_control", 2);
        this.IP = r25.optInt("if_show_win", 1);
        this.bNS = r25.optInt("sp_preload", 2);
        this.mnm = r25.optInt("stop_time", ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED);
        this.vA = r25.optInt("native_playable_delay", 2);
        this.cR = r25.optInt("time_out_control", -1);
        this.dyT = r25.optInt("playable_close_time", -1);
        this.zM = r25.optInt("playable_reward_type", 0);
        this.OT = r25.optInt("reward_is_callback", 0);
        int r5 = r25.optInt("iv_skip_time", 5);
        this.uc = r5;
        if (r5 >= 0) goto L11;
        this.uc = 5;
    L11:
        pvs(r25.optJSONArray("parent_tpl_ids"));
        this.ZhG = r25.optInt("slot_type", 2);
        this.rCZ = r25.optBoolean("close_on_click", false);
        this.dX = r25.optInt("allow_system_back", 0);
        this.CvL = r25.optInt("splash_skip_time", 0);
        this.Gp = r25.optInt("splash_image_count_down_time", 5);
        this.gA = r25.optBoolean("splash_count_down_time_off", false);
        this.jlb = r25.optBoolean("splash_close_on_click", false);
        int r6 = r25.optInt("splash_load_strategy", 0);
        this.dx = r6;
        if (r6 < 0) goto L14;
        if (r6 > 1) goto L14;
    L15:
        this.ae = r25.optBoolean("allow_mediaview_click", true);
        int r7 = r25.optInt("total_time_out", 60000);
        this.sP = r7;
        if (r7 > 0) goto L18;
    L19:
        this.sP = 60000;
    L20:
        int r8 = r25.optInt("req_parallel_num", 2);
        this.gSd = r8;
        if (r8 > 0) goto L23;
    L24:
        this.gSd = 2;
    L25:
        this.qD = r25.optInt("bidding_token_tmax", 1000);
        int r9 = r25.optInt("ad_load_type", 1);
        this.od = r9;
        if (r9 <= 0) goto L28;
        if (r9 > 2) goto L28;
    L29:
        boolean r10 = r25.optBoolean("is_mediation", false);
        this.cRf = r10;
        if (r10 == false) goto L56;
        mnm.Lxj().Zm();
        ArrayList r11 = new ArrayList();
        ArrayList r12 = new ArrayList();
        JSONArray r13 = r25.optJSONArray("mediation_config");
    L33:
        if (r14 >= r13.length()) goto L54;
        JSONObject r15 = r13.optJSONObject(r14);
        String r16 = r15.optString("adn_name");
        String r17 = r15.optString("adn_slot_id");
        int r18 = r15.optInt("ad_expired_time", 3600000);
        int r19 = r15.optInt("req_bidding_type", 2);
        String r20 = r15.optString("rit_cpm");
        int r21 = r15.optInt("show_sort");
        int r110 = r15.optInt("layer_time_out", AdError.SERVER_ERROR_CODE);
        if (r110 <= 0) goto L39;
        if (r110 > 60000) goto L39;
        int r22 = r110;
    L40:
        JSONObject r23 = r15.optJSONObject("server_params");
        if (r19 == 2) goto L43;
        if (r19 != 0) goto L53;
        if (r23 != null) goto L51;
        String r24 = "";
    L52:
        r12.add(new so(r16, r17, r18, r19, r20, r21, r22, r24));
        goto L53
    L51:
        r24 = r23.toString();
    L53:
        r14 = r14 + 1;
        goto L33
    L43:
        if (r23 != null) goto L45;
        String r26 = "";
    L46:
        r11.add(new so(r16, r17, r18, r19, r20, r21, r22, r26));
        goto L53
    L45:
        r26 = r23.toString();
    L39:
        r22 = AdError.SERVER_ERROR_CODE;
        goto L40
    L54:
        this.yWX = r11;
        this.sq = r12;
        Collections.sort(r11);
        Collections.sort(this.sq);
    L56:
        if (pvs(this.vG) == true) goto L59;
        this.vG = 1;
    L59:
        if (pvs(this.Ju) == true) goto L61;
        this.Ju = 1;
    L61:
        this.OhP = r25.optLong("waterfall_id");
        String r2 = r25.optString("waterfall_version");
        this.jhZ = r2;
        this.SE = r2;
        this.kj = r25.optInt("multi_rv_skip_time", 30);
        return;
    L28:
        this.od = 1;
        goto L29
    L23:
        if (r8 <= 4) goto L25;
    L18:
        if (r7 <= 1800000) goto L20;
    L14:
        this.dx = 0;
        goto L15
    }

    private static boolean pvs(int r2) {
        if (r2 != 1) goto L5;
    L9:
        return true;
    L5:
        if (r2 == 2) goto L9;
        return false;
    }

    public void pvs(JSONArray r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.length() == 0) goto L16;
        this.ny = new ArrayList();
        int r0 = 0;
    L13:
        if (r0 >= r4.length()) goto L18;
        this.ny.add(r4.get(r0).toString());     // Catch: Exception -> L12
        r0 = r0 + 1;
        goto L13
    L18:
        return;
    L17:
        return;
    }
}
