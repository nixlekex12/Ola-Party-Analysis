package com.yy.hiyo.gamelist.home.adapter.item.minirank.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.huawei.hms.android.HwBuildEx;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;

/* JADX INFO: loaded from: classes8.dex */
public class FloatRatingBar extends LinearLayout {
    private int a;
    private int b;
    private int c;
    private int d;
    private int f;
    private float g;

    public FloatRatingBar(Context r2, AttributeSet r3) {
        super(r2, r3);
        TypedArray r4 = r2.obtainStyledAttributes(r3, new int[]{R.attr.FloatRatingBarStarBackgroundDrawable, R.attr.FloatRatingBarStarDistance, R.attr.FloatRatingBarStarForegroundDrawable, R.attr.FloatRatingBarStarHeight, R.attr.FloatRatingBarStarRate, R.attr.FloatRatingBarStarWidth});
        this.a = (int) r4.getDimension(5, 50.0f);
        this.b = (int) r4.getDimension(3, 50.0f);
        this.d = r4.getResourceId(2, 0);
        this.f = r4.getResourceId(0, 0);
        this.c = (int) r4.getDimension(1, 10.0f);
        this.g = r4.getFloat(4, 0.0f);
        r4.recycle();
        a();
        setRate(this.g);
    }

    private void a() {
        setOrientation(0);
        int r1 = 0;
    L4:
        if (r1 >= 5) goto L9;
        YYRelativeLayout r2 = new YYRelativeLayout(getContext());
        YYImageView r3 = new YYImageView(getContext());
        r3.setImageResource(this.f);
        r2.addView(r3, new RelativeLayout.LayoutParams(-1, -1));
        YYImageView r4 = new YYImageView(getContext());
        r4.setImageResource(this.d);
        r2.addView(r4, new RelativeLayout.LayoutParams(-1, -1));
        LinearLayout.LayoutParams r5 = new LinearLayout.LayoutParams(this.a, this.b);
        if (r1 == 0) goto L8;
        r5.leftMargin = this.c;
    L8:
        r4.getDrawable().setLevel(0);
        addView(r2, r5);
        r1 = r1 + 1;
        goto L4
    }

    public void setRate(float r4) {
        if (r4 >= 0.0f) goto L5;
        return;
    L5:
        if (r4 > 5.0f) goto L23;
        int r0 = 0;
    L9:
        if (r0 >= 5) goto L24;
        Drawable r1 = ((ImageView) ((RelativeLayout) getChildAt(r0)).getChildAt(1)).getDrawable();
        if (r1 == null) goto L16;
        if (r4 <= (r0 + 1)) goto L15;
        r1.setLevel(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        goto L16
    L15:
        r1.setLevel((int) ((r4 - r0) * 10000.0f));
        return;
    L16:
        r0 = r0 + 1;
        goto L9
    L24:
        return;
    }
}
