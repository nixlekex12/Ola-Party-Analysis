package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.gamelist.home.ui.widget.flipper.FixedViewFlipper;
import com.yy.hiyo.x2c.IViewGenerator;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Home_Item_Bbs_Tag implements IViewGenerator {
    public X2C_Home_Item_Bbs_Tag() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r10, ViewGroup r11) {
        Resources r12 = r10.getResources();
        YYRelativeLayout r0 = new YYRelativeLayout(r10);
        r0.setLayoutParams(new ViewGroup.LayoutParams((int) TypedValue.applyDimension(1, 150.0f, r12.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 160.0f, r12.getDisplayMetrics())));
        RecycleImageView r1 = new RecycleImageView(r10);
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 150.0f, r12.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 160.0f, r12.getDisplayMetrics()));
        r1.setId(R.id.cover);
        r1.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r1.setLayoutParams(r2);
        r0.addView(r1);
        YYLinearLayout r3 = new YYLinearLayout(r10);
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 144.0f, r12.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 60.0f, r12.getDisplayMetrics()));
        r3.setId(R.id.viewBg);
        r4.addRule(12, -1);
        r4.setMarginStart((int) TypedValue.applyDimension(1, 3.0f, r12.getDisplayMetrics()));
        r4.setMarginEnd((int) TypedValue.applyDimension(1, 3.0f, r12.getDisplayMetrics()));
        r4.bottomMargin = (int) r12.getDimension(R.dimen.dist_4dp);
        r3.setBackgroundResource(R.drawable.bg_000000_round_5);
        r3.setGravity(16);
        r3.setOrientation(1);
        r3.setLayoutParams(r4);
        r0.addView(r3);
        YYTextView r5 = new YYTextView(r10);
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(-1, -2);
        r5.setId(R.id.title);
        r6.setMarginStart((int) r12.getDimension(R.dimen.dist_8dp));
        r6.setMarginEnd((int) r12.getDimension(R.dimen.dist_8dp));
        r5.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.icon_tag, 0, 0, 0);
        r5.setCompoundDrawablePadding((int) r12.getDimension(R.dimen.dp_4));
        r5.setEllipsize(TextUtils.TruncateAt.END);
        r5.setGravity(8388627);
        r5.setMaxLines(2);
        r5.setTextAlignment(5);
        r5.setTextColor(r12.getColor(R.color.color_white));
        r5.setTextSize(0, (int) r12.getDimension(R.dimen.size_14sp));
        r5.setLayoutParams(r6);
        r3.addView(r5);
        View r7 = new FixedViewFlipper(r10);
        LinearLayout.LayoutParams r13 = new LinearLayout.LayoutParams(-2, -2);
        r7.setId(R.id.flipper);
        r13.setMarginStart((int) TypedValue.applyDimension(1, 25.0f, r12.getDisplayMetrics()));
        r13.topMargin = (int) TypedValue.applyDimension(1, 3.0f, r12.getDisplayMetrics());
        r7.setLayoutParams(r13);
        r3.addView(r7);
        return r0;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
