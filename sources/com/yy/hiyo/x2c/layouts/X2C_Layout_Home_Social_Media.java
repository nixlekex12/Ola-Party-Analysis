package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.x2c.IViewGenerator;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Layout_Home_Social_Media implements IViewGenerator {
    public X2C_Layout_Home_Social_Media() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r13, ViewGroup r14) {
        Resources r15 = r13.getResources();
        YYConstraintLayout r0 = new YYConstraintLayout(r13);
        ViewGroup.MarginLayoutParams r1 = new ViewGroup.MarginLayoutParams(-1, -2);
        r1.setMarginStart((int) TypedValue.applyDimension(1, 15.0f, r15.getDisplayMetrics()));
        r1.setMarginEnd((int) TypedValue.applyDimension(1, 15.0f, r15.getDisplayMetrics()));
        r0.setLayoutParams(r1);
        View r2 = new RecycleImageView(r13);
        ConstraintLayout.LayoutParams r3 = new ConstraintLayout.LayoutParams(0, 0);
        r2.setId(R.id.mediaBg);
        r2.setRotationY(r15.getInteger(R.integer.locale_rotate_icon));
        r3.h = 0;
        r3.d = 0;
        r3.q = 0;
        r3.g = 0;
        r3.s = 0;
        r3.B = "h,330:56";
        r3.c();
        r2.setLayoutParams(r3);
        r0.addView(r2);
        RecycleImageView r4 = new RecycleImageView(r13);
        ConstraintLayout.LayoutParams r5 = new ConstraintLayout.LayoutParams((int) TypedValue.applyDimension(1, 25.0f, r15.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 25.0f, r15.getDisplayMetrics()));
        r4.setId(R.id.btnClose);
        r5.g = R.id.mediaBg;
        r5.s = R.id.mediaBg;
        r5.h = R.id.mediaBg;
        r5.k = R.id.mediaBg;
        r5.setMarginEnd((int) TypedValue.applyDimension(1, 4.5f, r15.getDisplayMetrics()));
        r5.setMarginStart((int) TypedValue.applyDimension(1, 4.5f, r15.getDisplayMetrics()));
        r4.setImageResource(R.drawable.social_icon_close);
        r5.c();
        r4.setLayoutParams(r5);
        r0.addView(r4);
        r4.setPaddingRelative((int) TypedValue.applyDimension(1, 5.5f, r15.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 5.5f, r15.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 5.5f, r15.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 5.5f, r15.getDisplayMetrics()));
        YYTextView r6 = new YYTextView(r13);
        ConstraintLayout.LayoutParams r16 = new ConstraintLayout.LayoutParams(0, -2);
        r6.setId(R.id.textMsg);
        r16.d = R.id.mediaBg;
        r16.q = R.id.mediaBg;
        r16.h = R.id.mediaBg;
        r16.k = R.id.mediaBg;
        r16.f = R.id.btnClose;
        r16.r = R.id.btnClose;
        r16.setMarginStart((int) TypedValue.applyDimension(1, 66.0f, r15.getDisplayMetrics()));
        r6.setMaxLines(1);
        r6.setEllipsize(TextUtils.TruncateAt.END);
        r6.setGravity(8388611);
        r6.setTextSize(2, 13.0f);
        r6.setTextColor(r15.getColor(R.color.white));
        r16.c();
        r6.setLayoutParams(r16);
        r0.addView(r6);
        return r0;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
