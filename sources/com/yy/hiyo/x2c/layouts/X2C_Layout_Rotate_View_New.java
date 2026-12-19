package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.gamelist.home.ui.widget.rotate.NewFriendsTipsView;
import com.yy.hiyo.mixmodule.base.discover.RotateListView;
import com.yy.hiyo.x2c.IViewGenerator;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Layout_Rotate_View_New implements IViewGenerator {
    public X2C_Layout_Rotate_View_New() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r17, ViewGroup r18) {
        Resources r1 = r17.getResources();
        YYRelativeLayout r2 = new YYRelativeLayout(r17);
        r2.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) TypedValue.applyDimension(1, 60.0f, r1.getDisplayMetrics())));
        RoundImageView r3 = new RoundImageView(r17);
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams(-1, -1);
        r3.setId(R.id.card_bg);
        r3.setBorderRadius((int) r1.getDimension(R.dimen.home_game_card_radius));
        r3.setLayoutParams(r4);
        r2.addView(r3);
        YYSvgaImageView r5 = new YYSvgaImageView(r17);
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-1, -1);
        r5.setId(R.id.card_new_svga);
        r5.setVisibility(8);
        r5.setAutoPlay(false);
        r5.setLoops(1);
        r5.setLayoutParams(r6);
        r2.addView(r5);
        YYSvgaImageView r7 = new YYSvgaImageView(r17);
        RelativeLayout.LayoutParams r8 = new RelativeLayout.LayoutParams(-1, -1);
        r7.setId(R.id.card_wave_svga);
        r7.setVisibility(8);
        r7.setAutoPlay(false);
        r7.setLoops(0);
        r7.setLayoutParams(r8);
        r2.addView(r7);
        YYTextView r9 = new YYTextView(r17);
        RelativeLayout.LayoutParams r10 = new RelativeLayout.LayoutParams(-1, -2);
        r9.setId(R.id.card_title);
        r10.setMarginStart((int) TypedValue.applyDimension(1, 5.0f, r1.getDisplayMetrics()));
        r10.topMargin = (int) TypedValue.applyDimension(1, 8.0f, r1.getDisplayMetrics());
        r10.setMarginEnd((int) TypedValue.applyDimension(1, 5.0f, r1.getDisplayMetrics()));
        r9.setEllipsize(TextUtils.TruncateAt.END);
        r9.setGravity(17);
        r9.setIncludeFontPadding(false);
        r9.setMaxLines(1);
        r9.setTextColor(r1.getColor(R.color.white));
        r9.setTextSize(0, (int) r1.getDimension(R.dimen.home_friend_entrance_title_size));
        r9.setLayoutParams(r10);
        r2.addView(r9);
        View r11 = new RotateListView(r17);
        RelativeLayout.LayoutParams r12 = new RelativeLayout.LayoutParams(-2, (int) r1.getDimension(R.dimen.home_recommend_user_head_size));
        r11.setId(R.id.card_recommend_list);
        r12.addRule(3, R.id.card_title);
        r12.addRule(14, -1);
        r12.topMargin = (int) TypedValue.applyDimension(1, 9.0f, r1.getDisplayMetrics());
        r11.setLayoutParams(r12);
        r2.addView(r11);
        YYSvgaImageView r13 = new YYSvgaImageView(r17);
        RelativeLayout.LayoutParams r14 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 120.0f, r1.getDisplayMetrics()), (int) r1.getDimension(R.dimen.home_wemeet_user_head_size));
        r13.setId(R.id.card_recommend_svga);
        r14.addRule(6, R.id.card_recommend_list);
        r14.addRule(14, -1);
        r13.setAutoPlay(true);
        r13.setLoops(0);
        r13.setLayoutParams(r14);
        r2.addView(r13);
        View r15 = new NewFriendsTipsView(r17);
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-2, -2);
        r15.setId(R.id.new_friends_layout);
        r0.addRule(3, R.id.card_title);
        r0.addRule(14, -1);
        r0.topMargin = (int) TypedValue.applyDimension(1, 5.0f, r1.getDisplayMetrics());
        r15.setVisibility(8);
        r15.setLayoutParams(r0);
        r2.addView(r15);
        return r2;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
