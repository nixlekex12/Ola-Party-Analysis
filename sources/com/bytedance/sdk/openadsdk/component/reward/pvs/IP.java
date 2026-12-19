package com.bytedance.sdk.openadsdk.component.reward.pvs;

import android.app.Activity;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.rCZ;
import com.bytedance.sdk.openadsdk.core.model.vA;
import com.bytedance.sdk.openadsdk.utils.jlb;
import java.io.File;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class IP {
    private String IP;
    final boolean Jd;
    private int Ju;
    private FrameLayout Mxy;
    protected boolean NB;
    private final String Wyp;
    private HashSet<String> bNS;
    private boolean cR;
    boolean icD;
    private long kj;
    private boolean mnm;
    protected boolean pvs;
    private long qh;
    com.bykv.vk.openvk.component.video.api.Jd.vG sUS;
    private final cR so;
    private com.bytedance.sdk.openadsdk.icD.yiw uc;
    private final pvs vA;
    boolean vG;
    private final Activity yiw;
    private com.bytedance.sdk.openadsdk.core.video.vG.pvs.InterfaceC0249pvs zM;

    public IP(pvs r2) {
        this.Ju = -1;
        this.vA = r2;
        this.yiw = r2.od;
        this.so = r2.icD;
        this.Jd = r2.Jd;
        this.Wyp = r2.NB;
        this.bNS = new HashSet();
    }

    private void Pj() {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.sUS;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.kj() == null) goto L15;
        this.qh = this.sUS.NB();
        if (this.sUS.kj().vG() == false) goto L10;
    L11:
        this.sUS.pvs();
        this.sUS.vG();
        this.pvs = true;
        return;
    L10:
        if (this.sUS.kj().icD() == false) goto L11;
        return;
    }

    static /* synthetic */ String icD(IP r0) {
        return r0.IP;
    }

    private void icD(long r6, long r8) {
        int r1 = (int) Math.abs(((long) this.Ju) - r6);
        int r0 = this.Ju;
        if (r0 >= 0) goto L5;
        return;
    L5:
        if (r1 <= 500) goto L7;
        return;
    L7:
        if (r0 > r8) goto L22;
        if (r1 < 500) goto L11;
        return;
    L11:
        if (this.bNS.contains(this.IP) == false) goto L13;
        return;
    L13:
        if (this.Ju <= r6) goto L15;
        com.bytedance.sdk.openadsdk.core.Ju.vG().postDelayed(new AnonymousClass1(this), r1);
    L16:
        this.bNS.add(this.IP);
        return;
    L15:
        dX();
        this.vA.dX.pvs(this.Ju, this.IP);
        goto L16
    }

    static /* synthetic */ int pvs(IP r0) {
        return r0.Ju;
    }

    private boolean pvs(long r8, boolean r10) {
        if (this.sUS != null) goto L5;
        return false;
    L5:
        if (this.so.od() == null) goto L23;
        String r0 = CacheDirFactory.getICacheDir(this.so.LHy()).pvs();
        File r1 = new File(r0, this.so.od().IP());
        if (r1.exists() == true) goto L10;
    L12:
        com.bytedance.sdk.openadsdk.core.video.pvs.icD r2 = cR.pvs(r0, this.so);
        r2.icD(this.so.neB());
        r2.pvs(this.Mxy.getWidth());
        r2.icD(this.Mxy.getHeight());
        r2.vG(this.so.HWd());
        r2.pvs(r8);
        r2.pvs(r10);
        if (this.vA.icD.pvs() == false) goto L20;
        if (this.vA.dX.so() == true) goto L20;
        if (cR.NB(this.so) == false) goto L20;
        r2.Jd = 1;
    L20:
        return this.sUS.pvs(r2);
    L10:
        if (r1.length() <= 0) goto L12;
        this.icD = true;
        goto L12
    L23:
        return false;
    }

    static /* synthetic */ pvs vG(IP r0) {
        return r0.vA;
    }

    public boolean CvL() {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.sUS;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.kj() != null) goto L7;
        return false;
    L7:
        return this.sUS.kj().pvs();
    }

    public double Gp() {
        vA r0 = this.so.Mxy();
        if (com.bytedance.sdk.openadsdk.core.model.mnm.vG(this.so) == false) goto L9;
        if (r0 == null) goto L9;
        long r1 = r0.icD();
    L7:
        return r1;
    L9:
        if (com.bytedance.sdk.openadsdk.core.model.mnm.Jd(this.so) == false) goto L12;
        if (r0 == null) goto L12;
        r1 = r0.Jd();
    L12:
        com.bykv.vk.openvk.component.video.api.vG.icD r2 = this.so.od();
        if (r2 != null) goto L15;
        return 0.0d;
    L15:
        return r2.sUS() * ((double) r2.OT());
    }

    public void IP() {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.sUS;
        if (r0 == null) goto L6;
        r0.icD();
        return;
    }

    public void Jd(boolean r2) {
        this.cR = r2;
        if ((this.sUS instanceof com.bytedance.sdk.openadsdk.core.video.vG.pvs) == true) goto L5;
        return;
    L5:
        if (r2 == false) goto L8;
        int r3 = this.so.od().OT();
        ((com.bytedance.sdk.openadsdk.core.video.vG.pvs) this.sUS).icD(r3);
        return;
    L8:
        this.so.od().Wyp(1);
        ((com.bytedance.sdk.openadsdk.core.video.vG.pvs) this.sUS).icD(1);
    }

    public boolean Jd() {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.sUS;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.kj() != null) goto L7;
        return false;
    L7:
        if (this.sUS.kj().yiw() == false) goto L13;
        return true;
    L13:
        return false;
    }

    public void Ju() {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.sUS;
        if (r0 == null) goto L6;
        r0.Jd();
        return;
    }

    public long Mxy() {
        return this.qh;
    }

    public boolean NB() {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.sUS;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.mnm() == false) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean OT() {
        if (this.sUS == null) goto L6;
        return true;
    L6:
        return false;
    }

    public void Wyp() {
    L6:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.icD("RewardFullVideoPlayerManager onPause throw Exception :" + th.getMessage());
        return;
    L3:
        if (icD() == false) goto L11;
        this.sUS.pvs();     // Catch: Throwable -> L6
        return;
    }

    public boolean ZhG() {
        return this.vG;
    }

    public void ae() {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.sUS;
        if ((r0 instanceof com.bytedance.sdk.openadsdk.core.video.vG.pvs) == false) goto L6;
        ((com.bytedance.sdk.openadsdk.core.video.vG.pvs) r0).dx();
        return;
    }

    public void bNS() {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.sUS;
        if (r0 == null) goto L6;
        r0.pvs();
        return;
    }

    public int cR() {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.sUS;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.yiw();
    }

    public void dX() {
    L6:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.RFVideoPlayerMag", "onPause throw Exception :" + e.getMessage());
        return;
    L3:
        if (icD() == false) goto L11;
        this.NB = true;     // Catch: Exception -> L6
        bNS();     // Catch: Exception -> L6
        return;
    }

    public void dx() {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.sUS;
        if ((r0 instanceof com.bytedance.sdk.openadsdk.core.video.vG.pvs) == false) goto L6;
        ((com.bytedance.sdk.openadsdk.core.video.vG.pvs) r0).gSd();
        return;
    }

    public void dyT() {
        kj();
    }

    public View gA() {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.sUS;
        if ((r0 instanceof com.bytedance.sdk.openadsdk.core.video.vG.pvs) == true) goto L5;
        return null;
    L5:
        return (View) ((com.bytedance.sdk.openadsdk.core.video.vG.pvs) r0).cRf();
    }

    protected void icD(com.bytedance.sdk.openadsdk.core.video.vG.icD r4) {
        if (rCZ() == false) goto L7;
        if (r4 == null) goto L8;
        r4.pvs(Mxy(), true);
        return;
    L8:
        return;
    }

    public void icD(boolean r2) {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.sUS;
        if (r0 == null) goto L6;
        r0.icD(r2);
        return;
    }

    public boolean icD() {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.sUS;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.kj() != null) goto L7;
        return false;
    L7:
        if (this.sUS.kj().sUS() == false) goto L13;
        return true;
    L13:
        return false;
    }

    public void jlb() {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.sUS;
        if ((r0 instanceof com.bytedance.sdk.openadsdk.core.video.vG.pvs) == false) goto L6;
        ((com.bytedance.sdk.openadsdk.core.video.vG.pvs) r0).sP();
        return;
    }

    public void kj() {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.sUS;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.vG();
        this.sUS = null;
    }

    public long mnm() {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.sUS;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.so();
    }

    public boolean ny() {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.sUS;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.kj() != null) goto L10;
        return true;
    L10:
        return false;
    }

    public com.bytedance.sdk.openadsdk.icD.yiw pvs() {
        return this.uc;
    }

    public void pvs(int r4, int r5) {
        if (this.sUS == null) goto L6;
        com.bytedance.sdk.openadsdk.icD.Jd.icD.bNS.pvs r0 = new com.bytedance.sdk.openadsdk.icD.Jd.icD.bNS.pvs();
        r0.icD(qh());
        r0.vG(zM());
        r0.pvs(yiw());
        r0.pvs(r4);
        r0.icD(r5);
        com.bytedance.sdk.openadsdk.icD.Jd.pvs.pvs.Jd(this.sUS.Ju(), r0);
        return;
    }

    public void pvs(int r1, String r2) {
        this.Ju = r1;
        this.IP = r2;
    }

    public void pvs(long r1) {
        this.qh = r1;
    }

    public void pvs(long r1, long r3) {
        this.kj = r1;
        icD(r1, r3);
    }

    public void pvs(FrameLayout r4, com.bytedance.sdk.openadsdk.icD.yiw r5) {
        if (this.mnm == false) goto L5;
        return;
    L5:
        this.mnm = true;
        this.Mxy = r4;
        this.uc = r5;
        if (cR.NB(this.so) == false) goto L11;
        this.sUS = new com.bytedance.sdk.openadsdk.core.video.vG.pvs(this.yiw, this.Mxy, this.so, r5);
        Jd(this.cR);
        com.bytedance.sdk.openadsdk.core.video.vG.pvs.InterfaceC0249pvs r6 = this.zM;
        if (r6 == null) goto L15;
        ((com.bytedance.sdk.openadsdk.core.video.vG.pvs) this.sUS).pvs(r6);
        return;
    L15:
        return;
    L11:
        com.bytedance.sdk.openadsdk.component.reward.vG r7 = new com.bytedance.sdk.openadsdk.component.reward.vG(this.so, r5);
        this.sUS = r7;
        com.bytedance.sdk.openadsdk.core.video.vG.pvs.InterfaceC0249pvs r8 = this.zM;
        if (r8 == null) goto L16;
        r7.pvs(r8);
        return;
    }

    public void pvs(com.bykv.vk.openvk.component.video.api.Jd.vG.pvs r2) {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.sUS;
        if (r0 == null) goto L6;
        r0.pvs(r2);
        return;
    }

    public void pvs(com.bytedance.sdk.openadsdk.component.reward.icD.icD r4) {
        if (this.vA.Wyp.get() == true) goto L27;
        pvs r0 = this.vA;
        if (r0.ZsW == true) goto L7;
        return;
    L7:
        if (rCZ.qh(r0.icD) == false) goto L9;
        return;
    L9:
        if (cR.NB(this.vA.icD) == true) goto L15;
        if (com.bytedance.sdk.openadsdk.core.mnm.Jd().Ju(String.valueOf(this.vA.sUS)) != 1) goto L15;
        if (this.vA.dX.Jd() == false) goto L15;
        return;
    L15:
        if (com.bytedance.sdk.openadsdk.core.model.mnm.vG(this.vA.icD) == false) goto L17;
        return;
    L17:
        if (com.bytedance.sdk.openadsdk.core.model.mnm.Jd(this.vA.icD) == false) goto L20;
        return;
    L20:
        if (this.NB == false) goto L23;
        return;
    L23:
        if (r4.sUS() == true) goto L25;
        return;
    L25:
        this.vA.SE.removeMessages(300);
        Message r5 = Message.obtain();
        r5.what = 300;
        this.vA.SE.sendMessageDelayed(r5, 5000);
        return;
    }

    public void pvs(com.bytedance.sdk.openadsdk.core.video.vG.icD r3) {
        this.NB = false;     // Catch: Throwable -> L11
        if (sUS() == false) goto L8;
        Pj();     // Catch: Throwable -> L11
        icD(r3);     // Catch: Throwable -> L11
        return;
    L8:
        if (Jd() == false) goto L15;
        IP();     // Catch: Throwable -> L11
        return;
    L15:
        return;
    L11:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.RFVideoPlayerMag", "onContinue throw Exception :" + th.getMessage());
    }

    public void pvs(com.bytedance.sdk.openadsdk.core.video.vG.pvs.InterfaceC0249pvs r1) {
        this.zM = r1;
    }

    public void pvs(String r11, boolean r12) {
        if (this.sUS == null) goto L10;
        long r0 = yiw();
        if (this.so.pY() == false) goto L7;
        r0 = this.vA.vG();
    L7:
        long r5 = r0;
        JSONObject r8 = jlb.pvs(this.so, this.sUS.sUS(), this.sUS.kj());
        r8.put("auto_click", r12);     // Catch: Exception -> L12
    L9:
        com.bytedance.sdk.openadsdk.icD.vG.pvs(this.so, this.Wyp, r11, r5, vA(), r8, this.uc);
        zM();
        vA();
    L10:
        jlb();
    }

    public void pvs(boolean r1) {
        this.pvs = r1;
    }

    public void pvs(boolean r1, com.bytedance.sdk.openadsdk.core.video.vG.icD r2, boolean r3) {
        if (r3 == false) goto L13;
        if (r1 == false) goto L5;
        return;
    L5:
        if (this.NB == false) goto L8;
        return;
    L8:
        if (Jd() == false) goto L12;
        IP();
        String r4 = "resumeOrRestartVideo: continue play";
    L10:
        Log.i("TTAD.RFVideoPlayerMag", r4);
        return;
    L12:
        Pj();
        icD(r2);
        r4 = "resumeOrRestartVideo: recreate video player & exec play";
        goto L10
    }

    public boolean pvs(long r3, boolean r5, Map<String, Object> r6, com.bytedance.sdk.openadsdk.component.reward.icD.icD r7) {
        boolean r1 = false;
        if (OT() == true) goto L6;
        return false;
    L6:
        if (com.bytedance.sdk.openadsdk.core.model.mnm.vG(this.vA.icD) == false) goto L8;
        return true;
    L8:
        if (com.bytedance.sdk.openadsdk.core.model.mnm.Jd(this.vA.icD) == true) goto L26;
        if (r5 == true) goto L12;
    L13:
        pvs(r7);
    L24:
        r1 = pvs(r3, this.vA.ea);     // Catch: Exception -> L16
    L18:
        if (r1 == false) goto L21;
        if (r5 == true) goto L21;
        this.vA.Gp.pvs(r6);
    L21:
        return r1;
    L16:
        e = move-exception;
        Log.e("TTAD.RFVideoPlayerMag", "playVideo: ", e);
        goto L18
    L12:
        if (ny() == true) goto L24;
    L26:
        return true;
    }

    public long qh() {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.sUS;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.sUS();
    }

    public boolean rCZ() {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.sUS;
        if (r0 != null) goto L5;
    L20:
        return false;
    L5:
        if (r0.kj() == null) goto L15;
        com.bykv.vk.openvk.component.video.api.pvs r1 = this.sUS.kj();
        if (r1.yiw() == false) goto L9;
    L10:
        com.bykv.vk.openvk.component.video.api.Jd.vG r2 = this.sUS;
        if ((r2 instanceof com.bytedance.sdk.openadsdk.core.video.vG.pvs) == false) goto L13;
        ((com.bytedance.sdk.openadsdk.core.video.vG.pvs) r2).Pj();
    L13:
        return true;
    L9:
        if (r1.so() == false) goto L20;
    L15:
        if (sUS() == false) goto L20;
        pvs(false);
        com.bykv.vk.openvk.component.video.api.Jd.vG r3 = this.sUS;
        if ((r3 instanceof com.bytedance.sdk.openadsdk.core.video.vG.pvs) == false) goto L19;
        ((com.bytedance.sdk.openadsdk.core.video.vG.pvs) r3).Pj();
    L19:
        return true;
    }

    public boolean sUS() {
        return this.pvs;
    }

    public long so() {
        return this.kj;
    }

    public long uc() {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.sUS;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.so();
    }

    public int vA() {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.sUS;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.Wyp();
    }

    public com.bykv.vk.openvk.component.video.api.icD.pvs vG() {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.sUS;
        if (r0 != null) goto L5;
        return null;
    L5:
        if ((r0 instanceof com.bytedance.sdk.openadsdk.component.reward.vG) == false) goto L9;
        return ((com.bytedance.sdk.openadsdk.component.reward.vG) r0).cR();
    L9:
        return r0.Ju();
    }

    public void vG(boolean r1) {
        this.vG = r1;
    }

    public long yiw() {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.sUS;
        if (r0 == null) goto L7;
        return r0.NB();
    L7:
        return this.qh;
    }

    public long zM() {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.sUS;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.so() + this.sUS.sUS();
    }
}
