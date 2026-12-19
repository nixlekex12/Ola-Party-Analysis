package com.bytedance.sdk.openadsdk.component.reward;

import android.os.CountDownTimer;
import com.bytedance.sdk.openadsdk.core.model.cR;

/* JADX INFO: loaded from: classes2.dex */
public class vG implements com.bykv.vk.openvk.component.video.api.Jd.vG {
    private boolean Jd;
    private boolean NB;
    private boolean icD;
    private final pvs pvs;
    private final cR sUS;
    private com.bytedance.sdk.openadsdk.core.video.vG.pvs.InterfaceC0249pvs so;
    private long vG;
    private final com.bykv.vk.openvk.component.video.api.icD.pvs yiw;

    private static class pvs implements com.bykv.vk.openvk.component.video.api.pvs {
        private CountDownTimer Jd;
        private com.bykv.vk.openvk.component.video.api.Jd.vG.pvs NB;
        private long icD;
        private final long pvs;
        private long sUS;
        private final com.bytedance.sdk.openadsdk.icD.yiw so;
        private int vG;
        private final com.bykv.vk.openvk.component.video.api.icD.pvs yiw;

        public pvs(long r1, com.bykv.vk.openvk.component.video.api.icD.pvs r3, com.bytedance.sdk.openadsdk.icD.yiw r4) {
            this.pvs = r1;
            this.yiw = r3;
            this.so = r4;
        }

        static /* synthetic */ com.bykv.vk.openvk.component.video.api.Jd.vG.pvs Jd(pvs r0) {
            return r0.NB;
        }

        static /* synthetic */ com.bykv.vk.openvk.component.video.api.icD.pvs NB(pvs r0) {
            return r0.yiw;
        }

        static /* synthetic */ long icD(pvs r2) {
            return r2.pvs;
        }

        static /* synthetic */ int pvs(pvs r0, int r1) {
            r0.vG = r1;
            return r1;
        }

        static /* synthetic */ long pvs(pvs r2) {
            return r2.sUS;
        }

        static /* synthetic */ long pvs(pvs r0, long r1) {
            r0.sUS = r1;
            return r1;
        }

        static /* synthetic */ com.bytedance.sdk.openadsdk.icD.yiw sUS(pvs r0) {
            return r0.so;
        }

        static /* synthetic */ long vG(pvs r2) {
            return r2.icD;
        }

        public long IP() {
            return this.pvs;
        }

        @Override // com.bykv.vk.openvk.component.video.api.pvs
        public int Jd() {
            return 0;
        }

        public int Ju() {
            return 0;
        }

        public void Mxy() {
            if (this.vG != 1) goto L5;
            return;
        L5:
            this.vG = 1;
            final long r10 = IP();
            final long r8 = r10 - this.icD;
            final long r6 = 200;
            CountDownTimer r0 = new AnonymousClass1(this, r8, r6, r8, r10);
            this.Jd = r0;
            r0.start();
        }

        @Override // com.bykv.vk.openvk.component.video.api.pvs
        public int NB() {
            return 0;
        }

        public void Wyp() {
            this.vG = 2;
            this.icD = this.sUS;
            CountDownTimer r0 = this.Jd;
            if (r0 == null) goto L6;
            r0.cancel();
            this.Jd = null;
            return;
        }

        public long bNS() {
            return this.sUS;
        }

        @Override // com.bykv.vk.openvk.component.video.api.pvs
        public boolean icD() {
            return false;
        }

        public long kj() {
            return 0;
        }

        public void pvs(long r1) {
            this.icD = r1;
        }

        public void pvs(com.bykv.vk.openvk.component.video.api.Jd.vG.pvs r1) {
            this.NB = r1;
        }

        @Override // com.bykv.vk.openvk.component.video.api.pvs
        public boolean pvs() {
            return false;
        }

        public void qh() {
            this.vG = 0;
            CountDownTimer r0 = this.Jd;
            if (r0 == null) goto L6;
            r0.cancel();
            this.Jd = null;
        L6:
            if (this.NB == null) goto L9;
            this.NB = null;
            return;
        }

        @Override // com.bykv.vk.openvk.component.video.api.pvs
        public boolean sUS() {
            if (this.vG != 1) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.bykv.vk.openvk.component.video.api.pvs
        public boolean so() {
            if (this.vG != 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.bykv.vk.openvk.component.video.api.pvs
        public boolean vG() {
            return false;
        }

        @Override // com.bykv.vk.openvk.component.video.api.pvs
        public boolean yiw() {
            if (this.vG != 2) goto L6;
            return true;
        L6:
            return false;
        }
    }

    public vG(cR r9, com.bytedance.sdk.openadsdk.icD.yiw r10) {
        this.icD = true;
        com.bykv.vk.openvk.component.video.api.icD.pvs r0 = new AnonymousClass1(this);
        this.yiw = r0;
        this.sUS = r9;
        com.bykv.vk.openvk.component.video.api.vG.icD r11 = r9.od();
        long r1 = 10;
        if (r11 == null) goto L5;
        long r3 = (long) r11.sUS();
    L7:
        if (r3 > 0) goto L9;
        r11.pvs(10.0d);
    L10:
        this.pvs = new pvs(r1 * 1000, r0, r10);
        return;
    L9:
        r1 = r3;
        goto L10
    L5:
        r3 = 10;
        goto L7
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public boolean IP() {
        return this.Jd;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void Jd() {
        vG();
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void Jd(boolean r1) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public com.bykv.vk.openvk.component.video.api.Jd.icD Ju() {
        return null;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public long Mxy() {
        return NB();
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public long NB() {
        return this.pvs.bNS();
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void NB(boolean r1) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public int Wyp() {
        return com.bykv.vk.openvk.component.video.pvs.NB.pvs.pvs(pvs.pvs(this.pvs), pvs.icD(this.pvs));
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public boolean bNS() {
        return this.NB;
    }

    public com.bykv.vk.openvk.component.video.api.icD.pvs cR() {
        return this.yiw;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void icD() {
        this.pvs.Mxy();
        com.bytedance.sdk.openadsdk.icD.Jd.icD.bNS.pvs r0 = new com.bytedance.sdk.openadsdk.icD.Jd.icD.bNS.pvs();
        r0.pvs(NB());
        r0.vG(so());
        r0.icD(sUS());
        com.bytedance.sdk.openadsdk.icD.Jd.pvs.pvs.icD(this.yiw, r0);
        com.bytedance.sdk.openadsdk.core.video.vG.pvs.InterfaceC0249pvs r1 = this.so;
        if (r1 == null) goto L6;
        r1.pvs(1);
        return;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void icD(long r1) {
        this.vG = r1;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void icD(com.bykv.vk.openvk.component.video.api.vG.vG r1) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void icD(boolean r1) {
        this.Jd = r1;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public com.bykv.vk.openvk.component.video.api.pvs kj() {
        return this.pvs;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public boolean mnm() {
        return false;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void pvs() {
        this.pvs.Wyp();
        com.bytedance.sdk.openadsdk.icD.Jd.icD.bNS.pvs r0 = new com.bytedance.sdk.openadsdk.icD.Jd.icD.bNS.pvs();
        r0.pvs(NB());
        r0.vG(so());
        r0.icD(sUS());
        com.bytedance.sdk.openadsdk.icD.Jd.pvs.pvs.pvs(this.yiw, r0);
        com.bytedance.sdk.openadsdk.core.video.vG.pvs.InterfaceC0249pvs r1 = this.so;
        if (r1 == null) goto L6;
        r1.pvs(2);
        return;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void pvs(long r2) {
        this.pvs.pvs(r2);
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void pvs(com.bykv.vk.openvk.component.video.api.Jd.vG.Jd r1) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void pvs(com.bykv.vk.openvk.component.video.api.Jd.vG.icD r1) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void pvs(com.bykv.vk.openvk.component.video.api.Jd.vG.pvs r2) {
        this.pvs.pvs(r2);
    }

    public void pvs(com.bytedance.sdk.openadsdk.core.video.vG.pvs.InterfaceC0249pvs r1) {
        this.so = r1;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void pvs(boolean r1) {
        this.icD = r1;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void pvs(boolean r1, int r2) {
        vG();
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public boolean pvs(com.bykv.vk.openvk.component.video.api.vG.vG r6) {
        this.Jd = r6.so();
        if (r6.yiw() <= 0) goto L5;
        this.pvs.pvs(r6.yiw());
    L5:
        com.bytedance.sdk.openadsdk.icD.Jd.pvs.pvs.pvs(this.sUS, this.yiw, r6);
        this.pvs.Mxy();
        return true;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public boolean qh() {
        return false;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public long sUS() {
        return 0;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public long so() {
        return this.pvs.IP();
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public boolean vA() {
        return false;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void vG() {
        this.pvs.qh();
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void vG(long r1) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void vG(boolean r1) {
        this.NB = r1;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public int yiw() {
        return 0;
    }
}
