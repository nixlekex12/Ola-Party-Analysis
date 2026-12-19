package com.yy.hiyo.relation.blacklist.ui;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.yy.framework.core.ui.DefaultWindow;

/* JADX INFO: loaded from: classes9.dex */
public class BlacklistWindow extends DefaultWindow {
    private g a;

    public BlacklistWindow(Context r2, e r3) {
        super(r2, r3, "Blacklist");
        this.a = new g(r2, r3);
        getBaseLayer().addView(this.a);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        return this.a;
    }

    public g getPager() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }
}
