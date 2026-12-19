package com.bytedance.sdk.openadsdk.component.reward.pvs;

import android.os.Message;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.CvL;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.rCZ;
import com.bytedance.sdk.openadsdk.utils.Pj;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class NB {
    private final com.bytedance.sdk.openadsdk.component.reward.view.icD icD;
    private final com.bytedance.sdk.openadsdk.component.reward.pvs.pvs pvs;
    private pvs vG;

    public interface pvs {
        void mnm();

        void pvs(boolean r1, boolean r2, boolean r3, com.bytedance.sdk.openadsdk.component.reward.icD.icD r4, int r5);
    }

    public NB(com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r2) {
        this.pvs = r2;
        this.icD = new com.bytedance.sdk.openadsdk.component.reward.view.icD(r2);
    }

    private void so() {
        if (rCZ.kj(this.pvs.icD) == false) goto L8;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.pvs;
        if (r0.ea == false) goto L9;
        r0.cRf.icD(true);
        this.pvs.jlb.pvs(true);
        return;
    L9:
        return;
    }

    private int yiw() {
        int r0 = this.pvs.icD.mRq();
        if (r0 > 5000) goto L17;
        if (r0 < 0) goto L17;
        if (r0 >= 1000) goto L9;
        r0 = r0 + 1000;
    L9:
        int r4 = com.bytedance.sdk.openadsdk.core.mnm.Jd().pvs(this.pvs.icD.yTz());
        if (r4 > 5000) goto L17;
        if (r4 < 0) goto L17;
        if (r4 >= 1000) goto L16;
        r4 = r4 + 1000;
    L16:
        return Math.min(r0, r4);
    L17:
        return -1;
    }

    public void Jd() {
        pvs(true);
    }

    public boolean NB() {
        com.bytedance.sdk.openadsdk.component.reward.view.icD r0 = this.icD;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.NB();
    }

    public void icD() {
        this.icD.vG();
    }

    public boolean icD(com.bytedance.sdk.openadsdk.component.reward.icD.icD r6) {
        this.pvs.so = yiw();
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.pvs;
        int r1 = r0.so;
        boolean r2 = false;
        if (r0.icD.NB() == true) goto L27;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r3 = this.pvs;
        int r4 = r3.so;
        if (r4 == (-1)) goto L7;
        if (r4 < 0) goto L17;
        r3.rCZ.set(false);
        Message r7 = Message.obtain();
        r7.what = 700;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r5 = this.pvs;
        r7.arg1 = r5.so;
        r5.SE.sendMessage(r7);
        if (rCZ.vG(this.pvs.icD) == true) goto L17;
    L12:
        boolean r8 = true;
    L19:
        if (this.pvs.dx.ny() == true) goto L22;
        r2 = r8;
    L22:
        if (r2 == false) goto L26;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r9 = this.pvs;
        com.bytedance.sdk.openadsdk.utils.qh r10 = r9.Ye;
        if (r10 == null) goto L26;
        r10.pvs(r9.so);
    L26:
        return true;
    L17:
        r8 = false;
        goto L19
    L7:
        if (rCZ.vG(r3.icD) == true) goto L9;
    L11:
        r6.mnm();
        goto L12
    L9:
        if (this.pvs.dx.mnm() == false) goto L11;
        r6.dyT();
        goto L17
    L27:
        return false;
    }

    public void pvs() {
        this.icD.pvs();
    }

    public void pvs(com.bytedance.sdk.openadsdk.component.reward.icD.icD r7) {
        int r0 = this.pvs.icD.FN();
        boolean r2 = true;
        if (rCZ.qh(this.pvs.icD) == false) goto L6;
        r0 = (this.pvs.icD.AEt() + 1) * 1000;
    L6:
        if (r0 == (-1)) goto L8;
        if (r0 < 0) goto L26;
        this.pvs.cRf.Jd(false);
        if (rCZ.vG(this.pvs.icD) == true) goto L20;
    L25:
        this.pvs.SE.sendEmptyMessageDelayed(600, r0);
    L27:
        if (r2 == false) goto L32;
        com.bytedance.sdk.openadsdk.utils.qh r8 = this.pvs.Ye;
        if (r8 == null) goto L33;
        r8.pvs(r0);
        return;
    L33:
        return;
    L32:
        return;
    L20:
        if (rCZ.mnm(this.pvs.icD) == true) goto L22;
    L24:
        this.pvs.SE.sendEmptyMessageDelayed(1, r0);
        goto L26
    L22:
        if (this.pvs.dyT.vA() == false) goto L24;
    L26:
        r2 = false;
        goto L27
    L8:
        if (rCZ.vG(this.pvs.icD) == true) goto L10;
        r7.mnm();
        goto L27
    L10:
        if (rCZ.mnm(this.pvs.icD) == true) goto L12;
    L14:
        r7.dyT();
        goto L26
    L12:
        if (this.pvs.dyT.vA() == false) goto L14;
        r7.mnm();
        goto L26
    }

    public void pvs(pvs r1) {
        this.vG = r1;
    }

    public void pvs(com.bytedance.sdk.openadsdk.core.icD.NB r2) {
        this.icD.pvs(r2);
    }

    public void pvs(boolean r5) {
        if (cR.Jd(this.pvs.icD) == true) goto L5;
        this.pvs.dx.pvs(false, 408, "end_card_timeout");
    L5:
        this.pvs.dx.Gp();
        this.pvs.dx.icD(8);
        this.pvs.Pj.pvs(8);
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.pvs;
        if (r0.yiw == false) goto L8;
        Pj.pvs(r0.Zm.IP, 8);
        this.pvs.gSd.sUS(0);
    L8:
        this.pvs.gSd.Jd(8);
        if (this.pvs.icD.SJ() == true) goto L11;
        com.bytedance.sdk.openadsdk.activity.sUS r1 = this.pvs.elv;
        if (r1 == null) goto L16;
        this.icD.pvs(r1.ny().sUS());
    L16:
        this.icD.icD();
    L17:
        this.pvs.gSd.yiw();
        if (r5 == false) goto L20;
        icD(this.pvs.Zm);
    L20:
        this.pvs.cRf.vG(false);
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r6 = this.pvs;
        r6.Gp.pvs(r6.icD.FJ());
        return;
    L11:
        if (this.icD.pvs(this.pvs.ny) == true) goto L17;
        this.pvs.od.finish();
        goto L17
    }

    public void pvs(boolean r14, boolean r15, boolean r16, com.bytedance.sdk.openadsdk.component.reward.icD.icD r17, int r18) {
        Objects.toString(r17);
        if (this.pvs.od.isFinishing() == true) goto L151;
        if (r17 == null) goto L152;
        this.pvs.gSd.kj();
        if (r15 == false) goto L9;
        this.pvs.bNS.set(true);
    L9:
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r1 = this.pvs;
        if (r1.HWd == false) goto L34;
        if (r1.mnm.get() == true) goto L34;
        if (com.bytedance.sdk.openadsdk.core.model.mnm.so(this.pvs.icD) == true) goto L34;
        if (com.bytedance.sdk.openadsdk.core.model.mnm.icD(this.pvs.icD) == false) goto L22;
        if (this.pvs.bNS.get() == false) goto L22;
        if (this.pvs.vA.get() == true) goto L34;
    L22:
        if (com.bytedance.sdk.openadsdk.core.model.mnm.icD(this.pvs.icD) == false) goto L26;
        if (r16 == false) goto L26;
        return;
    L26:
        if (com.bytedance.sdk.openadsdk.core.model.mnm.icD(this.pvs.icD) == false) goto L28;
    L31:
        this.pvs.cRf.vG(false);
        r17.mnm();
        return;
    L28:
        if (com.bytedance.sdk.openadsdk.core.model.mnm.vG(this.pvs.icD) == true) goto L31;
        if (com.bytedance.sdk.openadsdk.core.model.mnm.Jd(this.pvs.icD) == true) goto L31;
    L34:
        if (this.pvs.od.isDestroyed() == false) goto L37;
        return;
    L37:
        if (this.pvs.od.isFinishing() == false) goto L39;
        return;
    L39:
        com.bytedance.sdk.openadsdk.core.nativeexpress.icD r12 = null;
        if (this.pvs.icD.OBt() == false) goto L50;
        com.bytedance.sdk.openadsdk.component.reward.view.vG r2 = this.pvs.dX;
        if (r2 != null) goto L44;
    L46:
        if (r12 == null) goto L48;
        r12.icD();
    L48:
        this.pvs.od.finish();
        return;
    L44:
        if (r2.pvs() == null) goto L46;
        r12 = r2.pvs().getBrandBannerController();
        goto L46
    L50:
        pvs r3 = this.vG;
        if (r3 == null) goto L54;
        r3.pvs(r14, r15, r16, r17, r18);
        return;
    L54:
        this.pvs.ny.Ju();
        this.pvs.dx.dyT();
        this.pvs.qh.set(false);
        this.pvs.kj.set(false);
        this.pvs.gA.pvs();
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r4 = this.pvs;
        qh r5 = r4.cRf;
        if (r4.yiw == false) goto L57;
    L59:
        boolean r6 = false;
    L60:
        r5.pvs(r6);
        if (this.pvs.Wyp.getAndSet(true) == false) goto L64;
        return;
    L64:
        if (rCZ.icD(this.pvs.icD) == false) goto L67;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r7 = this.pvs;
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r7.icD, r7.NB, r14, r15, r16, r7.od.isFinishing(), r18);
    L67:
        if (this.pvs.icD.pvs() == false) goto L73;
        if (rCZ.icD(this.pvs.icD) == false) goto L73;
        if (r14 == false) goto L73;
        this.pvs.cRf.Jd(true);
    L73:
        if (rCZ.icD(this.pvs.icD) == false) goto L75;
        this.pvs.cRf.vG(true);
    L75:
        so();
        if (rCZ.qh(this.pvs.icD) == false) goto L78;
        return;
    L78:
        this.pvs.cR.set(r14);
        r17.bNS();
        if (this.pvs.icD.SJ() == false) goto L81;
        this.pvs.cRf.Jd(false);
    L82:
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r8 = this.pvs;
        r8.cRf.vG(rCZ.icD(r8.icD));
        if (this.pvs.icD.pvs() == true) goto L85;
    L88:
        this.pvs.dx.dX();
        com.bytedance.sdk.openadsdk.core.model.mnm r9 = this.pvs.gSd.bNS;
        if (r9 == null) goto L91;
        r9.Jd();
    L91:
        this.pvs.gSd.vG();
        com.bytedance.sdk.openadsdk.component.reward.view.vG r10 = this.pvs.dX;
        if (r10 == null) goto L94;
        r10.sUS();
    L94:
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r11 = this.pvs;
        if (TextUtils.isEmpty(cR.pvs(r11.jhZ, r11.icD)) == true) goto L99;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r13 = this.pvs;
        com.bytedance.sdk.openadsdk.utils.cR.pvs(r13.od, rCZ.sUS(r13.icD), this.pvs.icD, com.bytedance.sdk.openadsdk.icD.icD.pvs.vG);
        return;
    L99:
        if (cR.vG(this.pvs.icD) == false) goto L104;
        kj r19 = this.pvs.Pj;
        if (r19 == null) goto L104;
        r19.sUS();
    L104:
        if (cR.pvs(this.pvs.icD) == false) goto L106;
    L148:
        Jd();
        return;
    L106:
        if (cR.vG(this.pvs.icD) == false) goto L108;
    L109:
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r20 = this.pvs;
        if (cR.pvs(r20.icD, r20.dx.mnm(), this.pvs.dyT.Jd(), this.pvs.Pj.kj(), this.pvs.dx.CvL()) == true) goto L115;
        if (rCZ.icD(this.pvs.icD) == false) goto L148;
    L115:
        if (cR.Jd(this.pvs.icD) == false) goto L117;
    L121:
        this.pvs.dx.pvs(0.0f);
        this.pvs.gSd.pvs(0.0f);
        if (cR.vG(this.pvs.icD) == true) goto L124;
        this.pvs.Pj.pvs(8);
        this.pvs.dx.icD(0);
        this.pvs.dx.gSd();
    L126:
        if (this.pvs.yiw == false) goto L129;
        Pj.pvs(r17.IP, 0);
        this.pvs.gSd.sUS(8);
    L129:
        if (rCZ.icD(this.pvs.icD) == true) goto L131;
        icD(r17);
    L140:
        this.pvs.gSd.Jd(8);
        this.pvs.gSd.yiw();
        if (cR.vG(this.pvs.icD) == false) goto L144;
        this.pvs.SE.sendEmptyMessageDelayed(800, 100);
        return;
    L144:
        this.pvs.SE.sendEmptyMessageDelayed(500, 100);
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r21 = this.pvs;
        r21.dx.pvs(r21.ea, true);
        this.pvs.dx.vG(true);
        this.pvs.dx.icD(true);
        CvL r22 = this.pvs.dx.Wyp();
        if (r22 == null) goto L150;
        r22.pvs("prerender_page_show", null);
        return;
    L150:
        return;
    L131:
        if (rCZ.mnm(this.pvs.icD) == true) goto L133;
    L138:
        pvs(r17);
        goto L140
    L133:
        if (this.pvs.dx.Pj() == true) goto L138;
        if (this.pvs.dx.mnm() == true) goto L137;
        this.pvs.dyT.so();
        goto L140
    L137:
        this.pvs.dyT.Mxy();
        this.pvs.cRf.Jd(false);
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r23 = this.pvs;
        r23.dyT.pvs(r23.Gp.NB());
        goto L140
    L124:
        this.pvs.dx.icD(8);
        this.pvs.Pj.pvs(0);
        this.pvs.Pj.yiw();
        goto L126
    L117:
        if (rCZ.icD(this.pvs.icD) == true) goto L121;
        if (cR.vG(this.pvs.icD) == true) goto L121;
        this.pvs.dx.pvs(true, 0, null);
        goto L121
    L108:
        if (this.pvs.dx.sP() == true) goto L148;
    L85:
        if (rCZ.icD(this.pvs.icD) == false) goto L88;
        if (r14 == false) goto L88;
        this.pvs.cRf.Jd(true);
        goto L88
    L81:
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r24 = this.pvs;
        r24.cRf.Jd(rCZ.qh(r24.icD));
        goto L82
    L57:
        if (r4.icD.yhq() == false) goto L59;
        r6 = true;
        goto L60
    L152:
        return;
    }

    public pvs sUS() {
        return this.vG;
    }

    public void vG() {
        this.icD.Jd();
    }
}
