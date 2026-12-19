package com.google.android.material.tabs;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.h2;

/* JADX INFO: loaded from: classes3.dex */
public class TabItem extends View {
    public final int customLayout;
    public final Drawable icon;
    public final CharSequence text;

    public TabItem(Context r2) {
        this(r2, null);
    }

    public TabItem(Context r2, AttributeSet r3) {
        super(r2, r3);
        h2 r4 = h2.u(r2, r3, new int[]{R.attr.icon, R.attr.layout, R.attr.text});
        this.text = r4.p(2);
        this.icon = r4.g(0);
        this.customLayout = r4.n(1, 0);
        r4.w();
    }
}
