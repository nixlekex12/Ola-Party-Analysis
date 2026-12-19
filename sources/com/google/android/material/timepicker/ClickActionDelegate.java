package com.google.android.material.timepicker;

import android.content.Context;
import android.view.View;
import androidx.core.view.accessibility.j;

/* JADX INFO: loaded from: classes3.dex */
class ClickActionDelegate extends androidx.core.view.a {
    private final j.a clickAction;

    public ClickActionDelegate(Context r2, int r3) {
        this.clickAction = new j.a(16, r2.getString(r3));
    }

    @Override // androidx.core.view.a
    public void onInitializeAccessibilityNodeInfo(View r1, j r2) {
        super.onInitializeAccessibilityNodeInfo(r1, r2);
        r2.b(this.clickAction);
    }
}
