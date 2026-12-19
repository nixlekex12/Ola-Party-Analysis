package com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter;

import android.os.Bundle;
import android.os.Message;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class o implements a, com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a {

    @NotNull
    private com.yy.hiyo.mvp.base.h a;

    @NotNull
    private String b;
    private int c;

    @Nullable
    private d d;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.e e;
    private boolean f;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.b g;

    public o(@NotNull com.yy.hiyo.mvp.base.h r2, @NotNull String r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "tagId");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public static /* synthetic */ void e(o r0, List r1) {
        q(r0, r1);
    }

    public static /* synthetic */ void f(o r0, Boolean r1) {
        x(r0, r1);
    }

    public static /* synthetic */ void g(com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.e r0, List r1) {
        u(r0, r1);
    }

    public static /* synthetic */ void h(o r0, List r1) {
        v(r0, r1);
    }

    public static /* synthetic */ void i(o r0, Boolean r1) {
        w(r0, r1);
    }

    public static /* synthetic */ void j(o r0, String r1) {
        s(r0, r1);
    }

    public static /* synthetic */ void k(o r0, com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.c r1) {
        z(r0, r1);
    }

    public static /* synthetic */ void m(o r0, com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.c r1) {
        y(r0, r1);
    }

    public static /* synthetic */ void n(o r0, List r1) {
        r(r0, r1);
    }

    public static /* synthetic */ void o(o r0, List r1) {
        t(r0, r1);
    }

    private final void p() {
        d r0 = new d(this.b, this.c);
        r0.e().j(this.a.G2(), new e(this));
        r0.i().j(this.a.G2(), new f(this));
        r0.f().j(this.a.G2(), new g(this));
        r0.g().j(this.a.G2(), new h(this));
        r0.j().j(this.a.G2(), new i(this));
        r0.d().j(this.a.G2(), new j(this));
        r0.h().j(this.a.G2(), new k(this));
        this.d = r0;
        r0.l();
    }

    private static final void q(final o r1, final List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.e != null) goto L5;
        return;
    L5:
        if (r1.f == false) goto L10;
        if (r2 == null) goto L13;
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.b r3 = r1.g;
        if (r3 == null) goto L14;
        r3.c(r2);
        return;
    L14:
        return;
    L13:
        return;
    L10:
        com.yy.base.taskexecutor.u.X(new l(r1, r2), 200);
    }

    private static final void r(o r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.b r3 = r1.g;
        if (r3 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r3.c(r2);
        return;
    }

    private static final void s(o r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.e == null) goto L8;
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.b r3 = r1.g;
        if (r3 == null) goto L9;
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r3.b(r2);
        return;
    L9:
        return;
    }

    private static final void t(o r2, final List r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        final com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.e r0 = r2.e;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r2.f == false) goto L8;
        if (r3 == null) goto L11;
        r0.setData(r3);
        return;
    L11:
        return;
    L8:
        com.yy.base.taskexecutor.u.X(new m(r0, r3), 200);
    }

    private static final void u(com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.e r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "$this_run");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.setData(r2);
    }

    private static final void v(o r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.e r3 = r1.e;
        if (r3 == null) goto L7;
        if (r2 == null) goto L8;
        r3.z3(r2);
        return;
    L8:
        return;
    }

    private static final void w(o r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        boolean r3 = r2.booleanValue();
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.e r4 = r1.e;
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

    private static final void x(o r0, Boolean r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.e r2 = r0.e;
        if (r2 == null) goto L6;
        r2.y3();
        return;
    }

    private static final void y(final o r1, final com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.c r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.e != null) goto L5;
        return;
    L5:
        if (r1.f == false) goto L10;
        if (r2 == null) goto L13;
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.b r0 = r1.g;
        if (r0 == null) goto L14;
        r0.a(r2, r1.c);
        return;
    L14:
        return;
    L13:
        return;
    L10:
        com.yy.base.taskexecutor.u.X(new n(r1, r2), 200);
    }

    private static final void z(o r2, com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.c r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.b r0 = r2.g;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r0.a(r3, r2.c);
        return;
    }

    public final void A(@NotNull com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.g = r2;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter.a
    @Nullable
    public com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.b a() {
        this.e = new com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.e(this.a.getContext(), this.c, this);
        p();
        return this.e;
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
        d r0 = this.d;
        if (r0 == null) goto L6;
        r0.k();
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter.a
    public void onDetached() {
        this.d = null;
        this.e = null;
        this.f = false;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter.a
    public void onPageHide() {
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter.a
    public void onPageShow() {
        this.f = true;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback.a
    public void refresh() {
        d r0 = this.d;
        if (r0 == null) goto L6;
        r0.l();
        return;
    }
}
