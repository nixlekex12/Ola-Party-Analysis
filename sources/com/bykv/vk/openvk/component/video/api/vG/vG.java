package com.bykv.vk.openvk.component.video.api.vG;

import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.android.HwBuildEx;
import java.io.Serializable;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class vG implements Serializable {
    private String IP;
    public int Jd;
    private int Ju;
    private int Mxy;
    private icD NB;
    private int OT;
    private int Wyp;
    private JSONObject ZhG;
    private long bNS;
    private int cR;
    public int icD;
    private int kj;
    private boolean mnm;
    private int ny;
    public String pvs;
    private String qh;
    private int rCZ;
    private icD sUS;
    private int so;
    private int uc;
    private boolean vA;
    public final HashMap<String, Object> vG;
    private String yiw;
    private int zM;

    public vG(String r2, icD r3, icD r4, int r5, int r6) {
        this.so = 204800;
        this.vG = new HashMap();
        this.uc = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
        this.rCZ = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
        this.OT = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
        this.ny = 0;
        this.ZhG = new JSONObject();
        this.yiw = r2;
        this.NB = r3;
        this.sUS = r4;
        this.cR = r5;
        this.zM = r6;
    }

    public String IP() {
        if (qh() == true) goto L5;
        icD r0 = this.NB;
        if (r0 != null) goto L9;
        return null;
    L9:
        return r0.IP();
    L5:
        return this.sUS.IP();
    }

    public void Jd(int r1) {
        this.uc = r1;
    }

    public void Jd(String r1) {
        this.pvs = r1;
    }

    public boolean Jd() {
        return this.vA;
    }

    public String Ju() {
        if (qh() == true) goto L5;
        icD r0 = this.NB;
        if (r0 != null) goto L9;
        return null;
    L9:
        return r0.qh();
    L5:
        return this.sUS.qh();
    }

    public long Mxy() {
        if (qh() == true) goto L5;
        icD r0 = this.NB;
        if (r0 != null) goto L9;
        return 0;
    L9:
        return r0.NB();
    L5:
        return this.sUS.NB();
    }

    public int NB() {
        return this.kj;
    }

    public synchronized Object NB(String r2) {
        monitor-enter(this);
        Object r3 = this.vG.get(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public void NB(int r1) {
        this.rCZ = r1;
    }

    public boolean Wyp() {
        if (qh() == true) goto L5;
        icD r0 = this.NB;
        if (r0 != null) goto L9;
        return true;
    L9:
        return r0.rCZ();
    L5:
        return this.sUS.rCZ();
    }

    public int bNS() {
        return this.cR;
    }

    public int cR() {
        return this.OT;
    }

    public String icD() {
        return this.yiw;
    }

    public void icD(int r1) {
        this.Ju = r1;
    }

    public void icD(String r1) {
        this.qh = r1;
    }

    public float kj() {
        if (qh() == true) goto L5;
        icD r0 = this.NB;
        if (r0 != null) goto L9;
        return -1.0f;
    L9:
        return r0.so();
    L5:
        return this.sUS.so();
    }

    public int mnm() {
        return this.uc;
    }

    public int pvs() {
        return this.ZhG.optInt("pitaya_cache_size", 0);
    }

    public void pvs(int r1) {
        this.kj = r1;
    }

    public void pvs(long r1) {
        this.bNS = r1;
    }

    public void pvs(String r1) {
        this.yiw = r1;
    }

    public synchronized void pvs(String r2, Object r3) {
        monitor-enter(this);
        this.vG.put(r2, r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public void pvs(boolean r1) {
        this.mnm = r1;
    }

    public boolean qh() {
        if (this.zM != 1) goto L16;
        icD r0 = this.sUS;
        if (r0 == null) goto L16;
        if (TextUtils.isEmpty(r0.qh()) == true) goto L16;
        if (com.bykv.vk.openvk.component.video.api.vG.sUS() != 2) goto L14;
        if (Build.VERSION.SDK_INT < 26) goto L16;
        return true;
    L14:
        if (this.cR != 1) goto L16;
        return true;
    L16:
        return false;
    }

    public icD rCZ() {
        return this.sUS;
    }

    public int sUS() {
        return this.Ju;
    }

    public void sUS(int r1) {
        this.OT = r1;
    }

    public boolean so() {
        return this.mnm;
    }

    public icD uc() {
        return this.NB;
    }

    public int vA() {
        return this.rCZ;
    }

    public int vG() {
        if (qh() == true) goto L5;
        icD r0 = this.NB;
        if (r0 != null) goto L9;
        return 0;
    L9:
        return r0.bNS();
    L5:
        return this.sUS.bNS();
    }

    public void vG(int r1) {
        this.icD = r1;
    }

    public void vG(String r1) {
        this.IP = r1;
    }

    public long yiw() {
        return this.bNS;
    }

    public void yiw(int r1) {
        this.ny = r1;
    }

    public int zM() {
        return this.ny;
    }
}
