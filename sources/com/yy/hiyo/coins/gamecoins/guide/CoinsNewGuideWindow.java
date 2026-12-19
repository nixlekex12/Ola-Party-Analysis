package com.yy.hiyo.coins.gamecoins.guide;

import android.content.Context;
import android.view.KeyEvent;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;

/* JADX INFO: loaded from: classes5.dex */
public class CoinsNewGuideWindow extends DefaultWindow {
    public CoinsNewGuideWindow(Context r2, g0 r3) {
        super(r2, r3, "CoinsNewGuideWindow");
        setNeedFullScreen(true);
        CoinsNewGuideView r4 = new CoinsNewGuideView(r2);
        getBaseLayer().addView(r4);
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow, android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent r1) {
        return true;
    }
}
