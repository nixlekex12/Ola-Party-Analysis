package com.bytedance.sdk.openadsdk.component.reward.pvs;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.component.reward.view.PAGLoadingBaseLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.PAGPAGLoadingFourLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.PAGPAGLoadingOneLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.PAGPAGLoadingThreeLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.PAGPAGLoadingTwoLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.rCZ;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.core.widget.TwoSemicirclesView;
import com.bytedance.sdk.openadsdk.utils.Pj;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Ju {
    private final int IP;
    TextView Jd;
    private final String Ju;
    private LinearLayout Mxy;
    private final cR NB;
    private TwoSemicirclesView Wyp;
    private AnimatorSet bNS;
    TextView icD;
    private PAGLogoView kj;
    private AnimatorSet mnm;
    TTRoundRectImageView pvs;
    private TwoSemicirclesView qh;
    private final Context sUS;
    private PAGLoadingBaseLayout so;
    PAGProgressBar vG;
    private int yiw;

    private static class pvs implements com.bytedance.sdk.component.NB.mnm<Bitmap> {
        private final WeakReference<ImageView> pvs;

        public pvs(ImageView r2) {
            this.pvs = new WeakReference(r2);
        }

        @Override // com.bytedance.sdk.component.NB.mnm
        public void pvs(int r1, String r2, @Nullable Throwable r3) {
            ImageView r4 = this.pvs.get();
            if (r4 != null) goto L5;
            return;
        L5:
            r4.setVisibility(8);
        }

        @Override // com.bytedance.sdk.component.NB.mnm
        public void pvs(com.bytedance.sdk.component.NB.qh<Bitmap> r4) {
            ImageView r0 = this.pvs.get();
            if (r0 != null) goto L6;
            return;
        L6:
            if (r4 != null) goto L15;
        L11:
            r0.setVisibility(8);     // Catch: Throwable -> L13
            return;
        L15:
        L13:
            r0.setVisibility(8);
            return;
        L8:
            if (r4.icD() == null) goto L11;
            r0.setImageBitmap(r4.icD());     // Catch: Throwable -> L13
        }
    }

    public Ju(com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r2) {
        this.sUS = r2.jhZ;
        this.NB = r2.icD;
        this.Ju = r2.NB;
        this.IP = r2.cnN;
    }

    private void IP() {
        ValueAnimator r1 = ValueAnimator.ofInt(new int[]{1, 80});
        r1.setDuration(2000);
        r1.addUpdateListener(new AnonymousClass5(this));
        ValueAnimator r0 = ValueAnimator.ofInt(new int[]{81, 99});
        r0.setDuration(3000);
        r0.addUpdateListener(new AnonymousClass6(this));
        AnimatorSet r2 = new AnimatorSet();
        this.mnm = r2;
        r2.play(r1).before(r0);
        this.mnm.start();
    }

    private void Ju() {
        if (this.NB.ea() != null) goto L5;
    L8:
        this.pvs.setVisibility(8);
        return;
    L5:
        if (TextUtils.isEmpty(this.NB.ea().pvs()) == true) goto L8;
        com.bytedance.sdk.component.NB.Wyp r0 = com.bytedance.sdk.openadsdk.sUS.Jd.pvs(this.NB.ea());     // Catch: Throwable -> L10
        cR r2 = this.NB;     // Catch: Throwable -> L10
        r0.pvs(new com.bytedance.sdk.openadsdk.sUS.icD(r2, r2.ea().pvs(), new pvs(this.pvs)));     // Catch: Throwable -> L10
    }

    private void Mxy() {
        IP();
    }

    private void NB() {
        PAGPAGLoadingOneLayout r0 = new PAGPAGLoadingOneLayout(this.sUS);
        this.so = r0;
        this.pvs = r0.getLoadingIcon();
        this.icD = this.so.getLoadingAppName();
        this.vG = this.so.getLoadingProgressBar();
        this.Jd = this.so.getLoadingProgressNumber();
        this.kj = this.so.getLoadingLogo();
        if (this.IP != 1) goto L10;
        if (this.NB.Ca() == null) goto L10;
        if (TextUtils.isEmpty(this.NB.Ca().icD()) == true) goto L10;
        TextView r1 = this.icD;
        String r2 = this.NB.Ca().icD();
    L12:
        r1.setText(r2);
    L14:
        Ju();
        this.kj.setOnClickListener(new AnonymousClass1(this));
        return;
    L10:
        if (TextUtils.isEmpty(this.NB.qd()) == true) goto L13;
        r1 = this.icD;
        r2 = this.NB.qd();
        goto L12
    L13:
        this.icD.setVisibility(8);
        goto L14
    }

    private void Wyp() {
        Context r0 = this.sUS;
        Animation r1 = AnimationUtils.loadAnimation(r0, uc.Wyp(r0, "tt_loading_two_icon_scale"));
        this.pvs.setAnimation(r1);
        IP();
    }

    static /* synthetic */ cR icD(Ju r0) {
        return r0.NB;
    }

    private void kj() {
        this.bNS = new AnimatorSet();
        ObjectAnimator r0 = ObjectAnimator.ofFloat(this.Wyp, "rotation", new float[]{0.0f, 360.0f}).setDuration(1500);
        r0.setInterpolator(new LinearInterpolator());
        r0.setRepeatCount(-1);
        ObjectAnimator r3 = ObjectAnimator.ofFloat(this.qh, "rotation", new float[]{0.0f, 360.0f}).setDuration(2500);
        r3.setRepeatCount(-1);
        this.bNS.playTogether(new Animator[]{r0, r3});
        this.bNS.start();
        IP();
    }

    static /* synthetic */ Context pvs(Ju r0) {
        return r0.sUS;
    }

    private void qh() {
        this.bNS = new AnimatorSet();
        LinearLayout r0 = this.Mxy;
        if (r0 == null) goto L12;
        ObjectAnimator r1 = ObjectAnimator.ofFloat(r0.getChildAt(0), "translationY", new float[]{-9.0f, 9.0f}).setDuration(300);
        r1.setRepeatMode(2);
        r1.setRepeatCount(-1);
        AnimatorSet.Builder r2 = this.bNS.play(r1);
        int r8 = 1;
    L6:
        if (r8 >= this.Mxy.getChildCount()) goto L11;
        float r9 = -9.0f;
        if ((r8 % 2) != 0) goto L10;
        r9 = 9.0f;
    L10:
        ObjectAnimator r10 = ObjectAnimator.ofFloat(this.Mxy.getChildAt(r8), "translationY", new float[]{-r9, r9}).setDuration(300);
        r10.setRepeatMode(2);
        r10.setRepeatCount(-1);
        r2 = r2.with(r10);
        r8 = r8 + 1;
        goto L6
    L11:
        this.bNS.start();
    L12:
        IP();
    }

    private void sUS() {
        PAGPAGLoadingTwoLayout r0 = new PAGPAGLoadingTwoLayout(this.sUS);
        this.so = r0;
        this.pvs = r0.getLoadingIcon();
        this.Jd = this.so.getLoadingProgressNumber();
        this.kj = this.so.getLoadingLogo();
        Ju();
        this.kj.setOnClickListener(new AnonymousClass2(this));
    }

    private void so() {
        PAGPAGLoadingFourLayout r0 = new PAGPAGLoadingFourLayout(this.sUS);
        this.so = r0;
        this.Wyp = r0.getInnerCircle();
        this.qh = this.so.getOuterCircle();
        this.Wyp.setRadius(Pj.icD(this.sUS, 80.0f));
        Paint r1 = this.Wyp.getPaintTwo();
        r1.setColor(Color.parseColor("#C4C4C4"));
        this.Wyp.setPaintTwo(r1);
        this.qh.setRadius(Pj.icD(this.sUS, 95.0f));
        Paint r2 = this.qh.getPaintTwo();
        r2.setStrokeWidth(6.0f);
        r2.setColor(Color.parseColor("#118BFF"));
        this.qh.setPaintTwo(r2);
        this.Jd = this.so.getLoadingProgressNumber();
        PAGLogoView r3 = this.so.getLoadingLogo();
        this.kj = r3;
        r3.setOnClickListener(new AnonymousClass4(this));
    }

    static /* synthetic */ String vG(Ju r0) {
        return r0.Ju;
    }

    private void yiw() {
        PAGPAGLoadingThreeLayout r0 = new PAGPAGLoadingThreeLayout(this.sUS);
        this.so = r0;
        this.Mxy = r0.getWaveContainer();
        this.Jd = this.so.getLoadingProgressNumber();
        PAGLogoView r1 = this.so.getLoadingLogo();
        this.kj = r1;
        r1.setOnClickListener(new AnonymousClass3(this));
    }

    public View Jd() {
        return this.so;
    }

    public void icD() {
        int r0 = this.yiw;     // Catch: Throwable -> L19
        if (r0 != 1) goto L5;
        Mxy();     // Catch: Throwable -> L19
        return;
    L5:
        if (r0 != 2) goto L7;
        Wyp();     // Catch: Throwable -> L19
        return;
    L7:
        if (r0 != 3) goto L9;
        qh();     // Catch: Throwable -> L19
        return;
    L9:
        if (r0 != 4) goto L21;
        kj();     // Catch: Throwable -> L19
        return;
    L21:
        return;
    }

    public void pvs() {
        if (cR.NB(this.NB) == true) goto L5;
        return;
    L5:
        if (rCZ.qh(this.NB) == true) goto L32;
        this.yiw = new JSONObject(this.NB.gSd().Wyp()).optInt("loading_page_type", 0);     // Catch: JSONException -> L25 Throwable -> L26
    L8:
        int r0 = this.yiw;     // Catch: Throwable -> L26
        if (r0 != 1) goto L11;
        NB();     // Catch: Throwable -> L26
        return;
    L11:
        if (r0 != 2) goto L13;
        sUS();     // Catch: Throwable -> L26
        return;
    L13:
        if (r0 != 3) goto L15;
        yiw();     // Catch: Throwable -> L26
        return;
    L15:
        if (r0 != 4) goto L30;
        so();     // Catch: Throwable -> L26
        return;
    L30:
        return;
    L32:
        return;
    }

    public void vG() {
        AnimatorSet r0 = this.bNS;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        AnimatorSet r1 = this.mnm;
        if (r1 == null) goto L9;
        r1.cancel();
        return;
    }
}
