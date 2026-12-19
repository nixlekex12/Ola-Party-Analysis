package com.yy.hiyo.module.handlefileIntent.view;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes8.dex */
public class a extends YYLinearLayout {
    public a(Context r1) {
        super(r1);
        r();
    }

    private void r() {
        setOrientation(1);
        View r1 = new YYImageView(getContext());
        r1.setBackgroundResource(R.drawable.icon_connect_facebook);
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(-2, -2);
        r2.gravity = 1;
        r2.topMargin = w0.d(58.0f);
        addView(r1, r2);
        YYTextView r3 = new YYTextView(getContext());
        r3.setTextSize(0, w0.d(14.0f));
        r3.setTextColor(getResources().getColor(R.color.grey_999999));
        r3.setText(R.string.send_list_empty);
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(-2, -2);
        r4.gravity = 1;
        r4.topMargin = w0.d(10.0f);
        addView(r3, r4);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
