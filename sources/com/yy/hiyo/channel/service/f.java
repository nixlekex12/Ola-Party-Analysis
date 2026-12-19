package com.yy.hiyo.channel.service;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    @NotNull
    public static final a j = null;

    @Nullable
    private final com.yy.hiyo.channel.base.service.j.c a;

    @NotNull
    private final String b;

    @NotNull
    private final EnterParam c;
    private boolean d;

    @Nullable
    private Runnable e;

    @Nullable
    private com.yy.hiyo.channel.base.service.j.c f;

    @NotNull
    private String g;

    @Nullable
    private EnterParam h;
    private boolean i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.channel.base.service.j.c {
        final /* synthetic */ f a;
        final /* synthetic */ String b;
        final /* synthetic */ boolean c;

        b(f r1, String r2, boolean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void A(@NotNull EnterParam r8, @NotNull String r9, long r10, @NotNull String r12) {
            Intrinsics.checkNotNullParameter(r8, "requestParams");
            Intrinsics.checkNotNullParameter(r9, "msgTip");
            Intrinsics.checkNotNullParameter(r12, "resMsg");
            if (f.d(this.a) == true) goto L5;
            return;
        L5:
            f.e(this.a, false);
            if (p1.k(this.b, this.a.i()) == true) goto L8;
            return;
        L8:
            com.yy.hiyo.channel.base.service.j.c r1 = f.c(this.a);
            if (r1 == null) goto L12;
            r1.A(r8, r9, r10, r12);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void B(@Nullable EnterParam r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            if (f.d(this.a) == true) goto L5;
            return;
        L5:
            com.yy.hiyo.channel.base.service.j.c r0 = f.c(this.a);
            if (r0 == null) goto L9;
            r0.B(r2, r3, r5);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void C(@NotNull EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r1, "requestParams");
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            if (f.d(this.a) == true) goto L5;
            return;
        L5:
            f.e(this.a, false);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void D(long r2, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "resMsg");
            if (f.d(this.a) == true) goto L5;
            return;
        L5:
            com.yy.hiyo.channel.base.service.j.c r0 = this.a.g();
            if (r0 == null) goto L9;
            r0.D(r2, r4);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void E(@Nullable EnterParam r8, @NotNull String r9, long r10, @NotNull String r12) {
            Intrinsics.checkNotNullParameter(r9, "msgTip");
            Intrinsics.checkNotNullParameter(r12, "resMsg");
            if (f.d(this.a) == true) goto L5;
            return;
        L5:
            com.yy.hiyo.channel.base.service.j.c r1 = f.c(this.a);
            if (r1 == null) goto L9;
            r1.E(r8, r9, r10, r12);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void a(@Nullable EnterParam r8, @Nullable String r9, long r10, @NotNull String r12) {
            Intrinsics.checkNotNullParameter(r12, "resMsg");
            if (f.d(this.a) == true) goto L5;
            return;
        L5:
            f.e(this.a, false);
            if (p1.k(this.b, this.a.i()) == true) goto L8;
            return;
        L8:
            com.yy.hiyo.channel.base.service.j.c r1 = f.c(this.a);
            if (r1 == null) goto L11;
            r1.a(r8, r9, r10, r12);
        L11:
            f.b(this.a, r8);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void b(@Nullable EnterParam r8, @NotNull String r9, long r10, @NotNull String r12) {
            Intrinsics.checkNotNullParameter(r9, "msgTip");
            Intrinsics.checkNotNullParameter(r12, "resMsg");
            if (f.d(this.a) == true) goto L5;
            return;
        L5:
            com.yy.hiyo.channel.base.service.j.c r1 = f.c(this.a);
            if (r1 == null) goto L9;
            r1.b(r8, r9, r10, r12);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void c(@NotNull EnterParam r8, @NotNull String r9, long r10, @NotNull String r12) {
            Intrinsics.checkNotNullParameter(r8, "requestParams");
            Intrinsics.checkNotNullParameter(r9, "msgTip");
            Intrinsics.checkNotNullParameter(r12, "resMsg");
            if (f.d(this.a) == true) goto L5;
            return;
        L5:
            f.e(this.a, false);
            if (p1.k(this.b, this.a.i()) == true) goto L8;
            return;
        L8:
            com.yy.hiyo.channel.base.service.j.c r1 = f.c(this.a);
            if (r1 == null) goto L12;
            r1.c(r8, r9, r10, r12);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void d(@Nullable String r9, @Nullable EnterParam r10, @NotNull String r11, long r12, @NotNull String r14) {
            Intrinsics.checkNotNullParameter(r11, "msgTip");
            Intrinsics.checkNotNullParameter(r14, "resMsg");
            if (f.d(this.a) == true) goto L5;
            return;
        L5:
            com.yy.hiyo.channel.base.service.j.c r1 = f.c(this.a);
            if (r1 == null) goto L9;
            r1.d(r9, r10, r11, r12, r14);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void e(@NotNull EnterParam r6, @NotNull ChannelDetailInfo r7, @NotNull com.yy.hiyo.channel.base.bean.x r8) {
            Intrinsics.checkNotNullParameter(r6, "requestParams");
            Intrinsics.checkNotNullParameter(r7, "info");
            Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
            if (f.d(this.a) == true) goto L5;
            return;
        L5:
            f.e(this.a, false);
            if (p1.k(this.b, this.a.i()) == true) goto L9;
            return;
        L9:
            if (ChannelDefine.a == true) goto L11;
            com.yy.base.logger.m.l("FTRoomGroupRecover", "rejoin success:" + r6.roomId + ",from:%s, password:%s", new Object[]{Integer.valueOf(r6.entry), r6.password});
        L11:
            com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
            Intrinsics.e(r0);
            ((com.yy.hiyo.channel.base.l) r0.U(com.yy.hiyo.channel.base.l.class)).tm(r7.baseInfo.gid).n3(true, r6, r7, r8);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void f(@Nullable EnterParam r8, @NotNull String r9, long r10, @NotNull String r12) {
            Intrinsics.checkNotNullParameter(r9, "msgTip");
            Intrinsics.checkNotNullParameter(r12, "resMsg");
            if (f.d(this.a) == true) goto L5;
            return;
        L5:
            com.yy.hiyo.channel.base.service.j.c r1 = f.c(this.a);
            if (r1 == null) goto L9;
            r1.f(r8, r9, r10, r12);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void g(@NotNull EnterParam r9, @NotNull com.yy.hiyo.channel.base.bean.j r10, @NotNull String r11, long r12, @NotNull String r14) {
            Intrinsics.checkNotNullParameter(r9, "requestParams");
            Intrinsics.checkNotNullParameter(r10, "bannedData");
            Intrinsics.checkNotNullParameter(r11, "msgTip");
            Intrinsics.checkNotNullParameter(r14, "resMsg");
            if (f.d(this.a) == true) goto L5;
            return;
        L5:
            f.e(this.a, false);
            if (p1.k(this.b, this.a.i()) == true) goto L8;
            return;
        L8:
            com.yy.hiyo.channel.base.service.j.c r1 = f.c(this.a);
            if (r1 == null) goto L11;
            r1.g(r9, r10, r11, r12, r14);
        L11:
            f.b(this.a, r9);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void h(@NotNull EnterParam r8, @NotNull String r9, long r10, @NotNull String r12) {
            Intrinsics.checkNotNullParameter(r8, "requestParams");
            Intrinsics.checkNotNullParameter(r9, "msgTip");
            Intrinsics.checkNotNullParameter(r12, "resMsg");
            if (f.d(this.a) == true) goto L5;
            return;
        L5:
            f.e(this.a, false);
            if (p1.k(this.b, this.a.i()) == true) goto L8;
            return;
        L8:
            com.yy.hiyo.channel.base.service.j.c r1 = f.c(this.a);
            if (r1 == null) goto L11;
            r1.h(r8, r9, r10, r12);
        L11:
            f.b(this.a, r8);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void i(@NotNull EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r1, "requestParams");
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            if (f.d(this.a) == true) goto L5;
            return;
        L5:
            f.e(this.a, false);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void j(@Nullable EnterParam r8, @NotNull String r9, long r10, @NotNull String r12) {
            Intrinsics.checkNotNullParameter(r9, "msgTip");
            Intrinsics.checkNotNullParameter(r12, "resMsg");
            if (f.d(this.a) == true) goto L5;
            return;
        L5:
            f.e(this.a, false);
            if (p1.k(this.b, this.a.i()) == true) goto L8;
            return;
        L8:
            com.yy.hiyo.channel.base.service.j.c r1 = f.c(this.a);
            if (r1 == null) goto L11;
            r1.j(r8, r9, r10, r12);
        L11:
            f.b(this.a, r8);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void k(@NotNull EnterParam r8, @NotNull String r9, long r10, @NotNull String r12) {
            Intrinsics.checkNotNullParameter(r8, "requestParams");
            Intrinsics.checkNotNullParameter(r9, "msgTip");
            Intrinsics.checkNotNullParameter(r12, "resMsg");
            if (f.d(this.a) == true) goto L5;
            return;
        L5:
            f.e(this.a, false);
            if (p1.k(this.b, this.a.i()) == true) goto L8;
            return;
        L8:
            com.yy.hiyo.channel.base.service.j.c r1 = f.c(this.a);
            if (r1 == null) goto L12;
            r1.k(r8, r9, r10, r12);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void l(@Nullable EnterParam r8, @Nullable String r9, long r10, @NotNull String r12) {
            Intrinsics.checkNotNullParameter(r12, "resMsg");
            if (f.d(this.a) == true) goto L5;
            return;
        L5:
            com.yy.hiyo.channel.base.service.j.c r1 = f.c(this.a);
            if (r1 == null) goto L9;
            r1.l(r8, r9, r10, r12);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void m(@Nullable EnterParam r8, @Nullable String r9, long r10, @NotNull String r12) {
            Intrinsics.checkNotNullParameter(r12, "resMsg");
            if (f.d(this.a) == true) goto L5;
            return;
        L5:
            com.yy.hiyo.channel.base.service.j.c r1 = f.c(this.a);
            if (r1 == null) goto L9;
            r1.m(r8, r9, r10, r12);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void n(@Nullable EnterParam r11, long r12, @Nullable String r14, long r15, @NotNull String r17) {
            Intrinsics.checkNotNullParameter(r17, "resMsg");
            if (f.d(this.a) == true) goto L5;
            return;
        L5:
            com.yy.hiyo.channel.base.service.j.c r2 = f.c(this.a);
            if (r2 == null) goto L9;
            r2.n(r11, r12, r14, r15, r17);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void o(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            if (f.d(this.a) == true) goto L5;
            return;
        L5:
            f.e(this.a, false);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void p(@Nullable EnterParam r3, int r4, @Nullable String r5, @Nullable Exception r6) {
            if (f.d(this.a) == true) goto L5;
            return;
        L5:
            f.e(this.a, false);
            if (p1.k(this.b, this.a.i()) == true) goto L9;
            return;
        L9:
            if (this.c == false) goto L11;
        L15:
            com.yy.hiyo.channel.base.service.j.c r0 = f.c(this.a);
            if (r0 == null) goto L20;
            r0.p(r3, r4, r5, r6);
            return;
        L20:
            return;
        L11:
            if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L15;
            if (com.yy.hiyo.proto.r.o().v() == false) goto L15;
            this.a.k(true);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void q(@NotNull EnterParam r8, @NotNull String r9, long r10, @NotNull String r12) {
            Intrinsics.checkNotNullParameter(r8, "requestParams");
            Intrinsics.checkNotNullParameter(r9, "msgTip");
            Intrinsics.checkNotNullParameter(r12, "resMsg");
            if (f.d(this.a) == true) goto L5;
            return;
        L5:
            f.e(this.a, false);
            if (p1.k(this.b, this.a.i()) == true) goto L8;
            return;
        L8:
            com.yy.hiyo.channel.base.service.j.c r1 = f.c(this.a);
            if (r1 == null) goto L11;
            r1.q(r8, r9, r10, r12);
        L11:
            f.b(this.a, r8);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void r(@NotNull EnterParam r8, @NotNull String r9, long r10, @NotNull String r12) {
            Intrinsics.checkNotNullParameter(r8, "requestParams");
            Intrinsics.checkNotNullParameter(r9, "msgTip");
            Intrinsics.checkNotNullParameter(r12, "resMsg");
            if (f.d(this.a) == true) goto L5;
            return;
        L5:
            f.e(this.a, false);
            if (p1.k(this.b, this.a.i()) == true) goto L8;
            return;
        L8:
            com.yy.hiyo.channel.base.service.j.c r1 = f.c(this.a);
            if (r1 == null) goto L12;
            r1.r(r8, r9, r10, r12);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void s(@Nullable EnterParam r8, @NotNull String r9, long r10, @NotNull String r12) {
            Intrinsics.checkNotNullParameter(r9, "msgTip");
            Intrinsics.checkNotNullParameter(r12, "resMsg");
            if (f.d(this.a) == true) goto L5;
            return;
        L5:
            f.e(this.a, false);
            if (p1.k(this.b, this.a.i()) == true) goto L8;
            return;
        L8:
            com.yy.hiyo.channel.base.service.j.c r1 = f.c(this.a);
            if (r1 == null) goto L11;
            r1.q(r8, r9, r10, r12);
        L11:
            f.b(this.a, r8);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void t(@Nullable EnterParam r8, @NotNull String r9, long r10, @NotNull String r12) {
            Intrinsics.checkNotNullParameter(r9, "msgTip");
            Intrinsics.checkNotNullParameter(r12, "resMsg");
            if (f.d(this.a) == true) goto L5;
            return;
        L5:
            com.yy.hiyo.channel.base.service.j.c r1 = f.c(this.a);
            if (r1 == null) goto L9;
            r1.t(r8, r9, r10, r12);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void u(@Nullable EnterParam r8, @Nullable String r9, long r10, @NotNull String r12) {
            Intrinsics.checkNotNullParameter(r12, "resMsg");
            if (f.d(this.a) == true) goto L5;
            return;
        L5:
            com.yy.hiyo.channel.base.service.j.c r1 = f.c(this.a);
            if (r1 == null) goto L9;
            r1.u(r8, r9, r10, r12);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void v(@NotNull EnterParam r8, @NotNull String r9, long r10, @NotNull String r12) {
            Intrinsics.checkNotNullParameter(r8, "requestParams");
            Intrinsics.checkNotNullParameter(r9, "msgTip");
            Intrinsics.checkNotNullParameter(r12, "resMsg");
            if (f.d(this.a) == true) goto L5;
            return;
        L5:
            f.e(this.a, false);
            if (p1.k(this.b, this.a.i()) == true) goto L8;
            return;
        L8:
            com.yy.hiyo.channel.base.service.j.c r1 = f.c(this.a);
            if (r1 == null) goto L12;
            r1.v(r8, r9, r10, r12);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void w(@Nullable EnterParam r8, @Nullable String r9, long r10, @NotNull String r12) {
            Intrinsics.checkNotNullParameter(r12, "resMsg");
            if (f.d(this.a) == true) goto L5;
            return;
        L5:
            com.yy.hiyo.channel.base.service.j.c r1 = f.c(this.a);
            if (r1 == null) goto L9;
            r1.w(r8, r9, r10, r12);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void x(@NotNull EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r1, "requestParams");
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            if (f.d(this.a) == true) goto L5;
            return;
        L5:
            f.e(this.a, false);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void y(@Nullable EnterParam r8, @NotNull String r9, long r10, @NotNull String r12) {
            Intrinsics.checkNotNullParameter(r9, "msgTip");
            Intrinsics.checkNotNullParameter(r12, "resMsg");
            if (f.d(this.a) == true) goto L5;
            return;
        L5:
            com.yy.hiyo.channel.base.service.j.c r1 = f.c(this.a);
            if (r1 == null) goto L9;
            r1.y(r8, r9, r10, r12);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void z(@Nullable EnterParam r8, @Nullable String r9, long r10, @NotNull String r12) {
            Intrinsics.checkNotNullParameter(r12, "resMsg");
            if (f.d(this.a) == true) goto L5;
            return;
        L5:
            com.yy.hiyo.channel.base.service.j.c r1 = this.a.g();
            if (r1 == null) goto L9;
            r1.z(r8, r9, r10, r12);
            return;
        }
    }

    static {
        j = new a(null);
    }

    public f(@Nullable com.yy.hiyo.channel.base.service.j.c r2, @NotNull String r3, @NotNull EnterParam r4) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r4, "enterParam");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.h = r4;
        this.g = r3;
        this.f = r2;
    }

    public static /* synthetic */ void a(f r0, boolean r1) {
        l(r0, r1);
    }

    public static final /* synthetic */ void b(f r0, EnterParam r1) {
        r0.f(r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.service.j.c c(f r0) {
        return r0.f;
    }

    public static final /* synthetic */ boolean d(f r0) {
        return r0.d;
    }

    public static final /* synthetic */ void e(f r0, boolean r1) {
        r0.d = r1;
    }

    private final void f(EnterParam r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (p1.E(r4.roomId) == true) goto L9;
        com.yy.framework.core.v.r().d(com.yy.appbase.a.d.g, -1, -1, r4.roomId);
        return;
    }

    private static final void l(f r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.d == true) goto L6;
        r1.k(r2);
        return;
    }

    private final void m(String r4, EnterParam r5, boolean r6) {
        this.d = true;
        EnterParam r2 = new EnterParam(r5);
        r2.isRejoin = true;
        r2.roomId = r4;
        r2.isQuickMatch = false;
        b r7 = new b(this, r4, r6);
        if (this.i == true) goto L5;
        com.yy.appbase.service.c0 r8 = ServiceManagerProxy.d();
        Intrinsics.e(r8);
        ((com.yy.hiyo.channel.base.l) r8.U(com.yy.hiyo.channel.base.l.class)).J0(r2, r7);
        return;
    L5:
        com.yy.appbase.service.c0 r9 = ServiceManagerProxy.d();
        Intrinsics.e(r9);
        ((com.yy.hiyo.channel.base.l) r9.U(com.yy.hiyo.channel.base.l.class)).tm(r2.roomId).o3(r2, r7);
    }

    @Nullable
    public final com.yy.hiyo.channel.base.service.j.c g() {
        return this.a;
    }

    @NotNull
    public final String h() {
        return this.b;
    }

    @NotNull
    public final String i() {
        return this.g;
    }

    @NotNull
    public final EnterParam j() {
        return this.c;
    }

    public final void k(final boolean r7) {
        com.yy.base.logger.m.l("ChannelRecover", "retry %s, rejoinByBaseBoradCast:%d", new Object[]{Boolean.valueOf(r7), Integer.valueOf(this.i ? 1 : 0)});
        if (p1.E(this.g) == false) goto L6;
        return;
    L6:
        if (this.h != null) goto L9;
        return;
    L9:
        if (ChannelDefine.a == true) goto L19;
        String r1 = "rejoin:" + this.g + ",from:%s, password:%s";
        Object[] r0 = new Object[2];
        EnterParam r2 = this.h;
        Object r5 = null;
        if (r2 == null) goto L13;
        Object r3 = Integer.valueOf(r2.entry);
    L14:
        r0[0] = r3;
        EnterParam r4 = this.h;
        if (r4 == null) goto L17;
        r5 = r4.password;
    L17:
        r0[1] = r5;
        com.yy.base.logger.m.l("FTRoomGroupRecover", r1, r0);
        goto L19
    L13:
        r3 = null;
    L19:
        if (this.d == false) goto L25;
        Runnable r6 = this.e;
        if (r6 == null) goto L23;
        com.yy.base.taskexecutor.u.Y(r6);
    L23:
        Runnable r8 = new e(this, r7);
        this.e = r8;
        com.yy.base.taskexecutor.u.X(r8, 5000);
        return;
    L25:
        String r9 = this.g;
        EnterParam r10 = this.h;
        Intrinsics.e(r10);
        m(r9, r10, r7);
    }

    public final void n(@Nullable EnterParam r1) {
        this.h = r1;
    }

    public final void o(boolean r1) {
        this.i = r1;
    }

    public final void p() {
        this.h = null;
        this.d = false;
        this.g = "";
        Runnable r1 = this.e;
        if (r1 == null) goto L6;
        com.yy.base.taskexecutor.u.Y(r1);
        this.e = null;
        return;
    }
}
