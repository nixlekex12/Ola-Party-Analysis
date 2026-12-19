package com.yy.hiyo.bbs.bussiness.tag.square.v3;

import android.view.View;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.framework.core.a0;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.apm.pagespeed.PageSpeedMonitor;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.a1;
import com.yy.hiyo.bbs.base.bean.i1;
import com.yy.hiyo.bbs.base.callback.q;
import com.yy.hiyo.bbs.base.n;
import com.yy.hiyo.bbs.bussiness.common.CommonPostListView;
import com.yy.hiyo.bbs.bussiness.tag.square.c1;
import com.yy.hiyo.mvp.base.x;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class SquareNearbyTopicTypeView extends YYFrameLayout implements n {

    @NotNull
    private final c1 a;

    @NotNull
    private final CommonPostListView b;
    public Function1<? super Boolean, Unit> c;
    private long d;

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.tag.square.v3.guide.a f;

    public static final class a implements CommonPostListView.d {
        a() {
        }

        @Override // com.yy.hiyo.bbs.bussiness.common.CommonPostListView.d
        public boolean a() {
            return true;
        }
    }

    public static final class b implements q {
        final /* synthetic */ SquareNearbyTopicTypeView a;

        b(SquareNearbyTopicTypeView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.base.callback.q
        public void C() {
            q.a.b(this);
            this.a.getPostListView().showLoading();
            com.yy.appbase.recommend.base.a.C0758a.e(this.a, false, 1, null);
        }

        @Override // com.yy.hiyo.bbs.base.callback.q
        public void T() {
            q.a.d(this);
            this.a.getPostListView().showLoading();
            com.yy.appbase.recommend.base.a.C0758a.e(this.a, false, 1, null);
        }

        @Override // com.yy.hiyo.bbs.base.callback.q
        public void h() {
            q.a.a(this);
            this.a.loadMore(0);
        }

        @Override // com.yy.hiyo.bbs.base.callback.q
        public void i() {
            q.a.c(this);
            this.a.refreshData(true);
        }
    }

    public SquareNearbyTopicTypeView(@NotNull com.yy.hiyo.mvp.base.h r3, @NotNull c1 r4) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        Intrinsics.checkNotNullParameter(r4, "dataRepository");
        super(r3.getContext());
        this.a = r4;
        CommonPostListView r5 = new CommonPostListView(r3.getContext());
        this.b = r5;
        this.f = new com.yy.hiyo.bbs.bussiness.tag.square.v3.guide.a(r5.getListView(), 32);
        addView(r5);
        r5.setPostAttachType(32);
        r5.setEnterPostDetailParam(28);
        r5.setEnableRefresh(false);
        r5.setOuterCallback(new a());
        r5.setAutoActivityPause(false);
        r5.setCallback(new b(this));
        jc();
        hc();
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.tag.square.v3.guide.a gc(SquareNearbyTopicTypeView r0) {
        return r0.f;
    }

    private final void hc() {
        this.a.q().j(x.c.a(this), new com.yy.hiyo.mvp.base.a.b(new SquareNearbyTopicTypeView$initLoadMoreObserver$$inlined$observe$1(this)));
    }

    private final void jc() {
        this.a.r().j(x.c.a(this), new com.yy.hiyo.mvp.base.a.b(new SquareNearbyTopicTypeView$initRefreshObserver$$inlined$observe$1(this)));
    }

    @Override // com.yy.hiyo.bbs.base.n
    @Nullable
    public a1 getCurrTopic() {
        return null;
    }

    @NotNull
    public final Function1<Boolean, Unit> getOnRefreshEnd() {
        Function1 r0 = this.c;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("onRefreshEnd");
        return null;
    }

    @NotNull
    public final CommonPostListView getPostListView() {
        return this.b;
    }

    @Override // com.yy.appbase.recommend.base.a
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void loadMore(int r1) {
        this.a.t();
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onAttach(boolean r1) {
        this.b.showLoading();
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onPageHide() {
        v.r().e(com.yy.appbase.a.C0726a.p, Boolean.FALSE);
        this.b.hide();
        long r0 = System.currentTimeMillis() - this.d;
        b1.a.t1("", r0);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onPageShow() {
        v.r().e(com.yy.appbase.a.C0726a.p, Boolean.TRUE);
        com.yy.hiyo.bbs.base.service.d r0 = (com.yy.hiyo.bbs.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.d.class);
        if (r0 == null) goto L5;
        r0.Oi(new i1(this.a.s()));
    L5:
        this.b.show();
        this.d = System.currentTimeMillis();
        b1.a.s1();
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onPageShown() {
        n.a.c(this);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void publishPost(@Nullable Object r1) {
        n.a.d(this, r1);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void refreshData(boolean r2) {
        this.a.v(r2);
        PageSpeedMonitor.a.e("friend_square");
    }

    @Override // com.yy.appbase.recommend.base.a
    public void refreshTabPage() {
        com.yy.appbase.recommend.base.a.C0758a.e(this, false, 1, null);
        z.i().l(y.a(a0.X));
    }

    @Override // com.yy.appbase.recommend.base.a
    public void scrollTopRefresh(@Nullable kotlin.jvm.functions.n<? super Boolean, ? super Boolean, ? super Boolean, Unit> r2, boolean r3) {
        this.b.g1(r2, r3);
    }

    public final void setOnRefreshEnd(@NotNull Function1<? super Boolean, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    @Override // com.yy.appbase.recommend.base.a
    public void setRefreshCallback(@NotNull com.yy.appbase.recommend.base.b r1) {
        n.a.f(this, r1);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void setSource(int r1) {
        n.a.g(this, r1);
    }

    @Override // com.yy.hiyo.bbs.base.n
    public void setSquareToTargetTopicTab(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "topicId");
    }

    @Override // com.yy.appbase.recommend.base.a
    public void setUpdateText(@Nullable String r1) {
        n.a.h(this, r1);
    }
}
