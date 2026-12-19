package com.bytedance.sdk.openadsdk.icD.Jd.icD;

import com.bytedance.sdk.openadsdk.core.model.cR;

/* JADX INFO: loaded from: classes2.dex */
public class bNS {
    private com.bykv.vk.openvk.component.video.api.vG.vG Jd;
    private cR NB;
    private String icD;
    private long pvs;
    private int vG;

    public static class pvs {
        private boolean Jd;
        private int Mxy;
        private int NB;
        private boolean Wyp;
        private long icD;
        private long pvs;
        private com.bykv.vk.openvk.component.video.api.vG.pvs qh;
        private int sUS;
        private int so;
        private long vG;
        private int yiw;

        public pvs() {
        }

        private void Ju() {
            long r0 = this.vG;
            if (r0 <= 0) goto L8;
            long r2 = this.pvs;
            if (r2 <= r0) goto L9;
            this.pvs = r2 % r0;
            return;
        L9:
            return;
        }

        public int Jd() {
            return this.NB;
        }

        public void Jd(int r1) {
            this.Mxy = r1;
        }

        public int Mxy() {
            return this.Mxy;
        }

        public int NB() {
            return this.sUS;
        }

        public boolean Wyp() {
            return this.Wyp;
        }

        public long icD() {
            return this.icD;
        }

        public void icD(int r1) {
            this.sUS = r1;
        }

        public void icD(long r1) {
            this.icD = r1;
        }

        public com.bykv.vk.openvk.component.video.api.vG.pvs kj() {
            return this.qh;
        }

        public long pvs() {
            return this.pvs;
        }

        public void pvs(int r1) {
            this.NB = r1;
        }

        public void pvs(long r1) {
            this.pvs = r1;
            Ju();
        }

        public void pvs(com.bykv.vk.openvk.component.video.api.vG.pvs r1) {
            this.qh = r1;
        }

        public void pvs(boolean r1) {
            this.Jd = r1;
        }

        public boolean qh() {
            return this.Jd;
        }

        public int sUS() {
            long r0 = this.vG;
            if (r0 > 0) goto L7;
            return 0;
        L7:
            return Math.min((int) ((this.pvs * 100) / r0), 100);
        }

        public int so() {
            return this.so;
        }

        public long vG() {
            return this.vG;
        }

        public void vG(int r1) {
            this.yiw = r1;
        }

        public void vG(long r1) {
            this.vG = r1;
            Ju();
        }

        public int yiw() {
            return this.yiw;
        }
    }

    public bNS(long r1, String r3, int r4, com.bykv.vk.openvk.component.video.api.vG.vG r5, cR r6) {
        this.pvs = r1;
        this.icD = r3;
        this.vG = r4;
        this.Jd = r5;
        this.NB = r6;
    }

    public com.bykv.vk.openvk.component.video.api.vG.vG Jd() {
        return this.Jd;
    }

    public cR NB() {
        return this.NB;
    }

    public String icD() {
        return this.icD;
    }

    public long pvs() {
        return this.pvs;
    }

    public int vG() {
        return this.vG;
    }
}
