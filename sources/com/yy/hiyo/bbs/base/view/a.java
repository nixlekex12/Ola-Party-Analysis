package com.yy.hiyo.bbs.base.view;

import android.content.Context;
import android.view.View;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.bbs.base.bean.a1;
import com.yy.hiyo.bbs.base.callback.q;
import com.yy.hiyo.bbs.base.m;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a extends com.yy.architecture.a implements m, q {
    public a(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void C() {
        q.a.b(this);
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void T() {
        q.a.d(this);
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void disableRefresh() {
        m.a.a(this);
    }

    @Override // com.yy.hiyo.bbs.base.m
    @Nullable
    public abstract /* synthetic */ a1 getCurrTopic();

    @Override // com.yy.hiyo.bbs.base.m
    @NotNull
    public abstract /* synthetic */ View getView();

    @Override // com.yy.architecture.a, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void h() {
        q.a.a(this);
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void i() {
        q.a.c(this);
    }

    public abstract void publishPost(@Nullable Object r1);

    @Override // com.yy.hiyo.bbs.base.m
    public void refreshData() {
        m.a.b(this);
    }

    public abstract void setRefreshEnable(boolean r1);

    public abstract void setUpdateText(@Nullable String r1);
}
