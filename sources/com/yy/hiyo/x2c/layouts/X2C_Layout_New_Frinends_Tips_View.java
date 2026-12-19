package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.gamelist.home.ui.widget.rotate.NewFriendsTipsView;
import com.yy.hiyo.x2c.IViewGenerator;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Layout_New_Frinends_Tips_View implements IViewGenerator {
    public X2C_Layout_New_Frinends_Tips_View() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r11, ViewGroup r12) {
        Resources r0 = r11.getResources();
        NewFriendsTipsView r13 = (NewFriendsTipsView) r12;
        r13.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        YYLinearLayout r1 = new YYLinearLayout(r11);
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(-2, (int) TypedValue.applyDimension(1, 25.0f, r0.getDisplayMetrics()));
        r2.gravity = 17;
        r1.setBackgroundResource(R.drawable.shape_new_friends);
        r1.setGravity(16);
        r1.setLayoutParams(r2);
        r13.addView(r1);
        CircleImageView r3 = new CircleImageView(r11);
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 22.0f, r0.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 22.0f, r0.getDisplayMetrics()));
        r3.setId(R.id.img_new_portrait);
        r6.setMarginStart((int) TypedValue.applyDimension(1, 1.5f, r0.getDisplayMetrics()));
        r3.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r3.setImageResource(R.drawable.icon_avatar_default_female);
        r3.setLayoutParams(r6);
        r1.addView(r3);
        YYTextView r4 = new YYTextView(r11);
        LinearLayout.LayoutParams r7 = new LinearLayout.LayoutParams(-2, -2);
        r4.setId(R.id.new_friends_num);
        r7.setMarginStart((int) TypedValue.applyDimension(1, 6.0f, r0.getDisplayMetrics()));
        r4.setEllipsize(TextUtils.TruncateAt.END);
        r4.setGravity(17);
        r4.setTypeface(Typeface.DEFAULT_BOLD);
        r4.setMaxLines(1);
        r4.setIncludeFontPadding(false);
        r4.setSingleLine(true);
        r4.setTextColor(r0.getColor(R.color.white));
        r4.setTextSize(2, 10.0f);
        r4.setLayoutParams(r7);
        r1.addView(r4);
        YYImageView r5 = new YYImageView(r11);
        LinearLayout.LayoutParams r14 = new LinearLayout.LayoutParams(-2, -2);
        r14.setMarginStart((int) TypedValue.applyDimension(1, 6.0f, r0.getDisplayMetrics()));
        r14.setMarginEnd((int) TypedValue.applyDimension(1, 8.0f, r0.getDisplayMetrics()));
        r5.setImageResource(R.drawable.new_friends_arrow_right);
        r5.setLayoutParams(r14);
        r1.addView(r5);
        return r13;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
