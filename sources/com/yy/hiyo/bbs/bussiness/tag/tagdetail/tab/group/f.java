package com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.group;

import android.os.Message;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.g1;
import com.yy.hiyo.bbs.bussiness.tag.bean.u;
import com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.TagDetailTabModel;
import com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.p;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.mvp.base.h;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends p implements g {

    @Nullable
    private GroupListPage p;

    @Nullable
    private String q;
    private int r;

    public f(@NotNull h r11, @NotNull String r12, int r13, @Nullable TagBean r14, @Nullable UserInfoKS r15) {
        Intrinsics.checkNotNullParameter(r11, "mvpContext");
        Intrinsics.checkNotNullParameter(r12, "tagId");
        super(r11, r12, r13, r14, r15, null, 32, null);
        this.r = EnterParam.e.h;
    }

    public static /* synthetic */ void G(f r0, u r1) {
        J(r0, r1);
    }

    public static /* synthetic */ void H(GroupListPage r0, u r1) {
        K(r0, r1);
    }

    public static /* synthetic */ void I(f r0, u r1) {
        L(r0, r1);
    }

    private static final void J(f r2, final u r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 == null) goto L14;
        final GroupListPage r0 = r2.p;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r3.a().isEmpty() == false) goto L10;
        r0.showNoData();
        return;
    L10:
        if (r2.o() == true) goto L12;
        com.yy.base.taskexecutor.u.X(new e(r0, r3), 200);
        return;
    L12:
        r0.setData(r3.a());
        return;
    }

    private static final void K(GroupListPage r1, u r2) {
        Intrinsics.checkNotNullParameter(r1, "$this_run");
        Intrinsics.checkNotNullParameter(r2, "$pageData");
        r1.setData(r2.a());
    }

    private static final void L(f r1, u r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L8;
        GroupListPage r3 = r1.p;
        if (r3 == null) goto L9;
        r3.jc(r2.a());
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.group.g
    public void P1(@NotNull com.yy.appbase.recommend.bean.c r7, boolean r8) {
        Intrinsics.checkNotNullParameter(r7, "channel");
        this.q = r7.getId();
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        EnterParam r1 = EnterParam.obtain(r7.getId(), this.r);
        r1.entryInfo = new EntryInfo(FirstEntType.FRIENDS, "1", "5");
        r1.joinChannel = r8;
        r1.joinMemberFrom = "61";
        r0.obj = r1;
        v.r().v(r0);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "tag_detail_tab_group_click").p("tag_id", q()).p("room_id", r7.getId()));
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.p, com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c
    public void l() {
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.a
    public void loadMore() {
        TagDetailTabModel r0 = n();
        if (r0 == null) goto L6;
        r0.v();
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.p, com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c
    public void onDetached() {
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.p, com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c
    public void onPageHide() {
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.p, com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c
    public void onPageShow() {
        GroupListPage r0 = this.p;
        if (r0 == null) goto L6;
        r0.onShown();
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.p
    protected void s() {
        a r0 = new a(r(), k());
        r0.w(q());
        com.yy.hiyo.bbs.base.service.d r1 = (com.yy.hiyo.bbs.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.d.class);
        if (r1 == null) goto L5;
        boolean r2 = r1.iz(new g1(q()));
    L6:
        r0.x(r2);
        r0.p().j(p().G2(), new c(this));
        r0.n().j(p().G2(), new d(this));
        TagDetailTabModel.t(r0, q(), false, 2, null);
        A(r0);
        return;
    L5:
        r2 = true;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.group.g
    public void u0() {
        if (this.q == null) goto L9;
        long r0 = com.yy.appbase.account.b.n();
        boolean r1 = ((l) ServiceManagerProxy.c().U(l.class)).tm(this.q).t3().x4(r0);
        GroupListPage r2 = this.p;
        if (r2 == null) goto L7;
        r2.lc(this.q, r1);
    L7:
        this.q = null;
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.p
    @Nullable
    public com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.b w() {
        this.p = new GroupListPage(p().getContext(), this);
        s();
        return this.p;
    }
}
