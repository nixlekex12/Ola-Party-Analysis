package com.yy.im.ui.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.g;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.memoryrecycle.views.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class PlaceHolderView extends YYView {
    private boolean f;

    public PlaceHolderView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3);
        setWillNotDraw(true);
    }

    public PlaceHolderView(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
        setWillNotDraw(true);
    }

    private final void c(View r3, ViewGroup r4) {
        r3.setId(getId());
        int r0 = r4.indexOfChild(this);
        r4.removeViewInLayout(this);
        ViewGroup.LayoutParams r1 = getLayoutParams();
        if (r1 == null) goto L5;
        r4.addView(r3, r0, r1);
        return;
    L5:
        r4.addView(r3, r0);
    }

    public final void b(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
        boolean r0 = this.f;
        if (r0 == true) goto L5;
    L9:
        if (r0 == true) goto L18;
        this.f = true;
        if ((getParent() instanceof ViewGroup) == false) goto L14;
        ViewParent r1 = getParent();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");
        c(r4, (ViewGroup) r1);
        return;
    L14:
        if (g.f == true) goto L17;
        return;
    L17:
        throw new RuntimeException("没有 parent 无法把 " + r4 + " 添加到 view tree");
    L18:
        return;
    L5:
        if (g.f == false) goto L9;
        throw new IllegalStateException("只能inflate 一次");
    }

    @Override // android.view.View
    protected void dispatchDraw(@NotNull Canvas r2) {
        Intrinsics.checkNotNullParameter(r2, "canvas");
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(@NotNull Canvas r2) {
        Intrinsics.checkNotNullParameter(r2, "canvas");
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View
    protected void onMeasure(int r1, int r2) {
        setMeasuredDimension(0, 0);
    }
}
