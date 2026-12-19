package com.yy.hiyo.login.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.View;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.hiyo.login.bean.LoginSmallIconInfo;

/* JADX INFO: loaded from: classes8.dex */
public class LoginIconsContainer extends YYLinearLayout {
    public LoginIconsContainer(Context r1) {
        super(r1);
    }

    public LoginIconsContainer(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public LoginIconsContainer(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r2) {
        super.dispatchDraw(r2);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        m.e("LoginIconsContainer", e);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.View
    public void draw(Canvas r2) {
        super.draw(r2);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        m.e("LoginIconsContainer", e);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas r6, View r7, long r8) {
    L17:
        e = move-exception;
        com.yy.base.crash.b.f(this, "com.yy.hiyo.login.view.LoginIconsContainer#drawChild", e);
        return false;
    L4:
        if ((r7.getBackground() instanceof BitmapDrawable) == false) goto L15;
        Bitmap r1 = ((BitmapDrawable) r7.getBackground()).getBitmap();     // Catch: Exception -> L17
        if (r1 == null) goto L15;
        if (r1.isRecycled() == false) goto L15;
        m.e("LoginIconsContainer", new RuntimeException("LoginIconsContainer drawChild: " + r7.toString()));     // Catch: Exception -> L17
        if ((r7 instanceof LoginSmallBtn) == false) goto L15;
        LoginSmallIconInfo r2 = ((LoginSmallBtn) r7).getData();     // Catch: Exception -> L17
        if (r2 == null) goto L14;
        r7.setBackgroundResource(r2.a);     // Catch: Exception -> L17
        goto L15
    L14:
        r7.setBackgroundResource(0);     // Catch: Exception -> L17
    L15:
        return super.drawChild(r6, r7, r8);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
