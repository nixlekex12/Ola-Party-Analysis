package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.component.utils.dyT;
import com.bytedance.sdk.component.utils.mnm;
import com.bytedance.sdk.component.utils.ny;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.nativeexpress.vA;
import com.bytedance.sdk.openadsdk.core.yiw.sUS;
import com.bytedance.sdk.openadsdk.icD.Jd.icD.bNS;
import com.bytedance.sdk.openadsdk.icD.yiw;
import com.bytedance.sdk.openadsdk.layout.TTVideoDetailLayout;
import com.bytedance.sdk.openadsdk.layout.TTVideoPlayLayoutForLiveLayout;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class vG extends com.bytedance.sdk.openadsdk.core.video.pvs.pvs {
    private int BSi;
    private final ny.pvs CjQ;
    private int OhP;
    private final String Pj;
    private yiw SE;
    private final Runnable ZsW;
    private final boolean cRf;
    private boolean cnN;
    private final boolean dx;
    private int ea;
    private long gA;
    private boolean gSd;
    private int jhZ;
    private long jlb;
    private WeakReference<pvs> od;
    private WeakReference<com.bykv.vk.openvk.component.video.api.Jd.vG.Jd> qD;
    private final boolean sP;
    private final com.bykv.vk.openvk.component.video.api.pvs.InterfaceC0182pvs sq;
    private icD yWX;

    public interface pvs {
        void pvs(int r1);

        void sUS();
    }

    public vG(Context r3, ViewGroup r4, cR r5, String r6, boolean r7, boolean r8, boolean r9, yiw r10) {
        super(r3, r5, r4);
        this.gSd = true;
        this.sq = new AnonymousClass1(this);
        this.ea = 0;
        this.ZsW = new AnonymousClass4(this);
        this.CjQ = new AnonymousClass6(this);
        this.cnN = false;
        this.BSi = mnm.vG(r3);
        pvs(r7);
        this.Pj = r6;
        this.OhP = r4.getWidth();     // Catch: Throwable -> L8
        this.jhZ = r4.getHeight();     // Catch: Throwable -> L8
    L4:
        pvs(r3);
        this.dx = true;
        this.cRf = r8;
        this.sP = r9;
        if (r10 == null) goto L11;
        this.SE = r10;
        return;
    }

    static /* synthetic */ com.bykv.vk.openvk.component.video.api.renderview.icD ABo(vG r0) {
        return r0.qD();
    }

    static /* synthetic */ boolean AEt(vG r0) {
        return r0.bNS;
    }

    static /* synthetic */ long Ayu(vG r2) {
        return r2.so;
    }

    static /* synthetic */ void BSi(vG r0) {
        r0.gSd();
    }

    static /* synthetic */ dyT Ca(vG r0) {
        return r0.icD;
    }

    static /* synthetic */ dyT CjQ(vG r0) {
        return r0.icD;
    }

    static /* synthetic */ boolean CvL(vG r0) {
        return r0.dx;
    }

    static /* synthetic */ sUS Cwg(vG r0) {
        return r0.CvL;
    }

    static /* synthetic */ NB EFw(vG r0) {
        return r0.sUS;
    }

    static /* synthetic */ long FFl(vG r2) {
        return r2.so;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.core.video.vG.vG FN(vG r0) {
        return r0.NB;
    }

    static /* synthetic */ String Gp(vG r0) {
        return r0.pvs;
    }

    static /* synthetic */ sUS HWd(vG r0) {
        return r0.CvL;
    }

    static /* synthetic */ boolean IP(vG r0) {
        return r0.IP;
    }

    private void Jd(int r2) {
        if (this.BSi != r2) goto L5;
        return;
    L5:
        this.BSi = r2;
        if (r2 == 4) goto L10;
        if (r2 == 0) goto L10;
        this.vA = false;
    L10:
        if (this.vA == false) goto L12;
    L16:
        WeakReference<pvs> r3 = this.od;
        if (r3 != null) goto L19;
        return;
    L19:
        if (r3.get() == null) goto L23;
        this.od.get().pvs(this.BSi);
        return;
    L23:
        return;
    L12:
        if (bNS() == true) goto L16;
        if (this.cRf == false) goto L16;
        icD(2, r2);
        goto L16
    }

    static /* synthetic */ void Jd(vG r0) {
        r0.cRf();
    }

    static /* synthetic */ NB Ju(vG r0) {
        return r0.sUS;
    }

    static /* synthetic */ sUS MY(vG r0) {
        return r0.CvL;
    }

    static /* synthetic */ NB Mnp(vG r0) {
        return r0.sUS;
    }

    static /* synthetic */ cR Mxy(vG r0) {
        return r0.yiw;
    }

    static /* synthetic */ dyT NB(vG r0) {
        return r0.icD;
    }

    private void NB(int r2) {
        Jd(r2);
        if (r2 != 4) goto L6;
        this.mnm = false;
        return;
    }

    static /* synthetic */ dyT OT(vG r0) {
        return r0.icD;
    }

    static /* synthetic */ String Oa(vG r0) {
        return r0.pvs;
    }

    static /* synthetic */ dyT OhP(vG r0) {
        return r0.icD;
    }

    static /* synthetic */ NB OyE(vG r0) {
        return r0.sUS;
    }

    static /* synthetic */ NB Pj(vG r0) {
        return r0.sUS;
    }

    static /* synthetic */ String RGX(vG r0) {
        return r0.pvs;
    }

    static /* synthetic */ String RKd(vG r0) {
        return r0.pvs;
    }

    static /* synthetic */ cR SE(vG r0) {
        return r0.yiw;
    }

    static /* synthetic */ cR SJ(vG r0) {
        return r0.yiw;
    }

    static /* synthetic */ String Tdd(vG r0) {
        return r0.pvs;
    }

    static /* synthetic */ cR UYh(vG r0) {
        return r0.yiw;
    }

    static /* synthetic */ cR Wby(vG r0) {
        return r0.yiw;
    }

    static /* synthetic */ Runnable Wyp(vG r0) {
        return r0.ZsW;
    }

    static /* synthetic */ sUS Ye(vG r0) {
        return r0.CvL;
    }

    static /* synthetic */ NB ZhG(vG r0) {
        return r0.sUS;
    }

    static /* synthetic */ cR Zm(vG r0) {
        return r0.yiw;
    }

    static /* synthetic */ NB ZsW(vG r0) {
        return r0.sUS;
    }

    static /* synthetic */ String ae(vG r0) {
        return r0.pvs;
    }

    static /* synthetic */ WeakReference bNS(vG r0) {
        return r0.od;
    }

    static /* synthetic */ NB cGU(vG r0) {
        return r0.sUS;
    }

    static /* synthetic */ cR cR(vG r0) {
        return r0.yiw;
    }

    static /* synthetic */ com.bykv.vk.openvk.component.video.api.Jd.vG.pvs cRf(vG r0) {
        return r0.dX;
    }

    private void cRf() {
        this.ea++;
        NB r0 = this.sUS;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.icD();
        com.bykv.vk.openvk.component.video.api.Jd.vG.pvs r1 = this.dX;
        if (r1 == null) goto L8;
        r1.pvs(this.jlb, com.bykv.vk.openvk.component.video.pvs.NB.pvs.pvs(this.so, this.Gp));
    L8:
        this.jlb = System.currentTimeMillis() - this.gA;
        if (this.gSd == false) goto L12;
        this.sUS.pvs(this.yiw, null, true);
    L12:
        if (this.uc == true) goto L15;
        this.uc = true;
        long r3 = this.Gp;
        pvs(r3, r3);
        long r4 = this.Gp;
        this.so = r4;
        this.Mxy = r4;
        icD(this.SE);
    L15:
        if (this.IP == false) goto L17;
    L19:
        this.Ju = true;
        return;
    L17:
        if (this.cR == false) goto L19;
        NB(this.sUS, null);
        goto L19
    }

    static /* synthetic */ NB cnN(vG r0) {
        return r0.sUS;
    }

    static /* synthetic */ dyT dX(vG r0) {
        return r0.icD;
    }

    static /* synthetic */ NB dx(vG r0) {
        return r0.sUS;
    }

    static /* synthetic */ NB dyT(vG r0) {
        return r0.sUS;
    }

    static /* synthetic */ NB ea(vG r0) {
        return r0.sUS;
    }

    static /* synthetic */ cR elv(vG r0) {
        return r0.yiw;
    }

    static /* synthetic */ cR gA(vG r0) {
        return r0.yiw;
    }

    static /* synthetic */ long gSd(vG r2) {
        return r2.so;
    }

    private void gSd() {
    L36:
        th = move-exception;
        th.toString();
        return;
    L3:
        if (qD() == null) goto L34;
        com.bytedance.sdk.openadsdk.core.video.vG.vG r0 = this.NB;     // Catch: Throwable -> L36
        if (r0 == null) goto L34;
        if (this.ZhG == null) goto L34;
        int r1 = r0.Jd();     // Catch: Throwable -> L36
        int r2 = this.NB.NB();     // Catch: Throwable -> L36
        final int r3 = this.ZhG.getWidth();     // Catch: Throwable -> L36
        final int r4 = this.ZhG.getHeight();     // Catch: Throwable -> L36
        if (r3 <= 0) goto L40;
        if (r4 <= 0) goto L41;
        if (r2 <= 0) goto L42;
        if (r1 <= 0) goto L43;
        if (r1 != r2) goto L21;
        if (r3 <= r4) goto L18;
        int r5 = r4;
    L19:
        int r6 = r5;
    L24:
        if (r5 > r4) goto L28;
        if (r5 <= 0) goto L28;
        r4 = r5;
    L28:
        if (r6 > r3) goto L32;
        if (r6 <= 0) goto L32;
        r3 = r6;
    L32:
        this.icD.post(new AnonymousClass5(this, r3, r4));     // Catch: Throwable -> L36
        return;
    L18:
        r5 = r3;
        goto L19
    L21:
        if (r1 <= r2) goto L23;
        r5 = (int) ((((double) r3) * 1.0d) / ((double) ((r1 * 1.0f) / r2)));     // Catch: Throwable -> L36
        r6 = r3;
        goto L24
    L23:
        r6 = (int) ((((double) r4) * 1.0d) / ((double) ((r2 * 1.0f) / r1)));     // Catch: Throwable -> L36
        r5 = r4;
        goto L24
    L43:
        return;
    L42:
        return;
    L41:
        return;
    L40:
        return;
    L34:
        Objects.toString(this.Wyp);     // Catch: Throwable -> L36
        Objects.toString(qD());     // Catch: Throwable -> L36
    }

    static /* synthetic */ sUS icD(vG r0) {
        return r0.CvL;
    }

    static /* synthetic */ void icD(vG r0, yiw r1) {
        r0.pvs(r1);
    }

    private boolean icD(int r6, int r7) {
        if (r7 != 0) goto L8;
        pvs();
        this.mnm = true;
        NB r2 = this.sUS;
        if (r2 == null) goto L8;
        r2.pvs(this.yiw, null, false);
    L8:
        if (r7 == 4) goto L17;
        if (r7 == 0) goto L17;
        NB r8 = this.sUS;
        if (r8 == null) goto L13;
        r8.pvs();
    L13:
        pvs();
        this.mnm = true;
        this.vA = false;
        NB r9 = this.sUS;
        if (r9 != null) goto L16;
    L21:
        return true;
    L16:
        return r9.pvs(r6, this.yiw.od(), this.sP);
    L17:
        if (r7 != 4) goto L21;
        this.mnm = false;
        NB r10 = this.sUS;
        if (r10 == null) goto L21;
        r10.bNS();
        goto L21
    }

    static /* synthetic */ boolean icD(vG r0, boolean r1) {
        r0.ny = r1;
        return r1;
    }

    static /* synthetic */ NB ig(vG r0) {
        return r0.sUS;
    }

    static /* synthetic */ cR jhZ(vG r0) {
        return r0.yiw;
    }

    static /* synthetic */ NB jlb(vG r0) {
        return r0.sUS;
    }

    static /* synthetic */ dyT joF(vG r0) {
        return r0.icD;
    }

    static /* synthetic */ NB kj(vG r0) {
        return r0.sUS;
    }

    static /* synthetic */ NB mRq(vG r0) {
        return r0.sUS;
    }

    static /* synthetic */ dyT mnm(vG r0) {
        return r0.icD;
    }

    static /* synthetic */ dyT neB(vG r0) {
        return r0.icD;
    }

    static /* synthetic */ WeakReference ny(vG r0) {
        return r0.qD;
    }

    static /* synthetic */ com.bykv.vk.openvk.component.video.api.Jd.vG.pvs od(vG r0) {
        return r0.dX;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.core.video.vG.vG pR(vG r0) {
        return r0.NB;
    }

    static /* synthetic */ long pvs(vG r0, long r1) {
        r0.gA = r1;
        return r1;
    }

    static /* synthetic */ cR pvs(vG r0) {
        return r0.yiw;
    }

    private void pvs(long r9, long r11) {
        this.yiw.vG(r9);
        this.so = r9;
        this.Gp = r11;
        this.sUS.pvs(r9, r11);
        int r0 = com.bykv.vk.openvk.component.video.pvs.NB.pvs.pvs(r9, r11);
        this.sUS.pvs(r0);
        com.bykv.vk.openvk.component.video.api.Jd.vG.pvs r1 = this.dX;     // Catch: Throwable -> L7
        if (r1 == null) goto L9;
        r1.pvs(r9, r11);     // Catch: Throwable -> L7
    L9:
        com.bytedance.sdk.openadsdk.core.yiw.pvs r2 = this.yiw.ig();
        if (r2 != null) goto L12;
        return;
    L12:
        if (r2.pvs() == null) goto L18;
        r2.pvs().pvs(r9, r11, this.CvL);
        return;
    L18:
        return;
    L7:
        th = move-exception;
        Ju.pvs(this.pvs, "onProgressUpdate error: ", th);
        goto L9
    }

    private void pvs(Context r10) {
        if (this.IP == false) goto L5;
        ViewGroup r0 = new TTVideoPlayLayoutForLiveLayout(r10);
    L6:
        ViewGroup r3 = r0;
        if (this.IP == false) goto L9;
        NB r1 = new NB(r10, r3, true, 17, this.yiw, this, ny());
    L10:
        this.sUS = r1;
        this.sUS.pvs(this);
        return;
    L9:
        r1 = new Jd(r10, r3, true, 17, this.yiw, this, false);
        goto L10
    L5:
        r0 = new TTVideoDetailLayout(r10);
        goto L6
    }

    static /* synthetic */ void pvs(vG r0, int r1) {
        r0.NB(r1);
    }

    static /* synthetic */ void pvs(vG r0, long r1, long r3) {
        r0.pvs(r1, r3);
    }

    static /* synthetic */ void pvs(vG r0, com.bykv.vk.openvk.component.video.api.vG.pvs r1) {
        r0.pvs(r1);
    }

    static /* synthetic */ void pvs(vG r0, yiw r1) {
        r0.pvs(r1);
    }

    static /* synthetic */ boolean pvs(vG r0, int r1, int r2) {
        return r0.vG(r1, r2);
    }

    static /* synthetic */ boolean pvs(vG r0, boolean r1) {
        r0.ny = r1;
        return r1;
    }

    static /* synthetic */ long qD(vG r2) {
        return r2.Gp;
    }

    private com.bykv.vk.openvk.component.video.api.renderview.icD qD() {
        if (this.Wyp.getResources().getConfiguration().orientation != 1) goto L8;
        NB r0 = this.sUS;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.Ju();
    L8:
        return null;
    }

    static /* synthetic */ cR qd(vG r0) {
        return r0.yiw;
    }

    static /* synthetic */ dyT qh(vG r0) {
        return r0.icD;
    }

    static /* synthetic */ yiw rCZ(vG r0) {
        return r0.SE;
    }

    static /* synthetic */ sUS rW(vG r0) {
        return r0.CvL;
    }

    static /* synthetic */ sUS rcB(vG r0) {
        return r0.CvL;
    }

    static /* synthetic */ long sP(vG r2) {
        return r2.jlb;
    }

    private void sP() {
        com.bytedance.sdk.openadsdk.core.video.vG.vG r0 = this.NB;
        if (r0 == null) goto L12;
        if (r0.yiw() == true) goto L7;
        this.NB.pvs(false, this.so, this.bNS);
        goto L12
    L7:
        if (this.kj == false) goto L9;
        rCZ();
        goto L12
    L9:
        icD(this.ae);
    L12:
        if (this.zM.get() == false) goto L15;
        CvL();
        return;
    }

    static /* synthetic */ long sR(vG r2) {
        return r2.so;
    }

    static /* synthetic */ cR sUS(vG r0) {
        return r0.yiw;
    }

    static /* synthetic */ long so(vG r2) {
        return r2.so;
    }

    static /* synthetic */ sUS sq(vG r0) {
        return r0.CvL;
    }

    static /* synthetic */ long tCd(vG r2) {
        return r2.so;
    }

    static /* synthetic */ dyT tQ(vG r0) {
        return r0.icD;
    }

    static /* synthetic */ dyT thO(vG r0) {
        return r0.icD;
    }

    static /* synthetic */ sUS uc(vG r0) {
        return r0.CvL;
    }

    static /* synthetic */ void vA(vG r0) {
        r0.jlb();
    }

    static /* synthetic */ sUS vG(vG r0) {
        return r0.CvL;
    }

    private void vG(com.bykv.vk.openvk.component.video.api.vG.vG r4) {
        r4.vG(0);
        this.NB.pvs(r4);
        this.gA = System.currentTimeMillis();
        this.sUS.vG(8);
        this.sUS.vG(0);
        pvs(new AnonymousClass3(this));
        if (this.IP == false) goto L6;
        cR();
        return;
    }

    static /* synthetic */ void vG(vG r0, yiw r1) {
        r0.pvs(r1);
    }

    private boolean vG(int r3, int r4) {
        if (r3 != (-1010)) goto L5;
    L15:
        boolean r5 = true;
    L16:
        if (r4 != 1) goto L18;
        return true;
    L18:
        if (r4 != 700) goto L20;
        return true;
    L20:
        if (r4 != 800) goto L22;
        return true;
    L22:
        return r5;
    L5:
        if (r3 == (-1007)) goto L15;
        if (r3 == (-1004)) goto L15;
        if (r3 == (-110)) goto L15;
        if (r3 == 100) goto L15;
        if (r3 == 200) goto L15;
        r5 = false;
        goto L16
    }

    static /* synthetic */ boolean vG(vG r0, boolean r1) {
        r0.ny = r1;
        return r1;
    }

    static /* synthetic */ sUS wjr(vG r0) {
        return r0.CvL;
    }

    static /* synthetic */ sUS yWX(vG r0) {
        return r0.CvL;
    }

    static /* synthetic */ sUS yhq(vG r0) {
        return r0.CvL;
    }

    static /* synthetic */ cR yiw(vG r0) {
        return r0.yiw;
    }

    static /* synthetic */ sUS zM(vG r0) {
        return r0.CvL;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void Jd() {
        com.bytedance.sdk.openadsdk.core.video.vG.vG r0 = this.NB;
        if (r0 == null) goto L6;
        r0.kj();
        this.NB = null;
    L6:
        if (this.gSd == true) goto L9;
        return;
    L9:
        if ("embeded_ad".equals(this.Pj) == true) goto L11;
        this.sUS.pvs(this.yiw, null, true);
    L12:
        this.icD.removeCallbacksAndMessages(null);
        this.qh.clear();
        if (this.IP == false) goto L16;
        dx();
        return;
    L16:
        return;
    L11:
        this.sUS.uc();
        goto L12
    }

    public void Pj() {
        sUS r0 = this.CvL;
        if (r0 == null) goto L6;
        r0.pvs(13);
        return;
    }

    public void cR() {
        if (this.cnN == false) goto L5;
        return;
    L5:
        if (this.rCZ == false) goto L10;
        Context r0 = com.bytedance.sdk.openadsdk.core.mnm.pvs().getApplicationContext();
        this.cnN = true;
        ny.pvs(this.CjQ, r0);
        return;
    }

    public void dx() {
        if (this.cnN == true) goto L5;
        return;
    L5:
        if (this.rCZ == false) goto L10;
        this.cnN = false;
        ny.pvs(this.CjQ);
        return;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void icD() {
        NB r0 = this.sUS;
        if (r0 == null) goto L5;
        r0.pvs();
    L5:
        NB r1 = this.sUS;
        if (r1 == null) goto L8;
        r1.cR();
    L8:
        sP();
    }

    public sUS pvs(View r3, List<Pair<View, FriendlyObstructionPurpose>> r4) {
        if (this.yiw.SJ() == true) goto L5;
        return null;
    L5:
        if (this.CvL != null) goto L7;
        this.CvL = sUS.pvs();
    L7:
        this.CvL.pvs(r3, this.yiw.ig().IP());
        if (r4 == null) goto L22;
        if (r4.size() <= 0) goto L22;
        Iterator<Pair<View, FriendlyObstructionPurpose>> r5 = r4.iterator();
    L13:
        if (r5.hasNext() == false) goto L22;
        Pair<View, FriendlyObstructionPurpose> r6 = r5.next();
        if (r6 == null) goto L13;
        Object r0 = r6.second;
        if (r0 != null) goto L19;
        FriendlyObstructionPurpose r1 = FriendlyObstructionPurpose.OTHER;
    L20:
        this.CvL.pvs((View) r6.first, r1);
        goto L13
    L19:
        r1 = (FriendlyObstructionPurpose) r0;
    L22:
        return this.CvL;
    }

    public void pvs(int r1, int r2) {
        if (r1 == 0) goto L7;
        if (r2 == 0) goto L8;
        this.OhP = r1;
        this.jhZ = r2;
        return;
    L8:
        return;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.pvs
    public void pvs(com.bykv.vk.openvk.component.video.api.Jd.icD r3, View r4) {
        com.bytedance.sdk.openadsdk.core.video.vG.vG r5 = this.NB;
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
        so(false);
        NB r8 = this.sUS;
        if (r8 == null) goto L23;
        r8.icD(false, false);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.pvs.pvs
    public void pvs(com.bykv.vk.openvk.component.video.api.Jd.icD r1, View r2, boolean r3) {
        sUS(!this.cR);
        if ((this.Wyp instanceof Activity) == true) goto L5;
        return;
    L5:
        NB r4 = this.sUS;
        if (r4 == null) goto L8;
        r4.icD(this.ZhG);
        this.sUS.vG(false);
    L8:
        pvs(1);
        WeakReference<com.bykv.vk.openvk.component.video.api.Jd.vG.icD> r5 = this.dyT;
        if (r5 == null) goto L11;
        com.bykv.vk.openvk.component.video.api.Jd.vG.icD r6 = r5.get();
    L12:
        if (r6 == null) goto L15;
        r6.pvs(this.cR);
        return;
    L15:
        return;
    L11:
        r6 = null;
        goto L12
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.pvs.pvs, com.bykv.vk.openvk.component.video.api.Jd.vG
    public void pvs(com.bykv.vk.openvk.component.video.api.Jd.vG.Jd r2) {
        this.qD = new WeakReference(r2);
    }

    public void pvs(PAGNativeAd r2) {
        if (this.IP == false) goto L8;
        NB r0 = this.sUS;
        if (r0 == null) goto L9;
        r0.pvs(r2);
        return;
    L9:
        return;
    }

    public void pvs(final NativeVideoTsView.pvs r3) {
        if (this.IP == false) goto L8;
        NB r0 = this.sUS;
        if (r0 == null) goto L9;
        r0.pvs(new AnonymousClass2(this, r3));
        return;
    L9:
        return;
    }

    public void pvs(icD r1) {
        this.yWX = r1;
    }

    public void pvs(pvs r2) {
        this.od = new WeakReference(r2);
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void pvs(boolean r3, int r4) {
        if (this.uc == false) goto L5;
    L9:
        Jd();
        sUS r5 = this.CvL;
        if (r5 == null) goto L13;
        r5.Jd();
        return;
    L13:
        return;
    L5:
        if (this.zM.get() == false) goto L9;
        if (r3 == false) goto L8;
        bNS.pvs r6 = new bNS.pvs();
        r6.pvs(NB());
        r6.vG(so());
        r6.icD(sUS());
        r6.vG(r4);
        r6.Jd(yiw());
        com.bytedance.sdk.openadsdk.icD.Jd.pvs.pvs.pvs(this.sUS, r6, this.SE);
        this.uc = false;
        goto L9
    L8:
        Gp();
        goto L9
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public boolean pvs(com.bykv.vk.openvk.component.video.api.vG.vG r10) {
        if (this.NB == null) goto L7;
        ApmHelper.reportCustomError("", "twice playVideoUrl", new IllegalStateException());
        return true;
    L7:
        if (TextUtils.isEmpty(r10.Ju()) == false) goto L10;
        Ju.pvs(this.pvs, "[video] play video stop , because no video info");
        return false;
    L10:
        vG(false);
        r10.Ju();
        icD(r10);
        ae();
        sUS r0 = this.CvL;
        if (r0 == null) goto L14;
        r0.pvs(false, 0.0f);
    L14:
        if (vA.icD(this.Pj) == true) goto L16;
    L17:
        this.so = r10.yiw();
    L19:
        if (r10.yiw() > 0) goto L21;
        this.uc = false;
        this.zM.set(false);
    L22:
        NB r1 = this.sUS;
        if (r1 == null) goto L29;
        r1.pvs();
        if (this.ea != 0) goto L27;
        this.sUS.yiw();
    L27:
        this.sUS.vG(r10.NB(), r10.sUS());
        this.sUS.vG(this.ZhG);
        this.sUS.pvs(r10.NB(), r10.sUS());
    L29:
        if (this.NB != null) goto L31;
        com.bytedance.sdk.openadsdk.core.video.vG.vG r2 = new com.bytedance.sdk.openadsdk.core.video.vG.vG();
        this.NB = r2;
        r2.pvs(this.sq);
    L31:
        zM();
        this.jlb = 0;
        vG(r10);     // Catch: Exception -> L34
        return true;
    L34:
        e = move-exception;
        Ju.pvs(this.pvs, "[video] invoke NativeVideoController#playVideo cause exception :".concat(String.valueOf(e)));
        return false;
    L21:
        long r5 = r10.yiw();
        this.so = r5;
        this.Mxy = Math.max(this.Mxy, r5);
        goto L22
    L16:
        if (this.so > 0) goto L19;
        goto L17
    }

    public void so(boolean r2) {
        NB r0 = this.sUS;
        if (r0 == null) goto L5;
        r0.pvs();
    L5:
        NB r1 = this.sUS;
        if (r1 == null) goto L9;
        if (r2 == false) goto L9;
        r1.cR();
    L9:
        sP();
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void vG() {
        pvs(true, 3);
    }

    public void vG(int r2) {
        Jd(r2);
        if (r2 != 4) goto L6;
        this.mnm = false;
        icD();
        return;
    }

    public void yiw(boolean r1) {
        this.gSd = r1;
    }
}
