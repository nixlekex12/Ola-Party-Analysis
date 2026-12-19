package com.bytedance.sdk.openadsdk.core.model;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.utils.gA;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class cR {
    private long pvs;

    public static class pvs {
        private String Jd;
        private String Ju;
        private String Mxy;
        private String NB;
        private String Wyp;
        private String icD;
        private String kj;
        private String pvs;
        private String qh;
        private String sUS;
        private List<Integer> so;
        private String vG;
        private String yiw;

        public pvs() {
        }

        @NonNull
        public static com.bytedance.sdk.openadsdk.core.ugen.NB.pvs icD(pvs r2, String r3) {
            return new com.bytedance.sdk.openadsdk.core.ugen.NB.pvs().pvs(r2.NB()).icD(r2.bNS()).vG(r2.IP()).Jd(r2.mnm()).NB(r3);
        }

        @NonNull
        public static com.bytedance.sdk.component.adexpress.pvs.vG.Jd pvs(pvs r2, String r3) {
            return com.bytedance.sdk.component.adexpress.pvs.vG.Jd.pvs().pvs(r2.NB()).icD(r2.sUS()).vG(r2.yiw()).Jd(r2.so()).NB(r2.Jd()).sUS(r3);
        }

        public String IP() {
            return this.qh;
        }

        public String Jd() {
            return this.sUS;
        }

        public void Jd(String r1) {
            this.vG = r1;
        }

        public boolean Ju() {
            if (TextUtils.isEmpty(this.Mxy) == false) goto L5;
            return false;
        L5:
            if (this.Mxy.equals("v3") == false) goto L10;
            return true;
        L10:
            return false;
        }

        public String Mxy() {
            return this.NB;
        }

        public void Mxy(String r1) {
            this.Mxy = r1;
        }

        public String NB() {
            return this.pvs;
        }

        public void NB(String r1) {
            this.Jd = r1;
        }

        public String Wyp() {
            return this.yiw;
        }

        public void Wyp(String r1) {
            this.qh = r1;
        }

        public String bNS() {
            return this.kj;
        }

        public void icD(String r1) {
            this.pvs = r1;
        }

        public String kj() {
            return this.Mxy;
        }

        public void kj(String r1) {
            this.Ju = r1;
        }

        public String mnm() {
            return this.Ju;
        }

        public void pvs(String r1) {
            this.sUS = r1;
        }

        public void pvs(List<Integer> r1) {
            this.so = r1;
        }

        public String qh() {
            return this.Wyp;
        }

        public void qh(String r1) {
            this.kj = r1;
        }

        public String sUS() {
            return this.icD;
        }

        public void sUS(String r1) {
            this.NB = r1;
        }

        public String so() {
            return this.Jd;
        }

        public void so(String r1) {
            this.Wyp = r1;
        }

        public List<Integer> vG() {
            return this.so;
        }

        public void vG(String r1) {
            this.icD = r1;
        }

        public String yiw() {
            return this.vG;
        }

        public void yiw(String r1) {
            this.yiw = r1;
        }
    }

    public cR() {
    }

    public static int Jd(String r0) {
        return pvs(vG(r0));
    }

    public static boolean Jd(cR r2) {
        if (r2 != null) goto L5;
    L10:
        return false;
    L5:
        if (r2.od() == null) goto L10;
        if (r2.od().pvs() != 1) goto L10;
        return true;
    }

    private static long NB(JSONObject r3) {
        if (r3 != null) goto L5;
        return 0;
    L5:
        return r3.optLong("uid", 0);
    }

    public static boolean NB(cR r2) {
        if (r2 != null) goto L5;
        return false;
    L5:
        int r1 = r2.Ye();
        if (r2.SJ() == false) goto L8;
        return true;
    L8:
        if (r1 != 5) goto L10;
        return true;
    L10:
        if (r1 != 15) goto L12;
        return true;
    L12:
        if (r1 == 50) goto L19;
        return false;
    L19:
        return true;
    }

    public static double icD(String r2) {
        return sUS(vG(r2));
    }

    public static String icD(Context r2, cR r3) {
        if (r2 == null) goto L14;
        if (r3 == null) goto L14;
    L12:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("MaterialMeta", th.getMessage());
        goto L14
    L7:
        if (r3.jhZ() != 8) goto L14;
        String r4 = com.bytedance.sdk.openadsdk.core.act.pvs.pvs(r2);     // Catch: Throwable -> L12
        if (TextUtils.isEmpty(r4) == true) goto L11;
        return r4;
    L11:
        return null;
    L14:
        return null;
    }

    public static boolean icD(cR r1) {
        if (pvs(r1) == false) goto L5;
        return false;
    L5:
        if (vG(r1) == true) goto L10;
        return true;
    L10:
        return false;
    }

    public static int pvs(JSONObject r2) {
        if (r2 != null) goto L5;
        return 0;
    L5:
        return r2.optInt("ut", 0);
    }

    public static long pvs(String r2) {
        return NB(vG(r2));
    }

    public static com.bytedance.sdk.openadsdk.core.video.pvs.icD pvs(String r9, cR r10) {
        r10.sP(0);
        int r0 = r10.VLm();
        if (r0 != 3) goto L5;
        int r8 = 4;
    L13:
        return new com.bytedance.sdk.openadsdk.core.video.pvs.icD(r9, r10.MA(), r10.mo(), r10.LHy(), r10.wr(), r8);
    L5:
        if (r0 != 7) goto L7;
        r8 = 1;
        goto L13
    L7:
        if (r0 == 8) goto L9;
        r8 = 3;
        goto L13
    L9:
        r8 = 2;
        goto L13
    }

    public static String pvs(Context r3, cR r4) {
        if (r3 == null) goto L18;
        if (r4 == null) goto L18;
        if (r4.VLm() == 8) goto L11;
        if (r4.VLm() != 7) goto L18;
    L11:
        if (r4.cRf() == true) goto L13;
        return null;
    L13:
        String r5 = icD(r3, r4);
        if (TextUtils.isEmpty(r5) == true) goto L18;
        if (com.bytedance.sdk.openadsdk.core.act.pvs.pvs() != 1) goto L18;
        return r5;
    L18:
        return null;
    }

    public static boolean pvs(cR r1) {
        if (r1 != null) goto L4;
        return false;
    L4:
        if (r1.od() != null) goto L6;
        return false;
    L6:
        if (r1.od().Jd() != 1) goto L11;
        return true;
    L11:
        return false;
    }

    public static boolean pvs(cR r2, boolean r3, boolean r4, boolean r5, boolean r6) {
        if (pvs(r2) == false) goto L5;
        return false;
    L5:
        if (r6 == true) goto L21;
        if (r2 == null) goto L21;
        if (r2.od() == null) goto L21;
        if (TextUtils.isEmpty(r2.od().kj()) == true) goto L21;
        if (vG(r2) == false) goto L16;
        return r5;
    L16:
        if (r2.od() != null) goto L18;
    L20:
        return r3;
    L18:
        if (r2.od().pvs() != 1) goto L20;
        return r4;
    L21:
        return false;
    }

    private static double sUS(JSONObject r3) {
        if (r3 != null) goto L5;
        return 0.0d;
    L5:
        return r3.optDouble("pack_time", 0.0d);
    }

    public static cR vG() {
        return new OT();
    }

    public static JSONObject vG(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L10;
    L8:
        return null;
    L10:
        return new JSONObject(r1);
    L6:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("MaterialMeta", e.getMessage());
        goto L8
    }

    public static boolean vG(cR r2) {
        if (r2 != null) goto L4;
        return false;
    L4:
        if (r2.od() != null) goto L6;
        return false;
    L6:
        if (r2.od().Jd() == 7) goto L8;
        return false;
    L8:
        if (rCZ.icD(r2) == true) goto L15;
        return true;
    L15:
        return false;
    }

    public abstract int ABo();

    public abstract int AEt();

    public abstract gA AMP();

    public abstract List<FilterWord> Ayu();

    public abstract String BHd();

    public abstract int BHj();

    public abstract List<bNS> BSi();

    public abstract String BiC();

    public abstract int CL();

    public abstract boolean CSZ();

    public abstract vG Ca();

    public abstract String CjQ();

    public abstract String CvL();

    public abstract void CvL(int r1);

    public abstract void CvL(String r1);

    public abstract String Cwg();

    public abstract boolean EAq();

    public abstract int EFw();

    public abstract void Es();

    public abstract int Eyq();

    public abstract boolean FFl();

    public abstract boolean FJ();

    public abstract int FN();

    public abstract boolean GcG();

    public abstract int Gp();

    public abstract void Gp(int r1);

    public abstract void Gp(String r1);

    public abstract String HWd();

    public abstract boolean IL();

    public abstract long IP();

    public abstract void IP(int r1);

    public abstract void IP(String r1);

    public abstract String[] Irm();

    public abstract void JO();

    public abstract void Jd(int r1);

    public abstract void Jd(JSONObject r1);

    public abstract void Jd(boolean r1);

    public abstract boolean Jd();

    public abstract JSONObject Je();

    public abstract String Jpl();

    public abstract int Ju();

    public abstract void Ju(int r1);

    public abstract void Ju(String r1);

    public abstract int LDD();

    public abstract int LEC();

    public abstract String LGJ();

    public abstract int LHy();

    public abstract int Lxj();

    public abstract com.bykv.vk.openvk.component.video.api.vG.icD MA();

    public abstract JSONObject MY();

    public abstract boolean Mnp();

    public abstract boolean Mvw();

    public abstract vA Mxy();

    public abstract void Mxy(int r1);

    public abstract void Mxy(String r1);

    public abstract void Mxy(boolean r1);

    public abstract void NB(int r1);

    public abstract void NB(String r1);

    public abstract void NB(boolean r1);

    public abstract boolean NB();

    public abstract com.bytedance.sdk.openadsdk.core.ugen.NB.pvs NZI();

    public abstract boolean OBt();

    public abstract int OT();

    public abstract void OT(int r1);

    public abstract void OT(String r1);

    public abstract boolean OUT();

    public abstract boolean Oa();

    public abstract String OhP();

    public abstract void OhP(int r1);

    public abstract List<String> OyE();

    public abstract String Pj();

    public abstract void Pj(int r1);

    public abstract long QnQ();

    public abstract void RGX();

    public abstract JSONObject RKd();

    public abstract boolean RgU();

    public abstract void SE(int r1);

    public abstract boolean SE();

    public abstract boolean SJ();

    public abstract boolean SLG();

    @Nullable
    public abstract String Sn();

    public abstract com.bytedance.sdk.openadsdk.core.ugen.NB.pvs TN();

    public abstract String Tdd();

    public abstract float UYh();

    public abstract boolean Uv();

    public abstract int VLm();

    public abstract boolean VR();

    public abstract int VVr();

    public abstract boolean VXe();

    public abstract Map<String, Object> Wby();

    public abstract NB Wyp();

    public abstract void Wyp(int r1);

    public abstract void Wyp(String r1);

    public abstract boolean XPz();

    public abstract int Ye();

    public abstract String Yjw();

    public abstract int ZhG();

    public abstract void ZhG(int r1);

    public abstract void ZhG(String r1);

    public abstract qh Zm();

    public abstract bNS ZsW();

    public abstract int ae();

    public abstract void ae(int r1);

    public abstract boolean bGM();

    public abstract rCZ bNS();

    public abstract void bNS(int r1);

    public abstract void bNS(String r1);

    public abstract String cGU();

    public abstract String cQ();

    public abstract int cR();

    public abstract void cR(int r1);

    public abstract void cR(String r1);

    public abstract void cRf(int r1);

    public abstract boolean cRf();

    public abstract long cUm();

    public abstract String cnN();

    public abstract int dX();

    public abstract void dX(int r1);

    public abstract void dX(String r1);

    public abstract int dx();

    public abstract void dx(int r1);

    public abstract int dyT();

    public abstract String dyT(String r1);

    public abstract void dyT(int r1);

    public abstract int eOd();

    public abstract bNS ea();

    public abstract String ekB();

    public abstract long elv();

    public abstract void fhd();

    public abstract boolean fl();

    public abstract Mxy gA();

    public abstract void gA(int r1);

    public abstract boolean gOj();

    public abstract pvs gSd();

    public abstract void gSd(int r1);

    public long icD() {
        return this.pvs;
    }

    public abstract void icD(double r1);

    public abstract void icD(int r1);

    public abstract void icD(long r1);

    public abstract void icD(com.bykv.vk.openvk.component.video.api.vG.icD r1);

    public abstract void icD(bNS r1);

    public abstract void icD(com.bytedance.sdk.openadsdk.core.ugen.NB.pvs r1);

    public abstract void icD(JSONObject r1);

    public abstract void icD(boolean r1);

    public abstract com.bytedance.sdk.openadsdk.core.yiw.pvs ig();

    public abstract int jMV();

    public abstract int jhZ();

    public abstract void jhZ(int r1);

    public abstract AdSlot jlb();

    public abstract void jlb(int r1);

    public abstract List<String> joF();

    public abstract int kj();

    public abstract void kj(int r1);

    public abstract void kj(String r1);

    public abstract boolean lHK();

    public abstract int mRq();

    public abstract int mnm();

    public abstract void mnm(int r1);

    public abstract void mnm(String r1);

    public abstract com.bykv.vk.openvk.component.video.api.vG.icD mo();

    public abstract int nS();

    public abstract String neB();

    public abstract void ny(int r1);

    public abstract void ny(String r1);

    public abstract boolean ny();

    public abstract com.bykv.vk.openvk.component.video.api.vG.icD od();

    public abstract void od(int r1);

    public abstract boolean pQ();

    public abstract JSONObject pR();

    public abstract boolean pY();

    public abstract void pvs(double r1);

    public abstract void pvs(float r1);

    public abstract void pvs(int r1);

    public abstract void pvs(int r1, int r2);

    public void pvs(long r1) {
        this.pvs = r1;
    }

    public abstract void pvs(com.bykv.vk.openvk.component.video.api.vG.icD r1);

    public abstract void pvs(AdSlot r1);

    public abstract void pvs(FilterWord r1);

    public abstract void pvs(Jd r1);

    public abstract void pvs(Ju r1);

    public abstract void pvs(Mxy r1);

    public abstract void pvs(NB r1);

    public abstract void pvs(bNS r1);

    public abstract void pvs(pvs r1);

    public abstract void pvs(kj r1);

    public abstract void pvs(qh r1);

    public abstract void pvs(rCZ r1);

    public abstract void pvs(vA r1);

    public abstract void pvs(vG r1);

    public abstract void pvs(com.bytedance.sdk.openadsdk.core.ugen.NB.pvs r1);

    public abstract void pvs(com.bytedance.sdk.openadsdk.core.yiw.pvs r1);

    public abstract void pvs(Map<String, Object> r1);

    public abstract void pvs(boolean r1);

    public abstract void pvs(String[] r1);

    public boolean pvs() {
        int r0 = mnm();
        if (OT() == 2) goto L5;
        return false;
    L5:
        if (r0 != 5) goto L7;
        return false;
    L7:
        if (r0 != 6) goto L9;
        return false;
    L9:
        if (r0 != 19) goto L11;
        return false;
    L11:
        if (r0 == 12) goto L19;
        return true;
    L19:
        return false;
    }

    public abstract int qD();

    public abstract void qD(int r1);

    public abstract Ju qVe();

    public abstract String qd();

    public abstract Jd qh();

    public abstract void qh(int r1);

    public abstract void qh(String r1);

    public abstract int rCZ();

    public abstract void rCZ(int r1);

    public abstract void rCZ(String r1);

    public abstract String rW();

    public abstract int rcB();

    public abstract boolean reT();

    public abstract double sDK();

    public abstract int sP();

    public abstract void sP(int r1);

    public abstract boolean sR();

    public abstract String sUS();

    public abstract void sUS(int r1);

    public abstract void sUS(String r1);

    public abstract void sUS(boolean r1);

    public abstract void so(int r1);

    public abstract void so(String r1);

    public abstract void so(boolean r1);

    public boolean so() {
        if (TextUtils.isEmpty(sUS()) == false) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(yiw()) == true) goto L10;
        return true;
    L10:
        return false;
    }

    public abstract int sq();

    public abstract boolean tCd();

    public abstract String tQ();

    public abstract List<String> thO();

    public abstract String uc();

    public abstract void uc(int r1);

    public abstract void uc(String r1);

    public abstract void udE();

    public abstract int vA();

    public abstract void vA(int r1);

    public abstract void vA(String r1);

    public abstract void vG(int r1);

    public abstract void vG(long r1);

    public abstract void vG(com.bykv.vk.openvk.component.video.api.vG.icD r1);

    public abstract void vG(bNS r1);

    public abstract void vG(JSONObject r1);

    public abstract void vG(boolean r1);

    public abstract boolean wS();

    public abstract JSONObject wjr();

    public abstract int wr();

    public abstract com.bytedance.sdk.component.widget.icD.pvs xa();

    public abstract int xyK();

    public abstract int yTz();

    public abstract void yWX(int r1);

    public abstract boolean yWX();

    public abstract boolean yhq();

    public abstract String yiw();

    public abstract void yiw(int r1);

    public abstract void yiw(String r1);

    public abstract void yiw(boolean r1);

    public abstract int zM();

    public abstract void zM(int r1);

    public abstract void zM(String r1);

    public abstract String zn();
}
