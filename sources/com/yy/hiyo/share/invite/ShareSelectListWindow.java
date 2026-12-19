package com.yy.hiyo.share.invite;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;

/* JADX INFO: loaded from: classes9.dex */
public class ShareSelectListWindow extends DefaultWindow {
    private a a;
    private d b;

    public ShareSelectListWindow(Context r2, g0 r3, a r4) {
        super(r2, r3, "ShareSelectList");
        this.a = r4;
        uc();
    }

    private void uc() {
        this.b = new d(getContext(), this.a);
        getBaseLayer().addView(this.b);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        d r0 = this.b;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.getOffsetView();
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
