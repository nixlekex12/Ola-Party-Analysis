package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.gamelist.home.adapter.item.room.v;
import com.yy.hiyo.x2c.IViewGenerator;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Layout_Home_Room_Item_Party implements IViewGenerator {
    public X2C_Layout_Home_Room_Item_Party() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r13, ViewGroup r14) {
        Resources r0 = r13.getResources();
        v r15 = (v) r14;
        ViewGroup.LayoutParams r1 = new ViewGroup.LayoutParams(-1, -2);
        r15.setId(R.id.container);
        r15.setLayoutParams(r1);
        RoundImageView r2 = new RoundImageView(r13);
        ConstraintLayout.LayoutParams r3 = new ConstraintLayout.LayoutParams(0, 0);
        r2.setId(R.id.imBg);
        r2.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r3.h = 0;
        r3.k = 0;
        r3.q = 0;
        r3.s = 0;
        r2.setBorderRadius((int) r0.getDimension(R.dimen.dist_10dp));
        r3.c();
        r2.setLayoutParams(r3);
        r15.addView(r2);
        YYTextView r4 = new YYTextView(r13);
        ConstraintLayout.LayoutParams r5 = new ConstraintLayout.LayoutParams(0, -2);
        r4.setId(R.id.tvType);
        r5.setMarginStart((int) r0.getDimension(R.dimen.dp_10));
        ((ViewGroup.MarginLayoutParams) r5).topMargin = (int) r0.getDimension(R.dimen.dp_10);
        r5.setMarginEnd((int) r0.getDimension(R.dimen.dist_10dp));
        r4.setTextColor(r0.getColor(R.color.white));
        r4.setTextSize(2, 16.0f);
        r4.setTypeface(Typeface.DEFAULT_BOLD);
        r5.q = 0;
        r5.r = R.id.tvTopRightExtra;
        r5.h = 0;
        r5.c();
        r4.setLayoutParams(r5);
        r15.addView(r4);
        YYTextView r6 = new YYTextView(r13);
        ConstraintLayout.LayoutParams r7 = new ConstraintLayout.LayoutParams(-2, -2);
        r6.setId(R.id.tvTopRightExtra);
        ((ViewGroup.MarginLayoutParams) r7).topMargin = (int) TypedValue.applyDimension(1, 10.0f, r0.getDisplayMetrics());
        r7.setMarginEnd((int) TypedValue.applyDimension(1, 10.0f, r0.getDisplayMetrics()));
        r6.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.home_channel_enter_count, 0, 0, 0);
        r6.setCompoundDrawablePadding((int) TypedValue.applyDimension(1, 5.0f, r0.getDisplayMetrics()));
        r6.setGravity(17);
        r6.setTextColor(r0.getColor(R.color.white));
        r6.setTextSize(1, 13.0f);
        r7.h = 0;
        r7.s = 0;
        r7.c();
        r6.setLayoutParams(r7);
        r15.addView(r6);
        YYTextView r8 = new YYTextView(r13);
        ConstraintLayout.LayoutParams r9 = new ConstraintLayout.LayoutParams(0, -2);
        r8.setId(R.id.tvName);
        r9.setMarginStart((int) r0.getDimension(R.dimen.dp_10));
        r9.setMarginEnd((int) r0.getDimension(R.dimen.dp_10));
        r8.setGravity(16);
        r8.setMaxLines(2);
        r8.setTextColor(r0.getColor(R.color.white));
        r8.setTextSize(2, 12.0f);
        r8.setTypeface(Typeface.DEFAULT_BOLD);
        r9.k = R.id.ivAvatar;
        r9.s = 0;
        r9.p = R.id.ivAvatar;
        r9.h = R.id.ivAvatar;
        r9.c();
        r8.setLayoutParams(r9);
        r15.addView(r8);
        CircleImageView r10 = new CircleImageView(r13);
        ConstraintLayout.LayoutParams r11 = new ConstraintLayout.LayoutParams((int) TypedValue.applyDimension(1, 40.0f, r0.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 40.0f, r0.getDisplayMetrics()));
        r10.setId(R.id.ivAvatar);
        r11.setMarginStart((int) r0.getDimension(R.dimen.dist_10dp));
        ((ViewGroup.MarginLayoutParams) r11).bottomMargin = (int) r0.getDimension(R.dimen.dist_10dp);
        r10.setBorderColor(r0.getColor(R.color.white));
        r10.setBorderWidth((int) TypedValue.applyDimension(1, 2.0f, r0.getDisplayMetrics()));
        r11.k = 0;
        r11.q = 0;
        r11.c();
        r10.setLayoutParams(r11);
        r15.addView(r10);
        Group r12 = new Group(r13);
        ConstraintLayout.LayoutParams r16 = new ConstraintLayout.LayoutParams(0, 0);
        r12.setId(R.id.groupBody);
        r12.setReferencedIds(new int[]{R.id.ivAvatar, R.id.tvName, R.id.tvTopRightExtra, R.id.tvType});
        r16.q = 0;
        r16.s = 0;
        r16.h = 0;
        r16.k = 0;
        r16.c();
        r12.setLayoutParams(r16);
        r15.addView(r12);
        return r15;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
