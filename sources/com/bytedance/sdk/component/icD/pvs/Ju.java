package com.bytedance.sdk.component.icD.pvs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class Ju {
    public com.bytedance.sdk.component.vG.pvs.pvs icD;
    public qh pvs;

    public static class pvs {
        String Jd;
        Object NB;
        Map<String, List<String>> icD;
        com.bytedance.sdk.component.icD.pvs.pvs pvs;
        IP sUS;
        String so;
        yiw vG;
        int yiw;

        public pvs() {
            this.icD = new HashMap();
        }

        pvs(Ju r2) {
            this.vG = r2.icD();
            this.Jd = r2.vG();
            this.icD = r2.Jd();
            this.NB = r2.pvs();
            this.sUS = r2.so();
            this.pvs = r2.NB();
            this.yiw = r2.yiw();
            this.so = r2.sUS();
        }

        private pvs pvs(String r1, IP r2) {
            this.Jd = r1;
            this.sUS = r2;
            return this;
        }

        public pvs icD(String r1) {
            return pvs(yiw.vG(r1));
        }

        public pvs icD(String r3, String r4) {
            if (this.icD.containsKey(r3) == true) goto L5;
            this.icD.put(r3, new ArrayList());
        L5:
            this.icD.get(r3).add(r4);
            return this;
        }

        public Ju icD() {
            return new AnonymousClass1(this);
        }

        public pvs pvs() {
            return pvs("GET", null);
        }

        public pvs pvs(int r1) {
            this.yiw = r1;
            return this;
        }

        public pvs pvs(IP r2) {
            return pvs("POST", r2);
        }

        public pvs pvs(com.bytedance.sdk.component.icD.pvs.pvs r1) {
            this.pvs = r1;
            return this;
        }

        public pvs pvs(yiw r1) {
            this.vG = r1;
            return this;
        }

        public pvs pvs(Object r1) {
            this.NB = r1;
            return this;
        }

        public pvs pvs(String r1) {
            this.so = r1;
            return this;
        }

        public pvs pvs(String r1, String r2) {
            return icD(r1, r2);
        }
    }

    public Ju() {
        this.icD = new com.bytedance.sdk.component.vG.pvs.pvs();
    }

    public abstract Map<String, List<String>> Jd();

    public pvs Mxy() {
        return new pvs(this);
    }

    public abstract com.bytedance.sdk.component.icD.pvs.pvs NB();

    public abstract yiw icD();

    public abstract Object pvs();

    public void pvs(qh r1) {
        this.pvs = r1;
    }

    public abstract String sUS();

    public IP so() {
        return null;
    }

    public abstract String vG();

    public abstract int yiw();
}
