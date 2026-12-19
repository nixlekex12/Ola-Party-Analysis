package com.yy.hiyo.bbs.me;

import android.content.Context;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.apm.pagespeed.PageSpeedMonitor;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.i1;
import com.yy.hiyo.bbs.bussiness.common.CommonPostListView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class MeSquareAllTopicTypeView extends YYFrameLayout {

    @NotNull
    private final l a;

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

    public static final class b implements com.yy.hiyo.bbs.base.callback.q {
        final /* synthetic */ MeSquareAllTopicTypeView a;

        b(MeSquareAllTopicTypeView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.base.callback.q
        public void C() {
            com.yy.hiyo.bbs.base.callback.q.a.b(this);
            MeSquareAllTopicTypeView.jc(this.a).showLoading();
            this.a.refreshData(false);
        }

        @Override // com.yy.hiyo.bbs.base.callback.q
        public void T() {
            com.yy.hiyo.bbs.base.callback.q.a.d(this);
            MeSquareAllTopicTypeView.jc(this.a).showLoading();
            this.a.refreshData(false);
        }

        @Override // com.yy.hiyo.bbs.base.callback.q
        public void h() {
            com.yy.hiyo.bbs.base.callback.q.a.a(this);
            MeSquareAllTopicTypeView.gc(this.a).t();
        }

        @Override // com.yy.hiyo.bbs.base.callback.q
        public void i() {
            com.yy.hiyo.bbs.base.callback.q.a.c(this);
            this.a.refreshData(true);
        }
    }

    public MeSquareAllTopicTypeView(@NotNull Context r3, @NotNull l r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "dataRepository");
        super(r3);
        this.a = r4;
        CommonPostListView r5 = new CommonPostListView(r3);
        this.b = r5;
        this.f = new com.yy.hiyo.bbs.bussiness.tag.square.v3.guide.a(r5.getListView(), 2);
        addView(r5);
        r5.setPostAttachType(2);
        r5.setEnterPostDetailParam(2);
        r5.setEnableRefresh(false);
        r5.setOuterCallback(new a());
        r5.setAutoActivityPause(false);
        r5.setCallback(new b(this));
        mc();
        lc();
    }

    public static final /* synthetic */ l gc(MeSquareAllTopicTypeView r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.tag.square.v3.guide.a hc(MeSquareAllTopicTypeView r0) {
        return r0.f;
    }

    public static final /* synthetic */ CommonPostListView jc(MeSquareAllTopicTypeView r0) {
        return r0.b;
    }

    private final void lc() {
        this.a.q().j(com.yy.hiyo.mvp.base.x.c.a(this), new com.yy.hiyo.mvp.base.a.l(new MeSquareAllTopicTypeView$initLoadMoreObserver$$inlined$observe$1(this)));
    }

    private final void mc() {
        this.a.r().j(com.yy.hiyo.mvp.base.x.c.a(this), new com.yy.hiyo.mvp.base.a.l(new MeSquareAllTopicTypeView$initRefreshObserver$$inlined$observe$1(this)));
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

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void onAttach() {
        this.b.showLoading();
    }

    public final void onPageHide() {
        com.yy.framework.core.v.r().e(com.yy.appbase.a.C0726a.p, Boolean.FALSE);
        this.b.hide();
        long r0 = System.currentTimeMillis() - this.d;
        b1.a.t1("", r0);
    }

    public final void onPageShow() {
        com.yy.framework.core.v.r().e(com.yy.appbase.a.C0726a.p, Boolean.TRUE);
        com.yy.hiyo.bbs.base.service.d r0 = (com.yy.hiyo.bbs.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.d.class);
        if (r0 == null) goto L5;
        r0.Oi(new i1(this.a.s()));
    L5:
        this.b.show();
        this.d = System.currentTimeMillis();
        b1.a.s1();
    }

    public final void pc(boolean r3) {
        this.b.g1(null, r3);
    }

    public final void refreshData(boolean r2) {
        this.a.v(r2);
        PageSpeedMonitor.a.e("friend_square");
    }

    public final void setOnRefreshEnd(@NotNull Function1<? super Boolean, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }
}
