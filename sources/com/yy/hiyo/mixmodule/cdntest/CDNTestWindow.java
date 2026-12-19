package com.yy.hiyo.mixmodule.cdntest;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;

/* JADX INFO: loaded from: classes8.dex */
public class CDNTestWindow extends DefaultWindow {
    private c a;

    public CDNTestWindow(Context r2, g0 r3) {
        super(r2, r3, "CDN TEST");
        this.a = new c(r2);
        getBaseLayer().addView(this.a);
    }

    public c getPager() {
        return this.a;
    }
}
