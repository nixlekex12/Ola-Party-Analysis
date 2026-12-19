package com.yy.hiyo.mixmodule.aboutus;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;

/* JADX INFO: loaded from: classes8.dex */
public class AboutUsWindow extends DefaultWindow {
    private f a;

    public AboutUsWindow(Context r2, g r3) {
        super(r2, r3, "AboutUs");
        this.a = new f(r2, r3);
        getBarLayer().addView(this.a);
    }

    public f getPager() {
        return this.a;
    }
}
