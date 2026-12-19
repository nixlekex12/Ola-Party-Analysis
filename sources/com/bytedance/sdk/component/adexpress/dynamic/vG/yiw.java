package com.bytedance.sdk.component.adexpress.dynamic.vG;

import android.graphics.Color;
import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.Jd.qh;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class yiw {
    private sUS Jd;
    private NB NB;
    public String icD;
    public int pvs;
    private String sUS;
    public JSONObject vG;

    public yiw(NB r3) {
        this.NB = r3;
        this.pvs = r3.pvs();
        this.icD = r3.vG();
        this.vG = r3.NB().HWd();
        this.sUS = r3.Jd();
        if (com.bytedance.sdk.component.adexpress.Jd.vG() != 1) goto L5;
        sUS r0 = r3.yiw();
    L6:
        this.Jd = r0;
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L10;
        this.Jd = r3.NB();
        return;
    L10:
        return;
    L5:
        r0 = r3.NB();
        goto L6
    }

    private boolean UYh() {
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L6;
        return false;
    L6:
        if (TextUtils.isEmpty(this.icD) == true) goto L10;
        if (this.icD.contains("adx:") == false) goto L10;
        return true;
    L10:
        if (qh.icD() == true) goto L14;
        return false;
    L14:
        return true;
    }

    public static float[] icD(String r8) {
        String[] r9 = r8.substring(r8.indexOf("(") + 1, r8.indexOf(")")).split(",");
        if (r9 == null) goto L9;
        if (r9.length != 4) goto L9;
        return new float[]{Float.parseFloat(r9[0]), Float.parseFloat(r9[1]), Float.parseFloat(r9[2]), Float.parseFloat(r9[3])};
    L9:
        return new float[]{0.0f, 0.0f, 0.0f, 0.0f};
    }

    public static int pvs(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L6;
        return -16777216;
    L6:
        if (r5.equals("transparent") == false) goto L9;
        return 0;
    L9:
        if (r5.charAt(0) != '#') goto L15;
        if (r5.length() != 7) goto L15;
        return Color.parseColor(r5);
    L15:
        if (r5.charAt(0) != '#') goto L21;
        if (r5.length() != 9) goto L21;
        return Color.parseColor(r5);
    L21:
        if (r5.startsWith("rgba") == true) goto L23;
        return -16777216;
    L23:
        String[] r6 = r5.substring(r5.indexOf("(") + 1, r5.indexOf(")")).split(",");
        if (r6 != null) goto L32;
    L31:
        return -16777216;
    L32:
    L30:
        return 0;
    L26:
        if (r6.length != 4) goto L31;
        float r0 = Float.parseFloat(r6[0]);     // Catch: NumberFormatException -> L30
        float r1 = Float.parseFloat(r6[1]);     // Catch: NumberFormatException -> L30
        float r3 = Float.parseFloat(r6[2]);     // Catch: NumberFormatException -> L30
        return ((((((int) ((Float.parseFloat(r6[3]) * 255.0f) + 0.5f)) << 24) | (((int) r0) << 16)) | (((int) r1) << 8)) | ((int) r3)) | 0;
    }

    private boolean rcB() {
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L12;
        if (this.NB.icD().contains("logo-union") == false) goto L7;
    L10:
        return true;
    L7:
        if (this.NB.icD().contains("logounion") == true) goto L10;
        if (this.NB.icD().contains("logoad") == true) goto L10;
    L12:
        if ("logo-union".equals(this.NB.icD()) == false) goto L14;
    L20:
        return true;
    L14:
        if ("logounion".equals(this.NB.icD()) == true) goto L20;
        if ("logoad".equals(this.NB.icD()) == true) goto L20;
        return false;
    }

    public boolean Ayu() {
        return this.Jd.EFw();
    }

    public boolean BSi() {
        return this.Jd.ig();
    }

    public double Ca() {
        return this.Jd.sP();
    }

    public int CjQ() {
        return this.Jd.wjr();
    }

    public int CvL() {
        String r0 = this.Jd.qD();
        if ("skip-with-time-skip-btn".equals(this.NB.icD()) == false) goto L5;
        return 6;
    L5:
        if ("skip".equals(this.NB.icD()) == false) goto L7;
        return 6;
    L7:
        if (TextUtils.equals("skip-with-countdowns-skip-btn", this.NB.icD()) == false) goto L10;
        return 6;
    L10:
        if ("skip-with-time-countdown".equals(this.NB.icD()) == false) goto L12;
    L65:
        return 0;
    L12:
        if ("skip-with-time".equals(this.NB.icD()) == true) goto L65;
        if (this.pvs != 10) goto L21;
        if (TextUtils.equals(this.Jd.od(), "click") == false) goto L21;
        return 5;
    L21:
        if (rcB() == false) goto L26;
        if (UYh() == false) goto L26;
        return 0;
    L26:
        if (rcB() == false) goto L29;
        return 7;
    L29:
        if ("feedback-dislike".equals(this.NB.icD()) == false) goto L33;
        return 3;
    L33:
        if (TextUtils.isEmpty(r0) == true) goto L65;
        if (r0.equals("none") == true) goto L65;
        if (r0.equals("video") == true) goto L56;
        if (this.NB.pvs() != 7) goto L45;
        if (TextUtils.equals(r0, "normal") == true) goto L56;
    L45:
        if (r0.equals("normal") == false) goto L49;
        return 1;
    L49:
        if (r0.equals("creative") == false) goto L52;
        return 2;
    L52:
        if ("slide".equals(this.Jd.od()) == false) goto L54;
        return 2;
    L54:
        return 0;
    L56:
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == true) goto L58;
        return 4;
    L58:
        if (this.NB.NB() != null) goto L60;
        return 4;
    L60:
        if (this.NB.NB().BiC() == false) goto L69;
        return 11;
    L69:
        return 4;
    }

    public int Cwg() {
        return this.Jd.dx();
    }

    public int Gp() {
        return pvs(this.Jd.ny());
    }

    public String HWd() {
        return this.Jd.LHy();
    }

    public double IP() {
        return this.Jd.zM();
    }

    public int Jd() {
        return (int) this.Jd.mnm();
    }

    public double Ju() {
        if (this.pvs == 11) goto L10;
    L8:
        return -1.0d;
    L10:
        double r3 = Double.parseDouble(this.icD);     // Catch: NumberFormatException -> L9
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L7;
        return r3;
    L7:
        return (int) r3;
    }

    public String MY() {
        return this.Jd.dyT();
    }

    public int Mxy() {
        int r0 = so();
        if (r0 != 4) goto L7;
        return 17;
    L7:
        if (r0 != 3) goto L10;
        return 8388613;
    L10:
        return 8388611;
    }

    public float NB() {
        return this.Jd.cR();
    }

    public boolean OT() {
        return this.Jd.SE();
    }

    public int OhP() {
        return this.Jd.tQ();
    }

    public String OyE() {
        return this.Jd.Mnp();
    }

    public int Pj() {
        return this.Jd.Jd();
    }

    public boolean SE() {
        return this.Jd.mRq();
    }

    public boolean Wby() {
        return this.Jd.ig();
    }

    public String Wyp() {
        int r0 = this.pvs;
        if (r0 == 2) goto L10;
        if (r0 == 13) goto L10;
        return "";
    L10:
        return this.icD;
    }

    public String Ye() {
        return this.Jd.pR();
    }

    public String ZhG() {
        return this.Jd.qD();
    }

    public int Zm() {
        return this.Jd.Tdd();
    }

    public int ZsW() {
        return this.Jd.SJ();
    }

    public double ae() {
        return this.Jd.so();
    }

    public float bNS() {
        return this.Jd.qh();
    }

    public double cGU() {
        return this.Jd.cRf();
    }

    public int cR() {
        return this.Jd.GcG();
    }

    public int cRf() {
        return this.Jd.Mxy();
    }

    public String cnN() {
        return this.Jd.ae();
    }

    public long dX() {
        return this.Jd.zn();
    }

    public int dx() {
        return this.Jd.NB();
    }

    public String dyT() {
        return this.Jd.mo();
    }

    public int ea() {
        return this.Jd.Irm();
    }

    public int elv() {
        return this.Jd.AEt();
    }

    public int gA() {
        return this.Jd.vG();
    }

    public String gSd() {
        return this.Jd.od();
    }

    public int icD() {
        return (int) this.Jd.vA();
    }

    public String jhZ() {
        return this.Jd.gSd();
    }

    public int jlb() {
        return this.Jd.icD();
    }

    public String joF() {
        return this.Jd.qVe();
    }

    public String kj() {
        return this.sUS;
    }

    public int mnm() {
        return pvs(this.Jd.dX());
    }

    public int neB() {
        return this.Jd.Pj();
    }

    public int ny() {
        return this.Jd.yWX();
    }

    public int od() {
        return this.Jd.elv();
    }

    public int pvs() {
        return (int) this.Jd.IP();
    }

    public void pvs(float r2) {
        this.Jd.pvs(r2);
    }

    public boolean pvs(int r4) {
        NB r0 = this.NB;
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r4 != 1) goto L8;
        sUS r5 = r0.yiw();
    L9:
        this.Jd = r5;
        if (this.Jd == null) goto L12;
        return true;
    L12:
        return false;
    L8:
        r5 = r0.NB();
        goto L9
    }

    public boolean qD() {
        return this.Jd.Ayu();
    }

    public boolean qd() {
        return this.Jd.jlb();
    }

    public String qh() {
        if (this.pvs == 1) goto L5;
        return "";
    L5:
        return this.icD;
    }

    public String rCZ() {
        return this.Jd.ZhG();
    }

    public String rW() {
        return this.Jd.gA();
    }

    public String sP() {
        return this.Jd.Wyp();
    }

    public String sUS() {
        if (this.pvs == 0) goto L5;
        return "";
    L5:
        if (TextUtils.isEmpty(this.icD) == true) goto L9;
        return this.icD;
    L9:
        return this.vG.optString(com.bytedance.sdk.component.adexpress.Jd.yiw.vG(com.bytedance.sdk.component.adexpress.Jd.pvs()));
    }

    public int so() {
        String r0 = this.Jd.rCZ();
        if ("left".equals(r0) == false) goto L7;
        return 17;
    L7:
        if ("center".equals(r0) == false) goto L11;
        return 4;
    L11:
        if ("right".equals(r0) == false) goto L14;
        return 3;
    L14:
        return 2;
    }

    public int sq() {
        return this.Jd.RGX();
    }

    public int tCd() {
        return this.Jd.sR();
    }

    public int tQ() {
        return this.Jd.FN();
    }

    public boolean thO() {
        return this.Jd.Ju();
    }

    public boolean uc() {
        return this.Jd.nS();
    }

    public float vA() {
        return this.Jd.kj();
    }

    public int vG() {
        return (int) this.Jd.bNS();
    }

    public int yWX() {
        return this.Jd.yiw();
    }

    public int yiw() {
        return pvs(this.Jd.OT());
    }

    public int zM() {
        return this.Jd.Lxj();
    }
}
