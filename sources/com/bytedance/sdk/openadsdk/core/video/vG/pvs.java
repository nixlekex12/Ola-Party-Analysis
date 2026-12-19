package com.bytedance.sdk.openadsdk.core.video.vG;

import android.content.Context;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.component.utils.dyT;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.so;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NB;
import com.bytedance.sdk.openadsdk.core.yiw.sUS;
import com.bytedance.sdk.openadsdk.icD.yiw;
import com.bytedance.sdk.openadsdk.layout.TTVideoPlayLayoutForLiveLayout;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.kj;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class pvs extends com.bytedance.sdk.openadsdk.core.video.pvs.pvs {
    private InterfaceC0249pvs OhP;
    private final yiw Pj;
    private long cRf;
    final vG.icD dx;
    protected long gA;
    private boolean gSd;
    protected boolean jlb;
    private final Runnable od;
    private final int qD;
    private long sP;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.video.vG.pvs$pvs, reason: collision with other inner class name */
    public interface InterfaceC0249pvs {
        void pvs(int r1);
    }

    public pvs(Context r8, ViewGroup r9, cR r10, yiw r11) {
        super(r8, r10, r9);
        this.dx = new AnonymousClass1(this);
        this.od = new AnonymousClass3(this);
        this.Pj = r11;
        this.qD = r10.yTz();
        if (r10.SJ() == true) goto L5;
    L12:
        NB r12 = new NB(r8.getApplicationContext(), new TTVideoPlayLayoutForLiveLayout(r8), true, 17, this.yiw, this);
        this.sUS = r12;
        r12.pvs(this);
        return;
    L5:
        if (r10.ig() == null) goto L12;
        if (this.ZhG == null) goto L12;
        if (this.CvL != null) goto L11;
        this.CvL = sUS.pvs();
    L11:
        this.CvL.pvs(this.ZhG, r10.ig().IP());
        goto L12
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.core.video.pvs.icD ABo(pvs r0) {
        return r0.OT;
    }

    static /* synthetic */ long AEt(pvs r2) {
        return r2.so;
    }

    static /* synthetic */ sUS Ayu(pvs r0) {
        return r0.CvL;
    }

    static /* synthetic */ cR BSi(pvs r0) {
        return r0.yiw;
    }

    static /* synthetic */ vG BiC(pvs r0) {
        return r0.NB;
    }

    static /* synthetic */ NB Ca(pvs r0) {
        return r0.sUS;
    }

    static /* synthetic */ boolean CjQ(pvs r0) {
        return r0.jhZ();
    }

    static /* synthetic */ dyT CvL(pvs r0) {
        return r0.icD;
    }

    static /* synthetic */ dyT Cwg(pvs r0) {
        return r0.icD;
    }

    static /* synthetic */ sUS EFw(pvs r0) {
        return r0.CvL;
    }

    static /* synthetic */ sUS FFl(pvs r0) {
        return r0.CvL;
    }

    static /* synthetic */ cR FN(pvs r0) {
        return r0.yiw;
    }

    static /* synthetic */ vG GcG(pvs r0) {
        return r0.NB;
    }

    static /* synthetic */ NB Gp(pvs r0) {
        return r0.sUS;
    }

    static /* synthetic */ dyT HWd(pvs r0) {
        return r0.icD;
    }

    static /* synthetic */ dyT IP(pvs r0) {
        return r0.icD;
    }

    static /* synthetic */ com.bykv.vk.openvk.component.video.api.Jd.vG.pvs Irm(pvs r0) {
        return r0.dX;
    }

    static /* synthetic */ void Jd(pvs r0) {
        r0.OhP();
    }

    static /* synthetic */ void Jd(pvs r0, yiw r1) {
        r0.pvs(r1);
    }

    static /* synthetic */ NB Ju(pvs r0) {
        return r0.sUS;
    }

    static /* synthetic */ NB LEC(pvs r0) {
        return r0.sUS;
    }

    static /* synthetic */ com.bykv.vk.openvk.component.video.api.Jd.vG.pvs LHy(pvs r0) {
        return r0.dX;
    }

    static /* synthetic */ long Lxj(pvs r2) {
        return r2.so;
    }

    static /* synthetic */ String MA(pvs r0) {
        return r0.pvs;
    }

    static /* synthetic */ NB MY(pvs r0) {
        return r0.sUS;
    }

    static /* synthetic */ sUS Mnp(pvs r0) {
        return r0.CvL;
    }

    static /* synthetic */ String Mxy(pvs r0) {
        return r0.pvs;
    }

    static /* synthetic */ dyT NB(pvs r0) {
        return r0.icD;
    }

    static /* synthetic */ dyT OT(pvs r0) {
        return r0.icD;
    }

    static /* synthetic */ void Oa(pvs r0) {
        r0.ae();
    }

    static /* synthetic */ String OhP(pvs r0) {
        return r0.pvs;
    }

    private void OhP() {
        if (this.sUS != null) goto L5;
        return;
    L5:
        this.icD.removeCallbacks(this.od);
        this.sUS.icD();
        this.sP = System.currentTimeMillis() - this.cRf;
        if (this.gSd == true) goto L8;
        this.gSd = true;
        long r2 = this.Gp;
        pvs(r2, r2);
        long r3 = this.Gp;
        this.so = r3;
        this.Mxy = r3;
        icD(this.Pj);
    L8:
        com.bykv.vk.openvk.component.video.api.Jd.vG.pvs r0 = this.dX;
        if (r0 == null) goto L11;
        r0.pvs(this.sP, com.bykv.vk.openvk.component.video.pvs.NB.pvs.pvs(this.so, this.Gp));
    L11:
        this.Ju = true;
    }

    static /* synthetic */ cR OyE(pvs r0) {
        return r0.yiw;
    }

    static /* synthetic */ long Pj(pvs r2) {
        return r2.Gp;
    }

    static /* synthetic */ AtomicBoolean RGX(pvs r0) {
        return r0.zM;
    }

    static /* synthetic */ vG RKd(pvs r0) {
        return r0.NB;
    }

    static /* synthetic */ NB SE(pvs r0) {
        return r0.sUS;
    }

    private void SE() {
    L21:
        th = move-exception;
        Ju.pvs(this.pvs, "changeVideoSizeSupportInteraction error", th);
        return;
    L3:
        if (cRf() != null) goto L5;
        return;
    L5:
        if (this.NB == null) goto L26;
        ViewGroup r0 = this.ZhG;     // Catch: Throwable -> L21
        if (r0 == null) goto L27;
        int r1 = r0.getWidth();     // Catch: Throwable -> L21
        int r2 = this.ZhG.getHeight();     // Catch: Throwable -> L21
        float r3 = this.NB.Jd();     // Catch: Throwable -> L21
        float r4 = this.NB.NB();     // Catch: Throwable -> L21
        float r5 = r1;
        float r6 = r2;
        if ((r3 / (r5 * 1.0f)) > (r4 / (1.0f * r6))) goto L12;
        r5 = (r6 / r4) * r3;     // Catch: Throwable -> L21
    L13:
        RelativeLayout.LayoutParams r7 = new RelativeLayout.LayoutParams((int) r5, (int) r6);     // Catch: Throwable -> L21
        r7.addRule(13);     // Catch: Throwable -> L21
        if ((cRf() instanceof TextureView) == false) goto L18;
        ((TextureView) cRf()).setLayoutParams(r7);     // Catch: Throwable -> L21
        return;
    L18:
        if ((cRf() instanceof SurfaceView) == false) goto L28;
        ((SurfaceView) cRf()).setLayoutParams(r7);     // Catch: Throwable -> L21
        return;
    L28:
        return;
    L12:
        r6 = (r5 / r3) * r4;     // Catch: Throwable -> L21
        goto L13
    L27:
        return;
    }

    static /* synthetic */ sUS SJ(pvs r0) {
        return r0.CvL;
    }

    static /* synthetic */ sUS Tdd(pvs r0) {
        return r0.CvL;
    }

    static /* synthetic */ cR UYh(pvs r0) {
        return r0.yiw;
    }

    static /* synthetic */ boolean VVr(pvs r0) {
        return r0.bNS;
    }

    static /* synthetic */ NB Wby(pvs r0) {
        return r0.sUS;
    }

    static /* synthetic */ Runnable Wyp(pvs r0) {
        return r0.od;
    }

    static /* synthetic */ cR Ye(pvs r0) {
        return r0.yiw;
    }

    static /* synthetic */ NB ZhG(pvs r0) {
        return r0.sUS;
    }

    static /* synthetic */ NB Zm(pvs r0) {
        return r0.sUS;
    }

    static /* synthetic */ String ZsW(pvs r0) {
        return r0.pvs;
    }

    static /* synthetic */ NB ae(pvs r0) {
        return r0.sUS;
    }

    static /* synthetic */ AtomicBoolean bNS(pvs r0) {
        return r0.zM;
    }

    static /* synthetic */ void cGU(pvs r0) {
        r0.od();
    }

    static /* synthetic */ sUS cR(pvs r0) {
        return r0.CvL;
    }

    static /* synthetic */ com.bykv.vk.openvk.component.video.api.Jd.vG.pvs cRf(pvs r0) {
        return r0.dX;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.core.video.pvs.icD cnN(pvs r0) {
        return r0.OT;
    }

    static /* synthetic */ String dX(pvs r0) {
        return r0.pvs;
    }

    static /* synthetic */ long dx(pvs r2) {
        return r2.so;
    }

    static /* synthetic */ dyT dyT(pvs r0) {
        return r0.icD;
    }

    static /* synthetic */ String ea(pvs r0) {
        return r0.pvs;
    }

    private void ea() {
        if (cRf() != null) goto L5;
        return;
    L5:
        if (this.NB != null) goto L8;
        return;
    L8:
        if (this.yiw.rcB() != 1) goto L10;
        boolean r8 = true;
    L11:
        int[] r0 = Pj.icD(mnm.pvs());     // Catch: Throwable -> L13
        pvs(r0[0], r0[1], this.NB.Jd(), this.NB.NB(), r8);     // Catch: Throwable -> L13
        return;
    L10:
        r8 = false;
    }

    static /* synthetic */ String elv(pvs r0) {
        return r0.pvs;
    }

    static /* synthetic */ com.bykv.vk.openvk.component.video.api.Jd.vG.pvs gA(pvs r0) {
        return r0.dX;
    }

    static /* synthetic */ cR gSd(pvs r0) {
        return r0.yiw;
    }

    static /* synthetic */ sUS icD(pvs r0) {
        return r0.CvL;
    }

    static /* synthetic */ void icD(pvs r0, yiw r1) {
        r0.pvs(r1);
    }

    static /* synthetic */ boolean icD(pvs r0, boolean r1) {
        r0.ny = r1;
        return r1;
    }

    static /* synthetic */ cR ig(pvs r0) {
        return r0.yiw;
    }

    static /* synthetic */ dyT jhZ(pvs r0) {
        return r0.icD;
    }

    private boolean jhZ() {
        if (this.yiw.UYh() != 100.0f) goto L6;
        return true;
    L6:
        return false;
    }

    static /* synthetic */ long jlb(pvs r2) {
        return r2.sP;
    }

    static /* synthetic */ cR joF(pvs r0) {
        return r0.yiw;
    }

    static /* synthetic */ NB kj(pvs r0) {
        return r0.sUS;
    }

    static /* synthetic */ sUS mRq(pvs r0) {
        return r0.CvL;
    }

    static /* synthetic */ yiw mnm(pvs r0) {
        return r0.Pj;
    }

    static /* synthetic */ NB nS(pvs r0) {
        return r0.sUS;
    }

    static /* synthetic */ String neB(pvs r0) {
        return r0.pvs;
    }

    static /* synthetic */ NB ny(pvs r0) {
        return r0.sUS;
    }

    static /* synthetic */ sUS od(pvs r0) {
        return r0.CvL;
    }

    private void od() {
        int r0 = this.OT.NB;
        if (r0 != 2) goto L5;
    L11:
        int r1 = mnm.Jd().SE() * 1000;
    L12:
        this.icD.removeCallbacks(this.od);
        this.icD.postDelayed(this.od, r1);
        return;
    L5:
        if (r0 == 1) goto L11;
        if (r0 != 4) goto L10;
        r1 = mnm.Jd().Mxy(String.valueOf(this.qD));
        goto L12
    L10:
        r1 = AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
        goto L12
    }

    static /* synthetic */ cR pR(pvs r0) {
        return r0.yiw;
    }

    static /* synthetic */ long pvs(pvs r0, long r1) {
        r0.cRf = r1;
        return r1;
    }

    static /* synthetic */ String pvs(pvs r0) {
        return r0.pvs;
    }

    private void pvs(float r3, float r4, float r5, float r6, boolean r7) {
        if (r5 > 0.0f) goto L5;
    L38:
        r5 = this.yiw.od().vG();     // Catch: Throwable -> L37
        r6 = this.yiw.od().icD();     // Catch: Throwable -> L37
    L8:
        if (r6 > 0.0f) goto L10;
        return;
    L10:
        if (r5 <= 0.0f) goto L41;
        if (r7 == false) goto L18;
        if (r5 >= r6) goto L16;
        return;
    L16:
        RelativeLayout.LayoutParams r8 = new RelativeLayout.LayoutParams((int) r3, (int) ((r6 * r3) / r5));     // Catch: Throwable -> L37
    L21:
        r8.addRule(13);     // Catch: Throwable -> L37
        if (cRf() != null) goto L24;
        return;
    L24:
        if ((cRf() instanceof TextureView) == false) goto L28;
        View r9 = (TextureView) cRf();     // Catch: Throwable -> L37
    L26:
        r9.setLayoutParams(r8);     // Catch: Throwable -> L37
    L30:
        ViewGroup.LayoutParams r10 = this.ZhG.getLayoutParams();     // Catch: Throwable -> L37
        if (com.bytedance.sdk.component.adexpress.Jd.icD.pvs(mnm.pvs()) == true) goto L33;
        return;
    L33:
        if (this.ZhG.getHeight() <= 0) goto L44;
        if (r10 == null) goto L45;
        r10.width = r8.width;     // Catch: Throwable -> L37
        r10.height = r8.height;     // Catch: Throwable -> L37
        this.ZhG.setLayoutParams(r10);     // Catch: Throwable -> L37
        return;
    L45:
        return;
    L44:
        return;
    L28:
        if ((cRf() instanceof SurfaceView) == false) goto L30;
        r9 = (SurfaceView) cRf();     // Catch: Throwable -> L37
        goto L26
    L18:
        if (r5 <= r6) goto L20;
        return;
    L20:
        r8 = new RelativeLayout.LayoutParams((int) ((r5 * r4) / r6), (int) r4);     // Catch: Throwable -> L37
        goto L21
    L41:
        return;
    L46:
        return;
    L5:
        if (r6 > 0.0f) goto L8;
        goto L38
    }

    private void pvs(final long r10, final long r12) {
        this.yiw.vG(r10);
        this.so = r10;
        this.Gp = r12;
        final int r7 = com.bykv.vk.openvk.component.video.pvs.NB.pvs.pvs(r10, r12);
        this.icD.post(new AnonymousClass4(this, r10, r12, r7));
    }

    static /* synthetic */ void pvs(pvs r0, long r1, long r3) {
        r0.pvs(r1, r3);
    }

    static /* synthetic */ void pvs(pvs r0, com.bykv.vk.openvk.component.video.api.vG.pvs r1) {
        r0.pvs(r1);
    }

    static /* synthetic */ void pvs(pvs r0, yiw r1) {
        r0.pvs(r1);
    }

    static /* synthetic */ boolean pvs(pvs r0, boolean r1) {
        r0.ny = r1;
        return r1;
    }

    static /* synthetic */ sUS qD(pvs r0) {
        return r0.CvL;
    }

    private void qD() {
        this.NB.vG(gA());
        this.NB.pvs(this.OT);
        this.cRf = System.currentTimeMillis();
        this.sUS.vG(8);
        this.sUS.vG(0);
        pvs(new AnonymousClass2(this));
    }

    static /* synthetic */ com.bykv.vk.openvk.component.video.api.Jd.vG.pvs qVe(pvs r0) {
        return r0.dX;
    }

    static /* synthetic */ void qd(pvs r0) {
        r0.sq();
    }

    static /* synthetic */ dyT qh(pvs r0) {
        return r0.icD;
    }

    static /* synthetic */ String rCZ(pvs r0) {
        return r0.pvs;
    }

    static /* synthetic */ void rW(pvs r0) {
        r0.SE();
    }

    static /* synthetic */ dyT rcB(pvs r0) {
        return r0.icD;
    }

    static /* synthetic */ dyT sP(pvs r0) {
        return r0.icD;
    }

    static /* synthetic */ cR sR(pvs r0) {
        return r0.yiw;
    }

    static /* synthetic */ cR sUS(pvs r0) {
        return r0.yiw;
    }

    static /* synthetic */ InterfaceC0249pvs so(pvs r0) {
        return r0.OhP;
    }

    static /* synthetic */ dyT sq(pvs r0) {
        return r0.icD;
    }

    private void sq() {
        Objects.toString(this.yiw.jlb());     // Catch: Throwable -> L48
        if (yWX() == false) goto L5;
        return;
    L5:
        int[] r0 = Pj.icD(mnm.pvs());     // Catch: Throwable -> L48
        boolean r2 = false;
        if (this.yiw.rcB() != 1) goto L8;
        boolean r1 = true;
    L9:
        float r6 = r0[0];     // Catch: Throwable -> L48
        float r7 = r0[1];     // Catch: Throwable -> L48
        float r8 = this.NB.Jd();     // Catch: Throwable -> L48
        float r9 = this.NB.NB();     // Catch: Throwable -> L48
        if (r1 == false) goto L16;
        if (r8 <= r9) goto L19;
        pvs(r6, r7, r8, r9, true);     // Catch: Throwable -> L48
        return;
    L19:
        float r3 = r8 / r9;     // Catch: Throwable -> L48
        float r4 = r6 / r7;     // Catch: Throwable -> L48
        if (r1 == false) goto L27;
        if (r4 < 0.5625f) goto L24;
    L32:
        if (r2 == false) goto L35;
        r6 = r8;
        r7 = r9;
    L35:
        int r5 = (int) r6;     // Catch: Throwable -> L48
        int r10 = (int) r7;     // Catch: Throwable -> L48
        RelativeLayout.LayoutParams r11 = new RelativeLayout.LayoutParams(r5, r10);     // Catch: Throwable -> L48
        r11.addRule(13);     // Catch: Throwable -> L48
        if (cRf() != null) goto L38;
        return;
    L38:
        if ((cRf() instanceof TextureView) == false) goto L42;
        View r12 = (TextureView) cRf();     // Catch: Throwable -> L48
    L40:
        r12.setLayoutParams(r11);     // Catch: Throwable -> L48
    L44:
        ViewGroup.LayoutParams r13 = this.ZhG.getLayoutParams();     // Catch: Throwable -> L48
        if (r13 == null) goto L53;
        r13.height = r10;     // Catch: Throwable -> L48
        r13.width = r5;     // Catch: Throwable -> L48
        this.ZhG.setLayoutParams(r13);     // Catch: Throwable -> L48
        return;
    L53:
        return;
    L42:
        if ((cRf() instanceof SurfaceView) == false) goto L44;
        r12 = (SurfaceView) cRf();     // Catch: Throwable -> L48
        goto L40
    L24:
        if (r3 != 0.5625f) goto L32;
        r8 = (9.0f * r7) / 16.0f;     // Catch: Throwable -> L48
        r9 = r7;
    L31:
        r2 = true;
        goto L32
    L27:
        if (r4 <= 1.7777778f) goto L32;
        if (r3 != 1.7777778f) goto L32;
        r9 = (9.0f * r6) / 16.0f;     // Catch: Throwable -> L48
        r8 = r6;
        goto L31
    L16:
        if (r8 >= r9) goto L19;
        pvs(r6, r7, r8, r9, false);     // Catch: Throwable -> L48
        return;
    L8:
        r1 = false;
    L48:
        th = move-exception;
        Ju.pvs(this.pvs, "changeSize error", th);
    }

    static /* synthetic */ dyT tCd(pvs r0) {
        return r0.icD;
    }

    static /* synthetic */ sUS tQ(pvs r0) {
        return r0.CvL;
    }

    static /* synthetic */ void thO(pvs r0) {
        r0.ea();
    }

    static /* synthetic */ cR uc(pvs r0) {
        return r0.yiw;
    }

    static /* synthetic */ void vA(pvs r0) {
        r0.jlb();
    }

    static /* synthetic */ sUS vG(pvs r0) {
        return r0.CvL;
    }

    static /* synthetic */ void vG(pvs r0, yiw r1) {
        r0.icD(r1);
    }

    static /* synthetic */ boolean vG(pvs r0, boolean r1) {
        r0.ny = r1;
        return r1;
    }

    static /* synthetic */ long wjr(pvs r2) {
        return r2.so;
    }

    static /* synthetic */ com.bykv.vk.openvk.component.video.api.Jd.vG.pvs wr(pvs r0) {
        return r0.dX;
    }

    static /* synthetic */ NB xa(pvs r0) {
        return r0.sUS;
    }

    static /* synthetic */ NB yWX(pvs r0) {
        return r0.sUS;
    }

    private boolean yWX() {
        if (cRf() != null) goto L5;
    L13:
        return true;
    L5:
        if (this.NB == null) goto L13;
        if (this.yiw.gSd() != null) goto L13;
        if (this.yiw.ae() == 1) goto L13;
        return false;
    }

    static /* synthetic */ sUS yhq(pvs r0) {
        return r0.CvL;
    }

    static /* synthetic */ cR yiw(pvs r0) {
        return r0.yiw;
    }

    static /* synthetic */ sUS zM(pvs r0) {
        return r0.CvL;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void Jd() {
        vG();
    }

    public void Pj() {
        if (this.gSd == false) goto L5;
        return;
    L5:
        if (this.zM.get() == false) goto L13;
        CvL();
        com.bytedance.sdk.openadsdk.core.yiw.pvs r0 = this.yiw.ig();
        if (r0 != null) goto L9;
        return;
    L9:
        if (r0.pvs() == null) goto L15;
        r0.pvs().vG(NB());
        return;
    L15:
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.pvs.pvs
    public boolean ZhG() {
        return true;
    }

    protected void cR() {
    }

    public com.bykv.vk.openvk.component.video.api.renderview.icD cRf() {
        NB r0 = this.sUS;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.Ju();
    }

    public void dx() {
        this.dx.pvs(null, 0, 0);
    }

    public void gSd() {
        sUS r0 = this.CvL;
        if (r0 == null) goto L6;
        r0.pvs(13);
        return;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void icD() {
        NB r0 = this.sUS;
        if (r0 == null) goto L5;
        r0.pvs();
        this.sUS.bNS();
        this.sUS.cR();
    L5:
        vG r1 = this.NB;
        if (r1 == null) goto L19;
        if (r1.yiw() == true) goto L10;
        vG r2 = this.NB;
        long r3 = this.so;
    L17:
        r2.pvs(false, r3, this.bNS);
        goto L19
    L10:
        if (this.kj == true) goto L12;
        icD(this.ae);
        goto L19
    L12:
        if (so.OT() == false) goto L14;
        this.NB.icD(3);
        r2 = this.NB;
        r3 = r2.vA();
        goto L17
    L14:
        rCZ();
    L19:
        if (this.gSd == false) goto L21;
        return;
    L21:
        if (this.zM.get() == false) goto L29;
        CvL();
        com.bytedance.sdk.openadsdk.core.yiw.pvs r4 = this.yiw.ig();
        if (r4 != null) goto L25;
        return;
    L25:
        if (r4.pvs() == null) goto L31;
        r4.pvs().vG(NB());
        return;
    L31:
        return;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.pvs
    public void pvs(com.bykv.vk.openvk.component.video.api.Jd.icD r3, View r4) {
        vG r5 = this.NB;
        if (r5 != null) goto L6;
        return;
    L6:
        if (r5.sUS() == false) goto L10;
        pvs();
        this.sUS.icD(true, false);
        this.sUS.sUS();
        return;
    L10:
        if (this.NB.yiw() == true) goto L18;
        NB r6 = this.sUS;
        if (r6 == null) goto L14;
        r6.vG(this.ZhG);
    L14:
        Jd(this.so);
        NB r7 = this.sUS;
        if (r7 == null) goto L22;
        r7.icD(false, false);
        return;
    L22:
        return;
    L18:
        icD();
        NB r8 = this.sUS;
        if (r8 == null) goto L23;
        r8.icD(false, false);
        return;
    }

    public void pvs(InterfaceC0249pvs r1) {
        this.OhP = r1;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void pvs(boolean r1, int r2) {
        vG();
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public boolean pvs(@NonNull com.bykv.vk.openvk.component.video.api.vG.vG r8) {
        boolean r1 = false;
        if (this.NB == null) goto L7;
        String r9 = this.pvs;
        String r0 = "playVideoUrl: already invoked";
    L5:
        Ju.pvs(r9, r0);
        return false;
    L7:
        r8.Ju();
        if (TextUtils.isEmpty(r8.Ju()) == false) goto L10;
        r9 = this.pvs;
        r0 = "No video info";
        goto L5
    L10:
        icD(r8);
        r8.vG(1);
        this.jlb = !r8.Ju().startsWith("http");
        if (this.CvL != null) goto L13;
    L27:
        ae();
        if (r8.yiw() <= 0) goto L30;
        long r2 = r8.yiw();
        this.so = r2;
        this.Mxy = Math.max(this.Mxy, r2);
    L30:
        NB r3 = this.sUS;
        if (r3 == null) goto L33;
        r3.pvs();
        this.sUS.yiw();
        this.sUS.vG(r8.NB(), r8.sUS());
        this.sUS.vG(this.ZhG);
    L33:
        vG r10 = new vG();
        this.NB = r10;
        r10.pvs(this.dx);
        zM();
        this.sP = 0;
        qD();
        return true;
    L13:
        if (this.OT.NB != 1) goto L15;
        int r4 = mnm.Jd().Wyp(String.valueOf(this.qD));
    L16:
        ViewGroup r5 = this.ZhG;
        if (r5 == null) goto L23;
        View r6 = (View) r5.getParent();
        if (r6 == null) goto L23;
        View r7 = r6.findViewById(kj.kj);     // Catch: Throwable -> L22
        View r11 = r6.findViewById(kj.XPz);     // Catch: Throwable -> L22
        sUS r12 = this.CvL;     // Catch: Throwable -> L22
        FriendlyObstructionPurpose r13 = FriendlyObstructionPurpose.OTHER;     // Catch: Throwable -> L22
        r12.pvs(r11, r13);     // Catch: Throwable -> L22
        this.CvL.pvs(r7, r13);     // Catch: Throwable -> L22
    L23:
        sUS r14 = this.CvL;
        if (r4 <= 0) goto L26;
        r1 = true;
    L26:
        r14.pvs(r1, r4 / 1000.0f);
        goto L27
    L15:
        r4 = mnm.Jd().zM(String.valueOf(this.qD));
        goto L16
    }

    public void sP() {
        sUS r0 = this.CvL;
        if (r0 == null) goto L6;
        r0.pvs(2);
        return;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void vG() {
        vG r0 = this.NB;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.kj();
        this.NB = null;
        NB r1 = this.sUS;
        if (r1 == null) goto L8;
        r1.Mxy();
    L8:
        this.icD.removeCallbacks(this.od);
        this.icD.removeCallbacksAndMessages(null);
        sUS r2 = this.CvL;
        if (r2 == null) goto L12;
        r2.Jd();
        return;
    }

    protected void yiw(boolean r6) {
        Objects.toString(this.yiw.jlb());     // Catch: Throwable -> L30
        if (yWX() == false) goto L6;
        if (r6 == true) goto L6;
        return;
    L6:
        float r7 = this.NB.Jd();     // Catch: Throwable -> L30
        float r0 = this.NB.NB();     // Catch: Throwable -> L30
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams((int) r7, (int) r0);     // Catch: Throwable -> L30
        r1.addRule(13);     // Catch: Throwable -> L30
        if (cRf() != null) goto L9;
        return;
    L9:
        if ((cRf() instanceof TextureView) == false) goto L13;
        View r2 = (TextureView) cRf();     // Catch: Throwable -> L30
    L11:
        r2.setLayoutParams(r1);     // Catch: Throwable -> L30
    L15:
        ViewGroup.LayoutParams r3 = this.ZhG.getLayoutParams();     // Catch: Throwable -> L30
        if (this.ZhG.getHeight() <= 0) goto L36;
        float r4 = Math.min(this.ZhG.getWidth() / r7, this.ZhG.getHeight() / r0);     // Catch: Throwable -> L30
        if (r3 == null) goto L37;
        r1.width = (int) (r7 * r4);     // Catch: Throwable -> L30
        r1.height = (int) (r0 * r4);     // Catch: Throwable -> L30
        if ((cRf() instanceof TextureView) == false) goto L24;
        View r8 = (TextureView) cRf();     // Catch: Throwable -> L30
    L22:
        r8.setLayoutParams(r1);     // Catch: Throwable -> L30
    L27:
        if (this.OT.NB != 4) goto L38;
        r3.width = r1.width;     // Catch: Throwable -> L30
        r3.height = r1.height;     // Catch: Throwable -> L30
        this.ZhG.setLayoutParams(r3);     // Catch: Throwable -> L30
        return;
    L38:
        return;
    L24:
        if ((cRf() instanceof SurfaceView) == false) goto L27;
        r8 = (SurfaceView) cRf();     // Catch: Throwable -> L30
        goto L22
    L37:
        return;
    L36:
        return;
    L13:
        if ((cRf() instanceof SurfaceView) == false) goto L15;
        r2 = (SurfaceView) cRf();     // Catch: Throwable -> L30
    L30:
        th = move-exception;
        Ju.pvs(this.pvs, "changeSize error", th);
    }
}
