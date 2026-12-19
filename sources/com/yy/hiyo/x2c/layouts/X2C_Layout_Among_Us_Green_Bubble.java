package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.x2c.IViewGenerator;
import com.yy.weight.bubble.BubbleFrameLayout;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Layout_Among_Us_Green_Bubble implements IViewGenerator {
    public X2C_Layout_Among_Us_Green_Bubble() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r7, ViewGroup r8) {
        Resources r9 = r7.getResources();
        BubbleFrameLayout r0 = new BubbleFrameLayout(r7);
        ViewGroup.LayoutParams r1 = new ViewGroup.LayoutParams(-2, -2);
        r0.setId(R.id.bfl_root);
        r0.setLayoutParams(r1);
        YYTextView r2 = new YYTextView(r7);
        FrameLayout.LayoutParams r10 = new FrameLayout.LayoutParams(-2, -2);
        r2.setId(R.id.tips_content);
        r10.setMarginStart((int) TypedValue.applyDimension(1, 8.0f, r9.getDisplayMetrics()));
        r10.setMarginStart((int) TypedValue.applyDimension(1, 8.0f, r9.getDisplayMetrics()));
        r10.topMargin = (int) TypedValue.applyDimension(1, 9.0f, r9.getDisplayMetrics());
        r10.setMarginEnd((int) TypedValue.applyDimension(1, 8.0f, r9.getDisplayMetrics()));
        r10.setMarginEnd((int) TypedValue.applyDimension(1, 8.0f, r9.getDisplayMetrics()));
        r10.bottomMargin = (int) TypedValue.applyDimension(1, 9.0f, r9.getDisplayMetrics());
        r2.setEllipsize(TextUtils.TruncateAt.END);
        r2.setIncludeFontPadding(false);
        r2.setMaxWidth((int) TypedValue.applyDimension(1, 224.0f, r9.getDisplayMetrics()));
        r2.setMaxLines(3);
        r2.setTextColor(r9.getColor(R.color.white));
        r2.setTextSize(0, (int) r9.getDimension(R.dimen.size_12sp));
        r2.setTypeface(Typeface.DEFAULT_BOLD);
        r2.setLayoutParams(r10);
        r0.addView(r2);
        return r0;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
