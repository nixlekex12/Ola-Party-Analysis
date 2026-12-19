package com.bytedance.sdk.openadsdk.component;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.component.view.ButtonFlash;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenBaseLayout;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenHtmlLayout;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenIconOnlyLayout;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenOneLayout;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenThreeLayout;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenTwoLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.bNS;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.utils.Pj;
import java.io.File;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class vG {
    private static String ny = "Skip";
    private ImageView IP;
    protected final FrameLayout Jd;
    private ButtonFlash Ju;
    protected final com.bytedance.sdk.openadsdk.component.so.pvs Mxy;
    protected final com.bytedance.sdk.openadsdk.component.pvs NB;
    private TextView OT;
    private RelativeLayout Wyp;
    private boolean ZhG;
    private TTRoundRectImageView bNS;
    private float cR;
    private com.bytedance.sdk.openadsdk.component.so.vG dX;
    private boolean dyT;
    protected final cR icD;
    private PAGLogoView kj;
    private PAGTextView mnm;
    protected final Activity pvs;
    private ImageView qh;
    private TextView rCZ;
    protected final int sUS;
    protected FrameLayout so;

    @NonNull
    private final com.bytedance.sdk.openadsdk.component.view.pvs uc;
    private PAGTextView vA;
    protected final boolean vG;
    protected int yiw;
    private float zM;

    public class pvs implements sUS.Jd {
        final /* synthetic */ vG icD;
        WeakReference<Activity> pvs;

        pvs(vG r1, Activity r2) {
            this.icD = r1;
            this.pvs = new WeakReference(r2);
        }

        @Override // com.bytedance.sdk.openadsdk.component.sUS.Jd
        public void pvs(Bitmap r2) {
            if (this.pvs.get() != null) goto L5;
            return;
        L5:
            if (this.pvs.get().isFinishing() == true) goto L9;
            vG.pvs(this.icD, r2);
            return;
        }
    }

    static {
    }

    public vG(Activity r2, cR r3, FrameLayout r4, com.bytedance.sdk.openadsdk.component.pvs r5, int r6, boolean r7, com.bytedance.sdk.openadsdk.component.so.pvs r8) {
        this.uc = new com.bytedance.sdk.openadsdk.component.view.pvs();
        this.ZhG = false;
        this.pvs = r2;
        this.icD = r3;
        this.Jd = r4;
        this.yiw = r6;
        this.vG = r7;
        this.NB = r5;
        this.sUS = r3.yTz();
        this.Mxy = r8;
    }

    private void icD(int r2) {
        Pj.pvs(this.so, r2);
    }

    private void pvs(Bitmap r3) {
        if (r3 == null) goto L9;
        this.IP.setImageDrawable(new BitmapDrawable(mnm.pvs().getResources(), r3));     // Catch: Throwable -> L5
        return;
    L5:
        Ju.pvs("AppOpenAdNativeManager", new Object[]{"open_ad", "bindBackGroundImage error"});
        return;
    }

    static /* synthetic */ void pvs(vG r0, Bitmap r1) {
        r0.pvs(r1);
    }

    static /* synthetic */ boolean pvs(vG r0) {
        return r0.ZhG;
    }

    private void sUS() {
        this.uc.pvs();
        this.Ju.setText(this.icD.Cwg());
        if (this.icD.OUT() == false) goto L7;
        yiw();
        return;
    L7:
        if (this.vG == false) goto L14;
        icD(0);
        pvs(8);
        if (pvs(this.so) == false) goto L11;
        this.NB.vG();
    L12:
        sUS.pvs(this.icD, new pvs(this, this.pvs), 25);
        return;
    L11:
        this.NB.Jd();
        goto L12
    L14:
        icD(8);
        pvs(0);
        so();
        this.NB.vG();
    }

    private void so() {
        bNS r0 = this.icD.BSi().get(0);
        if (TextUtils.isEmpty(r0.yiw()) == false) goto L5;
        String r1 = com.bytedance.sdk.component.utils.NB.pvs(r0.pvs());
    L6:
        File r2 = com.bytedance.sdk.openadsdk.component.yiw.pvs.icD(r1);
        com.bytedance.sdk.openadsdk.utils.Ju.pvs(new com.bytedance.sdk.openadsdk.qh.pvs(r0.pvs(), r0.yiw()), r0.icD(), r0.vG(), new AnonymousClass6(this), r2.getParent(), 25);
        return;
    L5:
        r1 = r0.yiw();
        goto L6
    }

    private void yiw() {
        PAGTextView r0 = this.mnm;
        if (r0 == null) goto L5;
        r0.setText(this.icD.qd());
    L5:
        PAGTextView r1 = this.vA;
        if (r1 == null) goto L9;
        r1.setText(this.icD.rW());
    L9:
        if (this.bNS != null) goto L11;
    L15:
        this.NB.vG();
        return;
    L11:
        if (this.icD.ea() == null) goto L15;
        if (TextUtils.isEmpty(this.icD.ea().pvs()) == true) goto L15;
        com.bytedance.sdk.openadsdk.qh.vG.pvs().pvs(this.icD.ea().pvs(), this.icD.ea().icD(), this.icD.ea().vG(), this.bNS, this.icD);
        goto L15
    }

    public int Jd() {
        return -1;
    }

    public com.bytedance.sdk.openadsdk.component.so.vG NB() {
        return this.dX;
    }

    public void icD() {
        this.dyT = com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().ZhG(String.valueOf(this.sUS));
        if (this.icD.Mnp() == true) goto L6;
        sUS();
        return;
    L6:
        this.NB.vG();
    }

    public JSONObject pvs(JSONObject r1) {
        return null;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void pvs() {
        this.kj.setOnClickListener(new AnonymousClass2(this));
        this.rCZ.setOnClickListener(new AnonymousClass3(this));
        this.OT.setOnClickListener(new AnonymousClass4(this));
        if (this.icD.Mnp() == false) goto L5;
        return;
    L5:
        com.bytedance.sdk.openadsdk.component.pvs.pvs r0 = com.bytedance.sdk.openadsdk.component.pvs.icD.pvs(this.icD, this.pvs, this.Mxy);
        r0.pvs(new AnonymousClass5(this));
        r0.pvs(this.dX);
        if (this.icD.kj() != 1) goto L8;
        this.Wyp.setOnClickListener(r0);
        this.Wyp.setOnTouchListener(r0);
    L8:
        this.Ju.setOnClickListener(r0);
        this.Ju.setOnTouchListener(r0);
    }

    public void pvs(float r1, float r2) {
        this.zM = r1;
        this.cR = r2;
    }

    void pvs(int r2) {
        Pj.pvs(this.qh, r2);
    }

    public void pvs(int r1, int r2, boolean r3) {
        if (this.OT == null) goto L12;
        String r4 = String.valueOf(r1);
        if (r3 == false) goto L10;
        this.ZhG = r3;
        if (this.dyT == false) goto L9;
        r4 = ny;
        goto L10
    L9:
        r4 = r4 + " | " + ny;
    L10:
        this.OT.setText(r4);
        return;
    }

    public void pvs(ViewGroup r11) {
        ny = uc.pvs(mnm.pvs(), "tt_txt_skip");     // Catch: Throwable -> L4
    L6:
        PAGAppOpenBaseLayout r0 = new PAGAppOpenTwoLayout(this.pvs);
        int r1 = this.icD.Ju();
        if (r1 != 5) goto L10;
        r0 = new PAGAppOpenIconOnlyLayout(this.pvs);
    L18:
        if (this.icD.Ju() == 3) goto L20;
    L22:
        this.Wyp = r0;
        r11.addView(r0);
        this.IP = r0.getBackImage();
        this.so = r0.getVideoContainer();
        this.qh = r0.getImageView();
        this.Ju = r0.getClickButton();
        this.kj = r0.getAdLogo();
        if (this.icD.OUT() == false) goto L26;
        this.bNS = r0.getIconOnlyView();
        this.mnm = r0.getTitle();
        this.vA = r0.getContent();
    L26:
        if (r0.getDspAdChoice() == null) goto L29;
        r0.getDspAdChoice().pvs(14, this.icD);
    L29:
        if (this.icD.Mnp() == true) goto L31;
        PAGAppOpenBaseLayout r5 = r0;
        this.uc.pvs(r5, this.icD, this.zM, this.cR, this.vG);
    L31:
        this.rCZ = r0.getTopDisLike();
        this.OT = r0.getTopSkip();
        if ((r0 instanceof PAGAppOpenHtmlLayout) == false) goto L37;
        ((PAGAppOpenHtmlLayout) r0).setRenderListener(new AnonymousClass1(this));
        return;
    L37:
        return;
    L20:
        if (this.yiw == 2) goto L22;
        this.yiw = 2;
        this.NB.pvs(2);
        goto L22
    L10:
        if (r1 != 1) goto L12;
        r0 = new PAGAppOpenOneLayout(this.pvs);
        goto L18
    L12:
        if (r1 != 3) goto L15;
        r0 = new PAGAppOpenThreeLayout(this.pvs);
        goto L18
    L15:
        if (r1 != 4) goto L18;
        r0 = new PAGAppOpenHtmlLayout(this.pvs, this.icD);
    L4:
        th = move-exception;
        Ju.pvs("AppOpenAdNativeManager", th.getMessage());
        goto L6
    }

    void pvs(com.bytedance.sdk.openadsdk.qh.pvs.icD r3) {
        if (r3.icD() == null) goto L7;
        this.qh.setImageBitmap(r3.icD());
        return;
    L7:
        if (this.icD.BSi() != null) goto L9;
        return;
    L9:
        if (this.icD.BSi().get(0) == null) goto L13;
        int r0 = this.icD.BSi().get(0).icD();
        Drawable r4 = com.bytedance.sdk.openadsdk.utils.Ju.pvs(r3.vG(), r0);
        this.qh.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.qh.setImageDrawable(r4);
        return;
    }

    protected boolean pvs(FrameLayout r6) {
        com.bytedance.sdk.openadsdk.component.so.vG r0 = new com.bytedance.sdk.openadsdk.component.so.vG(this.pvs);
        this.dX = r0;
        r0.pvs(r6, this.icD);
        this.dX.pvs(this.NB);
        return this.dX.pvs();
    L5:
        th = move-exception;
        Ju.pvs("AppOpenAdNativeManager", new Object[]{"open_ad", "ttAppOpenAd playVideo error: " + th.getMessage()});
        return false;
    }

    public void vG() {
        ButtonFlash r0 = this.Ju;
        if (r0 == null) goto L5;
        r0.pvs();
    L5:
        com.bytedance.sdk.openadsdk.component.so.vG r1 = this.dX;
        if (r1 == null) goto L9;
        r1.sUS();
        return;
    }
}
