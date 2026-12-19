package com.tp.ads;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tp.adx.sdk.common.InnerImageLoader;
import com.tp.adx.sdk.util.ResourceUtils;

/* JADX INFO: loaded from: classes4.dex */
public class v extends FrameLayout {
    public v(Context r1) {
        super(r1);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int r2, int r3) {
        setMeasuredDimension(View.getDefaultSize(0, r2), View.getDefaultSize(0, r3));
        int r4 = getMeasuredHeight();
        int r5 = (r4 * 4) / 7;
        int r6 = View.MeasureSpec.makeMeasureSpec(r4, 1073741824);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(r5, 1073741824), r6);
    }

    public void setImageUrl(String r4) {
        ViewGroup.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -1);
        ImageView r1 = new ImageView(getContext());
        r1.setScaleType(ImageView.ScaleType.CENTER_CROP);
        InnerImageLoader.getInstance().loadImage(r1, r4);
        addView(r1, r0);
        View r5 = new ImageView(getContext());
        r5.setBackgroundResource(ResourceUtils.getDrawableByName(getContext(), "tp_img_cover"));
        addView(r5, r0);
    }
}
