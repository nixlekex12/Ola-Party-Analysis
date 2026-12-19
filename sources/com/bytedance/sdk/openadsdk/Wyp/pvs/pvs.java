package com.bytedance.sdk.openadsdk.Wyp.pvs;

import java.math.BigDecimal;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    int IP;
    float Jd;
    float Ju;
    float Mxy;
    float NB;
    int Wyp;
    String bNS;
    int cR;
    int icD;
    float kj;
    float mnm;
    String pvs;
    float qh;
    int sUS;
    float so;
    int vA;
    float vG;
    float yiw;
    String zM;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.Wyp.pvs.pvs$pvs, reason: collision with other inner class name */
    public static class C0226pvs {
        pvs pvs;

        public C0226pvs() {
            this.pvs = new pvs();
        }

        public C0226pvs Jd(float r2) {
            this.pvs.Jd(r2);
            return this;
        }

        public C0226pvs Mxy(float r2) {
            this.pvs.Mxy(r2);
            return this;
        }

        public C0226pvs NB(float r2) {
            this.pvs.NB(r2);
            return this;
        }

        public C0226pvs Wyp(float r2) {
            this.pvs.Wyp(r2);
            return this;
        }

        public C0226pvs icD(float r2) {
            this.pvs.icD(r2);
            return this;
        }

        public C0226pvs icD(int r2) {
            this.pvs.NB(r2);
            return this;
        }

        public C0226pvs icD(String r2) {
            this.pvs.vG(r2);
            return this;
        }

        public C0226pvs pvs(float r2) {
            this.pvs.pvs(r2);
            return this;
        }

        public C0226pvs pvs(int r2) {
            this.pvs.icD(r2);
            return this;
        }

        public C0226pvs pvs(String r2) {
            this.pvs.icD(r2);
            return this;
        }

        public pvs pvs() {
            return this.pvs;
        }

        public C0226pvs sUS(float r2) {
            this.pvs.sUS(r2);
            return this;
        }

        public C0226pvs so(float r2) {
            this.pvs.so(r2);
            return this;
        }

        public C0226pvs vG(float r2) {
            this.pvs.vG(r2);
            return this;
        }

        public C0226pvs vG(int r2) {
            this.pvs.sUS(r2);
            return this;
        }

        public C0226pvs yiw(float r2) {
            this.pvs.yiw(r2);
            return this;
        }
    }

    public pvs() {
        this.cR = -1;
        this.zM = "";
    }

    public float IP() {
        return this.kj;
    }

    public int Jd() {
        return this.icD;
    }

    public void Jd(float r1) {
        this.yiw = r1;
    }

    public void Jd(int r1) {
        this.Wyp = r1;
    }

    public float Ju() {
        return this.qh;
    }

    public float Mxy() {
        return this.yiw;
    }

    public void Mxy(float r1) {
        this.Ju = r1;
    }

    public float NB() {
        return this.vG;
    }

    public void NB(float r1) {
        this.so = r1;
    }

    public void NB(int r1) {
        this.IP = r1;
    }

    public float Wyp() {
        return this.so;
    }

    public void Wyp(float r1) {
        this.mnm = r1;
    }

    public BigDecimal bNS() {
        return new BigDecimal(this.Ju).setScale(3, RoundingMode.HALF_UP);
    }

    public float cR() {
        return this.mnm;
    }

    public String icD() {
        return this.zM;
    }

    public void icD(float r1) {
        this.Jd = r1;
    }

    public void icD(int r1) {
        this.icD = r1;
    }

    public void icD(String r1) {
        this.pvs = r1;
    }

    public int kj() {
        return this.Wyp;
    }

    public int mnm() {
        return this.IP;
    }

    public int pvs() {
        return this.cR;
    }

    public void pvs(float r1) {
        this.vG = r1;
    }

    public void pvs(int r1) {
        this.cR = r1;
    }

    public void pvs(String r1) {
        this.zM = r1;
    }

    public float qh() {
        return this.Mxy;
    }

    public float sUS() {
        return this.Jd;
    }

    public void sUS(float r1) {
        this.Mxy = r1;
    }

    public void sUS(int r1) {
        this.vA = r1;
    }

    public int so() {
        return this.sUS;
    }

    public void so(float r1) {
        this.kj = r1;
    }

    public String vA() {
        return this.bNS;
    }

    public String vG() {
        return this.pvs;
    }

    public void vG(float r1) {
        this.NB = r1;
    }

    public void vG(int r1) {
        this.sUS = r1;
    }

    public void vG(String r1) {
        this.bNS = r1;
    }

    public float yiw() {
        return this.NB;
    }

    public void yiw(float r1) {
        this.qh = r1;
    }

    public int zM() {
        return this.vA;
    }
}
