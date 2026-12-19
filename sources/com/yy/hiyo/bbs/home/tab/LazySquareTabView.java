package com.yy.hiyo.bbs.home.tab;

import android.view.View;
import com.yy.appbase.recommend.base.b;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.bbs.base.bean.a1;
import com.yy.hiyo.bbs.base.n;
import com.yy.hiyo.mvp.base.h;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class LazySquareTabView implements n {

    @NotNull
    private final h a;

    @NotNull
    private final j<com.yy.appbase.recommend.base.a> b;

    @NotNull
    private final j c;
    private boolean d;

    /* JADX WARN: Multi-variable type inference failed */
    public LazySquareTabView(@NotNull h r2, @NotNull j<? extends com.yy.appbase.recommend.base.a> r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "real");
        this.a = r2;
        this.b = r3;
        this.c = k.b(new LazySquareTabView$container$2(this));
    }

    private final YYFrameLayout a() {
        return (YYFrameLayout) this.c.getValue();
    }

    private final com.yy.appbase.recommend.base.a c() {
        if (this.b.isInitialized() == true) goto L8;
        com.yy.appbase.recommend.base.a r0 = this.b.getValue();
        a().addView(r0.getView(), -1, -1);
        if (this.d == false) goto L8;
        r0.onAttach(false);
    L8:
        return this.b.getValue();
    }

    @NotNull
    public final h b() {
        return this.a;
    }

    @Override // com.yy.hiyo.bbs.base.n
    @Nullable
    public a1 getCurrTopic() {
        if ((this.b.getValue() instanceof n) == false) goto L6;
        com.yy.appbase.recommend.base.a r0 = this.b.getValue();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.ISquareTabView");
        return ((n) r0).getCurrTopic();
    L6:
        return null;
    }

    @Override // com.yy.appbase.recommend.base.a
    @NotNull
    public View getView() {
        return a();
    }

    @Override // com.yy.appbase.recommend.base.a
    public void loadMore(int r2) {
        if (this.b.isInitialized() == false) goto L8;
        com.yy.appbase.recommend.base.a r0 = this.b.getValue();
        if (r0 == null) goto L9;
        r0.loadMore(r2);
        return;
    L9:
        return;
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onAttach(boolean r2) {
        if (this.b.isInitialized() == false) goto L5;
        this.b.getValue().onAttach(r2);
        return;
    L5:
        this.d = true;
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onPageHide() {
        if (this.b.isInitialized() == false) goto L6;
        this.b.getValue().onPageHide();
        return;
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onPageShow() {
        c().onPageShow();
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onPageShown() {
        c().onPageShown();
    }

    @Override // com.yy.appbase.recommend.base.a
    public void publishPost(@Nullable Object r2) {
        n.a.d(this, r2);
        if (this.b.isInitialized() == false) goto L6;
        this.b.getValue().publishPost(r2);
        return;
    }

    @Override // com.yy.appbase.recommend.base.a
    public void refreshData(boolean r4) {
        if (this.b.isInitialized() == false) goto L6;
        com.yy.appbase.recommend.base.a.C0758a.e(this.b.getValue(), false, 1, null);
        return;
    }

    @Override // com.yy.appbase.recommend.base.a
    public void refreshTabPage() {
        if (this.b.isInitialized() == false) goto L6;
        this.b.getValue().refreshTabPage();
        return;
    }

    @Override // com.yy.appbase.recommend.base.a
    public void scrollTopRefresh(@Nullable kotlin.jvm.functions.n<? super Boolean, ? super Boolean, ? super Boolean, Unit> r2, boolean r3) {
        if (this.b.isInitialized() == false) goto L8;
        com.yy.appbase.recommend.base.a r0 = this.b.getValue();
        if (r0 == null) goto L9;
        r0.scrollTopRefresh(r2, r3);
        return;
    L9:
        return;
    }

    @Override // com.yy.appbase.recommend.base.a
    public void setRefreshCallback(@NotNull b r1) {
        n.a.f(this, r1);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void setSource(int r2) {
        c().setSource(r2);
    }

    @Override // com.yy.hiyo.bbs.base.n
    public void setSquareToTargetTopicTab(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "topicId");
        if ((this.b.getValue() instanceof n) == false) goto L6;
        com.yy.appbase.recommend.base.a r0 = this.b.getValue();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.ISquareTabView");
        ((n) r0).setSquareToTargetTopicTab(r3);
        return;
    }

    @Override // com.yy.appbase.recommend.base.a
    public void setUpdateText(@Nullable String r1) {
        n.a.h(this, r1);
    }
}
