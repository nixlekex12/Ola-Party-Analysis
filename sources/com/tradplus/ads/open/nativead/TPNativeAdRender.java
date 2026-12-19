package com.tradplus.ads.open.nativead;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tradplus.ads.base.adapter.nativead.TPNativeAdView;
import com.tradplus.ads.base.common.TPImageLoader;
import com.tradplus.ads.common.util.ResourceUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public abstract class TPNativeAdRender {
    private ImageView a;
    private ImageView b;
    private TextView c;
    private TextView d;
    private TextView e;
    private FrameLayout f;
    private ImageView g;
    private ArrayList<View> h;

    public TPNativeAdRender() {
        this.h = new ArrayList();
    }

    public abstract ViewGroup createAdLayoutView();

    public ImageView getAdChoiceView() {
        return this.g;
    }

    public FrameLayout getAdChoicesContainer() {
        return this.f;
    }

    public TextView getCallToActionView() {
        return this.e;
    }

    public ArrayList<View> getClickViews() {
        return this.h;
    }

    public ImageView getIconView() {
        return this.b;
    }

    public ImageView getImageView() {
        return this.a;
    }

    public TextView getSubTitleView() {
        return this.d;
    }

    public TextView getTitleView() {
        return this.c;
    }

    public ViewGroup renderAdView(TPNativeAdView r8) {
        ViewGroup r0 = createAdLayoutView();
        if (this.a == null) goto L21;
        if (r8.getMediaView() == null) goto L15;
        ViewGroup.LayoutParams r1 = this.a.getLayoutParams();
        ViewParent r2 = this.a.getParent();
        if (r2 == null) goto L21;
        ViewGroup r3 = (ViewGroup) r2;
        r3.removeView(this.a);
        if (r8.getMediaView().getParent() == null) goto L11;
        ((ViewGroup) r8.getMediaView().getParent()).removeView(r8.getMediaView());
    L11:
        r3.addView(r8.getMediaView(), r1);
        if (this.h.contains(this.a) == false) goto L21;
        this.h.remove(this.a);
        this.h.add(r8.getMediaView());
        goto L21
    L15:
        if (r8.getMainImage() == null) goto L18;
        this.a.setImageDrawable(r8.getMainImage());
        goto L21
    L18:
        if (r8.getMainImageUrl() == null) goto L21;
        TPImageLoader.getInstance().loadImage(this.a, r8.getMainImageUrl());
    L21:
        if (this.b == null) goto L36;
        if (r8.getIconView() == null) goto L30;
        ViewGroup.LayoutParams r4 = this.b.getLayoutParams();
        ViewParent r5 = this.b.getParent();
        if (r5 == null) goto L36;
        ViewGroup r6 = (ViewGroup) r5;
        int r7 = r6.indexOfChild(this.b);
        r6.removeView(this.b);
        r8.getIconView().setId(ResourceUtils.getViewIdByName(r6.getContext(), "tp_native_icon_image"));
        r6.addView(r8.getIconView(), r7, r4);
        if (this.h.contains(this.b) == false) goto L36;
        this.h.remove(this.b);
        this.h.add(r8.getIconView());
        goto L36
    L30:
        if (r8.getIconImage() == null) goto L33;
        this.b.setImageDrawable(r8.getIconImage());
        goto L36
    L33:
        if (r8.getIconImageUrl() == null) goto L36;
        TPImageLoader.getInstance().loadImage(this.b, r8.getIconImageUrl());
    L36:
        if (this.g == null) goto L44;
        if (r8.getAdChoiceImage() == null) goto L41;
        this.g.setImageDrawable(r8.getAdChoiceImage());
        goto L44
    L41:
        if (r8.getAdChoiceUrl() == null) goto L44;
        TPImageLoader.getInstance().loadImage(this.g, r8.getAdChoiceUrl());
    L44:
        if (this.c == null) goto L49;
        if (r8.getTitle() == null) goto L49;
        this.c.setText(r8.getTitle());
    L49:
        if (this.d == null) goto L54;
        if (r8.getSubTitle() == null) goto L54;
        this.d.setText(r8.getSubTitle());
    L54:
        if (this.e != null) goto L56;
    L58:
        return r0;
    L56:
        if (r8.getCallToAction() == null) goto L58;
        this.e.setText(r8.getCallToAction());
        goto L58
    }

    public void setAdChoiceView(ImageView r1, boolean r2) {
        this.g = r1;
        if (r2 == false) goto L7;
        if (r1 == null) goto L8;
        this.h.add(r1);
        return;
    L8:
        return;
    }

    public void setAdChoicesContainer(FrameLayout r1, boolean r2) {
        this.f = r1;
        if (r2 == false) goto L7;
        if (r1 == null) goto L8;
        this.h.add(r1);
        return;
    L8:
        return;
    }

    public void setCallToActionView(TextView r1, boolean r2) {
        this.e = r1;
        if (r2 == false) goto L7;
        if (r1 == null) goto L8;
        this.h.add(r1);
        return;
    L8:
        return;
    }

    public void setIconView(ImageView r1, boolean r2) {
        this.b = r1;
        if (r2 == false) goto L7;
        if (r1 == null) goto L8;
        this.h.add(r1);
        return;
    L8:
        return;
    }

    public void setImageView(ImageView r1, boolean r2) {
        this.a = r1;
        if (r2 == false) goto L7;
        if (r1 == null) goto L8;
        this.h.add(r1);
        return;
    L8:
        return;
    }

    public void setSubTitleView(TextView r1, boolean r2) {
        this.d = r1;
        if (r2 == false) goto L7;
        if (r1 == null) goto L8;
        this.h.add(r1);
        return;
    L8:
        return;
    }

    public void setTitleView(TextView r1, boolean r2) {
        this.c = r1;
        if (r2 == false) goto L7;
        if (r1 == null) goto L8;
        this.h.add(r1);
        return;
    L8:
        return;
    }
}
