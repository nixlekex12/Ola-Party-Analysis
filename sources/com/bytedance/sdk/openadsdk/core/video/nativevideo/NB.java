package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bykv.vk.openvk.component.video.api.renderview.SSRenderSurfaceView;
import com.bykv.vk.openvk.component.video.api.renderview.SSRenderTextureView;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.component.utils.dyT;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.widget.CornerIV;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.kj;
import com.bytedance.sdk.openadsdk.utils.so;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class NB implements com.bykv.vk.openvk.component.video.api.Jd.icD<cR>, com.bykv.vk.openvk.component.video.api.renderview.pvs, dyT.pvs, com.bytedance.sdk.openadsdk.core.icD.pvs.InterfaceC0238pvs, com.bytedance.sdk.openadsdk.core.widget.Jd.pvs, com.bytedance.sdk.openadsdk.core.widget.NB.icD {
    boolean CvL;
    com.com.bytedance.overseas.sdk.pvs.vG Gp;
    TextView IP;
    View Jd;
    TextView Ju;
    ImageView Mxy;
    View NB;
    int OT;
    private NativeVideoTsView.pvs Pj;
    View Wyp;
    Context ZhG;
    com.bykv.vk.openvk.component.video.api.Jd.vG ae;
    int bNS;
    int cR;
    private long cRf;
    pvs dX;
    boolean dx;
    com.bytedance.sdk.openadsdk.core.widget.NB dyT;
    com.bytedance.sdk.openadsdk.core.icD.pvs gA;
    com.bykv.vk.openvk.component.video.api.renderview.icD icD;
    com.bytedance.sdk.openadsdk.core.icD.pvs jlb;
    TextView kj;
    int mnm;
    cR ny;
    ViewGroup pvs;
    CornerIV qh;
    int rCZ;
    private final String sP;
    ImageView sUS;
    View so;
    boolean uc;
    int vA;
    ImageView vG;
    View yiw;
    boolean zM;

    public NB(Context r9, ViewGroup r10, boolean r11, int r12, cR r13, com.bykv.vk.openvk.component.video.api.Jd.vG r14) {
        this(r9, r10, r11, r12, r13, r14, true);
    }

    public NB(Context r2, ViewGroup r3, boolean r4, int r5, cR r6, com.bykv.vk.openvk.component.video.api.Jd.vG r7, boolean r8) {
        this.zM = true;
        this.CvL = true;
        this.dx = true;
        this.sP = Build.MODEL;
        if ((this instanceof Jd) == false) goto L5;
        return;
    L5:
        this.ZhG = mnm.pvs().getApplicationContext();
        Jd(r8);
        this.pvs = r3;
        this.zM = r4;
        this.OT = r5;
        this.ae = r7;
        this.ny = r6;
        Jd(8);
        pvs(r2, this.pvs);
        Jd();
        kj();
    }

    private int NB(int r5) {
        if (this.vA > 0) goto L5;
        return 0;
    L5:
        if (this.cR <= 0) goto L18;
        int r0 = this.ZhG.getResources().getDimensionPixelSize(uc.yiw(this.ZhG, "tt_video_container_maxheight"));
        int r1 = this.ZhG.getResources().getDimensionPixelSize(uc.yiw(this.ZhG, "tt_video_container_minheight"));
        int r6 = (int) (this.cR * ((r5 * 1.0f) / this.vA));
        if (r6 > r0) goto L17;
        if (r6 >= r1) goto L13;
        return r1;
    L13:
        return r6;
    L17:
        return r0;
    L18:
        return 0;
    }

    private boolean dyT() {
        if (cR.NB(this.ny) == true) goto L5;
        return false;
    L5:
        if (this.ny.gSd() == null) goto L7;
        return false;
    L7:
        if (this.ny.ZhG() != 1) goto L12;
        return true;
    L12:
        return false;
    }

    static /* synthetic */ NativeVideoTsView.pvs pvs(NB r0) {
        return r0.Pj;
    }

    private void pvs(final int r8, final String r9, final cR r10) {
        final String r2 = "load_vast_icon_fail";
        com.bytedance.sdk.openadsdk.icD.vG.pvs(new AnonymousClass7(this, r2, r8, r9, r10));
    }

    static /* synthetic */ void pvs(NB r0, int r1, String r2, cR r3) {
        r0.pvs(r1, r2, r3);
    }

    private void sUS(int r2) {
        Pj.pvs(this.Wyp, r2);
    }

    void IP() {
        if (this.dX != null) goto L5;
        return;
    L5:
        if (this.dyT != null) goto L9;
        System.currentTimeMillis();
        com.bytedance.sdk.openadsdk.core.widget.NB r0 = new com.bytedance.sdk.openadsdk.core.widget.NB();
        this.dyT = r0;
        r0.pvs(this.ZhG, this.pvs);
        this.dyT.pvs(this.dX, this);
        System.currentTimeMillis();
        return;
    }

    void Jd() {
        this.icD.pvs(this);
        this.vG.setOnClickListener(new AnonymousClass4(this));
    }

    public void Jd(int r2) {
        this.rCZ = r2;
        Pj.pvs(this.pvs, r2);
    }

    public void Jd(boolean r2) {
        this.CvL = r2;
        if (r2 == false) goto L11;
        com.bytedance.sdk.openadsdk.core.icD.pvs r3 = this.gA;
        if (r3 == null) goto L7;
        r3.pvs(true);
    L7:
        com.bytedance.sdk.openadsdk.core.icD.pvs r4 = this.jlb;
        if (r4 == null) goto L18;
        r4.pvs(true);
        return;
    L18:
        return;
    L11:
        com.bytedance.sdk.openadsdk.core.icD.pvs r5 = this.gA;
        if (r5 == null) goto L14;
        r5.pvs(false);
    L14:
        com.bytedance.sdk.openadsdk.core.icD.pvs r6 = this.jlb;
        if (r6 == null) goto L19;
        r6.pvs(false);
        return;
    }

    public com.bykv.vk.openvk.component.video.api.renderview.icD Ju() {
        return this.icD;
    }

    public void Mxy() {
        Jd(8);
        if (ZhG() == false) goto L5;
        this.icD.setVisibility(8);
    L5:
        ImageView r1 = this.sUS;
        if (r1 == null) goto L8;
        r1.setImageDrawable(null);
    L8:
        Jd(8);
        Pj.pvs(this.so, 8);
        Pj.pvs(this.Mxy, 8);
        Pj.pvs(this.Wyp, 8);
        Pj.pvs(this.qh, 8);
        Pj.pvs(this.kj, 8);
        Pj.pvs(this.Ju, 8);
        com.bytedance.sdk.openadsdk.core.widget.NB r0 = this.dyT;
        if (r0 == null) goto L12;
        r0.pvs(true);
        return;
    }

    public void NB() {
    }

    public boolean OT() {
        return this.uc;
    }

    public boolean Wyp() {
        return false;
    }

    boolean ZhG() {
        if ((this.OT & 4) == 4) goto L5;
        return true;
    L5:
        if (this.zM == true) goto L11;
        return false;
    L11:
        return true;
    }

    public void bNS() {
        com.bytedance.sdk.openadsdk.core.widget.NB r0 = this.dyT;
        if (r0 == null) goto L6;
        r0.pvs(false);
        return;
    }

    @TargetApi(14)
    public void cR() {
        Pj.pvs(this.pvs, 0);
        com.bykv.vk.openvk.component.video.api.renderview.icD r0 = this.icD;
        if (r0 == null) goto L6;
        Pj.pvs(r0.getView(), 0);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.icD.pvs.InterfaceC0238pvs
    public long getVideoProgress() {
        if (this.cRf > 0) goto L13;
        cR r0 = this.ny;
        if (r0 != null) goto L7;
    L9:
        com.bykv.vk.openvk.component.video.api.Jd.vG r1 = this.ae;
        if (r1 == null) goto L13;
        this.cRf = r1.so();
        goto L13
    L7:
        if (r0.od() == null) goto L9;
        this.cRf = (long) (this.ny.od().sUS() * 1000.0d);
    L13:
        return this.cRf;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.icD
    public void icD() {
        Pj.NB(this.Jd);
        Pj.NB(this.NB);
        ImageView r0 = this.sUS;
        if (r0 == null) goto L6;
        Pj.NB(r0);
        return;
    }

    public void icD(int r4, int r5) {
        ViewGroup.LayoutParams r0 = this.pvs.getLayoutParams();
        if (r4 == (-1)) goto L6;
        if (r4 == (-2)) goto L6;
        if (r4 > 0) goto L6;
    L7:
        if (r5 == (-1)) goto L10;
        if (r5 == (-2)) goto L10;
        if (r5 > 0) goto L10;
    L11:
        this.pvs.setLayoutParams(r0);
        return;
    L10:
        r0.height = r5;
    L6:
        r0.width = r4;
        goto L7
    }

    @Override // com.bykv.vk.openvk.component.video.api.renderview.pvs
    public void icD(SurfaceHolder r2) {
        if (r2 == this.icD.getHolder()) goto L5;
        return;
    L5:
        this.uc = false;
        if (mnm() == false) goto L9;
        this.dX.icD(this, r2);
        return;
    }

    public void icD(@Nullable ViewGroup r1) {
    }

    public void icD(boolean r1) {
    }

    public void icD(boolean r2, boolean r3) {
        ImageView r4 = this.vG;
        if (r4 == null) goto L9;
        if (r2 == false) goto L7;
        r4.setImageDrawable(so.pvs(this.ZhG, "tt_play_movebar_textpage"));
        return;
    L7:
        r4.setImageDrawable(so.pvs(this.ZhG, "tt_stop_movebar_textpage"));
        return;
    }

    public boolean icD(int r1) {
        return false;
    }

    void kj() {
        if (this.CvL == false) goto L5;
        String r0 = "embeded_ad";
    L7:
        if (this.ny.FJ() == false) goto L10;
        final String r7 = "rewarded_video";
        final int r8 = 7;
    L17:
        if (this.ny.jhZ() != 4) goto L19;
        this.Gp = com.com.bytedance.overseas.sdk.pvs.Jd.pvs(this.ZhG, this.ny, r7);
    L19:
        com.bytedance.sdk.openadsdk.core.icD.pvs r1 = new com.bytedance.sdk.openadsdk.core.icD.pvs(this.ZhG, this.ny, r7, r8);
        this.gA = r1;
        r1.pvs(this);
        this.gA.icD(true);
        if (this.CvL == false) goto L22;
        this.gA.pvs(true);
    L23:
        this.gA.pvs(this.ae);
        this.gA.Jd(true);
        this.gA.pvs(new AnonymousClass1(this));
        com.com.bytedance.overseas.sdk.pvs.vG r2 = this.Gp;
        if (r2 == null) goto L29;
        com.bytedance.sdk.openadsdk.core.icD.pvs r3 = this.gA;
        if (r3 == null) goto L29;
        r3.pvs(r2);
    L29:
        if (dyT() == false) goto L35;
        final Context r5 = this.ZhG;
        final cR r6 = this.ny;
        com.bytedance.sdk.openadsdk.core.icD.pvs r4 = new AnonymousClass2(this, r5, r6, r7, r8);
        this.jlb = r4;
        r4.pvs(new AnonymousClass3(this));
        this.jlb.icD(true);
        this.jlb.pvs(this.CvL);
        this.jlb.pvs(this.ae);
        this.jlb.Jd(true);
        com.com.bytedance.overseas.sdk.pvs.vG r9 = this.Gp;
        if (r9 == null) goto L33;
        this.jlb.pvs(r9);
    L33:
        this.jlb.pvs(this);
        return;
    L35:
        return;
    L22:
        this.gA.pvs(false);
        this.gA.vG(true);
        goto L23
    L10:
        if (this.ny.RgU() == false) goto L13;
        r7 = "fullscreen_interstitial_ad";
        r8 = 5;
        goto L17
    L13:
        if (this.ny.VXe() == false) goto L15;
        r7 = "banner_ad";
        r8 = 2;
        goto L17
    L15:
        r7 = r0;
        r8 = 1;
        goto L17
    L5:
        r0 = "embeded_ad_landingpage";
        goto L7
    }

    boolean mnm() {
        if (this.dX != null) goto L6;
        Ju.pvs("NewLiveViewLayout", "callback is null");
        return false;
    L6:
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.Jd.pvs
    public boolean ny() {
        com.bytedance.sdk.openadsdk.core.widget.NB r0 = this.dyT;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.pvs() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.icD
    public void pvs() {
        pvs(false, this.zM);
        zM();
    }

    public void pvs(int r1) {
    }

    public void pvs(int r3, int r4) {
        if (r3 != (-1)) goto L5;
        r3 = Pj.vG(this.ZhG);
    L5:
        if (r3 > 0) goto L7;
        return;
    L7:
        this.bNS = r3;
        if (rCZ() == false) goto L10;
    L15:
        this.mnm = r4;
    L16:
        icD(this.bNS, this.mnm);
        return;
    L10:
        if (Wyp() == true) goto L15;
        if ((this.OT & 8) == 8) goto L15;
        this.mnm = NB(r3);
        goto L16
    }

    public void pvs(long r1) {
    }

    public void pvs(long r1, long r3) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.ViewGroup, android.widget.RelativeLayout] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v5, types: [android.view.View, com.bykv.vk.openvk.component.video.api.renderview.icD] */
    void pvs(Context r4, View r5) {
        System.currentTimeMillis();
        cR r6 = this.ny;
        if (r6 != null) goto L5;
    L10:
        if (r5 == null) goto L12;
        r5.setKeepScreenOn(true);
    L12:
        com.bykv.vk.openvk.component.video.api.Jd.vG r7 = this.ae;
        if (r7 != null) goto L15;
    L17:
        ?? r8 = new SSRenderSurfaceView(this.ZhG);
    L19:
        if ((r5 instanceof RelativeLayout) == false) goto L21;
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-2, -2);
        r0.addRule(13);
        ((RelativeLayout) r5).addView(r8, 0, r0);
    L21:
        Pj.pvs(r8, 8);
        this.icD = r8;
        this.vG = (ImageView) r5.findViewById(kj.BiC);
        this.Jd = r5.findViewById(kj.nS);
        this.NB = r5.findViewById(kj.VVr);
        this.sUS = (ImageView) r5.findViewById(kj.Lxj);
        this.yiw = r5.findViewById(kj.Oa);
        System.currentTimeMillis();
        return;
    L15:
        if (r7.vA() == false) goto L17;
        r8 = new SSRenderTextureView(this.ZhG);
        goto L19
    L5:
        if (r6.lHK() == true) goto L9;
        if (this.ny.VXe() == false) goto L10;
    L9:
        if (com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().RGX() == false) goto L12;
        goto L10
    }

    @Override // com.bykv.vk.openvk.component.video.api.renderview.pvs
    public void pvs(SurfaceTexture r1, int r2, int r3) {
        this.uc = true;
        if (mnm() == false) goto L6;
        this.dX.pvs(this, r1);
        return;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.icD
    public void pvs(Drawable r2) {
        ViewGroup r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.setBackgroundDrawable(r2);
        return;
    }

    public void pvs(Message r1) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.renderview.pvs
    public void pvs(SurfaceHolder r2) {
        if (r2 == this.icD.getHolder()) goto L5;
        return;
    L5:
        this.uc = true;
        if (mnm() == false) goto L9;
        this.dX.pvs(this, r2);
        return;
    }

    @Override // com.bykv.vk.openvk.component.video.api.renderview.pvs
    public void pvs(SurfaceHolder r1, int r2, int r3, int r4) {
        if (r1 == this.icD.getHolder()) goto L5;
        return;
    L5:
        mnm();
    }

    void pvs(View r1, Context r2) {
        if (r1 == null) goto L13;
        if (r2 == null) goto L14;
        View r3 = this.yiw;
        if (r3 != null) goto L7;
        return;
    L7:
        if (r3.getParent() != null) goto L9;
        return;
    L9:
        if (this.so != null) goto L17;
        this.so = this.yiw;
        this.Mxy = (ImageView) r1.findViewById(kj.GcG);
        this.Wyp = r1.findViewById(kj.RGX);
        this.qh = (CornerIV) r1.findViewById(kj.OhP);
        this.kj = (TextView) r1.findViewById(kj.jhZ);
        this.Ju = (TextView) r1.findViewById(kj.SE);
        this.IP = (TextView) r1.findViewById(kj.yWX);
        return;
    L17:
        return;
    L14:
        return;
    }

    public void pvs(View r1, boolean r2) {
    }

    public void pvs(@Nullable ViewGroup r1) {
    }

    public void pvs(com.bykv.vk.openvk.component.video.api.Jd.pvs r2) {
        if ((r2 instanceof pvs) == false) goto L6;
        this.dX = (pvs) r2;
        IP();
        return;
    }

    public void pvs(PAGNativeAd r2) {
        com.bytedance.sdk.openadsdk.core.icD.pvs r0 = this.gA;
        if (r0 == null) goto L5;
        r0.pvs(r2);
    L5:
        com.bytedance.sdk.openadsdk.core.icD.pvs r1 = this.jlb;
        if (r1 == null) goto L9;
        r1.pvs(r2);
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @SuppressLint({"ClickableViewAccessibility"})
    public void pvs(final cR r8, WeakReference<Context> r9, boolean r10) {
        if (r8 != null) goto L4;
        return;
    L4:
        pvs(false, this.zM);
        pvs(this.pvs, mnm.pvs());
        View r11 = this.so;
        if (r11 == null) goto L7;
        Pj.pvs(r11, 0);
    L7:
        ImageView r12 = this.Mxy;
        if (r12 == null) goto L10;
        Pj.pvs(r12, 0);
    L10:
        Pj.pvs(this.Wyp, 0);
        if (this.Mxy == null) goto L20;
        cR r13 = this.ny;
        if (r13 == null) goto L20;
        if (r13.od() == null) goto L20;
        if (this.ny.od().Wyp() == null) goto L20;
        com.bytedance.sdk.openadsdk.qh.vG.pvs().pvs(this.ny.od().Wyp(), this.ny.od().vG(), this.ny.od().icD(), this.Mxy, r8);
    L20:
        if (TextUtils.isEmpty(r8.OhP()) == true) goto L23;
        String r14 = r8.OhP();
    L30:
        if (this.qh == null) goto L68;
        cR r0 = this.ny;
        if (r0 == null) goto L68;
        if (r0.ea() == null) goto L68;
        if (this.ny.ea().pvs() == null) goto L68;
        Pj.pvs(this.qh, 0);
        Pj.pvs(this.kj, 4);
        cR r1 = this.ny;
        if (r1 != null) goto L40;
    L46:
        com.bytedance.sdk.openadsdk.qh.vG.pvs().pvs(this.ny.ea(), this.qh, r8);
    L47:
        cR r2 = this.ny;
        if (r2 != null) goto L50;
    L54:
        cR r3 = this.ny;
        if (r3 == null) goto L64;
        if (r3.ig() == null) goto L64;
        if (this.ny.ig().icD() == null) goto L64;
        final com.bytedance.sdk.openadsdk.core.yiw.icD r4 = this.ny.ig().icD();
        CornerIV r5 = this.qh;
        if (r5 == null) goto L64;
        r5.post(new AnonymousClass6(this, r4));
    L64:
        if (dyT() == false) goto L66;
        this.qh.setOnClickListener(this.jlb);
        View r6 = this.qh;
    L74:
        com.bytedance.sdk.openadsdk.core.icD.pvs r7 = this.jlb;
    L77:
        r6.setOnTouchListener(r7);
    L79:
        if (this.Ju != null) goto L81;
    L83:
        Pj.pvs(this.Ju, 0);
        Pj.pvs(this.IP, 0);
        String r15 = r8.Cwg();
        if (TextUtils.isEmpty(r15) == false) goto L97;
        int r16 = r8.jhZ();
        String r17 = "tt_video_mobile_go_detail";
        if (r16 != 2) goto L88;
    L95:
        Context r18 = this.ZhG;
    L96:
        r15 = uc.pvs(r18, r17);
        goto L97
    L88:
        if (r16 == 3) goto L95;
        if (r16 != 4) goto L91;
        r18 = this.ZhG;
        r17 = "tt_video_download_apk";
        goto L96
    L91:
        if (r16 != 5) goto L95;
        r18 = this.ZhG;
        r17 = "tt_video_dial_phone";
    L97:
        TextView r19 = this.IP;
        if (r19 == null) goto L101;
        r19.setText(r15);
        this.IP.setOnClickListener(this.gA);
        this.IP.setOnTouchListener(this.gA);
    L101:
        if (this.dx == true) goto L106;
        sUS(4);
        return;
    L106:
        return;
    L81:
        if (TextUtils.isEmpty(r14) == true) goto L83;
        this.Ju.setText(r14);
        this.Ju.setTag(570425345, "VAST_TITLE");
        goto L83
    L66:
        this.qh.setOnClickListener(this.gA);
        r6 = this.qh;
    L76:
        r7 = this.gA;
        goto L77
    L50:
        if (r2.SJ() == false) goto L54;
        this.qh.setTag(570425345, "VAST_ICON");     // Catch: Throwable -> L53
        goto L54
    L40:
        if (r1.SJ() == false) goto L46;
        com.bytedance.sdk.openadsdk.sUS.Jd.pvs(this.ny.ea()).vG(2).pvs(new com.bytedance.sdk.openadsdk.sUS.icD(r8, this.ny.ea().pvs(), new AnonymousClass5(this, r8)));
        if (this.ny.ig() == null) goto L47;
        if (this.ny.ig().icD() == null) goto L47;
        this.ny.ig().icD().icD(0);
    L68:
        if (TextUtils.isEmpty(r14) == true) goto L79;
        Pj.pvs(this.qh, 4);
        Pj.pvs(this.kj, 0);
        TextView r20 = this.kj;
        if (r20 == null) goto L79;
        r20.setText(r14.substring(0, 1));
        if (dyT() == false) goto L75;
        this.kj.setOnClickListener(this.jlb);
        r6 = this.kj;
        goto L74
    L75:
        this.kj.setOnClickListener(this.gA);
        r6 = this.kj;
        goto L76
    L23:
        if (TextUtils.isEmpty(r8.qd()) == true) goto L26;
        r14 = r8.qd();
        goto L30
    L26:
        if (TextUtils.isEmpty(r8.rW()) == true) goto L28;
        r14 = r8.rW();
        goto L30
    L28:
        r14 = "";
        goto L30
    }

    public void pvs(NativeVideoTsView.pvs r1) {
        this.Pj = r1;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.icD
    @SuppressLint({"ClickableViewAccessibility"})
    public /* bridge */ /* synthetic */ void pvs(cR r1, WeakReference r2, boolean r3) {
        pvs(r1, r2, r3);
    }

    public void pvs(String r1) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.icD
    public void pvs(boolean r1) {
        this.dx = r1;
    }

    public void pvs(boolean r1, boolean r2) {
        Pj.pvs(this.vG, 8);
    }

    public void pvs(boolean r1, boolean r2, boolean r3) {
        ImageView r4 = this.vG;
        if (r1 == true) goto L5;
    L7:
        int r5 = 8;
    L8:
        Pj.pvs(r4, r5);
        return;
    L5:
        if (this.Jd.getVisibility() == 0) goto L7;
        r5 = 0;
        goto L8
    }

    public boolean pvs(int r2, com.bykv.vk.openvk.component.video.api.vG.icD r3, boolean r4) {
        com.bytedance.sdk.openadsdk.core.widget.NB r0 = this.dyT;
        if (r0 != null) goto L5;
        return true;
    L5:
        if (r0.pvs(r2, r3, r4) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // com.bykv.vk.openvk.component.video.api.renderview.pvs
    public boolean pvs(SurfaceTexture r2) {
        this.uc = false;
        if (mnm() == false) goto L7;
        this.dX.icD(this, r2);
        return true;
    L7:
        return true;
    }

    public void qh() {
        pvs(true, false);
    }

    public boolean rCZ() {
        return this.zM;
    }

    public void sUS() {
    }

    public void so() {
        Pj.NB(this.Jd);
    }

    public void uc() {
        ImageView r0 = this.Mxy;
        if (r0 == null) goto L5;
        r0.setImageBitmap(null);
    L5:
        CornerIV r1 = this.qh;
        if (r1 == null) goto L9;
        r1.setImageBitmap(null);
        return;
    }

    public void vA() {
        Pj.sUS(this.Jd);
        Pj.sUS(this.NB);
        if (this.vG.getVisibility() != 0) goto L6;
        Pj.pvs(this.vG, 8);
        return;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.icD
    public View vG() {
        return this.pvs;
    }

    public void vG(int r3) {
        Pj.pvs(this.pvs, 0);
        com.bykv.vk.openvk.component.video.api.renderview.icD r0 = this.icD;
        if (r0 == null) goto L6;
        r0.setVisibility(r3);
        return;
    }

    public void vG(int r1, int r2) {
        this.vA = r1;
        this.cR = r2;
    }

    public void vG(@Nullable ViewGroup r2) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (this.pvs.getParent() != null) goto L7;
        r2.addView(this.pvs);
    L7:
        Jd(0);
    }

    public void vG(boolean r1) {
    }

    public void yiw() {
        Pj.sUS(this.Jd);
        Pj.sUS(this.NB);
        if (this.sUS == null) goto L12;
        cR r0 = this.ny;
        if (r0 == null) goto L12;
        if (r0.od() == null) goto L12;
        if (this.ny.od().Wyp() == null) goto L12;
        Pj.sUS(this.sUS);
        com.bytedance.sdk.openadsdk.qh.vG.pvs().pvs(this.ny.od().Wyp(), this.ny.od().vG(), this.ny.od().icD(), this.sUS, this.ny);
    L12:
        if (this.vG.getVisibility() != 0) goto L15;
        Pj.pvs(this.vG, 8);
        return;
    }

    void zM() {
        Pj.pvs(this.so, 8);     // Catch: Exception -> L4
        Pj.pvs(this.Mxy, 8);     // Catch: Exception -> L4
        Pj.pvs(this.Wyp, 8);     // Catch: Exception -> L4
        Pj.pvs(this.qh, 8);     // Catch: Exception -> L4
        Pj.pvs(this.kj, 8);     // Catch: Exception -> L4
        Pj.pvs(this.Ju, 8);     // Catch: Exception -> L4
        Pj.pvs(this.IP, 8);     // Catch: Exception -> L4
        return;
    }
}
