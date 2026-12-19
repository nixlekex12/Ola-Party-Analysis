package com.yy.hiyo.bbs.home.tab;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import com.yy.appbase.common.event.d;
import com.yy.appbase.recommend.base.b;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.bbs.home.ui.NewDiscoveryFollowPage;
import com.yy.hiyo.channel.module.recommend.v3.widget.HomeNestedScrollView;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ViewConstructor"})
public final class a extends CommonStatusLayout implements d, com.yy.appbase.recommend.base.a, HomeNestedScrollView.a {

    @NotNull
    private final com.yy.hiyo.bbs.base.view.a a;

    public a(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        this.a = new NewDiscoveryFollowPage(r3, -1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v3.widget.HomeNestedScrollView.a
    public void Na(boolean r1) {
        HomeNestedScrollView.a.C1494a.a(this, r1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v3.widget.HomeNestedScrollView.a
    public void c5(boolean r1) {
    }

    @Override // com.yy.appbase.recommend.base.a
    @NotNull
    public View getView() {
        return this.a;
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.appbase.common.event.d
    public boolean interceptEvent(@NotNull com.yy.appbase.common.event.a r1, @Nullable Map<String, ? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r1, "event");
        return false;
    }

    @Override // com.yy.appbase.recommend.base.a
    public void loadMore(int r1) {
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onAttach(boolean r1) {
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onPageHide() {
        this.a.hide();
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onPageShow() {
        this.a.show();
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onPageShown() {
        this.a.shown();
    }

    @Override // com.yy.appbase.recommend.base.a
    public void publishPost(@Nullable Object r2) {
        com.yy.appbase.recommend.base.a.C0758a.d(this, r2);
        this.a.publishPost(r2);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void refreshData(boolean r1) {
        this.a.i();
    }

    @Override // com.yy.appbase.recommend.base.a
    public void refreshTabPage() {
        this.a.i();
    }

    @Override // com.yy.appbase.recommend.base.a
    public void scrollTopRefresh(@Nullable n<? super Boolean, ? super Boolean, ? super Boolean, Unit> r2, boolean r3) {
        this.a.scrollTopRefresh(r2, r3);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void setRefreshCallback(@NotNull b r1) {
        com.yy.appbase.recommend.base.a.C0758a.h(this, r1);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void setSource(int r1) {
        com.yy.appbase.recommend.base.a.C0758a.i(this, r1);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void setUpdateText(@Nullable String r2) {
        this.a.setUpdateText(r2);
    }
}
