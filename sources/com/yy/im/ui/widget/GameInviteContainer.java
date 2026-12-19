package com.yy.im.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes9.dex */
public class GameInviteContainer extends YYRelativeLayout {
    MessageGameLayout.c a;

    public GameInviteContainer(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        MessageGameLayout.c r5 = this.a;
        if (r5 == null) goto L6;
        r5.a(r2);
        return;
    }

    public void setInviteLayoutSizeChangeListener(MessageGameLayout.c r1) {
        this.a = r1;
    }
}
