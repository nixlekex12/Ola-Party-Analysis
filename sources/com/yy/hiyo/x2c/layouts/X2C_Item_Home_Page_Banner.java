package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.x2c.IViewGenerator;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Item_Home_Page_Banner implements IViewGenerator {
    public X2C_Item_Home_Page_Banner() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r6, ViewGroup r7) {
        r6.getResources();
        YYConstraintLayout r8 = new YYConstraintLayout(r6);
        r8.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        RecycleImageView r0 = new RecycleImageView(r6);
        ConstraintLayout.LayoutParams r1 = new ConstraintLayout.LayoutParams(0, 0);
        r0.setId(R.id.imageView);
        r0.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r1.k = 0;
        r1.s = 0;
        r1.q = 0;
        r1.h = 0;
        r1.c();
        r0.setLayoutParams(r1);
        r8.addView(r0);
        View r2 = new YYPlaceHolderView(r6);
        ConstraintLayout.LayoutParams r3 = new ConstraintLayout.LayoutParams(-2, -2);
        r2.setId(R.id.flagIconHolder);
        r3.q = 0;
        r3.h = 0;
        r3.c();
        r2.setLayoutParams(r3);
        r8.addView(r2);
        View r4 = new YYPlaceHolderView(r6);
        ConstraintLayout.LayoutParams r9 = new ConstraintLayout.LayoutParams(0, 0);
        r4.setId(R.id.downloadHolder);
        r9.h = R.id.imageView;
        r9.k = R.id.imageView;
        r9.q = R.id.imageView;
        r9.s = R.id.imageView;
        r9.c();
        r4.setLayoutParams(r9);
        r8.addView(r4);
        return r8;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
