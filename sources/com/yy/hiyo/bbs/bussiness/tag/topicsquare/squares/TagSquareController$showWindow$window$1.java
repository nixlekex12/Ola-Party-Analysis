package com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.bbs.base.bean.FromType;
import com.yy.hiyo.bbs.base.bean.b1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class TagSquareController$showWindow$window$1 extends DefaultWindow implements com.yy.appbase.room.b {
    final /* synthetic */ TagSquareModule a;
    final /* synthetic */ b1 b;

    TagSquareController$showWindow$window$1(TagSquareModule r1, TagSquareController r2, b1 r3, Context r4) {
        this.a = r1;
        this.b = r3;
        Intrinsics.f(r4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        super((FragmentActivity) r4, r2, "TagSquare");
        setBackgroundColor(-1);
        ViewGroup r5 = getBaseLayer();
        if (r5 == null) goto L6;
        r5.addView(r1.f());
        return;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @NotNull
    public View getNeedOffsetView() {
        return this.a.f();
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
    public void onDetached() {
        super.onDetached();
        this.a.g();
    }

    @Override // com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        this.a.h();
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        this.a.i();
    }

    @Override // com.yy.appbase.room.b
    public boolean s7() {
        if (this.b.c() != FromType.CHANNEL_SETTING) goto L5;
        return true;
    L5:
        return false;
    }
}
