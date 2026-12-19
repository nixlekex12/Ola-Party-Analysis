package com.bytedance.sdk.openadsdk.core.bannerexpress;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.IP;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.Ju;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.RatioFrameLayout;
import com.bytedance.sdk.openadsdk.core.widget.ShadowImageView;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.so;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class VastBannerBackupView extends BackupView implements com.bykv.vk.openvk.component.video.api.Jd.vG.Jd, com.bykv.vk.openvk.component.video.api.Jd.vG.InterfaceC0180vG {
    private com.com.bytedance.overseas.sdk.pvs.vG IP;
    private NativeExpressView Ju;
    private NativeVideoTsView bNS;
    private long cR;
    private ShadowImageView mnm;
    public boolean pvs;
    private String vA;
    private PAGBannerAdWrapperListener zM;

    private static class pvs {
        public ShadowImageView Jd;
        public PAGLogoView NB;
        public RatioFrameLayout icD;
        public FrameLayout pvs;
        public PAGImageView sUS;
        public ShadowImageView vG;

        private pvs() {
        }

        /* synthetic */ pvs(AnonymousClass1 r1) {
            this();
        }
    }

    public VastBannerBackupView(@NonNull Context r2) {
        super(r2);
        this.pvs = true;
        this.icD = r2;
    }

    static /* synthetic */ String Jd(VastBannerBackupView r0) {
        return r0.sUS;
    }

    static /* synthetic */ cR Mxy(VastBannerBackupView r0) {
        return r0.vG;
    }

    static /* synthetic */ NativeVideoTsView NB(VastBannerBackupView r0) {
        return r0.bNS;
    }

    private void NB() {
        Ju r0 = BannerExpressBackupView.pvs(this.Ju.getExpectExpressWidth(), this.Ju.getExpectExpressHeight());
        if (this.Ju.getExpectExpressWidth() > 0) goto L5;
    L7:
        int r1 = Pj.vG(this.icD);
        this.yiw = r1;
        int r2 = Float.valueOf(r1 / r0.icD).intValue();
    L8:
        this.so = r2;
        int r3 = this.yiw;
        if (r3 > 0) goto L11;
    L13:
        ViewGroup.LayoutParams r4 = getLayoutParams();
        if (r4 != null) goto L16;
        r4 = new ViewGroup.LayoutParams(this.yiw, this.so);
    L16:
        r4.width = this.yiw;
        r4.height = this.so;
        if ((r4 instanceof FrameLayout.LayoutParams) == false) goto L19;
        ((FrameLayout.LayoutParams) r4).gravity = 17;
    L19:
        setLayoutParams(r4);
        sUS();
        return;
    L11:
        if (r3 <= Pj.vG(this.icD)) goto L13;
        float r5 = Pj.vG(this.icD) / this.yiw;
        this.yiw = Pj.vG(this.icD);
        this.so = Float.valueOf(this.so * r5).intValue();
        goto L13
    L5:
        if (this.Ju.getExpectExpressHeight() <= 0) goto L7;
        this.yiw = Pj.icD(this.icD, this.Ju.getExpectExpressWidth());
        r2 = Pj.icD(this.icD, this.Ju.getExpectExpressHeight());
        goto L8
    }

    static /* synthetic */ long Wyp(VastBannerBackupView r2) {
        return r2.cR;
    }

    static /* synthetic */ Context icD(VastBannerBackupView r0) {
        return r0.icD;
    }

    static /* synthetic */ cR kj(VastBannerBackupView r0) {
        return r0.vG;
    }

    static /* synthetic */ PAGBannerAdWrapperListener pvs(VastBannerBackupView r0) {
        return r0.zM;
    }

    static /* synthetic */ cR qh(VastBannerBackupView r0) {
        return r0.vG;
    }

    static /* synthetic */ ShadowImageView sUS(VastBannerBackupView r0) {
        return r0.mnm;
    }

    private void sUS() {
        cR r0 = this.vG;
        if (r0 == null) goto L55;
        int r1 = r0.Ye();
        pvs r2 = yiw();
        if (r2 == null) goto L56;
        View r3 = r2.pvs;
        if (r3 == null) goto L57;
        addView(r3);
        ShadowImageView r4 = r2.Jd;
        PAGLogoView r5 = r2.NB;
        PAGImageView r6 = r2.sUS;
        if (r6 != null) goto L12;
    L14:
        this.mnm = r2.vG;
        NativeVideoTsView r7 = getVideoView();
        if ((r7 instanceof NativeVideoTsView) == false) goto L17;
        this.bNS = r7;
        r7.setVideoAdLoadListener(this);
        this.bNS.setVideoAdInteractionListener(this);
        ArrayList r8 = new ArrayList();
        r8.add(new Pair(r4, FriendlyObstructionPurpose.CLOSE_AD));
        FriendlyObstructionPurpose r9 = FriendlyObstructionPurpose.OTHER;
        r8.add(new Pair(r5, r9));
        r8.add(new Pair(r6, r9));
        r8.add(new Pair(this.mnm, FriendlyObstructionPurpose.VIDEO_CONTROLS));
        this.bNS.pvs(r8);
        this.bNS.setAdCreativeClickListener(new AnonymousClass1(this));
    L17:
        if (r5 == null) goto L19;
        r5.setOnClickListener(new AnonymousClass2(this));
    L19:
        if (r4 == null) goto L28;
        r4.setOnClickListener(new AnonymousClass3(this));
        NativeExpressView r10 = this.Ju;
        if (r10 == null) goto L28;
        if (r10.getClickListener() == null) goto L26;
        this.Ju.getClickListener().icD(r4);
    L26:
        if (this.Ju.getClickCreativeListener() == null) goto L28;
        this.Ju.getClickCreativeListener().icD(r4);
    L28:
        ShadowImageView r11 = this.mnm;
        if (r11 == null) goto L31;
        r11.setOnClickListener(new AnonymousClass4(this));
    L31:
        RatioFrameLayout r12 = r2.icD;
        cR r13 = this.vG;
        if (r13 != null) goto L34;
    L49:
        FrameLayout.LayoutParams r14 = new FrameLayout.LayoutParams(-1, -1);
        if (r7 == null) goto L53;
        if (r12 == null) goto L53;
        r12.addView(r7, r14);
        r7.setTag(520093762, Boolean.TRUE);
    L53:
        pvs(r7, true);
        pvs(this, true);
        pvs(r12);
        return;
    L34:
        if (r13.ig() == null) goto L49;
        if (r12 == null) goto L49;
        int r15 = this.vG.ig().kj();
        float r16 = this.vG.ig().Ju();
        if (r15 <= 0) goto L42;
        if (r16 <= 0.0f) goto L42;
        float r17 = r15 / r16;
    L44:
        r12.setRatio(r17);
    L42:
        if (r1 != 15) goto L46;
        r17 = 0.5625f;
        goto L44
    L46:
        if (r1 != 5) goto L48;
        r17 = 1.7777778f;
        goto L44
    L48:
        r17 = 1.0f;
        goto L44
    L12:
        if (this.vG.so() == false) goto L14;
        Pj.pvs(r6, 0);
        com.bytedance.sdk.openadsdk.qh.vG.pvs().pvs((int) Pj.pvs(mnm.pvs(), 11.0f, true), r6, this.vG);
        goto L14
    L57:
        return;
    L56:
        return;
    }

    static /* synthetic */ cR so(VastBannerBackupView r0) {
        return r0.vG;
    }

    static /* synthetic */ cR vG(VastBannerBackupView r0) {
        return r0.vG;
    }

    private pvs yiw() {
        pvs r0 = new pvs(null);
        r0.pvs = new FrameLayout(this.icD);
        ViewGroup.LayoutParams r1 = new ViewGroup.LayoutParams(-2, -2);
        r1.width = -1;
        r1.height = -1;
        r0.pvs.setLayoutParams(r1);
        r0.icD = new RatioFrameLayout(this.icD);
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(-2, -1);
        r2.gravity = 17;
        r0.icD.setLayoutParams(r2);
        r0.pvs.addView(r0.icD);
        int r3 = Pj.icD(this.icD, 20.0f);
        int r4 = Pj.icD(this.icD, 5.0f);
        r0.vG = new ShadowImageView(this.icD);
        FrameLayout.LayoutParams r5 = new FrameLayout.LayoutParams(r3, r3);
        r5.setMargins(r4, r4, r4, r4);
        r0.vG.setScaleType(ImageView.ScaleType.CENTER);
        r0.vG.setImageDrawable(so.pvs(this.icD, "tt_mute_wrapper"));
        r0.vG.setBackground(so.pvs(this.icD, "tt_mute_btn_bg"));
        r0.vG.setLayoutParams(r5);
        r0.pvs.addView(r0.vG);
        ShadowImageView r6 = new ShadowImageView(this.icD);
        r0.Jd = r6;
        r6.setId(520093697);
        FrameLayout.LayoutParams r7 = new FrameLayout.LayoutParams(r3, r3);
        r7.gravity = 8388613;
        int r8 = Pj.icD(this.icD, 7.0f);
        int r9 = Pj.icD(this.icD, 3.0f);
        r7.setMargins(r8, r8, r8, r8);
        r0.Jd.setScaleType(ImageView.ScaleType.FIT_CENTER);
        r0.Jd.setPadding(r9, r9, r9, r9);
        r0.Jd.setImageDrawable(uc.vG(this.icD, "tt_pangle_ad_close_drawable"));
        r0.Jd.setBackground(so.pvs(this.icD, "tt_mute_btn_bg"));
        r0.Jd.setLayoutParams(r7);
        r0.pvs.addView(r0.Jd);
        r0.NB = new PAGLogoView(this.icD);
        FrameLayout.LayoutParams r10 = new FrameLayout.LayoutParams(-2, -2);
        r10.gravity = 8388691;
        r10.setMargins(r4, r4, r4, r4);
        r0.NB.setLayoutParams(r10);
        r0.pvs.addView(r0.NB);
        r0.sUS = new PAGImageView(this.icD);
        int r11 = Pj.icD(this.icD, 11.0f);
        FrameLayout.LayoutParams r12 = new FrameLayout.LayoutParams(r11, r11);
        r12.gravity = 8388693;
        r12.rightMargin = r4;
        r12.bottomMargin = r4;
        r0.sUS.setVisibility(8);
        r0.sUS.setScaleType(ImageView.ScaleType.FIT_CENTER);
        r0.sUS.setLayoutParams(r12);
        r0.pvs.addView(r0.sUS);
        return r0;
    }

    static /* synthetic */ cR yiw(VastBannerBackupView r0) {
        return r0.vG;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG.InterfaceC0180vG
    public void e_() {
    }

    public long getVideoProgress() {
        return this.cR;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG.InterfaceC0180vG
    public void h_() {
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG.InterfaceC0180vG
    public void i_() {
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG.InterfaceC0180vG
    public void j_() {
        ShadowImageView r0 = this.mnm;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView
    public void pvs() {
        TTDislikeDialogAbstract r0 = this.NB;
        if (r0 == null) goto L6;
        r0.show();
        return;
    L6:
        com.bytedance.sdk.openadsdk.dislike.icD r1 = this.Jd;
        if (r1 == null) goto L10;
        r1.pvs();
        return;
    L10:
        TTDelegateActivity.pvs(this.vG, this.vA);
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG.Jd
    public void pvs(int r1, int r2) {
        ShadowImageView r3 = this.mnm;
        if (r3 == null) goto L6;
        r3.setVisibility(8);
        return;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG.InterfaceC0180vG
    public void pvs(long r1, long r3) {
        this.cR = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView
    protected void pvs(View r2, int r3, IP r4) {
        NativeExpressView r0 = this.Ju;
        if (r0 == null) goto L10;
        r0.pvs(r2, r3, r4);
        NativeVideoTsView r5 = this.bNS;
        if (r5 != null) goto L7;
        return;
    L7:
        if ((r5.getNativeVideoController() instanceof com.bytedance.sdk.openadsdk.core.video.nativevideo.vG) == false) goto L12;
        ((com.bytedance.sdk.openadsdk.core.video.nativevideo.vG) this.bNS.getNativeVideoController()).Pj();
        return;
    L12:
        return;
    }

    public void pvs(cR r2, NativeExpressView r3, com.com.bytedance.overseas.sdk.pvs.vG r4) {
        setBackgroundColor(-16777216);
        this.vG = r2;
        this.Ju = r3;
        this.IP = r4;
        this.sUS = "banner_ad";
        r3.addView(this, new ViewGroup.LayoutParams(-2, -2));
        NB();
    }

    public void setAdInteractionListener(PAGBannerAdWrapperListener r1) {
        this.zM = r1;
    }

    public void setClosedListenerKey(String r1) {
        this.vA = r1;
    }
}
