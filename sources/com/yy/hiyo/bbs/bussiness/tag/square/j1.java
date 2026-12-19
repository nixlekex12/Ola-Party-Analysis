package com.yy.hiyo.bbs.bussiness.tag.square;

import android.content.Context;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.bbs.bussiness.common.CommonPostListView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class j1 {

    @NotNull
    private final CommonPostListView a;

    @NotNull
    private final l1 b;

    @NotNull
    private final com.yy.hiyo.mvp.base.w c;
    private boolean d;

    @Nullable
    private com.yy.appbase.common.k<com.yy.hiyo.bbs.base.bean.e0> e;

    public static final class a implements com.yy.hiyo.bbs.base.callback.q {
        final /* synthetic */ j1 a;

        a(j1 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.base.callback.q
        public void C() {
            j1.c(this.a).showLoading();
            j1.i(this.a, false, false, null, 7, null);
        }

        @Override // com.yy.hiyo.bbs.base.callback.q
        public void T() {
            j1.c(this.a).showLoading();
            j1.i(this.a, false, false, null, 7, null);
        }

        @Override // com.yy.hiyo.bbs.base.callback.q
        public void h() {
            j1.d(this.a);
        }

        @Override // com.yy.hiyo.bbs.base.callback.q
        public void i() {
            j1.i(this.a, false, false, null, 7, null);
        }
    }

    public j1(@NotNull CommonPostListView r2, @NotNull l1 r3) {
        Intrinsics.checkNotNullParameter(r2, "listView");
        Intrinsics.checkNotNullParameter(r3, "dataRepository");
        this.a = r2;
        this.b = r3;
        this.c = new com.yy.hiyo.mvp.base.w();
        r2.setCallback(new a(this));
        r2.R0(true);
        r2.setEnterPostDetailParam(2);
        r2.setPostAttachType(2);
    }

    public static /* synthetic */ void a(j1 r0, com.yy.appbase.common.m r1) {
        g(r0, r1);
    }

    public static /* synthetic */ void b(com.yy.appbase.common.c r0, j1 r1, boolean r2, com.yy.appbase.common.m r3) {
        j(r0, r1, r2, r3);
    }

    public static final /* synthetic */ CommonPostListView c(j1 r0) {
        return r0.a;
    }

    public static final /* synthetic */ void d(j1 r0) {
        r0.f();
    }

    private final void f() {
        this.b.f().j(this.c.b(), new i1(this));
    }

    private static final void g(j1 r5, com.yy.appbase.common.m r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if ((r6 instanceof com.yy.appbase.common.n) == false) goto L6;
        r5.o((com.yy.appbase.common.k) ((com.yy.appbase.common.n) r6).a());
        return;
    L6:
        if ((r6 instanceof com.yy.appbase.common.l) == true) goto L8;
        return;
    L8:
        if (com.yy.base.g.f == false) goto L10;
        Context r0 = r5.a.getContext();
        StringBuilder r2 = new StringBuilder();
        r2.append("post list load more error, code=");
        com.yy.appbase.common.l r7 = (com.yy.appbase.common.l) r6;
        r2.append(r7.a());
        r2.append(", msg=");
        r2.append(r7.b());
        ToastUtils.q(r0, r2.toString(), 1);
    L10:
        r5.a.x1(new com.yy.hiyo.bbs.bussiness.common.a(kotlin.collections.r.m(), true));
    }

    private final void h(boolean r3, final boolean r4, final com.yy.appbase.common.c r5) {
        this.b.g(r3).j(this.c.b(), new h1(r5, this, r4));
    }

    static /* synthetic */ void i(j1 r1, boolean r2, boolean r3, com.yy.appbase.common.c r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r2 = false;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r3 = false;
    L9:
        if ((r5 & 4) == 0) goto L11;
        r4 = null;
    L11:
        r1.h(r2, r3, r4);
    }

    private static final void j(com.yy.appbase.common.c r4, j1 r5, boolean r6, com.yy.appbase.common.m r7) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r4 == null) goto L6;
        r4.onFinish();
    L6:
        if ((r7 instanceof com.yy.appbase.common.n) == false) goto L14;
        com.yy.appbase.common.n r8 = (com.yy.appbase.common.n) r7;
        if (r5.d == false) goto L10;
        r5.o((com.yy.appbase.common.k) r8.a());
    L11:
        if (r6 == false) goto L20;
        CommonPostListView.e1(r5.a, 0, false, 2, null);
        return;
    L20:
        return;
    L10:
        r5.e = (com.yy.appbase.common.k) r8.a();
        goto L11
    L14:
        if ((r7 instanceof com.yy.appbase.common.l) == true) goto L16;
        return;
    L16:
        if (com.yy.base.g.f == false) goto L18;
        Context r9 = r5.a.getContext();
        StringBuilder r1 = new StringBuilder();
        r1.append("post list refresh error, code=");
        com.yy.appbase.common.l r10 = (com.yy.appbase.common.l) r7;
        r1.append(r10.a());
        r1.append(", msg=");
        r1.append(r10.b());
        ToastUtils.q(r9, r1.toString(), 1);
    L18:
        r5.a.x1(new com.yy.hiyo.bbs.bussiness.common.g0(null, 1, null));
    }

    public static /* synthetic */ void l(j1 r0, boolean r1, com.yy.appbase.common.c r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.k(r1, r2);
    }

    private final void o(com.yy.appbase.common.k<com.yy.hiyo.bbs.base.bean.e0> r4) {
        if ((r4 instanceof com.yy.appbase.common.j) == false) goto L9;
        if (r4.a().isEmpty() == false) goto L7;
        this.a.x1(new com.yy.hiyo.bbs.bussiness.common.h0());
        return;
    L7:
        CommonPostListView r0 = this.a;
        com.yy.hiyo.bbs.bussiness.common.c0 r1 = new com.yy.hiyo.bbs.bussiness.common.s(r4.a(), r4.b());
    L11:
        r0.x1(r1);
        return;
    L9:
        if ((r4 instanceof com.yy.appbase.common.a) == false) goto L14;
        r0 = this.a;
        r1 = new com.yy.hiyo.bbs.bussiness.common.a(r4.a(), r4.b());
        goto L11
    }

    public final void e() {
        this.c.d();
        this.c.a();
    }

    public final void k(boolean r7, @Nullable com.yy.appbase.common.c r8) {
        if (r7 == false) goto L4;
        this.a.showLoading();
    L4:
        i(this, false, true, r8, 1, null);
    }

    public final void m() {
        this.c.c();
        this.a.c1();
        if (this.b.b() == false) goto L5;
        o(new com.yy.appbase.common.j(this.b.e(), this.b.a().e()));
        return;
    L5:
        this.a.showLoading();
        i(this, true, false, null, 6, null);
    }

    public final void n() {
        this.d = true;
        com.yy.appbase.common.k<com.yy.hiyo.bbs.base.bean.e0> r0 = this.e;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        o(r0);
        this.e = null;
        return;
    }
}
