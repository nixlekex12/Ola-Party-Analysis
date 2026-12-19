package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.x2c.IViewGenerator;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Layout_Bbs_Notice_Bubble implements IViewGenerator {
    public X2C_Layout_Bbs_Notice_Bubble() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r14, ViewGroup r15) {
        Resources r16 = r14.getResources();
        YYLinearLayout r0 = new YYLinearLayout(r14);
        ViewGroup.LayoutParams r1 = new ViewGroup.LayoutParams(-2, -2);
        r0.setOrientation(1);
        r0.setLayoutParams(r1);
        YYLinearLayout r2 = new YYLinearLayout(r14);
        ViewGroup.LayoutParams r4 = new LinearLayout.LayoutParams(-2, (int) TypedValue.applyDimension(1, 30.0f, r16.getDisplayMetrics()));
        r2.setOrientation(0);
        r2.setBackgroundResource(R.drawable.bg_ff4a6d_cornor_5_shape);
        r2.setGravity(17);
        r2.setLayoutParams(r4);
        r0.addView(r2);
        r2.setPaddingRelative((int) TypedValue.applyDimension(1, 2.0f, r16.getDisplayMetrics()), 0, (int) TypedValue.applyDimension(1, 8.0f, r16.getDisplayMetrics()), 0);
        RecycleImageView r5 = new RecycleImageView(r14);
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 18.0f, r16.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 18.0f, r16.getDisplayMetrics()));
        r5.setId(R.id.likeIv);
        r6.setMarginStart((int) TypedValue.applyDimension(1, 6.0f, r16.getDisplayMetrics()));
        r6.setMarginStart((int) TypedValue.applyDimension(1, 6.0f, r16.getDisplayMetrics()));
        r5.setImageResource(R.drawable.bbs_notice_like);
        r5.setRotationY(r16.getInteger(R.integer.locale_rotate_icon));
        r5.setLayoutParams(r6);
        r2.addView(r5);
        YYTextView r7 = new YYTextView(r14);
        LinearLayout.LayoutParams r8 = new LinearLayout.LayoutParams(-2, -2);
        r7.setId(R.id.likeTv);
        r7.setTextColor(r16.getColor(R.color.white));
        r7.setTextSize(1, 12.0f);
        r7.setLayoutParams(r8);
        r2.addView(r7);
        RecycleImageView r9 = new RecycleImageView(r14);
        LinearLayout.LayoutParams r10 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 18.0f, r16.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 18.0f, r16.getDisplayMetrics()));
        r9.setId(R.id.commentIv);
        r10.setMarginStart((int) TypedValue.applyDimension(1, 6.0f, r16.getDisplayMetrics()));
        r10.setMarginStart((int) TypedValue.applyDimension(1, 6.0f, r16.getDisplayMetrics()));
        r9.setImageResource(R.drawable.bbs_notice_comment);
        r9.setRotationY(r16.getInteger(R.integer.locale_rotate_icon));
        r9.setLayoutParams(r10);
        r2.addView(r9);
        YYTextView r11 = new YYTextView(r14);
        LinearLayout.LayoutParams r12 = new LinearLayout.LayoutParams(-2, -2);
        r11.setId(R.id.commentTv);
        r11.setTextColor(r16.getColor(R.color.white));
        r11.setTextSize(1, 12.0f);
        r11.setLayoutParams(r12);
        r2.addView(r11);
        View r3 = new YYView(r14);
        LinearLayout.LayoutParams r17 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 10.0f, r16.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 10.0f, r16.getDisplayMetrics()));
        r17.gravity = 1;
        r3.setBackgroundResource(R.drawable.bg_ff4a6d_triangle);
        r3.setLayoutParams(r17);
        r0.addView(r3);
        return r0;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
