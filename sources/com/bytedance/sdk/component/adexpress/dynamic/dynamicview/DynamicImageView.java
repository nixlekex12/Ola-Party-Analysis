package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.NB.Wyp;
import com.bytedance.sdk.component.NB.bNS;
import com.bytedance.sdk.component.adexpress.Jd.yiw;
import com.bytedance.sdk.component.adexpress.dynamic.Jd.Mxy;
import com.bytedance.sdk.component.adexpress.dynamic.animation.view.AnimationImageView;
import com.bytedance.sdk.component.adexpress.dynamic.vG.so;
import com.bytedance.sdk.component.adexpress.widget.DynamicLottieView;
import com.bytedance.sdk.component.adexpress.widget.GifView;
import com.bytedance.sdk.component.adexpress.widget.TTRoundRectImageView;
import com.bytedance.sdk.component.utils.uc;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class DynamicImageView extends DynamicBaseWidgetImp {
    private String pvs;

    public DynamicImageView(Context r3, DynamicRootView r4, so r5) {
        super(r3, r4, r5);
        if (TextUtils.isEmpty(this.kj.Ye()) == true) goto L9;
        if (r5.zM() == false) goto L9;
        DynamicLottieView r6 = new DynamicLottieView(r3);
        r6.setAnimationsLoop(this.kj.Ayu());
        r6.setImageLottieTosPath(this.kj.Ye());
        r6.setLottieAppNameMaxLength(this.kj.tCd());
        r6.setLottieAdTitleMaxLength(this.kj.elv());
        r6.setLottieAdDescMaxLength(this.kj.tQ());
        r6.setData(r5.uc());
        View r7 = r6;
    L7:
        this.bNS = r7;
    L20:
        this.pvs = getImageKey();
        this.bNS.setTag(Integer.valueOf(getClickArea()));
        if ("arrowButton".equals(r5.Wyp().icD()) == true) goto L23;
    L30:
        addView(this.bNS, new FrameLayout.LayoutParams(this.yiw, this.so));
        return;
    L23:
        if (this.kj.icD() <= 0) goto L25;
    L28:
        int r8 = Math.min(this.yiw, this.so);
        this.yiw = r8;
        this.so = Math.min(r8, this.so);
        this.Mxy = (int) (this.Mxy + yiw.pvs(r3, (this.kj.icD() + (this.kj.pvs() / 2)) + 0.5f));
    L29:
        this.kj.pvs(this.yiw / 2);
        goto L30
    L25:
        if (this.kj.pvs() > 0) goto L28;
        int r9 = Math.max(this.yiw, this.so);
        this.yiw = r9;
        this.so = Math.max(r9, this.so);
    L9:
        if (this.kj.bNS() <= 0.0f) goto L12;
        TTRoundRectImageView r10 = new TTRoundRectImageView(r3);
        this.bNS = r10;
        r10.setXRound((int) yiw.pvs(r3, this.kj.bNS()));
        ((TTRoundRectImageView) this.bNS).setYRound((int) yiw.pvs(r3, this.kj.bNS()));
        goto L20
    L12:
        if (so() == true) goto L17;
        if ("arrowButton".equals(r5.Wyp().icD()) == false) goto L17;
        AnimationImageView r11 = new AnimationImageView(r3);
        r11.setBrickNativeValue(this.kj);
        r7 = r11;
    L17:
        if (com.bytedance.sdk.component.adexpress.Jd.so.icD(this.kj.qh()) == false) goto L19;
        r7 = new GifView(r3);
        goto L7
    L19:
        r7 = new ImageView(r3);
        goto L7
    }

    private String getImageKey() {
        Map<String, String> r0 = this.IP.getRenderRequest().qh();
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.size() > 0) goto L8;
        return null;
    L8:
        return r0.get(this.kj.qh());
    }

    private void pvs(Wyp r2) {
        r2.vG(3).pvs(new AnonymousClass3(this));
    }

    private boolean pvs() {
        String r0 = this.kj.kj();
        if (this.kj.uc() == false) goto L6;
        return true;
    L6:
        if (TextUtils.isEmpty(r0) == false) goto L14;
        return false;
    L14:
        JSONObject r1 = new JSONObject(r0);     // Catch: JSONException -> L13
        if (Math.abs((this.yiw / (this.so * 1.0f)) - (r1.optInt("width") / (r1.optInt("height") * 1.0f))) > 0.01f) goto L12;
        return false;
    L12:
        return true;
    L13:
        return false;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Jd
    public boolean Mxy() {
        super.Mxy();
        if (TextUtils.isEmpty(this.kj.Ye()) == true) goto L8;
        ImageView r0 = (ImageView) this.bNS;
        ImageView.ScaleType r2 = ImageView.ScaleType.CENTER_CROP;
    L5:
        r0.setScaleType(r2);
        return true;
    L8:
        if ("arrowButton".equals(this.Ju.Wyp().icD()) == false) goto L13;
        ((ImageView) this.bNS).setImageResource(uc.Jd(this.qh, "tt_white_righterbackicon_titlebar"));
        if (((ImageView) this.bNS).getDrawable() == null) goto L12;
        ((ImageView) this.bNS).getDrawable().setAutoMirrored(true);
    L12:
        this.bNS.setPadding(0, 0, 0, 0);
        r0 = (ImageView) this.bNS;
        r2 = ImageView.ScaleType.FIT_XY;
        goto L5
    L13:
        this.bNS.setBackgroundColor(this.kj.Gp());
        String r1 = this.Ju.Wyp().vG();
        if ("user".equals(r1) == false) goto L16;
        ((ImageView) this.bNS).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        ((ImageView) this.bNS).setColorFilter(this.kj.yiw());
        ((ImageView) this.bNS).setImageDrawable(uc.vG(getContext(), "tt_user"));
        ImageView r3 = (ImageView) this.bNS;
        int r4 = this.yiw;
        r3.setPadding(r4 / 10, this.so / 5, r4 / 10, 0);
    L22:
        bNS r5 = com.bytedance.sdk.component.adexpress.pvs.pvs.pvs.pvs().NB();
        String r6 = this.kj.qh();
        if (TextUtils.isEmpty(r6) == false) goto L25;
    L34:
        Wyp r7 = r5.pvs(r6).pvs(this.pvs);
        String r8 = this.IP.getRenderRequest().IP();
        if (TextUtils.isEmpty(r8) == true) goto L38;
        r7.icD(r8);
    L38:
        if (pvs() == false) goto L41;
        ((ImageView) this.bNS).setScaleType(ImageView.ScaleType.FIT_CENTER);
        r7.pvs(Bitmap.Config.ARGB_4444).vG(2).pvs(new AnonymousClass2(this)).pvs(new AnonymousClass1(this));
    L45:
        if ((this.bNS instanceof ImageView) == false) goto L50;
        if ("cover".equals(getImageObjectFit()) == false) goto L50;
        ((ImageView) this.bNS).setScaleType(ImageView.ScaleType.CENTER_CROP);
    L50:
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == true) goto L52;
        pvs(r7);
    L52:
        return true;
    L41:
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L43;
        r7.pvs((ImageView) this.bNS);
    L43:
        ((ImageView) this.bNS).setScaleType(ImageView.ScaleType.FIT_XY);
        goto L45
    L25:
        if (r6.startsWith("http:") == true) goto L34;
        if (r6.startsWith("https:") == true) goto L34;
        String r9 = null;
        DynamicRootView r10 = this.IP;
        if (r10 != null) goto L31;
    L33:
        r6 = Mxy.icD(r6, r9);
        goto L34
    L31:
        if (r10.getRenderRequest() == null) goto L33;
        r9 = this.IP.getRenderRequest().ZhG();
        goto L33
    L16:
        if (r1 == null) goto L22;
        if (r1.startsWith("@") == false) goto L22;
        int r11 = Integer.parseInt(r1.substring(1));     // Catch: Exception -> L21
        ((ImageView) this.bNS).setImageResource(r11);     // Catch: Exception -> L21
        goto L22
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable r0 = ((ImageView) this.bNS).getDrawable();
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        return;
    L5:
        if ((r0 instanceof AnimatedImageDrawable) == false) goto L9;
        a.a((AnimatedImageDrawable) r0);
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable r0 = ((ImageView) this.bNS).getDrawable();
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        return;
    L5:
        if ((r0 instanceof AnimatedImageDrawable) == false) goto L9;
        b.a((AnimatedImageDrawable) r0);
        return;
    }
}
