package com.hgrouter.navigate.hagowindow;

import android.content.Context;
import androidx.annotation.NonNull;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.g0;

/* JADX INFO: loaded from: classes3.dex */
public class b extends com.hgrouter.navigate.common.b {
    private g0 f;
    private boolean g;
    private String h;
    private boolean i;
    private AbstractWindow.WindowLayerType j;

    public b(@NonNull Context r1, @NonNull String r2) {
        super(r1, r2);
        this.g = true;
    }

    public b A(boolean r1) {
        this.g = r1;
        return this;
    }

    public b B(boolean r1) {
        this.i = r1;
        return this;
    }

    public b C(g0 r1) {
        this.f = r1;
        return this;
    }

    public b D(AbstractWindow.WindowLayerType r1) {
        this.j = r1;
        return this;
    }

    public b E(String r1) {
        this.h = r1;
        return this;
    }

    public g0 v() {
        return this.f;
    }

    public AbstractWindow.WindowLayerType w() {
        AbstractWindow.WindowLayerType r0 = this.j;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return AbstractWindow.WindowLayerType.USE_BASE_AND_BAR_LAYER;
    }

    public String x() {
        return this.h;
    }

    public boolean y() {
        return this.g;
    }

    public boolean z() {
        return this.i;
    }
}
