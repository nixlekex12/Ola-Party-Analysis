package com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.e0;
import com.yy.hiyo.bbs.base.bean.g1;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.w0;
import com.yy.hiyo.bbs.base.bean.x0;
import com.yy.hiyo.bbs.bussiness.tag.bean.u;
import com.yy.hiyo.bbs.bussiness.tag.tagdetail.filter.PostFilterParam;
import com.yy.hiyo.bbs.bussiness.tag.tagdetail.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class p implements c, com.yy.hiyo.bbs.bussiness.tag.tagdetail.a {

    @NotNull
    private com.yy.hiyo.mvp.base.h a;

    @NotNull
    private final String b;
    private final int c;

    @Nullable
    private final TagBean d;

    @Nullable
    private final UserInfoKS f;

    @Nullable
    private w0 g;

    @Nullable
    private TagDetailTabModel h;

    @Nullable
    private TagDetailTabPage i;
    private boolean j;

    @Nullable
    private d k;

    @Nullable
    private u<e0> l;
    private boolean m;
    private boolean n;

    @NotNull
    private final androidx.lifecycle.u<u<e0>> o;

    public static final class a implements com.yy.appbase.permission.helper.a {
        a() {
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
        }
    }

    public p(@NotNull com.yy.hiyo.mvp.base.h r2, @NotNull String r3, int r4, @Nullable TagBean r5, @Nullable UserInfoKS r6, @Nullable w0 r7) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "tagId");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.f = r6;
        this.g = r7;
        if (r4 != 2) goto L11;
        x0 r8 = x0.a;
        if (r5 == null) goto L7;
        long r9 = r5.getMode();
    L9:
        if (r8.a(r9, 32) == false) goto L11;
        boolean r10 = true;
    L12:
        this.n = r10;
        this.o = new l(this);
        return;
    L7:
        r9 = 0;
    L11:
        r10 = false;
        goto L12
    }

    public /* synthetic */ p(com.yy.hiyo.mvp.base.h r8, String r9, int r10, TagBean r11, UserInfoKS r12, w0 r13, int r14, DefaultConstructorMarker r15) {
        if ((r14 & 32) == 0) goto L5;
        r13 = null;
    L5:
        this(r8, r9, r10, r11, r12, r13);
    }

    private final void D(final u<e0> r5) {
        final TagDetailTabPage r0 = this.i;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r5.a().isEmpty() == false) goto L8;
        r0.N3();
        return;
    L8:
        if (this.j == true) goto L10;
        com.yy.base.taskexecutor.u.X(new o(r0, r5), 200);
        return;
    L10:
        r0.M3(r5.a(), r5.b().e());
    }

    private static final void E(TagDetailTabPage r1, u r2) {
        Intrinsics.checkNotNullParameter(r1, "$this_run");
        Intrinsics.checkNotNullParameter(r2, "$pageData");
        r1.M3(r2.a(), r2.b().e());
    }

    public static /* synthetic */ void c(p r0, j0 r1) {
        u(r0, r1);
    }

    public static /* synthetic */ void d(p r0, u r1) {
        t(r0, r1);
    }

    public static /* synthetic */ void e(p r0, u r1) {
        v(r0, r1);
    }

    public static /* synthetic */ void f(TagDetailTabPage r0, u r1) {
        E(r0, r1);
    }

    public static /* synthetic */ void g(Activity r0) {
        i(r0);
    }

    private final void h(final Activity r2) {
        com.yy.base.taskexecutor.u.q(new k(r2));
    }

    private static final void i(Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "$activity");
        if (com.yy.appbase.permission.helper.e.v(r2) == false) goto L5;
        return;
    L5:
        com.yy.appbase.permission.helper.e.H(r2, new a(), true);
    }

    private static final void t(p r1, u r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L6;
        r1.D(r2);
        return;
    }

    private static final void u(p r1, j0 r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L8;
        d r3 = r1.k;
        if (r3 == null) goto L9;
        r3.a(r2);
        return;
    L9:
        return;
    }

    private static final void v(p r1, u r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L8;
        TagDetailTabPage r3 = r1.i;
        if (r3 == null) goto L9;
        r3.K3(r2.a(), r2.b().e());
        return;
    L9:
        return;
    }

    protected final void A(@Nullable TagDetailTabModel r1) {
        this.h = r1;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void Ac() {
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void Aw(long r1) {
    }

    protected final void B(boolean r1) {
        this.j = r1;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void C() {
        TagDetailTabModel r0 = this.h;
        if (r0 == null) goto L6;
        TagDetailTabModel.t(r0, this.b, false, 2, null);
        return;
    }

    public final void F(@NotNull d r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.k = r2;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void G0() {
        d r0 = this.k;
        if (r0 == null) goto L6;
        r0.c();
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void N9(boolean r1) {
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void T() {
        TagDetailTabModel r0 = this.h;
        if (r0 == null) goto L6;
        TagDetailTabModel.t(r0, this.b, false, 2, null);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void aK() {
        TagDetailTabModel r0 = this.h;
        if (r0 == null) goto L6;
        r0.v();
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void d4(boolean r2) {
        if (r2 == false) goto L5;
        Context r3 = this.a.getContext();
        Intrinsics.f(r3, "null cannot be cast to non-null type android.app.Activity");
        h((Activity) r3);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void f9() {
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void gF() {
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void gz(@NotNull PostFilterParam r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        TagDetailTabModel r0 = this.h;
        if (r0 == null) goto L6;
        r0.z(r2);
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void ij() {
    }

    @Nullable
    protected final d j() {
        return this.k;
    }

    @Nullable
    public final TagBean k() {
        return this.d;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c
    public void l() {
        this.m = false;
    }

    @Nullable
    protected final u<e0> m() {
        return this.l;
    }

    @Nullable
    protected final TagDetailTabModel n() {
        return this.h;
    }

    protected final boolean o() {
        return this.j;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void onBack() {
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c
    public void onDetached() {
        TagDetailTabModel r0 = this.h;
        if (r0 == null) goto L7;
        t<u<e0>> r1 = r0.n();
        if (r1 == null) goto L7;
        r1.o(this.o);
    L7:
        TagDetailTabPage r2 = this.i;
        if (r2 == null) goto L10;
        r2.L3();
    L10:
        this.i = null;
        this.h = null;
        this.j = false;
        this.l = null;
        this.m = true;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c
    public void onPageHide() {
        TagDetailTabPage r0 = this.i;
        if (r0 == null) goto L6;
        r0.onPageHide();
        return;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.c
    public void onPageShow() {
        this.j = true;
        TagDetailTabPage r0 = this.i;
        if (r0 == null) goto L6;
        r0.onPageShow();
        return;
    }

    @NotNull
    public final com.yy.hiyo.mvp.base.h p() {
        return this.a;
    }

    @NotNull
    public final String q() {
        return this.b;
    }

    public final int r() {
        return this.c;
    }

    protected void s() {
        TagDetailTabModel r0 = new TagDetailTabModel(this.c, this.d);
        r0.w(this.b);
        com.yy.hiyo.bbs.base.service.d r1 = (com.yy.hiyo.bbs.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.d.class);
        if (r1 == null) goto L5;
        boolean r2 = r1.iz(new g1(this.b));
    L6:
        r0.x(r2);
        r0.A(this.f);
        r0.p().j(this.a.G2(), new m(this));
        r0.n().k(this.o);
        r0.q().j(this.a.G2(), new n(this));
        u<e0> r3 = this.l;
        if (r3 == null) goto L10;
        if (r3 == null) goto L11;
        r0.y(r3.b());
        D(r3);
    L11:
        this.h = r0;
        return;
    L10:
        TagDetailTabModel.t(r0, this.b, false, 2, null);
        goto L11
    L5:
        r2 = true;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void tl() {
    }

    @Nullable
    public b w() {
        TagDetailTabPage r6 = new TagDetailTabPage(this.a.getContext(), this, this.b, this.c, this.n);
        w0 r1 = this.g;
        if (r1 == null) goto L5;
        BasePostInfo r2 = r1.d();
    L6:
        r6.setItemShowHandler(new com.yy.hiyo.bbs.bussiness.tag.tagdetail.l(r2));
        this.i = r6;
        s();
        return this.i;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void wu() {
        TagDetailTabModel r0 = this.h;
        if (r0 == null) goto L6;
        r0.s(this.b, true);
        return;
    }

    public final void x(@Nullable u<e0> r1) {
        this.l = r1;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void xu(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
    }

    protected final void y(boolean r1) {
        this.m = r1;
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.tagdetail.a
    public void yz() {
    }

    protected final void z(@Nullable u<e0> r1) {
        this.l = r1;
    }
}
