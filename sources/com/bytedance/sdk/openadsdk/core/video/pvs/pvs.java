package com.bytedance.sdk.openadsdk.core.video.pvs;

import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.os.Message;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.annotation.NonNull;
import com.bykv.vk.openvk.component.video.api.Jd.vG;
import com.bykv.vk.openvk.component.video.api.renderview.SSRenderTextureView;
import com.bytedance.sdk.component.utils.dyT;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NB;
import com.bytedance.sdk.openadsdk.core.yiw.sUS;
import com.bytedance.sdk.openadsdk.icD.Jd.icD.bNS;
import com.bytedance.sdk.openadsdk.icD.pvs.Jd;
import com.bytedance.sdk.openadsdk.icD.yiw;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
public abstract class pvs implements vG, dyT.pvs, com.bytedance.sdk.openadsdk.core.video.nativevideo.pvs {
    protected sUS CvL;
    protected long Gp;
    protected boolean IP;
    protected SurfaceTexture Jd;
    protected boolean Ju;
    protected long Mxy;
    protected com.bytedance.sdk.openadsdk.core.video.vG.vG NB;
    protected icD OT;
    private int Pj;

    @NonNull
    protected final Context Wyp;
    protected final ViewGroup ZhG;
    protected Runnable ae;
    protected boolean bNS;
    protected boolean cR;
    protected vG.pvs dX;
    private boolean dx;
    protected WeakReference<vG.icD> dyT;
    private long gA;
    protected final dyT icD;
    private long jlb;
    protected boolean kj;
    protected boolean mnm;
    protected boolean ny;
    protected String pvs;
    protected final List<Runnable> qh;
    protected boolean rCZ;
    protected NB sUS;
    protected long so;
    protected boolean uc;
    protected boolean vA;
    protected SurfaceHolder vG;

    @NonNull
    protected final cR yiw;
    protected AtomicBoolean zM;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.video.pvs.pvs$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] pvs = null;

        static {
            int[] r0 = new int[com.bytedance.sdk.openadsdk.core.widget.NB.pvs.values().length];
            pvs = r0;
            r0[com.bytedance.sdk.openadsdk.core.widget.NB.pvs.pvs.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            pvs[com.bytedance.sdk.openadsdk.core.widget.NB.pvs.icD.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            pvs[com.bytedance.sdk.openadsdk.core.widget.NB.pvs.vG.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    public pvs(Context r6, @NonNull cR r7, ViewGroup r8) {
        this.pvs = "TTAD.VideoController";
        this.icD = new dyT(Looper.getMainLooper(), this);
        this.so = 0;
        this.Mxy = 0;
        this.qh = new ArrayList();
        this.kj = false;
        this.Ju = false;
        this.IP = true;
        this.mnm = false;
        this.vA = false;
        this.cR = false;
        this.zM = new AtomicBoolean(false);
        this.rCZ = true;
        this.ae = new AnonymousClass1(this);
        this.jlb = 0;
        this.dx = true;
        this.Pj = 1;
        this.yiw = r7;
        this.Wyp = r6;
        this.ZhG = r8;
        this.pvs += hashCode();
    }

    private boolean cR() {
        NB r0 = this.sUS;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.Ju() instanceof SSRenderTextureView;
    }

    private void dx() {
        NB r0 = this.sUS;
        if (r0 == null) goto L6;
        r0.Jd(0);
        this.sUS.pvs(false, false);
        this.sUS.vG(false);
        this.sUS.NB();
        this.sUS.yiw();
        return;
    }

    private void pvs(long r2, boolean r4) {
        if (this.NB != null) goto L5;
        return;
    L5:
        if (r4 == false) goto L7;
        dx();
    L7:
        this.NB.pvs(r2);
    }

    private boolean vG(int r2) {
        return this.sUS.icD(r2);
    }

    protected final void CvL() {
        bNS.pvs r0 = new bNS.pvs();
        r0.pvs(NB());
        r0.vG(so() / ((long) gA()));
        r0.icD(sUS());
        com.bytedance.sdk.openadsdk.icD.Jd.pvs.pvs.icD(OT(), r0);
    }

    protected final void Gp() {
        bNS.pvs r0 = new bNS.pvs();
        r0.pvs(NB());
        r0.vG(so() / ((long) gA()));
        r0.icD(sUS());
        com.bytedance.sdk.openadsdk.icD.Jd.pvs.pvs.pvs(this.sUS, r0);
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public boolean IP() {
        return this.bNS;
    }

    public final void Jd(long r4) {
        this.so = r4;
        this.Mxy = Math.max(this.Mxy, r4);
        NB r5 = this.sUS;
        if (r5 == null) goto L5;
        r5.pvs();
    L5:
        com.bytedance.sdk.openadsdk.core.video.vG.vG r6 = this.NB;
        if (r6 == null) goto L9;
        r6.pvs(true, this.so, this.bNS);
        return;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.pvs
    public final void Jd(com.bykv.vk.openvk.component.video.api.Jd.icD r2, View r3) {
        if (this.cR == false) goto L9;
        sUS(false);
        NB r4 = this.sUS;
        if (r4 == null) goto L7;
        r4.icD(this.ZhG);
    L7:
        pvs(1);
        return;
    L9:
        pvs(true, 3);
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public final void Jd(boolean r1) {
        this.dx = r1;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public /* synthetic */ com.bykv.vk.openvk.component.video.api.Jd.icD Ju() {
        return OT();
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public final long Mxy() {
        return NB() + sUS();
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public long NB() {
        return this.so;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.pvs
    public final void NB(com.bykv.vk.openvk.component.video.api.Jd.icD r2, View r3) {
        pvs(r2, r3, false);
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void NB(boolean r1) {
        this.rCZ = r1;
    }

    public final NB OT() {
        return this.sUS;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public final int Wyp() {
        return com.bykv.vk.openvk.component.video.pvs.NB.pvs.pvs(this.Mxy, this.Gp);
    }

    public boolean ZhG() {
        return this.dx;
    }

    protected final void ae() {
        com.bytedance.sdk.openadsdk.icD.Jd.pvs.pvs.pvs(this.yiw, this.sUS, this.OT);
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public boolean bNS() {
        return this.Ju;
    }

    public final boolean dX() {
        com.bytedance.sdk.openadsdk.core.video.vG.vG r0 = this.NB;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.sUS() == false) goto L10;
        return true;
    L10:
        return false;
    }

    public final boolean dyT() {
        com.bytedance.sdk.openadsdk.core.video.vG.vG r0 = this.NB;
        if (r0 != null) goto L5;
        return true;
    L5:
        if (r0.icD() == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int gA() {
        return this.Pj;
    }

    public void icD(int r1) {
        this.Pj = r1;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void icD(long r1) {
        this.jlb = r1;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.pvs
    public final void icD(com.bykv.vk.openvk.component.video.api.Jd.icD r1, int r2) {
        NB r3 = this.sUS;
        if (r3 == null) goto L6;
        r3.sUS();
        return;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.pvs
    public void icD(com.bykv.vk.openvk.component.video.api.Jd.icD r1, SurfaceTexture r2) {
        this.kj = false;
        com.bytedance.sdk.openadsdk.core.video.vG.vG r3 = this.NB;
        if (r3 == null) goto L5;
        r3.pvs(false);
    L5:
        this.Jd = null;
        uc();
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.pvs
    public void icD(com.bykv.vk.openvk.component.video.api.Jd.icD r1, SurfaceHolder r2) {
        this.kj = false;
        this.vG = null;
        com.bytedance.sdk.openadsdk.core.video.vG.vG r3 = this.NB;
        if (r3 == null) goto L6;
        r3.pvs(false);
        return;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.pvs
    public final void icD(com.bykv.vk.openvk.component.video.api.Jd.icD r2, View r3) {
        icD(r2, r3, false, false);
    }

    public final void icD(com.bykv.vk.openvk.component.video.api.Jd.icD r1, View r2, boolean r3, boolean r4) {
        sUS(!this.cR);
        Context r5 = this.Wyp;
        if (r5 != null) goto L6;
        return;
    L6:
        if ((r5 instanceof Activity) == true) goto L9;
        return;
    L9:
        if (this.cR == false) goto L16;
        if (r3 == false) goto L12;
        int r6 = 8;
    L13:
        pvs(r6);
        NB r7 = this.sUS;
        if (r7 == null) goto L20;
        r7.pvs(this.ZhG);
    L19:
        this.sUS.vG(false);
    L20:
        WeakReference<vG.icD> r8 = this.dyT;
        if (r8 == null) goto L23;
        vG.icD r9 = r8.get();
    L24:
        if (r9 == null) goto L27;
        r9.pvs(this.cR);
        return;
    L27:
        return;
    L23:
        r9 = null;
        goto L24
    L12:
        r6 = 0;
        goto L13
    L16:
        pvs(1);
        NB r10 = this.sUS;
        if (r10 == null) goto L20;
        r10.icD(this.ZhG);
        goto L19
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void icD(com.bykv.vk.openvk.component.video.api.vG.vG r2) {
        icD r0 = (icD) r2;
        this.OT = r0;
        this.bNS = r0.so();
        r2.Jd(String.valueOf(this.yiw.yTz()));
    }

    protected final void icD(yiw r6) {
        bNS.pvs r0 = new bNS.pvs();
        r0.pvs(NB());
        r0.vG(so() / ((long) gA()));
        r0.icD(sUS());
        r0.Jd(yiw());
        com.bytedance.sdk.openadsdk.icD.Jd.pvs.pvs.icD(this.sUS, r0, r6);
    }

    protected void icD(Runnable r2) {
        this.qh.add(r2);
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public final void icD(final boolean r3) {
        this.bNS = r3;
        com.bytedance.sdk.openadsdk.core.video.vG.vG r0 = this.NB;
        if (r0 == null) goto L6;
        r0.icD(r3);
    L6:
        if (this.CvL != null) goto L8;
        return;
    L8:
        if (com.bykv.vk.openvk.component.video.pvs.vG.pvs.icD() == false) goto L11;
        this.CvL.pvs(r3);
        return;
    L11:
        this.icD.post(new AnonymousClass3(this, r3));
    }

    protected final void jlb() {
        Jd.pvs(com.bytedance.sdk.openadsdk.mnm.pvs.pvs(this.yiw.thO(), true, this.yiw), 5, this.yiw.neB());
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public com.bykv.vk.openvk.component.video.api.pvs kj() {
        return this.NB;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public final boolean mnm() {
        return this.ny;
    }

    public boolean ny() {
        return this.IP;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public final void pvs() {
        com.bytedance.sdk.openadsdk.core.video.vG.vG r0 = this.NB;
        if (r0 == null) goto L6;
        r0.qh();
    L6:
        if (this.uc == false) goto L8;
        return;
    L8:
        if (this.zM.get() == false) goto L12;
        Gp();
        return;
    }

    public final void pvs(int r4) {
        Context r0 = this.Wyp;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r4 != 0) goto L7;
    L10:
        boolean r1 = true;
    L12:
        if ((r0 instanceof Activity) == true) goto L14;
        return;
    L14:
        Activity r2 = (Activity) r0;
        r2.setRequestedOrientation(r4);     // Catch: Throwable -> L17
    L18:
        Window r3 = r2.getWindow();
        if (r1 == true) goto L22;
        r3.setFlags(Segment.SHARE_MINIMUM, Segment.SHARE_MINIMUM);
        return;
    L22:
        r3.clearFlags(Segment.SHARE_MINIMUM);
        return;
    L7:
        if (r4 == 8) goto L10;
        r1 = false;
        goto L12
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void pvs(long r3) {
        this.so = r3;
        this.Mxy = Math.max(this.Mxy, r3);
    }

    @Override // com.bytedance.sdk.component.utils.dyT.pvs
    public void pvs(Message r1) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.pvs
    public final void pvs(com.bykv.vk.openvk.component.video.api.Jd.icD r3, int r4) {
        if (this.NB != null) goto L5;
        return;
    L5:
        pvs(this.gA, vG(r4));
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.pvs
    public final void pvs(com.bykv.vk.openvk.component.video.api.Jd.icD r5, int r6, boolean r7) {
        Context r8 = this.Wyp;
        if (r8 != null) goto L5;
        return;
    L5:
        long r9 = (long) (((((long) r6) * this.Gp) * 1.0f) / uc.kj(r8, "tt_video_progress_max"));
        if (this.Gp <= 0) goto L8;
        this.gA = (int) r9;
    L9:
        NB r10 = this.sUS;
        if (r10 == null) goto L13;
        r10.pvs(this.gA);
        return;
    L13:
        return;
    L8:
        this.gA = 0;
        goto L9
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.pvs
    public void pvs(com.bykv.vk.openvk.component.video.api.Jd.icD r1, SurfaceTexture r2) {
        this.kj = true;
        this.Jd = r2;
        com.bytedance.sdk.openadsdk.core.video.vG.vG r3 = this.NB;
        if (r3 == null) goto L5;
        r3.pvs(r2);
        this.NB.pvs(this.kj);
    L5:
        uc();
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.pvs
    public void pvs(com.bykv.vk.openvk.component.video.api.Jd.icD r1, SurfaceHolder r2) {
        this.kj = true;
        this.vG = r2;
        com.bytedance.sdk.openadsdk.core.video.vG.vG r3 = this.NB;
        if (r3 != null) goto L5;
        return;
    L5:
        r3.pvs(r2);
        uc();
    }

    public void pvs(com.bykv.vk.openvk.component.video.api.Jd.icD r1, View r2, boolean r3) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.pvs
    public final void pvs(com.bykv.vk.openvk.component.video.api.Jd.icD r2, View r3, boolean r4, boolean r5) {
        if (this.IP == false) goto L5;
        pvs();
    L5:
        if (r4 == true) goto L7;
    L11:
        com.bytedance.sdk.openadsdk.core.video.vG.vG r6 = this.NB;
        if (r6 != null) goto L14;
    L17:
        this.sUS.sUS();
        return;
    L14:
        if (r6.sUS() == false) goto L17;
        this.sUS.sUS();
        this.sUS.NB();
        return;
    L7:
        if (this.IP == true) goto L11;
        if (dyT() == true) goto L11;
        this.sUS.icD(!dX(), false);
        this.sUS.pvs(r5, true, false);
        goto L11
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void pvs(vG.Jd r1) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public final void pvs(vG.icD r2) {
        this.dyT = new WeakReference(r2);
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public final void pvs(vG.pvs r1) {
        this.dX = r1;
    }

    protected final void pvs(com.bykv.vk.openvk.component.video.api.vG.pvs r6) {
        bNS.pvs r0 = new bNS.pvs();
        r0.icD(sUS());
        r0.vG(so() / ((long) gA()));
        r0.pvs(NB());
        r0.pvs(r6);
        com.bytedance.sdk.openadsdk.icD.Jd.pvs.pvs.vG(OT(), r0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.pvs
    public final void pvs(com.bytedance.sdk.openadsdk.core.widget.NB.pvs r2, String r3) {
        int r4 = AnonymousClass4.pvs[r2.ordinal()];
        if (r4 != 1) goto L5;
        pvs();
        return;
    L5:
        if (r4 != 2) goto L7;
        vG();
        return;
    L7:
        if (r4 != 3) goto L15;
        icD();
        this.mnm = false;
        this.vA = true;
        return;
    }

    protected final void pvs(yiw r5) {
        if (this.zM.compareAndSet(false, true) == true) goto L5;
        return;
    L5:
        sUS r0 = this.CvL;
        if (r0 == null) goto L8;
        r0.pvs(so(), IP());
    L8:
        bNS.pvs r1 = new bNS.pvs();
        r1.pvs(ZhG());
        r1.vG(so());
        com.bytedance.sdk.openadsdk.icD.Jd.pvs.pvs.pvs(mnm.pvs(), this.sUS, r1, r5);
    }

    protected void pvs(Runnable r2) {
        if (this.sUS.OT() == true) goto L5;
    L8:
        icD(r2);
        return;
    L5:
        if (this.kj == false) goto L8;
        r2.run();
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void pvs(boolean r2) {
        this.IP = r2;
        NB r0 = this.sUS;
        if (r0 == null) goto L6;
        r0.Jd(r2);
        return;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public boolean qh() {
        return this.mnm;
    }

    protected void rCZ() {
        this.icD.postAtFrontOfQueue(new AnonymousClass2(this));
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public final long sUS() {
        com.bytedance.sdk.openadsdk.core.video.vG.vG r0 = this.NB;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.IP();
    }

    protected void sUS(boolean r1) {
        this.cR = r1;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public final long so() {
        com.bytedance.sdk.openadsdk.core.video.vG.vG r0 = this.NB;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.mnm();
    }

    protected void uc() {
        if (this.qh.isEmpty() == false) goto L5;
        return;
    L5:
        Iterator r0 = new ArrayList(this.qh).iterator();
    L7:
        if (r0.hasNext() == false) goto L9;
        ((Runnable) r0.next()).run();
        goto L7
    L9:
        this.qh.clear();
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public boolean vA() {
        return true;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public void vG(long r1) {
        this.Gp = r1;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.pvs
    public final void vG(com.bykv.vk.openvk.component.video.api.Jd.icD r1, View r2) {
        NB r3 = this.sUS;
        if (r3 == null) goto L5;
        r3.Mxy();
    L5:
        pvs(true, 3);
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public final void vG(boolean r1) {
        this.Ju = r1;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG
    public final int yiw() {
        com.bytedance.sdk.openadsdk.core.video.vG.vG r0 = this.NB;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.bNS();
    }

    protected void zM() {
        if (this.NB != null) goto L6;
        return;
    L6:
        if (cR() == false) goto L13;
        SurfaceTexture r0 = this.Jd;
        if (r0 != null) goto L10;
        return;
    L10:
        if (r0 == this.NB.zM()) goto L20;
        this.NB.pvs(this.Jd);
        return;
    L20:
        return;
    L13:
        SurfaceHolder r1 = this.vG;
        if (r1 != null) goto L16;
        return;
    L16:
        if (r1 == this.NB.cR()) goto L22;
        this.NB.pvs(this.vG);
        return;
    }
}
