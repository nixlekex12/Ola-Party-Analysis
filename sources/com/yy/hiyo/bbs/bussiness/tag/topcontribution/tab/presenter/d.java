package com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter;

import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.PullTagBoardReq;
import net.ihago.bbs.srv.mgr.PullTagBoardRes;
import net.ihago.bbs.srv.mgr.TagBoard;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    @NotNull
    private String a;
    private int b;

    @NotNull
    private final androidx.lifecycle.t<List<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.b>> c;

    @NotNull
    private final androidx.lifecycle.t<List<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.b>> d;

    @NotNull
    private final androidx.lifecycle.t<Boolean> e;

    @NotNull
    private final androidx.lifecycle.t<Boolean> f;

    @NotNull
    private final androidx.lifecycle.t<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.c> g;

    @NotNull
    private final androidx.lifecycle.t<List<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.a>> h;

    @NotNull
    private final androidx.lifecycle.t<String> i;

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.tag.bean.v j;

    @SourceDebugExtension
    public static final class a extends com.yy.hiyo.proto.callback.k<PullTagBoardRes> {
        final /* synthetic */ d g;
        final /* synthetic */ boolean h;

        a(d r1, boolean r2) {
            this.g = r1;
            this.h = r2;
            super("PullTagBoardRes");
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [T, com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.c] */
        private static final void A(PullTagBoardRes r2, Ref$ObjectRef r3, List r4) {
            Intrinsics.checkNotNullParameter(r2, "$data");
            Intrinsics.checkNotNullParameter(r3, "$boardUserModuleBean");
            Intrinsics.checkNotNullParameter(r4, "$adminUserBeanList");
            TagBoard r0 = r2.board;
            if (r0 == null) goto L5;
            r3.element = com.yy.hiyo.bbs.bussiness.tag.topcontribution.data.a.a.c(r0);
        L5:
            List<UserInfo> r5 = r2.admins;
            if (r5 == null) goto L11;
            Iterator<T> r6 = r5.iterator();
        L9:
            if (r6.hasNext() == false) goto L13;
            UserInfo r7 = (UserInfo) r6.next();
            com.yy.hiyo.bbs.bussiness.tag.topcontribution.data.a r1 = com.yy.hiyo.bbs.bussiness.tag.topcontribution.data.a.a;
            Intrinsics.checkNotNullExpressionValue(r7, "userInfo");
            r4.add(r1.a(r7));
            goto L9
        L13:
            return;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private static final void B(Ref$ObjectRef r1, List r2, boolean r3, d r4, PullTagBoardRes r5, List r6) {
            Intrinsics.checkNotNullParameter(r1, "$boardUserModuleBean");
            Intrinsics.checkNotNullParameter(r2, "$adminUserBeanList");
            Intrinsics.checkNotNullParameter(r4, "this$0");
            Intrinsics.checkNotNullParameter(r5, "$data");
            Intrinsics.checkNotNullParameter(r6, "$boardUserBeanList");
            com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.c r0 = (com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.c) r1.element;
            if (r0 == null) goto L10;
            r6.addAll(r0.c());
            r4.j().q(r1.element);
            if (r3 == false) goto L7;
            androidx.lifecycle.t<List<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.b>> r7 = r4.i();
        L8:
            r7.q(r6);
            goto L10
        L7:
            r7 = r4.e();
        L10:
            if (r2.isEmpty() == true) goto L13;
            if (r3 == true) goto L13;
            r4.d().q(r2);
        L13:
            androidx.lifecycle.t<String> r8 = r4.h();
            String r9 = r5.jump;
            if (r9 != null) goto L16;
            r9 = "";
        L16:
            r8.q(r9);
            if (d.a(r4).e() == true) goto L20;
            r4.g().q(Boolean.FALSE);
            return;
        }

        public static /* synthetic */ void x(PullTagBoardRes r0, Ref$ObjectRef r1, List r2) {
            A(r0, r1, r2);
        }

        public static /* synthetic */ void y(Ref$ObjectRef r0, List r1, boolean r2, d r3, PullTagBoardRes r4, List r5) {
            B(r0, r1, r2, r3, r4, r5);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            z((PullTagBoardRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.base.logger.m.l("InfluenceTabModel", "onError reason=" + r3 + ", code=" + r4, new Object[0]);
            this.g.f().q(Boolean.valueOf(this.h));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            z((PullTagBoardRes) r1, r2, r4);
        }

        public void z(@NotNull final PullTagBoardRes r8, long r9, @Nullable String r11) {
            Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
            super.w(r8, r9, r11);
            if (com.yy.hiyo.proto.r.u(r9) == false) goto L9;
            com.yy.hiyo.bbs.bussiness.tag.bean.v r10 = d.a(this.g);
            Long r12 = r8.page.snap;
            Intrinsics.checkNotNullExpressionValue(r12, "data.page.snap");
            r10.h(r12.longValue());
            com.yy.hiyo.bbs.bussiness.tag.bean.v r13 = d.a(this.g);
            Long r14 = r8.page.offset;
            Intrinsics.checkNotNullExpressionValue(r14, "data.page.offset");
            r13.g(r14.longValue());
            Long r15 = r8.page.total;
            Intrinsics.checkNotNullExpressionValue(r15, "data.page.total");
            if (r15.longValue() <= 0) goto L7;
            com.yy.hiyo.bbs.bussiness.tag.bean.v r16 = d.a(this.g);
            Long r17 = r8.page.total;
            Intrinsics.checkNotNullExpressionValue(r17, "data.page.total");
            r16.i(r17.longValue());
        L7:
            com.yy.base.logger.m.l("InfluenceTabModel", "fetchData offset=" + d.a(this.g).b() + ", type=" + d.b(this.g), new Object[0]);
            final ArrayList r6 = new ArrayList();
            final ArrayList r2 = new ArrayList();
            final Ref$ObjectRef r1 = new Ref$ObjectRef();
            Runnable r18 = new b(r8, r1, r2);
            final boolean r3 = this.h;
            final d r4 = this.g;
            com.yy.base.taskexecutor.u.t(r18, new c(r1, r2, r3, r4, r8, r6));
            return;
        }
    }

    public d(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "tagId");
        this.a = r2;
        this.b = r3;
        this.c = new androidx.lifecycle.t();
        this.d = new androidx.lifecycle.t();
        this.e = new androidx.lifecycle.t();
        this.f = new androidx.lifecycle.t();
        this.g = new androidx.lifecycle.t();
        this.h = new androidx.lifecycle.t();
        this.i = new androidx.lifecycle.t();
        this.j = new com.yy.hiyo.bbs.bussiness.tag.bean.v();
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.tag.bean.v a(d r0) {
        return r0.j;
    }

    public static final /* synthetic */ int b(d r0) {
        return r0.b;
    }

    private final void c(com.yy.hiyo.bbs.bussiness.tag.bean.v r4, boolean r5) {
        com.yy.base.logger.m.l("InfluenceTabModel", "fetch type=" + this.b + ",offset=" + this.j.b() + ",total=" + this.j.d() + ",More=" + r5, new Object[0]);
        com.yy.hiyo.proto.r.o().M(new PullTagBoardReq.Builder().page(new Page.Builder().snap(Long.valueOf(r4.c())).offset(Long.valueOf(r4.b())).build()).tid(this.a).type(Integer.valueOf(this.b)).build(), new a(this, r5));
    }

    @NotNull
    public final androidx.lifecycle.t<List<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.a>> d() {
        return this.h;
    }

    @NotNull
    public final androidx.lifecycle.t<List<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.b>> e() {
        return this.c;
    }

    @NotNull
    public final androidx.lifecycle.t<Boolean> f() {
        return this.e;
    }

    @NotNull
    public final androidx.lifecycle.t<Boolean> g() {
        return this.f;
    }

    @NotNull
    public final androidx.lifecycle.t<String> h() {
        return this.i;
    }

    @NotNull
    public final androidx.lifecycle.t<List<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.b>> i() {
        return this.d;
    }

    @NotNull
    public final androidx.lifecycle.t<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.c> j() {
        return this.g;
    }

    public final void k() {
        if (this.j.b() > 0) goto L5;
    L7:
        this.f.q(Boolean.FALSE);
        return;
    L5:
        if (this.j.e() == false) goto L7;
        c(this.j, true);
    }

    public final void l() {
        com.yy.hiyo.bbs.bussiness.tag.bean.v r0 = new com.yy.hiyo.bbs.bussiness.tag.bean.v();
        r0.h(this.j.c());
        r0.g(0);
        c(r0, false);
    }
}
