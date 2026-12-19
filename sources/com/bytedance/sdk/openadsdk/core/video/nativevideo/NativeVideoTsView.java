package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.dyT;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.Gp;
import com.bytedance.sdk.openadsdk.core.Ju;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.nativeexpress.vA;
import com.bytedance.sdk.openadsdk.core.so;
import com.bytedance.sdk.openadsdk.core.yiw.sUS;
import com.bytedance.sdk.openadsdk.icD.Jd.icD.bNS;
import com.bytedance.sdk.openadsdk.icD.yiw;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.Wyp;
import com.bytedance.sdk.openadsdk.utils.ae;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
public class NativeVideoTsView extends PAGFrameLayout implements com.bykv.vk.openvk.component.video.api.Jd.vG.pvs, dyT.pvs, vG.pvs {
    private static final Integer OT = null;
    private static final Integer rCZ = null;
    private boolean CvL;
    private long Gp;
    boolean IP;
    protected boolean Jd;
    protected int Ju;
    protected ImageView Mxy;
    public boolean NB;
    private final Runnable OhP;
    private boolean Pj;
    private final AtomicBoolean SE;
    protected ImageView Wyp;
    private boolean ZhG;
    private final boolean ae;
    public icD bNS;
    private boolean cR;
    private final String cRf;
    private boolean dX;
    private long dx;
    private boolean dyT;
    private final Handler gA;
    private com.bykv.vk.openvk.component.video.api.Jd.vG.InterfaceC0180vG gSd;
    protected com.bykv.vk.openvk.component.video.api.Jd.vG icD;
    private boolean jhZ;
    private boolean jlb;
    protected String kj;
    private final Context mnm;
    private String ny;
    private final AtomicBoolean od;
    protected final cR pvs;
    private ViewTreeObserver.OnGlobalLayoutListener qD;
    protected boolean qh;
    private View sP;
    public yiw sUS;
    protected ImageView so;
    private String uc;
    private ViewGroup vA;
    protected FrameLayout vG;
    private final ViewTreeObserver.OnScrollChangedListener yWX;
    protected RelativeLayout yiw;
    private boolean zM;

    public interface icD {
        void pvs(boolean r1, long r2, long r4, long r6, boolean r8);
    }

    public interface pvs {
        void pvs(View r1, int r2);
    }

    static {
        rCZ = 0;
        OT = 1;
    }

    public NativeVideoTsView(@NonNull Context r2, @NonNull cR r3, yiw r4) {
        this(r2, r3, false, r4);
    }

    public NativeVideoTsView(@NonNull Context r9, @NonNull cR r10, String r11, boolean r12, boolean r13, yiw r14) {
        this(r9, r10, false, r11, r12, r13, r14);
    }

    public NativeVideoTsView(@NonNull Context r9, @NonNull cR r10, boolean r11, yiw r12) {
        this(r9, r10, r11, "embeded_ad", false, false, r12);
    }

    public NativeVideoTsView(@NonNull Context r4, @NonNull cR r5, boolean r6, String r7, boolean r8, boolean r9, yiw r10) {
        super(r4);
        this.cR = true;
        this.Jd = true;
        this.ZhG = true;
        this.dX = true;
        this.qh = true;
        this.kj = "embeded_ad";
        this.Ju = 50;
        this.CvL = true;
        this.gA = new dyT(Ju.icD().getLooper(), this);
        this.Pj = false;
        this.cRf = Build.MODEL;
        this.IP = false;
        this.od = new AtomicBoolean(false);
        this.OhP = new AnonymousClass4(this);
        this.jhZ = true;
        this.SE = new AtomicBoolean(false);
        this.yWX = new AnonymousClass6(this);
        if (r5.CSZ() == false) goto L12;
        if (Build.VERSION.SDK_INT < 23) goto L9;
        String r0 = CacheDirFactory.getICacheDir(0).icD();     // Catch: Throwable -> L11
    L8:
        this.ny = r0;     // Catch: Throwable -> L11
        goto L12
    L9:
        r0 = Wyp.pvs();     // Catch: Throwable -> L11
    L12:
        if (r10 == null) goto L14;
        this.sUS = r10;
    L14:
        this.kj = r7;
        this.mnm = r4;
        this.pvs = r5;
        this.zM = r6;
        setContentDescription("NativeVideoTsView");
        this.dyT = r8;
        this.dX = r9;
        icD();
        NB();
    }

    private void CvL() {
        this.gA.removeMessages(1);
        Ju.vG().removeCallbacks(this.OhP);
    }

    private void Gp() {
        boolean r2 = false;
        if (this.icD != null) goto L5;
    L12:
        boolean r0 = true;
    L13:
        if (r0 == false) goto L15;
        return;
    L15:
        long r4 = this.icD.so() + this.icD.sUS();
        long r6 = this.icD.so();
        long r8 = 0;
        if (ZhG() == false) goto L18;
        r2 = com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("sp_multi_native_video_data", "key_native_video_complete", false);
        r8 = com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("sp_multi_native_video_data", "key_video_current_play_position", 0);
        r4 = com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("sp_multi_native_video_data", "key_video_total_play_duration", this.icD.so() + this.icD.sUS());
        r6 = com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("sp_multi_native_video_data", "key_video_duration", this.icD.so());
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("sp_multi_native_video_data", "key_video_is_update_flag", Boolean.FALSE);
        this.icD.vG(r2);
        this.icD.pvs(r8);
        this.icD.icD(r4);
        this.icD.vG(r6);
    L18:
        com.bytedance.sdk.component.utils.Ju.pvs("MultiProcess", "onResumeFeedNativeVideoControllerData-isComplete=" + r2 + ",position=" + r8 + ",totalPlayDuration=" + r4 + ",duration=" + r6);
        return;
    L5:
        if (jlb() == true) goto L12;
        if (ZhG() == true) goto L9;
    L11:
        r0 = false;
        goto L13
    L9:
        if (com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("sp_multi_native_video_data", "key_video_is_update_flag", false) == true) goto L11;
        goto L11
    }

    private void Jd() {
        pvs(0, 0);
        this.gSd = null;
    }

    private void NB() {
        addView(pvs(this.mnm));
        cR();
        addOnAttachStateChangeListener(new AnonymousClass1(this));
    }

    private void OT() {
        if (this.od.get() == true) goto L7;
        this.od.set(true);
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.icD;
        if (r0 == null) goto L7;
        r0.pvs(true, 3);
    L7:
        this.SE.set(false);
    }

    private boolean ZhG() {
        cR r0 = this.pvs;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.VR();
    }

    private boolean ae() {
        int r0 = this.pvs.yTz();
        if (2 != mnm.Jd().icD(r0)) goto L6;
        return true;
    L6:
        return false;
    }

    private void cR() {
        this.icD = new vG(this.mnm, this.vG, this.pvs, this.kj, !jlb(), this.dyT, this.dX, this.sUS);
        zM();
        if (this.qD != null) goto L6;
        this.qD = new AnonymousClass3(this);
        this.vA.getViewTreeObserver().addOnGlobalLayoutListener(this.qD);
        return;
    }

    private void dX() {
        if (jlb() == false) goto L5;
        return;
    L5:
        if (ZhG() == false) goto L10;
        Boolean r0 = Boolean.FALSE;
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("sp_multi_native_video_data", "key_video_isfromvideodetailpage", r0);
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("sp_multi_native_video_data", "key_video_is_from_detail_page", r0);
        return;
    }

    private void dx() {
        Pj.NB(this.Mxy);
        Pj.NB(this.yiw);
    }

    private boolean dyT() {
        if (jlb() == false) goto L5;
    L14:
        return false;
    L5:
        if (ZhG() == false) goto L14;
        boolean r2 = com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("sp_multi_native_video_data", "key_video_isfromvideodetailpage", false);
        if (com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("sp_multi_native_video_data", "key_video_is_from_detail_page", false) == true) goto L12;
        if (r2 == true) goto L15;
        return false;
    L15:
        return true;
    L12:
        return true;
    }

    private boolean gA() {
        int r0 = this.pvs.yTz();
        if (5 != mnm.Jd().icD(r0)) goto L6;
        return true;
    L6:
        return false;
    }

    static /* synthetic */ ViewGroup icD(NativeVideoTsView r0) {
        return r0.vA;
    }

    private RelativeLayout icD(Context r8) {
        PAGRelativeLayout r0 = new PAGRelativeLayout(r8);
        r0.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        r0.setVisibility(8);
        PAGImageView r3 = new PAGImageView(r8);
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams(-1, -1);
        r4.addRule(13);
        r3.setLayoutParams(r4);
        r3.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.so = r3;
        PAGImageView r5 = new PAGImageView(r8);
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-2, -2);
        r6.addRule(13);
        r5.setLayoutParams(r6);
        r5.setVisibility(8);
        r5.setBackground(uc.vG(r8, "tt_new_play_video"));
        this.Wyp = r5;
        r0.addView(r3);
        r0.addView(r5);
        return r0;
    }

    private boolean jlb() {
        return this.zM;
    }

    static /* synthetic */ Integer mnm() {
        return rCZ;
    }

    private void ny() {
        this.jlb = qh();
        ae.pvs(this.OhP);
    }

    private View pvs(Context r6) {
        FrameLayout r0 = new FrameLayout(r6);
        new FrameLayout.LayoutParams(-1, -1).gravity = 17;
        r0.setVisibility(8);
        this.vA = r0;
        FrameLayout r1 = new FrameLayout(r6);
        FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams(-1, -1);
        r4.gravity = 17;
        r1.setLayoutParams(r4);
        r0.addView(r1);
        this.vG = r1;
        View r2 = new View(r6);
        r2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        r0.addView(r2);
        this.sP = r2;
        return r0;
    }

    static /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener pvs(NativeVideoTsView r0, ViewTreeObserver.OnGlobalLayoutListener r1) {
        r0.qD = r1;
        return r1;
    }

    private void pvs(View r2, ViewGroup r3, View r4) {
        int r0 = r3.indexOfChild(r4);
        r3.removeViewInLayout(r4);
        ViewGroup.LayoutParams r5 = r4.getLayoutParams();
        if (r5 == null) goto L6;
        r3.addView(r2, r0, r5);
        return;
    L6:
        r3.addView(r2, r0);
    }

    private void pvs(com.bykv.vk.openvk.component.video.api.vG.vG r2) {
        if (this.pvs.CSZ() == false) goto L9;
        r2.pvs(this.ny);     // Catch: Throwable -> L6
        return;
    L9:
        return;
    }

    static /* synthetic */ void pvs(NativeVideoTsView r0) {
        r0.vA();
    }

    static /* synthetic */ void pvs(NativeVideoTsView r0, boolean r1, int r2) {
        r0.pvs(r1, r2);
    }

    private void pvs(boolean r4, int r5) {
        if (this.pvs != null) goto L5;
        return;
    L5:
        if (this.icD == null) goto L66;
        boolean r0 = dyT();
        dX();
        if (r0 == true) goto L10;
    L13:
        if (r4 == false) goto L51;
        if (this.ZhG == false) goto L51;
        if (this.icD.bNS() == true) goto L51;
        if (this.icD.qh() == true) goto L51;
        if (this.icD.kj() == null) goto L42;
        if (this.icD.kj().yiw() == false) goto L42;
        if (this.cR == true) goto L27;
        if (r5 == 1) goto L27;
        return;
    L27:
        com.bykv.vk.openvk.component.video.api.Jd.vG r6 = this.icD;
        if (r6 == null) goto L31;
        setIsQuiet(r6.IP());
    L31:
        if ("ALP-AL00".equals(this.cRf) == false) goto L34;
        this.icD.icD();
    L37:
        pvs(false);
        com.bykv.vk.openvk.component.video.api.Jd.vG.InterfaceC0180vG r7 = this.gSd;
        if (r7 == null) goto L60;
        r7.i_();
        return;
    L60:
        return;
    L34:
        if (so.icD().bNS() == true) goto L36;
        r0 = true;
    L36:
        ((vG) this.icD).so(r0);
    L42:
        if (this.cR == true) goto L44;
        return;
    L44:
        if (this.icD.kj() == null) goto L46;
        return;
    L46:
        if (this.od.get() == true) goto L48;
        this.od.set(true);
    L48:
        this.SE.set(false);
        uc();
        return;
    L51:
        if (this.icD.kj() != null) goto L53;
        return;
    L53:
        if (this.icD.kj().sUS() == false) goto L64;
        this.icD.pvs();
        pvs(true);
        com.bykv.vk.openvk.component.video.api.Jd.vG.InterfaceC0180vG r8 = this.gSd;
        if (r8 == null) goto L65;
        r8.h_();
        return;
    L65:
        return;
    L64:
        return;
    L10:
        if (this.icD.bNS() == false) goto L13;
        this.icD.bNS();
        icD(true);
        Jd();
        return;
    }

    private void rCZ() {
        this.bNS = null;
        if ((this.icD instanceof vG) == true) goto L5;
    L7:
        Wyp();
        pvs(false);
        OT();
        return;
    L5:
        if (jlb() == true) goto L7;
        ((vG) this.icD).dx();
        goto L7
    }

    private void uc() {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.icD;
        if (r0 != null) goto L6;
        cR();
    L11:
        if (this.icD != null) goto L13;
        return;
    L13:
        if (this.od.get() == false) goto L34;
        this.od.set(false);
        icD();
        if (so() == false) goto L28;
        Pj.pvs(this.yiw, 8);
        ImageView r1 = this.Mxy;
        if (r1 == null) goto L19;
        Pj.pvs(r1, 8);
    L19:
        cR r2 = this.pvs;
        if (r2 != null) goto L22;
    L25:
        com.bytedance.sdk.component.utils.Ju.pvs("NativeVideoTsView", "attachTask materialMeta.getVideo() is null !!");
        return;
    L22:
        if (r2.od() == null) goto L25;
        com.bytedance.sdk.openadsdk.core.video.pvs.icD r3 = cR.pvs(CacheDirFactory.getICacheDir(this.pvs.LHy()).vG(), this.pvs);
        r3.icD(this.pvs.neB());
        r3.pvs(this.vA.getWidth());
        r3.icD(this.vA.getHeight());
        r3.vG(this.pvs.HWd());
        r3.pvs(0);
        r3.pvs(Mxy());
        pvs(r3);
        this.icD.pvs(r3);
        this.icD.vG(false);
        return;
    L28:
        if (this.icD.bNS() == false) goto L31;
        this.icD.bNS();
        icD(true);
        return;
    L31:
        yiw();
        Pj.pvs(this.yiw, 0);
        return;
    L34:
        return;
    L6:
        if ((r0 instanceof vG) == false) goto L11;
        if (jlb() == true) goto L11;
        ((vG) this.icD).cR();
        goto L11
    }

    private void vA() {
        long r0 = SystemClock.elapsedRealtime();
        Handler r2 = this.gA;
        if (r2 != null) goto L5;
        return;
    L5:
        if ((r0 - this.dx) <= 500) goto L9;
        this.dx = r0;
        r2.sendEmptyMessageDelayed(1, 500);
        return;
    }

    static /* synthetic */ boolean vG(NativeVideoTsView r0) {
        return r0.jlb;
    }

    private void zM() {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.icD;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.Jd(this.cR);
        ((vG) this.icD).pvs(this);
        this.icD.pvs(this);
    }

    public void IP() {
        if (com.bytedance.sdk.component.utils.mnm.vG(mnm.pvs()) != 0) goto L6;
        return;
    L6:
        if (qh() == true) goto L9;
        return;
    L9:
        if (this.icD.kj() == null) goto L17;
        if (this.icD.kj().yiw() == false) goto L17;
        pvs(true, OT.intValue());
        icD();
        Handler r0 = this.gA;
        if (r0 == null) goto L30;
        r0.sendEmptyMessageDelayed(1, 500);
        return;
    L30:
        return;
    L17:
        if (so() == false) goto L19;
        return;
    L19:
        if (this.SE.get() == true) goto L32;
        this.SE.set(true);
        dx();
        cR r1 = this.pvs;
        if (r1 != null) goto L23;
    L25:
        Handler r2 = this.gA;
        if (r2 == null) goto L28;
        r2.sendEmptyMessageDelayed(1, 500);
    L28:
        pvs(false);
        return;
    L23:
        if (r1.od() == null) goto L25;
        dx();
        this.pvs.od();
        com.bytedance.sdk.openadsdk.core.video.pvs.icD r3 = cR.pvs(CacheDirFactory.getICacheDir(this.pvs.LHy()).vG(), this.pvs);
        r3.icD(this.pvs.neB());
        r3.pvs(this.vA.getWidth());
        r3.icD(this.vA.getHeight());
        r3.vG(this.pvs.HWd());
        r3.pvs(this.Gp);
        r3.pvs(Mxy());
        r3.pvs(CacheDirFactory.getICacheDir(this.pvs.LHy()).vG());
        pvs(r3);
        this.icD.pvs(r3);
        goto L25
    }

    public void Ju() {
        if (getNativeVideoController() != null) goto L5;
        return;
    L5:
        if ((getNativeVideoController() instanceof vG) == false) goto L9;
        vG r0 = (vG) getNativeVideoController();
        r0.pvs(r0.OT(), this);
        return;
    }

    public boolean Mxy() {
        return this.Jd;
    }

    public void Wyp() {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.icD;
        if (r0 == null) goto L12;
        com.bykv.vk.openvk.component.video.api.Jd.icD r1 = r0.Ju();
        if (r1 == null) goto L13;
        r1.pvs();
        View r2 = r1.vG();
        if (r2 == null) goto L14;
        r2.setVisibility(8);
        if (r2.getParent() == null) goto L15;
        ((ViewGroup) r2.getParent()).removeView(r2);
        return;
    L15:
        return;
    L14:
        return;
    L13:
        return;
    }

    public void bNS() {
        cR r0 = this.pvs;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.ig() == null) goto L9;
        this.pvs.ig().bNS();
        this.pvs.ig().pvs().NB(this.Gp);
        return;
    }

    public double getCurrentPlayTime() {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.icD;
        if (r0 != null) goto L5;
        return 0.0d;
    L5:
        return (r0.NB() * 1.0d) / 1000.0d;
    }

    public com.bykv.vk.openvk.component.video.api.Jd.vG getNativeVideoController() {
        return this.icD;
    }

    protected void icD() {
        cR r0 = this.pvs;
        if (r0 != null) goto L5;
        return;
    L5:
        int r1 = r0.yTz();
        int r2 = mnm.Jd().icD(r1);
        int r3 = com.bytedance.sdk.component.utils.mnm.vG(mnm.pvs());
        if (r2 != 1) goto L8;
        boolean r4 = jlb.Jd(r3);
    L33:
        this.cR = r4;
    L35:
        if (this.zM == false) goto L37;
        this.Jd = false;
    L43:
        if ("open_ad".equals(this.kj) == false) goto L45;
        this.cR = true;
        this.Jd = true;
    L45:
        com.bykv.vk.openvk.component.video.api.Jd.vG r5 = this.icD;
        if (r5 == null) goto L48;
        r5.Jd(this.cR);
    L48:
        this.NB = true;
        return;
    L37:
        if (this.NB == true) goto L39;
    L40:
        this.Jd = mnm.Jd().vG(String.valueOf(r1));
        goto L43
    L39:
        if (vA.icD(this.kj) == true) goto L43;
    L8:
        if (r2 == 2) goto L26;
        if (r2 != 3) goto L12;
        this.cR = false;
        goto L35
    L12:
        if (r2 != 4) goto L14;
        this.IP = true;
        goto L35
    L14:
        if (r2 != 5) goto L35;
        if (jlb.Jd(r3) == false) goto L19;
    L22:
        r4 = true;
        goto L33
    L19:
        if (jlb.sUS(r3) == true) goto L22;
    L21:
        r4 = false;
        goto L33
    L26:
        if (jlb.NB(r3) == true) goto L22;
        if (jlb.Jd(r3) == true) goto L22;
        if (jlb.sUS(r3) == false) goto L21;
        goto L21
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG.pvs
    public void icD(long r1, int r3) {
    }

    public void icD(boolean r5) {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.icD;
        if (r0 == null) goto L13;
        r0.vG(r5);
        com.bykv.vk.openvk.component.video.api.Jd.icD r6 = this.icD.Ju();
        if (r6 == null) goto L14;
        r6.icD();
        View r1 = r6.vG();
        if (r1 != null) goto L9;
        return;
    L9:
        if (r1.getParent() == null) goto L11;
        ((ViewGroup) r1.getParent()).removeView(r1);
    L11:
        r1.setVisibility(0);
        addView(r1);
        r6.pvs(this.pvs, new WeakReference(this.mnm), false);
        return;
    L14:
        return;
    }

    public boolean kj() {
        boolean r1 = false;
        if (com.bytedance.sdk.component.utils.mnm.vG(mnm.pvs()) != 0) goto L6;
        return false;
    L6:
        if (this.icD.kj() != null) goto L8;
    L12:
        return r1;
    L8:
        if (this.icD.kj().sUS() == false) goto L12;
        pvs(false, rCZ.intValue());
        Handler r0 = this.gA;
        r1 = true;
        if (r0 == null) goto L12;
        r0.removeMessages(1);
        goto L12
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        uc();
        getViewTreeObserver().addOnScrollChangedListener(this.yWX);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rCZ();
        ViewTreeObserver r0 = getViewTreeObserver();
        if (r0.isAlive() == false) goto L5;
        r0.removeOnScrollChangedListener(this.yWX);
    L5:
        ViewGroup r1 = this.vA;
        if (r1 != null) goto L8;
        return;
    L8:
        if (this.qD == null) goto L14;
        ViewTreeObserver r2 = r1.getViewTreeObserver();
        if (r2.isAlive() == false) goto L15;
        r2.removeOnGlobalLayoutListener(this.qD);
        this.qD = null;
        return;
    L15:
        return;
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        uc();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r11) {
        if (this.zM == true) goto L10;
        icD r1 = this.bNS;
        if (r1 == null) goto L10;
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.icD;
        if (r0 == null) goto L10;
        r1.pvs(r0.bNS(), this.icD.so(), this.icD.Mxy(), this.icD.NB(), this.cR);
    L10:
        return super.onInterceptTouchEvent(r11);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        rCZ();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean r4) {
        if ("open_ad".equals(this.kj) == true) goto L46;
        this.ZhG = r4;
        super.onWindowFocusChanged(r4);
        Gp();
        if (dyT() == false) goto L12;
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.icD;
        if (r0 == null) goto L12;
        if (r0.bNS() == false) goto L12;
        dX();
        Pj.pvs(this.yiw, 8);
        icD(true);
        Jd();
        return;
    L12:
        icD();
        if (jlb() == true) goto L33;
        if (so() == false) goto L33;
        com.bykv.vk.openvk.component.video.api.Jd.vG r1 = this.icD;
        if (r1 == null) goto L33;
        if (r1.qh() == true) goto L33;
        if (this.gA == null) goto L50;
        if (r4 == false) goto L30;
        com.bykv.vk.openvk.component.video.api.Jd.vG r5 = this.icD;
        if (r5 == null) goto L30;
        if (r5.bNS() == true) goto L30;
        this.gA.obtainMessage(1).sendToTarget();
        return;
    L30:
        CvL();
        pvs(false, rCZ.intValue());
        return;
    L50:
        return;
    L33:
        if (so() == true) goto L48;
        if (r4 == true) goto L43;
        com.bykv.vk.openvk.component.video.api.Jd.vG r2 = this.icD;
        if (r2 == null) goto L43;
        if (r2.kj() == null) goto L43;
        if (this.icD.kj().sUS() == false) goto L43;
        CvL();
        pvs(false, rCZ.intValue());
        return;
    L43:
        if (r4 == false) goto L49;
        this.gA.obtainMessage(1).sendToTarget();
        return;
    L49:
        return;
    L48:
        return;
    L46:
        CvL();
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int r7) {
        super.onWindowVisibilityChanged(r7);
        Gp();
        if (this.jhZ == false) goto L9;
        if (r7 != 0) goto L6;
        boolean r0 = true;
    L7:
        this.jhZ = r0;
        goto L9
    L6:
        r0 = false;
    L9:
        if (dyT() == false) goto L16;
        com.bykv.vk.openvk.component.video.api.Jd.vG r1 = this.icD;
        if (r1 == null) goto L16;
        if (r1.bNS() == false) goto L16;
        dX();
        Pj.pvs(this.yiw, 8);
        icD(true);
        Jd();
        return;
    L16:
        icD();
        if (jlb() == false) goto L19;
        return;
    L19:
        if (so() == false) goto L43;
        com.bykv.vk.openvk.component.video.api.Jd.vG r2 = this.icD;
        if (r2 != null) goto L23;
        return;
    L23:
        if (r2.qh() == true) goto L45;
        cR r3 = this.pvs;
        if (r3 != null) goto L28;
        return;
    L28:
        if (this.CvL == true) goto L30;
    L32:
        com.bytedance.sdk.component.utils.Ju.pvs("NativeVideoTsView", "attachTask materialMeta.getVideo() is null !!");
    L33:
        if (r7 == 0) goto L35;
        return;
    L35:
        if (this.gA == null) goto L47;
        com.bykv.vk.openvk.component.video.api.Jd.vG r8 = this.icD;
        if (r8 != null) goto L39;
        return;
    L39:
        if (r8.bNS() == true) goto L49;
        this.gA.obtainMessage(1).sendToTarget();
        return;
    L49:
        return;
    L47:
        return;
    L30:
        if (r3.od() == null) goto L32;
        this.pvs.od();
        com.bytedance.sdk.openadsdk.core.video.pvs.icD r4 = cR.pvs(CacheDirFactory.getICacheDir(this.pvs.LHy()).vG(), this.pvs);
        r4.icD(this.pvs.neB());
        r4.pvs(this.vA.getWidth());
        r4.icD(this.vA.getHeight());
        r4.vG(this.pvs.HWd());
        r4.pvs(this.Gp);
        r4.pvs(Mxy());
        pvs(r4);
        this.icD.pvs(r4);
        this.CvL = false;
        Pj.pvs(this.yiw, 8);
        goto L33
    L45:
        return;
    }

    public sUS pvs(List<Pair<View, FriendlyObstructionPurpose>> r3) {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.icD;
        if ((r0 instanceof vG) == true) goto L5;
        return null;
    L5:
        return ((vG) r0).pvs(this, r3);
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG.pvs
    public void pvs() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.vG.pvs
    public void pvs(int r1) {
        icD();
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG.pvs
    public void pvs(long r1, int r3) {
        com.bykv.vk.openvk.component.video.api.Jd.vG.InterfaceC0180vG r2 = this.gSd;
        if (r2 == null) goto L6;
        r2.j_();
        return;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG.pvs
    public void pvs(long r2, long r4) {
        com.bykv.vk.openvk.component.video.api.Jd.vG.InterfaceC0180vG r0 = this.gSd;
        if (r0 == null) goto L6;
        r0.pvs(r2, r4);
        return;
    }

    @Override // com.bytedance.sdk.component.utils.dyT.pvs
    public void pvs(Message r2) {
        if (r2.what != 1) goto L6;
        ny();
        return;
    }

    protected void pvs(boolean r4) {
        if (this.Mxy != null) goto L9;
        this.Mxy = new ImageView(getContext());
        if (so.icD().mnm() == null) goto L7;
        this.Mxy.setImageBitmap(so.icD().mnm());
    L8:
        this.Mxy.setScaleType(ImageView.ScaleType.FIT_XY);
        int r0 = Pj.icD(getContext(), this.Ju);
        int r1 = Pj.icD(getContext(), 10.0f);
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(r0, r0);
        r2.gravity = 17;
        r2.rightMargin = r1;
        r2.bottomMargin = r1;
        this.vA.addView(this.Mxy, r2);
        this.Mxy.setOnClickListener(new AnonymousClass5(this));
        goto L9
    L7:
        this.Mxy.setImageResource(uc.Jd(mnm.pvs(), "tt_new_play_video"));
    L9:
        if (r4 == false) goto L13;
        ImageView r5 = this.Mxy;
        int r3 = 0;
    L11:
        r5.setVisibility(r3);
        return;
    L13:
        r5 = this.Mxy;
        r3 = 8;
        goto L11
    }

    public boolean pvs(long r5, boolean r7, boolean r8) {
        boolean r1 = false;
        this.vA.setVisibility(0);
        this.Gp = r5;
        if (jlb() == false) goto L23;
        this.icD.pvs(false);
        cR r0 = this.pvs;
        if (r0 == null) goto L14;
        if (r0.od() == null) goto L14;
        com.bytedance.sdk.openadsdk.core.video.pvs.icD r2 = cR.pvs(CacheDirFactory.getICacheDir(this.pvs.LHy()).vG(), this.pvs);
        r2.icD(this.pvs.neB());
        r2.pvs(this.vA.getWidth());
        r2.icD(this.vA.getHeight());
        r2.vG(this.pvs.HWd());
        r2.pvs(r5);
        r2.pvs(Mxy());
        pvs(r2);
        if (r8 == false) goto L12;
        this.icD.icD(r2);
        return true;
    L12:
        r1 = this.icD.pvs(r2);
    L14:
        if (r5 <= 0) goto L17;
        if (r7 == true) goto L17;
        if (r8 == true) goto L17;
    L20:
        if (this.icD == null) goto L22;
        bNS.pvs r6 = new bNS.pvs();
        r6.pvs(this.icD.NB());
        r6.vG(this.icD.so());
        r6.icD(this.icD.sUS());
        com.bytedance.sdk.openadsdk.icD.Jd.pvs.pvs.icD(this.icD.Ju(), r6);
    L22:
        return r1;
    L17:
        if (r5 <= 0) goto L22;
        if (r7 == false) goto L22;
    L23:
        return true;
    }

    boolean qh() {
        if (vA.icD(this.kj) == false) goto L5;
        int r0 = 1;
    L7:
        return Gp.pvs(this, 50, r0);
    L5:
        r0 = 5;
        goto L7
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.vG.pvs
    public void sUS() {
        com.bykv.vk.openvk.component.video.api.Jd.vG.InterfaceC0180vG r0 = this.gSd;
        if (r0 == null) goto L6;
        r0.e_();
        return;
    }

    public void setAdCreativeClickListener(pvs r2) {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.icD;
        if (r0 == null) goto L6;
        ((vG) r0).pvs(r2);
        return;
    }

    public void setControllerStatusCallBack(icD r1) {
        this.bNS = r1;
    }

    public void setIsAutoPlay(boolean r7) {
        if (this.Pj == false) goto L5;
        return;
    L5:
        int r0 = this.pvs.yTz();
        int r1 = mnm.Jd().icD(r0);
        if (r7 == true) goto L8;
    L24:
        this.cR = r7;
        com.bykv.vk.openvk.component.video.api.Jd.vG r2 = this.icD;
        if (r2 == null) goto L28;
        r2.Jd(r7);
    L28:
        if (this.cR == true) goto L36;
        yiw();
        RelativeLayout r8 = this.yiw;
        if (r8 == null) goto L37;
        Pj.pvs(r8, 0);
        cR r9 = this.pvs;
        if (r9 == null) goto L37;
        if (r9.od() == null) goto L37;
        com.bytedance.sdk.openadsdk.qh.vG.pvs().pvs(this.pvs.od().Wyp(), this.pvs.od().vG(), this.pvs.od().icD(), this.so, this.pvs);
    L37:
        this.Pj = true;
        return;
    L36:
        Pj.pvs(this.yiw, 8);
        goto L37
    L8:
        if (r1 == 4) goto L24;
        if (com.bytedance.sdk.component.utils.mnm.NB(this.mnm) == false) goto L15;
        if (ae() == true) goto L24;
    L13:
        r7 = false;
        goto L24
    L15:
        if (com.bytedance.sdk.component.utils.mnm.sUS(this.mnm) == false) goto L22;
        if (ae() == true) goto L24;
        if (gA() == true) goto L24;
    L22:
        if (com.bytedance.sdk.component.utils.mnm.Jd(this.mnm) == true) goto L24;
        goto L24
    }

    public void setIsQuiet(boolean r2) {
        this.Jd = r2;
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.icD;
        if (r0 == null) goto L6;
        r0.icD(r2);
        return;
    }

    public void setNeedNativeVideoPlayBtnVisible(boolean r1) {
        this.qh = r1;
    }

    public void setVideoAdClickListenerTTNativeAd(PAGNativeAd r2) {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.icD;
        if (r0 == null) goto L6;
        ((vG) r0).pvs(r2);
        return;
    }

    public void setVideoAdInteractionListener(com.bykv.vk.openvk.component.video.api.Jd.vG.InterfaceC0180vG r1) {
        this.gSd = r1;
    }

    public void setVideoAdLoadListener(com.bykv.vk.openvk.component.video.api.Jd.vG.Jd r2) {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.icD;
        if (r0 == null) goto L6;
        r0.pvs(r2);
        return;
    }

    public void setVideoCacheUrl(String r1) {
        this.uc = r1;
    }

    public void setVideoPlayCallback(com.bytedance.sdk.openadsdk.core.video.nativevideo.icD r2) {
        com.bykv.vk.openvk.component.video.api.Jd.vG r0 = this.icD;
        if (r0 == null) goto L6;
        ((vG) r0).pvs(r2);
        return;
    }

    @Override // android.view.View
    public void setVisibility(int r2) {
        super.setVisibility(r2);
        if (r2 != 4) goto L5;
    L6:
        OT();
        return;
    L5:
        if (r2 == 8) goto L6;
    }

    public boolean so() {
        return this.cR;
    }

    protected void vG() {
        if (kj() == true) goto L6;
        IP();
        return;
    }

    public void yiw() {
        if (this.mnm == null) goto L30;
        View r0 = this.sP;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.getParent() != null) goto L9;
        return;
    L9:
        if (this.pvs != null) goto L11;
        return;
    L11:
        if (this.yiw != null) goto L35;
        ViewParent r1 = this.sP.getParent();
        RelativeLayout r2 = icD(this.mnm);
        if (r1 != null) goto L16;
    L18:
        this.yiw = r2;
        if (this.qh == false) goto L22;
        Pj.pvs(this.Wyp, 0);
    L22:
        if (this.pvs.od() != null) goto L24;
    L26:
        ImageView r3 = this.Wyp;
        if (r3 == null) goto L34;
        r3.setClickable(true);
        this.Wyp.setOnClickListener(new AnonymousClass2(this));
        return;
    L34:
        return;
    L24:
        if (this.pvs.od().Wyp() == null) goto L26;
        com.bytedance.sdk.openadsdk.qh.vG.pvs().pvs(this.pvs.od().Wyp(), this.pvs.od().vG(), this.pvs.od().icD(), this.so, this.pvs);
        goto L26
    L16:
        if ((r1 instanceof ViewGroup) == false) goto L18;
        pvs(r2, (ViewGroup) r1, this.sP);
        goto L18
    L35:
        return;
    }
}
