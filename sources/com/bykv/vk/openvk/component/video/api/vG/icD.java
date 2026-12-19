package com.bykv.vk.openvk.component.video.api.vG;

import android.text.TextUtils;
import com.huawei.hms.adapter.internal.CommonCode;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class icD {
    private float IP;
    private double Jd;
    private int Ju;
    private String Mxy;
    private String NB;
    private String Wyp;
    private int bNS;
    private int cR;
    private int icD;
    private int kj;
    private int mnm;
    private int pvs;
    private double qh;
    private String sUS;
    private String so;
    private int uc;
    private int vA;
    private long vG;
    private String yiw;
    private int zM;

    public icD() {
        this.IP = -1.0f;
        this.zM = 307200;
        this.uc = 1;
    }

    public String IP() {
        if (TextUtils.isEmpty(this.Wyp) == false) goto L6;
        this.Wyp = com.bykv.vk.openvk.component.video.api.sUS.icD.pvs(this.yiw);
    L6:
        return this.Wyp;
    }

    public int Jd() {
        return this.Ju;
    }

    public void Jd(int r1) {
        this.Ju = r1;
    }

    public void Jd(String r1) {
        this.so = r1;
    }

    public String Ju() {
        return this.Mxy;
    }

    public String Mxy() {
        return this.NB;
    }

    public void Mxy(int r1) {
        this.mnm = r1;
    }

    public long NB() {
        return this.vG;
    }

    public void NB(int r1) {
        this.zM = r1;
    }

    public void NB(String r1) {
        this.Mxy = r1;
    }

    public int OT() {
        return this.uc;
    }

    public String Wyp() {
        return this.sUS;
    }

    public void Wyp(int r2) {
        this.uc = Math.min(4, Math.max(1, r2));
    }

    public int bNS() {
        if (this.zM >= 0) goto L5;
        this.zM = 307200;
    L5:
        long r0 = this.zM;
        long r2 = this.vG;
        if (r0 <= r2) goto L9;
        this.zM = (int) r2;
    L9:
        return this.zM;
    }

    public JSONObject cR() {
        JSONObject r0 = new JSONObject();
        r0.put("cover_height", icD());     // Catch: Exception -> L7
        r0.put("cover_url", Wyp());     // Catch: Exception -> L7
        r0.put("cover_width", vG());     // Catch: Exception -> L7
        r0.put("endcard", kj());     // Catch: Exception -> L7
        r0.put("file_hash", IP());     // Catch: Exception -> L7
        r0.put(CommonCode.MapKey.HAS_RESOLUTION, Mxy());     // Catch: Exception -> L7
        r0.put("size", NB());     // Catch: Exception -> L7
        r0.put("video_duration", sUS());     // Catch: Exception -> L7
        r0.put("video_url", qh());     // Catch: Exception -> L7
        r0.put("playable_download_url", Ju());     // Catch: Exception -> L7
        r0.put("if_playable_loading_show", zM());     // Catch: Exception -> L7
        r0.put("remove_loading_page_type", uc());     // Catch: Exception -> L7
        r0.put("fallback_endcard_judge", pvs());     // Catch: Exception -> L7
        r0.put("video_preload_size", bNS());     // Catch: Exception -> L7
        r0.put("reward_video_cached_type", mnm());     // Catch: Exception -> L7
        r0.put("execute_cached_type", vA());     // Catch: Exception -> L7
        r0.put("endcard_render", Jd());     // Catch: Exception -> L7
        r0.put("replay_time", OT());     // Catch: Exception -> L7
        r0.put("play_speed_ratio", so());     // Catch: Exception -> L7
        if (yiw() <= 0.0d) goto L6;
        r0.put("start", yiw());     // Catch: Exception -> L7
    L6:
        return r0;
    }

    public int icD() {
        return this.pvs;
    }

    public void icD(int r1) {
        this.pvs = r1;
    }

    public void icD(String r1) {
        this.sUS = r1;
    }

    public String kj() {
        return this.so;
    }

    public int mnm() {
        return this.vA;
    }

    public int pvs() {
        return this.kj;
    }

    public void pvs(double r1) {
        this.Jd = r1;
    }

    public void pvs(int r1) {
        this.kj = r1;
    }

    public void pvs(long r1) {
        this.vG = r1;
    }

    public void pvs(String r1) {
        this.NB = r1;
    }

    public String qh() {
        return this.yiw;
    }

    public boolean rCZ() {
        if (this.vA != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public double sUS() {
        return this.Jd;
    }

    public void sUS(int r1) {
        this.vA = r1;
    }

    public void sUS(String r1) {
        this.Wyp = r1;
    }

    public float so() {
        return this.IP;
    }

    public void so(int r1) {
        this.bNS = r1;
    }

    public int uc() {
        return this.mnm;
    }

    public int vA() {
        return this.cR;
    }

    public int vG() {
        return this.icD;
    }

    public void vG(int r1) {
        this.icD = r1;
    }

    public void vG(String r1) {
        this.yiw = r1;
    }

    public double yiw() {
        return this.qh;
    }

    public void yiw(int r1) {
        this.cR = r1;
    }

    public int zM() {
        return this.bNS;
    }
}
