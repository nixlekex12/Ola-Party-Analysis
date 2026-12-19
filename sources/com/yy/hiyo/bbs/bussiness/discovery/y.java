package com.yy.hiyo.bbs.bussiness.discovery;

import android.view.View;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.hiyo.channel.module.recommend.v3.widget.HomeNestedScrollView;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class y extends CommonStatusLayout implements com.yy.appbase.common.event.d, com.yy.appbase.recommend.base.a, HomeNestedScrollView.a {

    @NotNull
    private final com.yy.hiyo.mvp.base.h a;
    private final int b;

    @NotNull
    private final DiscoverPeopleNewPage c;

    public y(@NotNull com.yy.hiyo.mvp.base.h r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super(r2.getContext());
        this.a = r2;
        this.b = r3;
        DiscoverPeopleNewPage r0 = new DiscoverPeopleNewPage(r2, r3);
        this.c = r0;
        r0.init();
    }

    @Override // com.yy.hiyo.channel.module.recommend.v3.widget.HomeNestedScrollView.a
    public void Na(boolean r1) {
        HomeNestedScrollView.a.C1494a.a(this, r1);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v3.widget.HomeNestedScrollView.a
    public void c5(boolean r1) {
    }

    @NotNull
    public final com.yy.hiyo.mvp.base.h getMvpContext() {
        return this.a;
    }

    @Override // com.yy.appbase.recommend.base.a
    @NotNull
    public View getView() {
        return this.c;
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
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
        this.c.hide();
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onPageShow() {
        this.c.show();
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onPageShown() {
        this.c.shown();
    }

    @Override // com.yy.appbase.recommend.base.a
    public void publishPost(@Nullable Object r1) {
        com.yy.appbase.recommend.base.a.C0758a.d(this, r1);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void refreshData(boolean r1) {
        this.c.refreshData();
    }

    @Override // com.yy.appbase.recommend.base.a
    public void refreshTabPage() {
        this.c.refreshData();
    }

    @Override // com.yy.appbase.recommend.base.a
    public void scrollTopRefresh(@Nullable kotlin.jvm.functions.n<? super Boolean, ? super Boolean, ? super Boolean, Unit> r2, boolean r3) {
        this.c.scrollTopRefresh(r2, r3);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void setRefreshCallback(@NotNull com.yy.appbase.recommend.base.b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.c.setRefreshCallback(r2);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void setSource(int r2) {
        this.c.setSource(r2);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void setUpdateText(@Nullable String r1) {
        com.yy.appbase.recommend.base.a.C0758a.j(this, r1);
    }
}
