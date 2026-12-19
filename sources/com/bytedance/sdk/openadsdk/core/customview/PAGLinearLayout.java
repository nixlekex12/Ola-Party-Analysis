package com.bytedance.sdk.openadsdk.core.customview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class PAGLinearLayout extends LinearLayout {
    public PAGLinearLayout(@NonNull Context r1) {
        super(r1);
        pvs();
    }

    public PAGLinearLayout(@NonNull Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        pvs();
    }

    private void pvs() {
        setLayoutDirection(3);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
    }

    @Override // android.widget.LinearLayout
    public void setGravity(int r1) {
        super.setGravity(pvs.pvs(r1));
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams r1) {
        super.setLayoutParams(pvs.pvs(this, r1));
    }

    @Override // android.view.View
    public void setPadding(int r1, int r2, int r3, int r4) {
        super.setPaddingRelative(r1, r2, r3, r4);
    }
}
