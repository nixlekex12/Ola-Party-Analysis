package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressBackupView;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.ny;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.ae;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class icD {
    private com.bytedance.sdk.component.adexpress.icD.bNS Jd;
    private NativeExpressView NB;
    private final Context icD;
    cR pvs;
    private int sUS;
    private ScheduledFuture<?> so;
    private pvs vG;
    private int yiw;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.nativeexpress.icD$icD, reason: collision with other inner class name */
    private static class RunnableC0241icD implements Runnable {
        vG pvs;

        public RunnableC0241icD(vG r1) {
            this.pvs = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            vG r0 = this.pvs;
            if (r0 == null) goto L6;
            r0.pvs(107, 107);
            return;
        }
    }

    public static class pvs implements com.bytedance.sdk.component.adexpress.icD.Jd<View>, DspHtmlWebView.icD {
        private com.bytedance.sdk.component.adexpress.icD.yiw IP;
        private TTDislikeDialogAbstract Jd;
        private DspHtmlWebView Ju;
        private FrameLayout Mxy;
        private String NB;
        private cR Wyp;
        private PAGExpressAdWrapperListener bNS;
        WeakReference<View> icD;
        private String kj;
        AtomicBoolean pvs;
        private final int qh;
        private final Context sUS;
        private final int so;
        private com.bytedance.sdk.openadsdk.dislike.icD vG;
        private final int yiw;

        public pvs(Context r3, cR r4, int r5, int r6, String r7) {
            this.pvs = new AtomicBoolean(false);
            this.kj = r7;
            if (r4 != null) goto L5;
        L7:
            this.sUS = r3;
            this.yiw = r5;
            this.so = r6;
            this.Wyp = r4;
            this.qh = Pj.icD(r3, 3.0f);
            yiw();
            return;
        L5:
            if (r4.OBt() == false) goto L7;
            this.kj = "fullscreen_interstitial_ad";
            goto L7
        }

        static /* synthetic */ String Jd(pvs r0) {
            return r0.kj;
        }

        private ImageView Mxy() {
            PAGImageView r0 = new PAGImageView(this.sUS);
            r0.setImageDrawable(this.sUS.getResources().getDrawable(uc.Jd(this.sUS, "tt_dislike_icon2")));
            int r1 = Pj.icD(this.sUS, 15.0f);
            FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(r1, r1);
            r2.gravity = 8388613;
            int r3 = this.qh;
            r2.rightMargin = r3;
            r2.topMargin = r3;
            r0.setLayoutParams(r2);
            r0.setOnClickListener(new AnonymousClass2(this));
            return r0;
        }

        @SuppressLint({"ClickableViewAccessibility"})
        private DspHtmlWebView Wyp() {
            DspHtmlWebView r0 = com.bytedance.sdk.openadsdk.core.nativeexpress.vG.pvs().icD();
            this.Ju = r0;
            if (r0 != null) goto L5;
            this.Ju = new DspHtmlWebView(this.sUS);
        L5:
            com.bytedance.sdk.openadsdk.core.nativeexpress.vG.pvs().vG(this.Ju);
            this.Ju.pvs(this.Wyp, this, this.kj);
            this.Ju.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return this.Ju;
        }

        static /* synthetic */ Context icD(pvs r0) {
            return r0.sUS;
        }

        static /* synthetic */ DspHtmlWebView pvs(pvs r0) {
            return r0.Ju;
        }

        private View so() {
            PAGLogoView r0 = new PAGLogoView(this.sUS);
            FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams(-2, -2);
            cR r2 = this.Wyp;
            if (r2 != null) goto L5;
        L7:
            int r3 = this.qh;
            r1.topMargin = r3;
            r1.leftMargin = r3;
        L8:
            r0.setLayoutParams(r1);
            r0.setOnClickListener(new AnonymousClass1(this));
            return r0;
        L5:
            if (r2.OBt() == false) goto L7;
            r1.leftMargin = Pj.icD(this.sUS, 20.0f);
            r1.bottomMargin = Pj.icD(this.sUS, 20.0f);
            r1.gravity = 8388691;
            goto L8
        }

        static /* synthetic */ cR vG(pvs r0) {
            return r0.Wyp;
        }

        private void yiw() {
            FrameLayout r0 = new FrameLayout(this.sUS);
            this.Mxy = r0;
            FrameLayout.LayoutParams r1 = (FrameLayout.LayoutParams) r0.getLayoutParams();
            if (r1 != null) goto L5;
            r1 = new FrameLayout.LayoutParams(this.yiw, this.so);
        L5:
            r1.width = this.yiw;
            r1.height = this.so;
            r1.gravity = 17;
            this.Mxy.setLayoutParams(r1);
            DspHtmlWebView r2 = Wyp();
            this.Mxy.addView(r2);
            View r3 = so();
            this.Mxy.addView(r3);
            cR r4 = this.Wyp;
            if (r4 != null) goto L8;
        L10:
            View r5 = Mxy();
            this.Mxy.addView(r5);
            this.icD = new WeakReference(r5);
            FriendlyObstructionPurpose r6 = FriendlyObstructionPurpose.CLOSE_AD;
        L11:
            r2.pvs(r5, r6);
            r2.pvs(r3, FriendlyObstructionPurpose.OTHER);
            return;
        L8:
            if (r4.OBt() == false) goto L10;
            r2.setBackgroundColor(-16777216);
            this.icD = new WeakReference(((Activity) this.sUS).findViewById(520093713));
            r5 = ((Activity) this.sUS).findViewById(com.bytedance.sdk.openadsdk.utils.kj.pQ);
            r6 = FriendlyObstructionPurpose.OTHER;
            goto L11
        }

        public void Jd() {
            this.Mxy = null;
            this.vG = null;
            this.Jd = null;
            this.IP = null;
            this.Wyp = null;
            DspHtmlWebView r0 = this.Ju;
            if (r0 == null) goto L5;
            r0.kj();
            com.bytedance.sdk.openadsdk.core.nativeexpress.vG.pvs().pvs(this.Ju);
        L5:
            this.pvs.set(true);
        }

        @Override // com.bytedance.sdk.component.adexpress.icD.Jd
        public View NB() {
            return this.Mxy;
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView.icD
        @SuppressLint({"ClickableViewAccessibility"})
        public void f_() {
            if (this.IP == null) goto L6;
            com.bytedance.sdk.component.adexpress.icD.IP r0 = new com.bytedance.sdk.component.adexpress.icD.IP();
            r0.pvs(true);
            r0.pvs(Pj.vG(this.sUS, this.yiw));
            r0.icD(Pj.vG(this.sUS, this.so));
            this.IP.pvs(this.Mxy, r0);
            return;
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView.icD
        public View icD() {
            FrameLayout r0 = this.Mxy;
            if (r0 != null) goto L7;
            return null;
        L7:
            return (View) r0.getParent();
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView.icD
        public View pvs() {
            WeakReference<View> r0 = this.icD;
            if (r0 != null) goto L5;
            return null;
        L5:
            return r0.get();
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView.icD
        public void pvs(int r2, int r3) {
            com.bytedance.sdk.component.adexpress.icD.yiw r4 = this.IP;
            if (r4 == null) goto L6;
            r4.pvs(r2, "render fail");
            return;
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.DspHtmlWebView.icD
        public void pvs(View r1, int r2) {
            PAGExpressAdWrapperListener r3 = this.bNS;
            if (r3 == null) goto L6;
            r3.onAdClicked();
            return;
        }

        @Override // com.bytedance.sdk.component.adexpress.icD.Jd
        public void pvs(com.bytedance.sdk.component.adexpress.icD.yiw r3) {
            if (this.pvs.get() == false) goto L6;
            return;
        L6:
            if (this.sUS == null) goto L16;
            cR r0 = this.Wyp;
            if (r0 == null) goto L16;
            this.IP = r3;
            if (TextUtils.isEmpty(r0.Tdd()) == false) goto L14;
            r3.pvs(106, "dsp data is null");
            return;
        L14:
            this.Ju.mnm();
            return;
        L16:
            r3.pvs(106, "material null");
        }

        public void pvs(TTDislikeDialogAbstract r3) {
            if (r3 == null) goto L6;
            cR r0 = this.Wyp;
            if (r0 == null) goto L6;
            r3.setMaterialMeta(r0.HWd(), this.Wyp.Ayu());
        L6:
            this.Jd = r3;
        }

        public void pvs(PAGExpressAdWrapperListener r1) {
            this.bNS = r1;
        }

        public void pvs(ny r2) {
            if ((r2 instanceof com.bytedance.sdk.openadsdk.dislike.icD) == false) goto L6;
            this.vG = (com.bytedance.sdk.openadsdk.dislike.icD) r2;
            return;
        }

        public void pvs(String r1) {
            this.NB = r1;
        }

        public void sUS() {
            TTDislikeDialogAbstract r0 = this.Jd;
            if (r0 == null) goto L6;
            r0.show();
            return;
        L6:
            com.bytedance.sdk.openadsdk.dislike.icD r1 = this.vG;
            if (r1 == null) goto L10;
            r1.pvs();
            return;
        L10:
            TTDelegateActivity.pvs(this.Wyp, this.NB);
        }

        @Override // com.bytedance.sdk.component.adexpress.icD.Jd
        public int vG() {
            return 5;
        }
    }

    interface vG {
        void icD(String r1);

        void pvs();

        void pvs(int r1, int r2);

        void pvs(String r1);
    }

    public icD(Context r7, NativeExpressView r8, cR r9, String r10) {
        this.pvs = r9;
        this.icD = r7;
        this.NB = r8;
        pvs(r8);
        this.vG = new pvs(r7, r9, this.sUS, this.yiw, r10);
    }

    static /* synthetic */ void Jd(icD r0) {
        r0.vG();
    }

    static /* synthetic */ com.bytedance.sdk.component.adexpress.icD.bNS icD(icD r0) {
        return r0.Jd;
    }

    static /* synthetic */ NativeExpressView pvs(icD r0) {
        return r0.NB;
    }

    private void pvs(NativeExpressView r3) {
        cR r0 = this.pvs;
        if (r0 != null) goto L5;
    L8:
        Ju r1 = BannerExpressBackupView.pvs(r3.getExpectExpressWidth(), r3.getExpectExpressHeight());
        if (r3.getExpectExpressWidth() > 0) goto L11;
    L13:
        int r4 = Pj.vG(this.icD);
        this.sUS = r4;
        int r5 = Float.valueOf(r4 / r1.icD).intValue();
    L14:
        this.yiw = r5;
        int r6 = this.sUS;
        if (r6 > 0) goto L17;
        return;
    L17:
        if (r6 <= Pj.vG(this.icD)) goto L21;
        float r7 = Pj.vG(this.icD) / this.sUS;
        this.sUS = Pj.vG(this.icD);
        this.yiw = Float.valueOf(this.yiw * r7).intValue();
        return;
    L21:
        return;
    L11:
        if (r3.getExpectExpressHeight() <= 0) goto L13;
        this.sUS = Pj.icD(this.icD, r3.getExpectExpressWidth());
        r5 = Pj.icD(this.icD, r3.getExpectExpressHeight());
        goto L14
    L5:
        if (r0.OBt() == false) goto L8;
        this.sUS = -1;
        this.yiw = -1;
    }

    static /* synthetic */ pvs vG(icD r0) {
        return r0.vG;
    }

    private void vG() {
        ScheduledFuture<?> r0 = this.so;     // Catch: Throwable -> L8
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isCancelled() == true) goto L12;
        this.so.cancel(false);     // Catch: Throwable -> L8
        this.so = null;     // Catch: Throwable -> L8
        return;
    L12:
        return;
    }

    public void icD() {
        pvs r0 = this.vG;
        if (r0 == null) goto L5;
        r0.Jd();
        this.vG = null;
    L5:
        vG();
        this.Jd = null;
        this.NB = null;
    }

    public void pvs() {
        cR r0 = this.pvs;
        if (r0 != null) goto L5;
    L7:
        pvs r1 = this.vG;
        if (r1 == null) goto L14;
        r1.pvs(new AnonymousClass1(this));
        View r2 = this.vG.NB();
        this.NB.removeView(r2);
        if (r2.getParent() == null) goto L12;
        ((ViewGroup) r2.getParent()).removeView(r2);
    L12:
        this.NB.addView(r2, new ViewGroup.LayoutParams(-1, -1));
        return;
    L14:
        com.bytedance.sdk.component.adexpress.icD.bNS r3 = this.Jd;
        if (r3 == null) goto L18;
        r3.a_(106);
        return;
    L18:
        return;
    L5:
        if (r0.OBt() == false) goto L7;
        this.so = ae.pvs().schedule(new RunnableC0241icD(pvs.pvs(this.vG)), com.bytedance.sdk.openadsdk.core.mnm.Jd().Gp(), TimeUnit.MILLISECONDS);
        goto L7
    }

    public void pvs(com.bytedance.sdk.component.adexpress.icD.bNS r1) {
        this.Jd = r1;
    }

    public void pvs(TTDislikeDialogAbstract r2) {
        pvs r0 = this.vG;
        if (r0 == null) goto L6;
        r0.pvs(r2);
        return;
    }

    public void pvs(PAGExpressAdWrapperListener r2) {
        pvs r0 = this.vG;
        if (r0 == null) goto L6;
        r0.pvs(r2);
        return;
    }

    public void pvs(ny r2) {
        pvs r0 = this.vG;
        if (r0 == null) goto L6;
        r0.pvs(r2);
        return;
    }

    public void pvs(String r2) {
        pvs r0 = this.vG;
        if (r0 == null) goto L6;
        r0.pvs(r2);
        return;
    }
}
