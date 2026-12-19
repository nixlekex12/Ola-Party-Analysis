package com.yy.hiyo.gamelist.home.adapter.item.more;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;

/* JADX INFO: loaded from: classes8.dex */
public class HomeMoreWindow extends DefaultWindow {
    private b a;

    public HomeMoreWindow(Context r2, g r3) {
        super(r2, r3, "HomeItemEntrance");
        if (this.a != null) goto L5;
        this.a = new b(r2, r3);
    L5:
        getBaseLayer().addView(this.a);
    }

    public <T extends AModuleData> void setData(T r2) {
        b r0 = this.a;
        if (r0 == null) goto L6;
        r0.setData(r2);
        return;
    }
}
