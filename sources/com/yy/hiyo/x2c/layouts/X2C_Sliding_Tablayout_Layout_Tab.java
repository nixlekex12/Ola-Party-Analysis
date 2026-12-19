package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.MsgView;
import com.yy.hiyo.x2c.IViewGenerator;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Sliding_Tablayout_Layout_Tab implements IViewGenerator {
    public X2C_Sliding_Tablayout_Layout_Tab() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r12, ViewGroup r13) {
        Resources r14 = r12.getResources();
        YYConstraintLayout r0 = new YYConstraintLayout(r12);
        ViewGroup.LayoutParams r1 = new ViewGroup.LayoutParams(-2, -1);
        r0.setClipChildren(false);
        r0.setClipToPadding(false);
        r0.setLayoutParams(r1);
        YYTextView r2 = new YYTextView(r12);
        ConstraintLayout.LayoutParams r4 = new ConstraintLayout.LayoutParams(-2, -2);
        r2.setId(R.id.tv_tab_title);
        r2.setGravity(17);
        r2.setSingleLine(true);
        r2.setIncludeFontPadding(false);
        r4.h = 0;
        r4.k = 0;
        r4.q = 0;
        r4.s = 0;
        r4.c();
        r2.setLayoutParams(r4);
        r0.addView(r2);
        MsgView r3 = new MsgView(r12);
        ConstraintLayout.LayoutParams r5 = new ConstraintLayout.LayoutParams(-2, -2);
        r3.setId(R.id.rtv_msg_tip);
        r3.setGravity(17);
        r3.setTextColor(Color.parseColor("#ffffff"));
        r3.setTextSize(2, 9.0f);
        r3.setVisibility(8);
        r3.setTranslationX((int) TypedValue.applyDimension(1, 2.0f, r14.getDisplayMetrics()));
        r5.j = R.id.tv_tab_title;
        r5.h = R.id.tv_tab_title;
        r5.p = R.id.tv_tab_title;
        r5.s = R.id.tv_tab_title;
        r3.setBackgroundColor(Color.parseColor("#ff4a6d"));
        r3.setIsRadiusHalfHeight(true);
        r3.setStrokeColor(Color.parseColor("#ffffff"));
        r3.setStrokeWidth(0);
        r5.c();
        r3.setLayoutParams(r5);
        r0.addView(r3);
        r3.setPaddingRelative((int) TypedValue.applyDimension(1, 5.0f, r14.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 1.0f, r14.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 5.0f, r14.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 1.0f, r14.getDisplayMetrics()));
        View r6 = new YYView(r12);
        ConstraintLayout.LayoutParams r15 = new ConstraintLayout.LayoutParams((int) TypedValue.applyDimension(1, 6.0f, r14.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 6.0f, r14.getDisplayMetrics()));
        r6.setId(R.id.view_red_point);
        r6.setTranslationX((int) TypedValue.applyDimension(1, 2.0f, r14.getDisplayMetrics()));
        r6.setBackgroundResource(R.drawable.shape_red_point);
        r6.setVisibility(8);
        r15.j = R.id.tv_tab_title;
        r15.h = R.id.tv_tab_title;
        r15.p = R.id.tv_tab_title;
        r15.c();
        r6.setLayoutParams(r15);
        r0.addView(r6);
        return r0;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
