package com.yy.hiyo.camera.camera;

import android.content.Context;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.YYFrameLayout;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsCameraPage extends YYFrameLayout implements r {
    public AbsCameraPage(Context r1) {
        super(r1);
    }

    public AbsCameraPage(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public AbsCameraPage(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
