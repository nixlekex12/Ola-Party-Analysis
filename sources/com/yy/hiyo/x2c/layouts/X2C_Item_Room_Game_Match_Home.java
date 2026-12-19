package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.ui.widget.RoundedImageView;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.x2c.IViewGenerator;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Item_Room_Game_Match_Home implements IViewGenerator {
    public X2C_Item_Room_Game_Match_Home() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r17, ViewGroup r18) {
        Resources r1 = r17.getResources();
        YYConstraintLayout r2 = new YYConstraintLayout(r17);
        r2.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) TypedValue.applyDimension(1, 70.0f, r1.getDisplayMetrics())));
        RoundedImageView r3 = new RoundedImageView(r17);
        ConstraintLayout.LayoutParams r4 = new ConstraintLayout.LayoutParams((int) TypedValue.applyDimension(1, 52.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 52.0f, r1.getDisplayMetrics()));
        r3.setId(R.id.userAvatar);
        r3.setImageResource(R.drawable.icon_avatar_default_female);
        r4.k = 0;
        r4.q = 0;
        r4.h = 0;
        r3.setRadius((int) r1.getDimension(R.dimen.dist_30dp));
        r4.c();
        r3.setLayoutParams(r4);
        r2.addView(r3);
        YYTextView r5 = new YYTextView(r17);
        ConstraintLayout.LayoutParams r6 = new ConstraintLayout.LayoutParams(0, -2);
        r5.setId(R.id.userName);
        r6.setMarginStart((int) TypedValue.applyDimension(1, 12.0f, r1.getDisplayMetrics()));
        r6.setMarginEnd((int) r1.getDimension(R.dimen.dist_12dp));
        r5.setEllipsize(TextUtils.TruncateAt.END);
        r5.setMaxLines(1);
        r5.setTextColor(r1.getColor(R.color.black));
        r5.setTextSize(0, (int) r1.getDimension(R.dimen.size_12sp));
        r6.j = R.id.distanceAndGameName;
        r6.r = R.id.labelContainer;
        r6.z = 0.0f;
        r6.G = 2;
        r6.p = R.id.userAvatar;
        r6.h = 0;
        r6.H = 2;
        r6.I = 1;
        r6.c();
        r5.setLayoutParams(r6);
        r2.addView(r5);
        YYFrameLayout r7 = new YYFrameLayout(r17);
        ConstraintLayout.LayoutParams r8 = new ConstraintLayout.LayoutParams(-2, -2);
        r7.setId(R.id.labelContainer);
        r8.setMarginEnd((int) TypedValue.applyDimension(1, 40.0f, r1.getDisplayMetrics()));
        r8.k = R.id.userName;
        r8.r = R.id.joinBtn;
        r8.p = R.id.userName;
        r8.h = R.id.userName;
        r8.c();
        r7.setLayoutParams(r8);
        r2.addView(r7);
        YYTextView r9 = new YYTextView(r17);
        FrameLayout.LayoutParams r13 = new FrameLayout.LayoutParams(-2, (int) TypedValue.applyDimension(1, 12.0f, r1.getDisplayMetrics()));
        r9.setId(R.id.maleTv);
        r9.setBackgroundResource(R.drawable.bg_gender_male_room_match);
        r9.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_male_room_match_label, 0, 0, 0);
        r9.setCompoundDrawablePadding((int) TypedValue.applyDimension(1, 1.0f, r1.getDisplayMetrics()));
        r9.setEllipsize(TextUtils.TruncateAt.END);
        r9.setGravity(16);
        r9.setMaxWidth((int) TypedValue.applyDimension(1, 90.0f, r1.getDisplayMetrics()));
        r9.setMaxLines(1);
        r9.setTextColor(r1.getColor(R.color.white));
        r9.setTextSize(1, 9.0f);
        r9.setTypeface(Typeface.DEFAULT_BOLD);
        r9.setVisibility(8);
        r9.setLayoutParams(r13);
        r7.addView(r9);
        r9.setPaddingRelative((int) TypedValue.applyDimension(1, 2.0f, r1.getDisplayMetrics()), 0, (int) TypedValue.applyDimension(1, 2.0f, r1.getDisplayMetrics()), 0);
        YYTextView r10 = new YYTextView(r17);
        FrameLayout.LayoutParams r11 = new FrameLayout.LayoutParams(-2, (int) TypedValue.applyDimension(1, 12.0f, r1.getDisplayMetrics()));
        r10.setId(R.id.femaleTv);
        r10.setBackgroundResource(R.drawable.bg_gender_female_room_match);
        r10.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_female_room_match_lable, 0, 0, 0);
        r10.setCompoundDrawablePadding((int) TypedValue.applyDimension(1, 1.0f, r1.getDisplayMetrics()));
        r10.setEllipsize(TextUtils.TruncateAt.END);
        r10.setGravity(16);
        r10.setMaxWidth((int) TypedValue.applyDimension(1, 90.0f, r1.getDisplayMetrics()));
        r10.setMaxLines(1);
        r10.setTextColor(r1.getColor(R.color.white));
        r10.setTextSize(1, 9.0f);
        r10.setTypeface(Typeface.DEFAULT_BOLD);
        r10.setVisibility(8);
        r10.setLayoutParams(r11);
        r7.addView(r10);
        r10.setPaddingRelative((int) TypedValue.applyDimension(1, 2.0f, r1.getDisplayMetrics()), 0, (int) TypedValue.applyDimension(1, 2.0f, r1.getDisplayMetrics()), 0);
        YYTextView r12 = new YYTextView(r17);
        ConstraintLayout.LayoutParams r14 = new ConstraintLayout.LayoutParams(0, -2);
        r12.setId(R.id.distanceAndGameName);
        ((ViewGroup.MarginLayoutParams) r14).topMargin = (int) r1.getDimension(R.dimen.dist_5dp);
        r14.setMarginEnd((int) r1.getDimension(R.dimen.dist_12dp));
        r12.setEllipsize(TextUtils.TruncateAt.END);
        r12.setMaxLines(1);
        r12.setTextColor(Color.parseColor("#999999"));
        r12.setTextSize(0, (int) r1.getDimension(R.dimen.size_11sp));
        r14.k = 0;
        r14.r = R.id.joinBtn;
        r14.q = R.id.userName;
        r14.i = R.id.userName;
        r14.c();
        r12.setLayoutParams(r14);
        r2.addView(r12);
        YYButton r15 = new YYButton(r17);
        ConstraintLayout.LayoutParams r0 = new ConstraintLayout.LayoutParams(-2, (int) TypedValue.applyDimension(1, 24.0f, r1.getDisplayMetrics()));
        r15.setId(R.id.joinBtn);
        r0.setMarginEnd((int) r1.getDimension(R.dimen.dist_15dp));
        r15.setBackgroundResource(R.drawable.item_room_game_match_home_join_bg);
        r15.setGravity(17);
        r15.setMinimumWidth((int) TypedValue.applyDimension(1, 45.0f, r1.getDisplayMetrics()));
        r15.setText(R.string.join);
        r15.setTextColor(Color.parseColor("#FFB002"));
        r15.setTextSize(2, 12.0f);
        r0.k = 0;
        r0.s = 0;
        r0.h = 0;
        r0.c();
        r15.setLayoutParams(r0);
        r2.addView(r15);
        return r2;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
