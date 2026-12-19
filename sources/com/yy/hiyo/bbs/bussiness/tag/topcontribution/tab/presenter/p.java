package com.yy.hiyo.bbs.bussiness.tag.topcontribution.tab.presenter;

import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.PullTagMembersReq;
import net.ihago.bbs.srv.mgr.PullTagMembersRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class p {

    @NotNull
    private String a;

    @NotNull
    private final androidx.lifecycle.t<List<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.a>> b;

    @NotNull
    private final androidx.lifecycle.t<List<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.a>> c;

    @NotNull
    private final androidx.lifecycle.t<Boolean> d;

    @NotNull
    private final androidx.lifecycle.t<Boolean> e;

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.tag.bean.v f;

    @SourceDebugExtension
    public static final class a extends com.yy.hiyo.proto.callback.k<PullTagMembersRes> {
        final /* synthetic */ p g;
        final /* synthetic */ boolean h;

        a(p r1, boolean r2) {
            this.g = r1;
            this.h = r2;
            super("PullTagMembersRes");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((PullTagMembersRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.base.logger.m.l("NewUserTabModel", "onError reason=" + r3 + ", code=" + r4, new Object[0]);
            this.g.d().q(Boolean.valueOf(this.h));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((PullTagMembersRes) r1, r2, r4);
        }

        public void x(@NotNull PullTagMembersRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
            super.w(r5, r6, r8);
            if (com.yy.hiyo.proto.r.u(r6) == false) goto L20;
            com.yy.hiyo.bbs.bussiness.tag.bean.v r7 = p.a(this.g);
            Long r9 = r5.page.snap;
            Intrinsics.checkNotNullExpressionValue(r9, "data.page.snap");
            r7.h(r9.longValue());
            com.yy.hiyo.bbs.bussiness.tag.bean.v r10 = p.a(this.g);
            Long r11 = r5.page.offset;
            Intrinsics.checkNotNullExpressionValue(r11, "data.page.offset");
            r10.g(r11.longValue());
            Long r12 = r5.page.total;
            Intrinsics.checkNotNullExpressionValue(r12, "data.page.total");
            if (r12.longValue() <= 0) goto L7;
            com.yy.hiyo.bbs.bussiness.tag.bean.v r13 = p.a(this.g);
            Long r14 = r5.page.total;
            Intrinsics.checkNotNullExpressionValue(r14, "data.page.total");
            r13.i(r14.longValue());
        L7:
            com.yy.base.logger.m.l("NewUserTabModel", "fetchData offset=" + p.a(this.g).b(), new Object[0]);
            ArrayList r15 = new ArrayList();
            List<UserInfo> r16 = r5.members;
            if (r16 == null) goto L14;
            Iterator<T> r17 = r16.iterator();
        L11:
            if (r17.hasNext() == false) goto L14;
            UserInfo r18 = (UserInfo) r17.next();
            com.yy.hiyo.bbs.bussiness.tag.topcontribution.data.a r19 = com.yy.hiyo.bbs.bussiness.tag.topcontribution.data.a.a;
            Intrinsics.checkNotNullExpressionValue(r18, "it");
            r15.add(r19.a(r18));
        L14:
            if (this.h == false) goto L16;
            androidx.lifecycle.t<List<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.a>> r20 = this.g.f();
        L17:
            r20.q(r15);
            return;
        L16:
            r20 = this.g.c();
            goto L17
        }
    }

    public p(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "tagId");
        this.a = r2;
        this.b = new androidx.lifecycle.t();
        this.c = new androidx.lifecycle.t();
        this.d = new androidx.lifecycle.t();
        this.e = new androidx.lifecycle.t();
        this.f = new com.yy.hiyo.bbs.bussiness.tag.bean.v();
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.tag.bean.v a(p r0) {
        return r0.f;
    }

    private final void b(com.yy.hiyo.bbs.bussiness.tag.bean.v r4, boolean r5) {
        com.yy.base.logger.m.l("NewUserTabModel", "fetchData offset=" + this.f.b() + ", total=" + this.f.d() + ", isLoadMore=" + r5, new Object[0]);
        com.yy.hiyo.proto.r.o().M(new PullTagMembersReq.Builder().page(new Page.Builder().snap(Long.valueOf(r4.c())).offset(Long.valueOf(r4.b())).build()).tid(this.a).build(), new a(this, r5));
    }

    @NotNull
    public final androidx.lifecycle.t<List<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.a>> c() {
        return this.b;
    }

    @NotNull
    public final androidx.lifecycle.t<Boolean> d() {
        return this.d;
    }

    @NotNull
    public final androidx.lifecycle.t<Boolean> e() {
        return this.e;
    }

    @NotNull
    public final androidx.lifecycle.t<List<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.a>> f() {
        return this.c;
    }

    public final void g() {
        if (this.f.b() > 0) goto L5;
    L7:
        this.e.q(Boolean.FALSE);
        return;
    L5:
        if (this.f.e() == false) goto L7;
        b(this.f, true);
    }

    public final void h() {
        com.yy.hiyo.bbs.bussiness.tag.bean.v r0 = new com.yy.hiyo.bbs.bussiness.tag.bean.v();
        r0.h(this.f.c());
        r0.g(0);
        b(r0, false);
    }
}
