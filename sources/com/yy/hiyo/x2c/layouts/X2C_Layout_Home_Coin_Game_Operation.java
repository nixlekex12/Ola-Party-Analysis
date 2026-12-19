package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextSwitcher;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.gamelist.home.adapter.module.coin.CoinOperationView;
import com.yy.hiyo.x2c.IViewGenerator;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Layout_Home_Coin_Game_Operation implements IViewGenerator {
    public X2C_Layout_Home_Coin_Game_Operation() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r11, ViewGroup r12) {
        Resources r0 = r11.getResources();
        CoinOperationView r13 = (CoinOperationView) r12;
        r13.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        RecycleImageView r1 = new RecycleImageView(r11);
        ConstraintLayout.LayoutParams r3 = new ConstraintLayout.LayoutParams(-2, -2);
        r1.setId(R.id.iv_coin_icon);
        r1.setImageResource(R.drawable.icon_coin_award);
        r3.setMarginStart((int) TypedValue.applyDimension(1, 40.0f, r0.getDisplayMetrics()));
        r3.q = 0;
        r3.h = 0;
        r3.k = 0;
        r3.c();
        r1.setLayoutParams(r3);
        r13.addView(r1);
        View r2 = new YYSvgaImageView(r11);
        ConstraintLayout.LayoutParams r4 = new ConstraintLayout.LayoutParams((int) TypedValue.applyDimension(1, 70.0f, r0.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 80.0f, r0.getDisplayMetrics()));
        r2.setId(R.id.svga_coin_icon);
        r2.setVisibility(8);
        r4.q = R.id.iv_coin_icon;
        r4.s = R.id.iv_coin_icon;
        r4.k = R.id.iv_coin_icon;
        r4.c();
        r2.setLayoutParams(r4);
        r13.addView(r2);
        YYFrameLayout r5 = new YYFrameLayout(r11);
        ConstraintLayout.LayoutParams r6 = new ConstraintLayout.LayoutParams(-2, -2);
        r5.setClipChildren(true);
        r5.setClipToPadding(true);
        r6.setMarginStart((int) TypedValue.applyDimension(1, 5.0f, r0.getDisplayMetrics()));
        r6.p = R.id.iv_coin_icon;
        r6.s = 0;
        r6.h = 0;
        r6.k = 0;
        r6.c();
        r5.setLayoutParams(r6);
        r13.addView(r5);
        TextSwitcher r7 = new TextSwitcher(r11);
        FrameLayout.LayoutParams r8 = new FrameLayout.LayoutParams(-2, -2);
        r7.setId(R.id.tsw_coin_count);
        r7.setInAnimation(r11, R.anim.slide_in_from_top);
        r7.setOutAnimation(r11, R.anim.slide_out_to_bottom);
        r7.setLayoutParams(r8);
        r5.addView(r7);
        return r13;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
