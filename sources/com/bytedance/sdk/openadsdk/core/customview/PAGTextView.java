package com.bytedance.sdk.openadsdk.core.customview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.utils.zM;

/* JADX INFO: loaded from: classes2.dex */
public class PAGTextView extends TextView {
    public PAGTextView(Context r1) {
        super(r1);
        pvs();
    }

    public PAGTextView(Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        pvs();
    }

    private void pvs() {
        setTextDirection(5);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        zM.icD("PAGTextView", th.toString());
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(@Nullable Drawable r1, @Nullable Drawable r2, @Nullable Drawable r3, @Nullable Drawable r4) {
        super.setCompoundDrawablesRelative(r1, r2, r3, r4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int r1, int r2, int r3, int r4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(r1, r2, r3, r4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(@Nullable Drawable r1, @Nullable Drawable r2, @Nullable Drawable r3, @Nullable Drawable r4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(r1, r2, r3, r4);
    }

    @Override // android.widget.TextView
    public void setGravity(int r1) {
        super.setGravity(pvs.pvs(r1));
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams r1) {
        super.setLayoutParams(pvs.pvs(this, r1));
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int r1, int r2, int r3, int r4) {
        super.setPaddingRelative(r1, r2, r3, r4);
    }
}
