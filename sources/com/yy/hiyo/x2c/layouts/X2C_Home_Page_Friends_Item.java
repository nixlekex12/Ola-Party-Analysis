package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import com.yy.hiyo.x2c.IViewGenerator;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Home_Page_Friends_Item implements IViewGenerator {
    public X2C_Home_Page_Friends_Item() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r10, ViewGroup r11) {
        Resources r12 = r10.getResources();
        YYConstraintLayout r0 = new YYConstraintLayout(r10);
        r0.setLayoutParams(new ViewGroup.LayoutParams((int) TypedValue.applyDimension(1, 100.0f, r12.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 150.0f, r12.getDisplayMetrics())));
        CircleImageView r1 = new CircleImageView(r10);
        ConstraintLayout.LayoutParams r2 = new ConstraintLayout.LayoutParams(0, 0);
        r1.setId(R.id.iv_avatar);
        ((ViewGroup.MarginLayoutParams) r2).topMargin = (int) TypedValue.applyDimension(1, 10.0f, r12.getDisplayMetrics());
        r1.setImageResource(R.drawable.icon_avatar_default_female);
        r2.B = "1:1";
        r2.P = 0.4f;
        r2.d = 0;
        r2.g = 0;
        r2.h = 0;
        r2.A = 0.1f;
        r2.c();
        r1.setLayoutParams(r2);
        r0.addView(r1);
        View r3 = new YYImageView(r10);
        ConstraintLayout.LayoutParams r4 = new ConstraintLayout.LayoutParams(0, 0);
        r3.setId(R.id.iv_fb);
        r4.k = R.id.iv_avatar;
        r4.B = "1:1";
        r4.z = 0.9f;
        r4.d = R.id.iv_avatar;
        r4.g = R.id.iv_avatar;
        r4.h = R.id.iv_avatar;
        r4.A = 0.98f;
        r4.O = 0.14f;
        r4.c();
        r3.setLayoutParams(r4);
        r0.addView(r3);
        YYTextView r5 = new YYTextView(r10);
        ConstraintLayout.LayoutParams r6 = new ConstraintLayout.LayoutParams(0, -2);
        r5.setId(R.id.tv_name_on_pic);
        ((ViewGroup.MarginLayoutParams) r6).topMargin = (int) TypedValue.applyDimension(1, 10.0f, r12.getDisplayMetrics());
        r5.setEllipsize(TextUtils.TruncateAt.END);
        r5.setGravity(17);
        r5.setMaxLines(1);
        r5.setTextColor(r12.getColor(R.color.black));
        r5.setTextSize(2, 12.0f);
        r5.setTypeface(Typeface.DEFAULT_BOLD);
        r6.d = R.id.iv_avatar;
        r6.g = R.id.iv_avatar;
        r6.i = R.id.iv_avatar;
        r6.c();
        r5.setLayoutParams(r6);
        r0.addView(r5);
        FollowView r7 = new FollowView(r10);
        ConstraintLayout.LayoutParams r13 = new ConstraintLayout.LayoutParams(0, 0);
        r7.setId(R.id.follow_view);
        r13.k = 0;
        r13.B = "2.3:1";
        r13.q = R.id.iv_avatar;
        r13.s = R.id.iv_avatar;
        r13.O = 0.6f;
        r7.setFollowingImg(R.drawable.icon_followed_gray);
        r7.setFollowBg(r12.getColor(R.color.transparent));
        r7.setFollowingEachBg(r12.getColor(R.color.transparent));
        r7.setFollowEachImg(R.drawable.icon_follow_each_gray);
        r7.setTextStatus(1);
        ((ViewGroup.MarginLayoutParams) r13).bottomMargin = (int) TypedValue.applyDimension(1, 10.0f, r12.getDisplayMetrics());
        r7.setIsNoImg(true);
        r13.c();
        r7.setLayoutParams(r13);
        r0.addView(r7);
        return r0;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
