package com.yy.hiyo.module.setting.followus;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;

/* JADX INFO: loaded from: classes8.dex */
public class FollowUsWindow extends DefaultWindow {
    private FollowUsPager a;

    public FollowUsWindow(Context r2, g0 r3, b r4) {
        super(r2, r3, "FollowUs");
        this.a = new FollowUsPager(r2, r4);
        getBaseLayer().addView(this.a);
    }

    public FollowUsPager getPager() {
        return this.a;
    }
}
