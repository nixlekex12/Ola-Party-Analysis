package com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter;

import android.os.Bundle;
import android.os.Message;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class v implements a, com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a {

    @NotNull
    private com.yy.hiyo.mvp.base.h a;

    @NotNull
    private String b;

    @Nullable
    private p c;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.h d;
    private boolean e;

    public v(@NotNull com.yy.hiyo.mvp.base.h r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "tagId");
        this.a = r2;
        this.b = r3;
    }

    public static /* synthetic */ void e(v r0, Boolean r1) {
        o(r0, r1);
    }

    public static /* synthetic */ void f(v r0, List r1) {
        k(r0, r1);
    }

    public static /* synthetic */ void g(v r0, Boolean r1) {
        p(r0, r1);
    }

    public static /* synthetic */ void h(v r0, List r1) {
        n(r0, r1);
    }

    public static /* synthetic */ void i(com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.h r0, List r1) {
        m(r0, r1);
    }

    private final void j() {
        p r0 = new p(this.b);
        r0.c().j(this.a.G2(), new q(this));
        r0.f().j(this.a.G2(), new r(this));
        r0.d().j(this.a.G2(), new s(this));
        r0.e().j(this.a.G2(), new t(this));
        this.c = r0;
        r0.h();
    }

    private static final void k(v r2, final List r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        final com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.h r0 = r2.d;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r2.e == false) goto L8;
        if (r3 == null) goto L11;
        r0.setData(r3);
        return;
    L11:
        return;
    L8:
        com.yy.base.taskexecutor.u.X(new u(r0, r3), 200);
    }

    private static final void m(com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.h r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "$this_run");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.setData(r2);
    }

    private static final void n(v r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.h r3 = r1.d;
        if (r3 == null) goto L7;
        if (r2 == null) goto L8;
        r3.z3(r2);
        return;
    L8:
        return;
    }

    private static final void o(v r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        boolean r3 = r2.booleanValue();
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.h r4 = r1.d;
        if (r3 == false) goto L6;
        if (r4 == null) goto L9;
        r4.z3(kotlin.collections.r.m());
        return;
    L9:
        return;
    L6:
        if (r4 == null) goto L11;
        r4.showError();
        return;
    }

    private static final void p(v r0, Boolean r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.h r2 = r0.d;
        if (r2 == null) goto L6;
        r2.y3();
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter.a
    @Nullable
    public com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.b a() {
        this.d = new com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.h(this.a.getContext(), this);
        j();
        return this.d;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a
    public void b(long r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "tag_detail_list_pg_follow_click").p("tag_id", this.b).p("other_uid", String.valueOf(r4)).p("follow_enter_type", "31"));
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a
    public void c(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "id");
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.C0726a.a;
        Bundle r1 = new Bundle();
        r1.putString("bbs_post_detail_postid", r4);
        r1.putInt("bbs_post_detail_from", 3);
        r0.setData(r1);
        com.yy.framework.core.v.r().v(r0);
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a
    public void d(long r4) {
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(r4));
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
        r0.setSource(17);
        com.yy.framework.core.v.r().e(com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW, r0);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "tag_detail_list_pg_user_head_click").p("tag_id", this.b).p("other_uid", String.valueOf(r4)));
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter.a
    public void l() {
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a
    public void loadMore() {
        p r0 = this.c;
        if (r0 == null) goto L6;
        r0.g();
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter.a
    public void onDetached() {
        this.c = null;
        this.d = null;
        this.e = false;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter.a
    public void onPageHide() {
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter.a
    public void onPageShow() {
        this.e = true;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a
    public void refresh() {
        p r0 = this.c;
        if (r0 == null) goto L6;
        r0.h();
        return;
    }
}
