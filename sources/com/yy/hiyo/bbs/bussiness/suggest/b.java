package com.yy.hiyo.bbs.bussiness.suggest;

import androidx.lifecycle.t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.hiyo.bbs.base.bean.q0;
import com.yy.hiyo.bbs.bussiness.tag.bean.v;
import com.yy.hiyo.proto.r;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.PullReccUsersReq;
import net.ihago.bbs.srv.mgr.PullReccUsersRes;
import net.ihago.bbs.srv.mgr.ReccUser;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    @NotNull
    private final t<List<q0>> a;

    @NotNull
    private final t<List<q0>> b;

    @NotNull
    private final t<Boolean> c;

    @NotNull
    private final t<Boolean> d;

    @NotNull
    private final v e;

    @SourceDebugExtension
    public static final class a extends com.yy.hiyo.proto.callback.k<PullReccUsersRes> {
        final /* synthetic */ b g;
        final /* synthetic */ boolean h;

        a(b r1, boolean r2) {
            this.g = r1;
            this.h = r2;
            super("PullReccUsersRes");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((PullReccUsersRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.l("SuggestUserModel", "onError reason=" + r3 + ", code=" + r4, new Object[0]);
            this.g.f().q(Boolean.valueOf(this.h));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((PullReccUsersRes) r1, r2, r4);
        }

        public void x(@NotNull PullReccUsersRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
            super.w(r5, r6, r8);
            if (r.u(r6) == false) goto L20;
            v r7 = b.b(this.g);
            Long r9 = r5.page.snap;
            Intrinsics.checkNotNullExpressionValue(r9, "data.page.snap");
            r7.h(r9.longValue());
            v r10 = b.b(this.g);
            Long r11 = r5.page.offset;
            Intrinsics.checkNotNullExpressionValue(r11, "data.page.offset");
            r10.g(r11.longValue());
            Long r12 = r5.page.total;
            Intrinsics.checkNotNullExpressionValue(r12, "data.page.total");
            if (r12.longValue() <= 0) goto L7;
            v r13 = b.b(this.g);
            Long r14 = r5.page.total;
            Intrinsics.checkNotNullExpressionValue(r14, "data.page.total");
            r13.i(r14.longValue());
        L7:
            m.l("SuggestUserModel", "fetchData offset=" + b.b(this.g).b(), new Object[0]);
            ArrayList r15 = new ArrayList();
            List<ReccUser> r16 = r5.users;
            if (r16 == null) goto L14;
            b r17 = this.g;
            Iterator<T> r18 = r16.iterator();
        L11:
            if (r18.hasNext() == false) goto L14;
            ReccUser r19 = (ReccUser) r18.next();
            Intrinsics.checkNotNullExpressionValue(r19, "it");
            r15.add(b.a(r17, r19));
        L14:
            if (this.h == false) goto L16;
            t<List<q0>> r20 = this.g.h();
        L17:
            r20.q(r15);
            return;
        L16:
            r20 = this.g.e();
            goto L17
        }
    }

    public b() {
        this.a = new t();
        this.b = new t();
        this.c = new t();
        this.d = new t();
        this.e = new v();
    }

    public static final /* synthetic */ q0 a(b r0, ReccUser r1) {
        return r0.c(r1);
    }

    public static final /* synthetic */ v b(b r0) {
        return r0.e;
    }

    private final q0 c(ReccUser r17) {
        q0 r15 = new q0(null, 0, null, null, 0, false, null, null, null, 511, null);
        String r1 = r17.user.avatar;
        Intrinsics.checkNotNullExpressionValue(r1, "from.user.avatar");
        r15.l(r1);
        Long r2 = r17.user.uid;
        Intrinsics.checkNotNullExpressionValue(r2, "from.user.uid");
        r15.q(r2.longValue());
        String r3 = r17.user.nick;
        Intrinsics.checkNotNullExpressionValue(r3, "from.user.nick");
        r15.n(r3);
        String r4 = r17.user.birthday;
        Intrinsics.checkNotNullExpressionValue(r4, "from.user.birthday");
        r15.j(r4);
        Long r5 = r17.user.sex;
        Intrinsics.checkNotNullExpressionValue(r5, "from.user.sex");
        r15.p(r5.longValue());
        Boolean r6 = r17.is_fan;
        Intrinsics.checkNotNullExpressionValue(r6, "from.is_fan");
        r15.k(r6.booleanValue());
        String r0 = r17.reason;
        Intrinsics.checkNotNullExpressionValue(r0, "from.reason");
        r15.o(r0);
        return r15;
    }

    private final void d(v r4, boolean r5) {
        m.l("SuggestUserModel", "fetchData offset=" + this.e.b() + ", total=" + this.e.d() + ", isLoadMore=" + r5, new Object[0]);
        r.o().M(new PullReccUsersReq.Builder().page(new Page.Builder().snap(Long.valueOf(r4.c())).offset(Long.valueOf(r4.b())).build()).build(), new a(this, r5));
    }

    @NotNull
    public final t<List<q0>> e() {
        return this.a;
    }

    @NotNull
    public final t<Boolean> f() {
        return this.c;
    }

    @NotNull
    public final t<Boolean> g() {
        return this.d;
    }

    @NotNull
    public final t<List<q0>> h() {
        return this.b;
    }

    public final void i() {
        if (this.e.b() > 0) goto L5;
    L7:
        this.d.q(Boolean.FALSE);
        return;
    L5:
        if (this.e.e() == false) goto L7;
        d(this.e, true);
    }

    public final void j() {
        v r0 = new v();
        r0.h(this.e.c());
        r0.g(0);
        d(r0, false);
    }
}
