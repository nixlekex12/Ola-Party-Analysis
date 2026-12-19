package com.yy.im.module.room;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.im.chatim.OfficialContext;

/* JADX INFO: loaded from: classes9.dex */
public class OfficialMessageWindow extends DefaultWindow {
    private r a;
    private int b;
    private int c;

    public OfficialMessageWindow(Context r12, g0 r13, com.yy.im.module.room.callback.d r14, j r15, long r16, OfficialContext r18, boolean r19) {
        super(r12, r13, "OfficialMessage");
        this.a = new r(r12, r13, r14, r15, r16, r18, r19);
        getBaseLayer().addView(this.a);
        setEnableSwipeGesture(true);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent r2) {
        if (r2.getAction() != 0) goto L6;
        this.b = (int) r2.getRawY();
        this.c = (int) r2.getRawX();
    L6:
        return super.dispatchTouchEvent(r2);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        return this.a;
    }

    public r getPager() {
        return this.a;
    }

    public int getTouchDownX() {
        return this.c;
    }

    public int getTouchDownY() {
        return this.b;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        setSoftInputMode(16);
    }
}
