package com.tradplus.ads.mgr.nativead;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tradplus.ads.base.adapter.nativead.TPNativeAdView;
import com.tradplus.ads.open.nativead.TPNativeAdRender;

/* JADX INFO: loaded from: classes4.dex */
public class TPNativeAdRenderImpl extends TPNativeAdRender {
    private ViewGroup i;
    private Context j;

    public TPNativeAdRenderImpl(Context r1, ViewGroup r2) {
        this.j = r1;
        this.i = r2;
    }

    @Override // com.tradplus.ads.open.nativead.TPNativeAdRender
    public ViewGroup createAdLayoutView() {
        ViewGroup r0 = this.i;
        if (r0 != null) goto L7;
        return null;
    L7:
        if (r0.getParent() == null) goto L9;
        ((ViewGroup) this.i.getParent()).removeView(this.i);
    L9:
        Resources r1 = this.j.getResources();
        String r2 = this.j.getPackageName();
        int r3 = r1.getIdentifier("tp_native_title", "id", r2);
        if (r3 <= 0) goto L12;
        setTitleView((TextView) this.i.findViewById(r3), true);
    L12:
        int r4 = r1.getIdentifier("tp_native_text", "id", r2);
        if (r4 <= 0) goto L15;
        setSubTitleView((TextView) this.i.findViewById(r4), true);
    L15:
        int r5 = r1.getIdentifier("tp_native_cta_btn", "id", r2);
        if (r5 <= 0) goto L18;
        setCallToActionView((TextView) this.i.findViewById(r5), true);
    L18:
        int r6 = r1.getIdentifier("tp_native_icon_image", "id", r2);
        if (r6 <= 0) goto L21;
        setIconView((ImageView) this.i.findViewById(r6), true);
    L21:
        int r7 = r1.getIdentifier("tp_mopub_native_main_image", "id", r2);
        if (r7 <= 0) goto L24;
        setImageView((ImageView) this.i.findViewById(r7), true);
    L24:
        int r8 = r1.getIdentifier("tp_ad_choices_container", "id", r2);
        if (r8 <= 0) goto L29;
        ViewGroup r9 = this.i;
        if (r9 == null) goto L29;
        setAdChoicesContainer((FrameLayout) r9.findViewById(r8), false);
    L29:
        int r10 = r1.getIdentifier("tp_native_ad_choice", "id", r2);
        if (r10 <= 0) goto L35;
        ViewGroup r11 = this.i;
        if (r11 == null) goto L35;
        setAdChoiceView((ImageView) r11.findViewById(r10), false);
    L35:
        return this.i;
    }

    @Override // com.tradplus.ads.open.nativead.TPNativeAdRender
    public ViewGroup renderAdView(TPNativeAdView r2) {
        this.j.getResources();
        this.j.getPackageName();
        return super.renderAdView(r2);
    }
}
