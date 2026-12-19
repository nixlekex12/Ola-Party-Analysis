package com.yy.base.memoryrecycle.views;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes5.dex */
public class YYProgressBar extends ProgressBar {
    public YYProgressBar(Context r1) {
        super(r1);
    }

    public YYProgressBar(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public YYProgressBar(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @RequiresApi
    public YYProgressBar(Context r1, AttributeSet r2, int r3, int r4) {
        super(r1, r2, r3, r4);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable r1) {
        super.setBackgroundDrawable(r1);
    }

    @Override // android.view.View
    public void setForeground(Drawable r1) {
        super.setForeground(r1);
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable r1) {
        super.setProgressDrawable(r1);
    }
}
