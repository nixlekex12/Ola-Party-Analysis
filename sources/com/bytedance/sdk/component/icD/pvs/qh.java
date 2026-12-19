package com.bytedance.sdk.component.icD.pvs;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class qh implements Cloneable {
    public long Jd;
    public TimeUnit NB;
    public long icD;
    public List<so> pvs;
    public long sUS;
    public TimeUnit vG;
    public TimeUnit yiw;

    public static final class pvs {
        public long Jd;
        public TimeUnit NB;
        public long icD;
        public final List<so> pvs;
        public long sUS;
        public TimeUnit vG;
        public TimeUnit yiw;

        public pvs() {
            this.pvs = new ArrayList();
            this.icD = 10000;
            TimeUnit r2 = TimeUnit.MILLISECONDS;
            this.vG = r2;
            this.Jd = 10000;
            this.NB = r2;
            this.sUS = 10000;
            this.yiw = r2;
        }

        public pvs(qh r4) {
            this.pvs = new ArrayList();
            this.icD = 10000;
            TimeUnit r2 = TimeUnit.MILLISECONDS;
            this.vG = r2;
            this.Jd = 10000;
            this.NB = r2;
            this.sUS = 10000;
            this.yiw = r2;
            this.icD = r4.icD;
            this.vG = r4.vG;
            this.Jd = r4.Jd;
            this.NB = r4.NB;
            this.sUS = r4.sUS;
            this.yiw = r4.yiw;
        }

        public pvs(String r3) {
            this.pvs = new ArrayList();
            this.icD = 10000;
            TimeUnit r4 = TimeUnit.MILLISECONDS;
            this.vG = r4;
            this.Jd = 10000;
            this.NB = r4;
            this.sUS = 10000;
            this.yiw = r4;
        }

        public pvs icD(long r1, TimeUnit r3) {
            this.Jd = r1;
            this.NB = r3;
            return this;
        }

        public pvs pvs(long r1, TimeUnit r3) {
            this.icD = r1;
            this.vG = r3;
            return this;
        }

        public pvs pvs(so r2) {
            this.pvs.add(r2);
            return this;
        }

        public qh pvs() {
            return com.bytedance.sdk.component.icD.pvs.pvs.pvs.pvs(this);
        }

        public pvs vG(long r1, TimeUnit r3) {
            this.sUS = r1;
            this.yiw = r3;
            return this;
        }
    }

    public qh(pvs r3) {
        this.icD = r3.icD;
        this.Jd = r3.Jd;
        this.sUS = r3.sUS;
        List<so> r0 = r3.pvs;
        this.vG = r3.vG;
        this.NB = r3.NB;
        this.yiw = r3.yiw;
        this.pvs = r0;
    }

    public pvs icD() {
        return new pvs(this);
    }

    public abstract Jd pvs();

    public abstract icD pvs(Ju r1);
}
