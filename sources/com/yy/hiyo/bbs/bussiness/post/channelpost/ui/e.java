package com.yy.hiyo.bbs.bussiness.post.channelpost.ui;

import android.content.Context;
import android.view.View;
import com.yy.base.memoryrecycle.views.YYView;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements com.yy.appbase.recommend.base.a {

    @NotNull
    private final YYView a;

    public e(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = new YYView(r2);
    }

    @Override // com.yy.appbase.recommend.base.a
    @NotNull
    public View getView() {
        return this.a;
    }

    @Override // com.yy.appbase.recommend.base.a
    public void loadMore(int r1) {
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onAttach(boolean r1) {
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onPageHide() {
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onPageShow() {
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onPageShown() {
        com.yy.appbase.recommend.base.a.C0758a.c(this);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void publishPost(@Nullable Object r1) {
        com.yy.appbase.recommend.base.a.C0758a.d(this, r1);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void refreshData(boolean r1) {
    }

    @Override // com.yy.appbase.recommend.base.a
    public void refreshTabPage() {
    }

    @Override // com.yy.appbase.recommend.base.a
    public void scrollTopRefresh(@Nullable kotlin.jvm.functions.n<? super Boolean, ? super Boolean, ? super Boolean, Unit> r1, boolean r2) {
    }

    @Override // com.yy.appbase.recommend.base.a
    public void setRefreshCallback(@NotNull com.yy.appbase.recommend.base.b r1) {
        com.yy.appbase.recommend.base.a.C0758a.h(this, r1);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void setSource(int r1) {
        com.yy.appbase.recommend.base.a.C0758a.i(this, r1);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void setUpdateText(@Nullable String r1) {
        com.yy.appbase.recommend.base.a.C0758a.j(this, r1);
    }
}
