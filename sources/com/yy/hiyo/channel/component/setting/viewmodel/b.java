package com.yy.hiyo.channel.component.setting.viewmodel;

import androidx.lifecycle.t;
import biz.UserInfo;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.proto.r;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.GetChannelBlackListReq;
import net.ihago.channel.srv.mgr.GetChannelBlackListRes;
import net.ihago.channel.srv.mgr.ResetUserFromBlackListReq;
import net.ihago.channel.srv.mgr.ResetUserFromBlackListRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    @NotNull
    public static final a g = null;
    private com.yy.hiyo.channel.component.setting.data.j a;

    @NotNull
    private final t<Boolean> b;

    @NotNull
    private final t<Boolean> c;

    @NotNull
    private final t<List<com.yy.hiyo.channel.component.setting.data.h>> d;
    private final long e;

    @Nullable
    private com.yy.hiyo.channel.base.service.j f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.setting.viewmodel.b$b, reason: collision with other inner class name */
    public static final class C1359b extends com.yy.hiyo.proto.callback.d<ResetUserFromBlackListRes> {
        final /* synthetic */ long d;
        final /* synthetic */ String f;
        final /* synthetic */ com.yy.hiyo.channel.component.setting.callback.d g;
        final /* synthetic */ int h;

        C1359b(long r1, String r3, com.yy.hiyo.channel.component.setting.callback.d r4, int r5) {
            this.d = r1;
            this.f = r3;
            this.g = r4;
            this.h = r5;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r5, @Nullable String r6, int r7) {
            com.yy.base.logger.m.l("ChannelBlackListViewModel", "removeBlack fail, uid:%s, cid:%s, errorCode:%s", new Object[]{Long.valueOf(this.d), this.f, Integer.valueOf(r7)});
            this.g.b(r7, r6);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            com.yy.base.logger.m.l("ChannelBlackListViewModel", "removeBlack timeout, uid:%s, cid:%s", new Object[]{Long.valueOf(this.d), this.f});
            this.g.b(-1, "timeout");
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(ResetUserFromBlackListRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull ResetUserFromBlackListRes r7, long r8, @Nullable String r10) {
            Intrinsics.checkNotNullParameter(r7, CrashHianalyticsData.MESSAGE);
            super.l(r7, r8, r10);
            if (r.u(r8) == false) goto L5;
            com.yy.base.logger.m.l("ChannelBlackListViewModel", "removeBlack success, uid:%s, cid:%s", new Object[]{Long.valueOf(this.d), this.f});
            this.g.onSuccess(this.h);
            return;
        L5:
            com.yy.base.logger.m.l("ChannelBlackListViewModel", "removeBlack fail, uid:%s, cid:%s, errorCode:%s", new Object[]{Long.valueOf(this.d), this.f, Long.valueOf(r8)});
            this.g.b(r8, r10);
        }
    }

    @SourceDebugExtension
    public static final class c extends com.yy.hiyo.proto.callback.d<GetChannelBlackListRes> {
        final /* synthetic */ b d;
        final /* synthetic */ String f;

        c(b r1, String r2) {
            this.d = r1;
            this.f = r2;
        }

        public static /* synthetic */ void m(b r0) {
            p(r0);
        }

        public static /* synthetic */ void n(String r0, b r1) {
            q(r0, r1);
        }

        private static final void p(b r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            b.b(r1).q(Boolean.TRUE);
        }

        private static final void q(String r2, b r3) {
            Intrinsics.checkNotNullParameter(r2, "$cid");
            Intrinsics.checkNotNullParameter(r3, "this$0");
            com.yy.base.logger.m.l("ChannelBlackListViewModel", "requestChannelSearchData timeout, cid:%s", new Object[]{r2});
            b.b(r3).q(Boolean.TRUE);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            com.yy.base.logger.m.l("ChannelBlackListViewModel", "requestChannelSearchData fail, cid:%s, errorCode:%s", new Object[]{this.f, Integer.valueOf(r4)});
            final b r5 = this.d;
            u.W(new com.yy.hiyo.channel.component.setting.viewmodel.c(r5));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r3) {
            final String r4 = this.f;
            final b r0 = this.d;
            u.W(new d(r4, r0));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetChannelBlackListRes r1, long r2, String r4) {
            o(r1, r2, r4);
        }

        public void o(@NotNull GetChannelBlackListRes r10, long r11, @Nullable String r13) {
            Intrinsics.checkNotNullParameter(r10, CrashHianalyticsData.MESSAGE);
            super.l(r10, r11, r13);
            if (r.u(r11) == false) goto L22;
            com.yy.hiyo.channel.component.setting.data.j r12 = b.c(this.d);
            com.yy.hiyo.channel.component.setting.data.j r14 = null;
            if (r12 != null) goto L7;
            Intrinsics.x("pageInfo");
            r12 = null;
        L7:
            Long r4 = r10.page.offset;
            Intrinsics.checkNotNullExpressionValue(r4, "message.page.offset");
            r12.d(r4.longValue());
            Long r5 = r10.page.snap;
            Intrinsics.checkNotNullExpressionValue(r5, "message.page.snap");
            r12.e(r5.longValue());
            Long r6 = r10.page.total;
            Intrinsics.checkNotNullExpressionValue(r6, "message.page.total");
            r12.f(r6.longValue());
            Object[] r15 = new Object[2];
            r15[0] = this.f;
            com.yy.hiyo.channel.component.setting.data.j r7 = b.c(this.d);
            if (r7 != null) goto L10;
            Intrinsics.x("pageInfo");
        L11:
            r15[1] = r14;
            com.yy.base.logger.m.l("ChannelBlackListViewModel", "requestChannelSearchData success, cid:%s, page:%s", r15);
            ArrayList r16 = new ArrayList();
            List<UserInfo> r17 = r10.user_info;
            Intrinsics.checkNotNullExpressionValue(r17, "message.user_info");
            b r18 = this.d;
            Iterator<T> r19 = r17.iterator();
        L13:
            if (r19.hasNext() == false) goto L21;
            UserInfo r110 = (UserInfo) r19.next();
            com.yy.hiyo.channel.component.setting.data.h r8 = new com.yy.hiyo.channel.component.setting.data.h();
            String r9 = r110.avatar;
            Intrinsics.checkNotNullExpressionValue(r9, "it.avatar");
            r8.i(r9);
            String r20 = r110.birthday;
            Intrinsics.checkNotNullExpressionValue(r20, "it.birthday");
            r8.j(r20);
            String r21 = r110.last_login_location;
            Intrinsics.checkNotNullExpressionValue(r21, "it.last_login_location");
            r8.k(r21);
            String r22 = r110.nick;
            Intrinsics.checkNotNullExpressionValue(r22, "it.nick");
            r8.l(r22);
            Long r23 = r110.on_micro;
            Intrinsics.checkNotNullExpressionValue(r23, "it.on_micro");
            r8.m(r23.longValue());
            r8.o((int) r110.sex.longValue());
            com.yy.hiyo.channel.base.service.j r24 = b.d(r18);
            if (r24 == null) goto L19;
            d1 r25 = r24.t3();
            if (r25 == null) goto L19;
            Long r26 = r110.uid;
            Intrinsics.checkNotNullExpressionValue(r26, "it.uid");
            int r27 = r25.H1(r26.longValue());
        L20:
            r8.n(r27);
            Long r111 = r110.uid;
            Intrinsics.checkNotNullExpressionValue(r111, "it.uid");
            r8.p(r111.longValue());
            r16.add(r8);
        L19:
            r27 = 5;
            goto L20
        L21:
            b.a(this.d).q(r16);
            com.yy.base.logger.m.l("ChannelBlackListViewModel", "requestChannelSearchData success, cid:%s, data:%s", new Object[]{this.f, r16});
            return;
        L10:
            r14 = r7;
            goto L11
        L22:
            com.yy.base.logger.m.l("ChannelBlackListViewModel", "requestChannelSearchData fail, cid:%s, errorCode:%s", new Object[]{this.f, Long.valueOf(r11)});
            b.b(this.d).q(Boolean.TRUE);
        }
    }

    static {
        g = new a(null);
    }

    public b() {
        this.b = new t();
        this.c = new t();
        this.d = new t();
        this.e = 2147483647L;
    }

    public static final /* synthetic */ t a(b r0) {
        return r0.d;
    }

    public static final /* synthetic */ t b(b r0) {
        return r0.b;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.setting.data.j c(b r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.service.j d(b r0) {
        return r0.f;
    }

    private final void i(String r9, boolean r10) {
        if (r10 == false) goto L5;
    L8:
        com.yy.hiyo.channel.component.setting.data.j r2 = null;
        if (r10 == false) goto L21;
        com.yy.hiyo.channel.component.setting.data.j r11 = this.a;
        if (r11 != null) goto L13;
        Intrinsics.x("pageInfo");
        r11 = null;
    L13:
        long r4 = r11.a();
        com.yy.hiyo.channel.component.setting.data.j r12 = this.a;
        if (r12 != null) goto L17;
        Intrinsics.x("pageInfo");
        r12 = null;
    L17:
        if (r4 < r12.c()) goto L21;
        com.yy.base.logger.m.l("ChannelBlackListViewModel", "requestChannelSearchData no more data", new Object[0]);
        this.c.q(Boolean.TRUE);
        return;
    L21:
        if (com.yy.base.utils.r.e(r9) == false) goto L24;
        this.b.q(Boolean.TRUE);
        com.yy.base.logger.m.l("ChannelBlackListViewModel", "requestChannelSearchData cid null", new Object[0]);
        return;
    L24:
        com.yy.base.logger.m.l("ChannelBlackListViewModel", "requestChannelSearchData cid:%s", new Object[]{r9});
        Page.Builder r13 = new Page.Builder().limit(Long.valueOf(this.e));
        com.yy.hiyo.channel.component.setting.data.j r0 = this.a;
        if (r0 != null) goto L27;
        Intrinsics.x("pageInfo");
        r0 = null;
    L27:
        Page.Builder r14 = r13.offset(Long.valueOf(r0.a()));
        com.yy.hiyo.channel.component.setting.data.j r1 = this.a;
        if (r1 != null) goto L30;
        Intrinsics.x("pageInfo");
        r1 = null;
    L30:
        Page.Builder r15 = r14.snap(Long.valueOf(r1.b()));
        com.yy.hiyo.channel.component.setting.data.j r3 = this.a;
        if (r3 != null) goto L33;
        Intrinsics.x("pageInfo");
    L34:
        r.o().M(new GetChannelBlackListReq.Builder().cid(r9).page(r15.total(Long.valueOf(r2.c())).build()).build(), new c(this, r9));
        return;
    L33:
        r2 = r3;
        goto L34
    L5:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L8;
        com.yy.base.logger.m.l("ChannelBlackListViewModel", "requestChannelSearchData network error", new Object[0]);
        this.b.q(Boolean.TRUE);
    }

    public final void e(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        if (this.f != null) goto L11;
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L9;
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) r0.U(com.yy.hiyo.channel.base.l.class);
        if (r1 == null) goto L9;
        com.yy.hiyo.channel.base.service.j r2 = r1.tm(r3);
    L10:
        this.f = r2;
    L9:
        r2 = null;
    L11:
        this.a = new com.yy.hiyo.channel.component.setting.data.j();
        i(r3, false);
    }

    @NotNull
    public final t<List<com.yy.hiyo.channel.component.setting.data.h>> f() {
        return this.d;
    }

    @NotNull
    public final t<Boolean> g() {
        return this.b;
    }

    public final void h(int r10, @NotNull String r11, long r12, @NotNull com.yy.hiyo.channel.component.setting.callback.d r14) {
        Intrinsics.checkNotNullParameter(r11, "cid");
        Intrinsics.checkNotNullParameter(r14, "callback");
        if (com.yy.base.utils.r.e(r11) == false) goto L7;
        com.yy.base.logger.m.l("ChannelBlackListViewModel", "removeBlack cid null", new Object[0]);
        return;
    L7:
        if (r12 > 0) goto L10;
        com.yy.base.logger.m.l("ChannelBlackListViewModel", "removeBlack uid null", new Object[0]);
        return;
    L10:
        com.yy.base.logger.m.l("ChannelBlackListViewModel", "removeBlack uid:%s, cid:%s", new Object[]{Long.valueOf(r12), r11});
        r.o().M(new ResetUserFromBlackListReq.Builder().cid(r11).uid(Long.valueOf(r12)).build(), new C1359b(r12, r11, r14, r10));
    }
}
