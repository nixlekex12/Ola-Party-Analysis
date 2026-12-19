package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.x2c.IViewGenerator;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Item_Favorite_New implements IViewGenerator {
    public X2C_Item_Favorite_New() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r10, ViewGroup r11) {
        Resources r12 = r10.getResources();
        YYConstraintLayout r0 = new YYConstraintLayout(r10);
        r0.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        RoundImageView r1 = new RoundImageView(r10);
        ConstraintLayout.LayoutParams r3 = new ConstraintLayout.LayoutParams((int) TypedValue.applyDimension(1, 70.0f, r12.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 46.0f, r12.getDisplayMetrics()));
        r1.setId(R.id.icon_card_bg);
        r1.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r1.setBorderRadius((int) r12.getDimension(R.dimen.home_game_card_radius));
        r3.q = 0;
        r3.s = 0;
        r3.h = 0;
        r3.c();
        r1.setLayoutParams(r3);
        r0.addView(r1);
        YYTextView r2 = new YYTextView(r10);
        ConstraintLayout.LayoutParams r4 = new ConstraintLayout.LayoutParams(0, -2);
        r2.setId(R.id.tv_name);
        r2.setEllipsize(TextUtils.TruncateAt.END);
        r2.setGravity(17);
        r2.setMaxLines(1);
        r2.setTextColor(Color.parseColor("#FF999999"));
        r2.setTextSize(2, 10.0f);
        ((ViewGroup.MarginLayoutParams) r4).topMargin = (int) TypedValue.applyDimension(1, 3.0f, r12.getDisplayMetrics());
        r4.q = R.id.icon_card_bg;
        r4.s = R.id.icon_card_bg;
        r4.i = R.id.icon_card_bg;
        r4.c();
        r2.setLayoutParams(r4);
        r0.addView(r2);
        r2.setPaddingRelative((int) TypedValue.applyDimension(1, 2.0f, r12.getDisplayMetrics()), 0, (int) TypedValue.applyDimension(1, 2.0f, r12.getDisplayMetrics()), 0);
        View r13 = new YYPlaceHolderView(r10);
        ConstraintLayout.LayoutParams r5 = new ConstraintLayout.LayoutParams(-2, -2);
        r13.setId(R.id.flagIconHolder);
        r5.h = R.id.icon_card_bg;
        r5.q = R.id.icon_card_bg;
        r5.c();
        r13.setLayoutParams(r5);
        r0.addView(r13);
        View r14 = new YYPlaceHolderView(r10);
        ConstraintLayout.LayoutParams r15 = new ConstraintLayout.LayoutParams(0, 0);
        r14.setId(R.id.game_download_view_holder);
        r15.h = R.id.icon_card_bg;
        r15.q = R.id.icon_card_bg;
        r15.s = R.id.icon_card_bg;
        r15.k = R.id.icon_card_bg;
        r15.c();
        r14.setLayoutParams(r15);
        r0.addView(r14);
        return r0;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
