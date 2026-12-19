package com.yy.hiyo.bbs.bussiness.family;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import com.yy.hiyo.channel.base.bean.a1;
import com.yy.hiyo.channel.base.service.d1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.z;
import net.ihago.channel.srv.mgr.MemberWithStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends d0 {
    static final /* synthetic */ kotlin.reflect.l<Object>[] k = null;

    @NotNull
    private final androidx.lifecycle.t<MyFamilyOnlineWindow.WindowStatus> a;

    @NotNull
    private final ArrayList<MemberWithStatus> b;

    @NotNull
    private final androidx.lifecycle.t<List<MemberWithStatus>> c;

    @NotNull
    private final androidx.lifecycle.t<Integer> d;

    @NotNull
    private final androidx.lifecycle.t<Boolean> f;

    @Nullable
    private w g;

    @Nullable
    private String h;

    @NotNull
    private final com.yy.appbase.util.w i;

    @NotNull
    private com.yy.hiyo.proto.r.d j;

    public static final class a implements d1.e {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.e
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            w r5 = f.Ye(this.a);
            if (r5 == null) goto L5;
            d1.e r6 = r5.a();
        L7:
            if (Intrinsics.c(r6, this) == true) goto L9;
            return;
        L9:
            f.bf(this.a, null);
            com.yy.base.logger.m.l("MyFamilyOnlineVM", "refresh Error " + r2 + ' ' + r3, new Object[0]);
            return;
        L5:
            r6 = null;
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.d1.e
        public void b(@Nullable String r7, @Nullable com.yy.hiyo.proto.r.d r8, @Nullable a1 r9) {
            w r10 = f.Ye(this.a);
            if (r10 == null) goto L5;
            d1.e r11 = r10.a();
        L7:
            if (Intrinsics.c(r11, this) == true) goto L9;
            return;
        L9:
            f.bf(this.a, null);
            int r12 = 0;
            if (r8 == null) goto L38;
            if (r9 == null) goto L38;
            f.af(this.a, r8);
            Integer r13 = this.a.gf().f();
            if (r13 != null) goto L16;
            r13 = 0;
        L16:
            int r14 = r13.intValue();
            if (r9.a().isEmpty() == false) goto L19;
        L34:
            androidx.lifecycle.t<Boolean> r15 = this.a.ef();
            Boolean r16 = Boolean.FALSE;
        L35:
            r15.q(r16);
            this.a.gf().q(Integer.valueOf(r14));
            LiveData r17 = this.a.ff();
            Object r18 = f.Ze(this.a);
        L36:
            r17.q(r18);
            return;
        L19:
            if (f.Xe(this.a).b >= f.Xe(this.a).d) goto L34;
            if (f.Ze(this.a).size() >= r14) goto L34;
            Iterator<MemberWithStatus> r19 = r9.a().iterator();
        L25:
            if (r19.hasNext() == false) goto L33;
            MemberWithStatus r0 = r19.next();
            Long r1 = r0.member.uid;
            long r2 = com.yy.appbase.account.b.n();
            if (r1 == null) goto L32;
            if (r1.longValue() != r2) goto L32;
            r12 = r12 + 1;
        L32:
            f.Ze(this.a).add(r0);
            goto L25
        L33:
            r14 = r14 - r12;
            r15 = this.a.ef();
            r16 = Boolean.TRUE;
        L38:
            com.yy.base.logger.m.l("MyFamilyOnlineVM", "loadMore: onSuccess return data is null", new Object[0]);
            r17 = this.a.ef();
            r18 = Boolean.FALSE;
            goto L36
        L5:
            r11 = null;
            goto L7
        }
    }

    public static final class b implements d1.e {
        final /* synthetic */ f a;

        b(f r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.e
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            w r5 = f.Ye(this.a);
            if (r5 == null) goto L5;
            d1.e r6 = r5.a();
        L7:
            if (Intrinsics.c(r6, this) == true) goto L9;
            return;
        L9:
            f.bf(this.a, null);
            com.yy.base.logger.m.l("MyFamilyOnlineVM", "init Error " + r2 + ' ' + r3, new Object[0]);
            this.a.hf().q(MyFamilyOnlineWindow.WindowStatus.ERROR);
            return;
        L5:
            r6 = null;
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.d1.e
        public void b(@Nullable String r8, @Nullable com.yy.hiyo.proto.r.d r9, @Nullable a1 r10) {
            w r11 = f.Ye(this.a);
            if (r11 == null) goto L5;
            d1.e r12 = r11.a();
        L7:
            if (Intrinsics.c(r12, this) == true) goto L9;
            return;
        L9:
            f.bf(this.a, null);
            boolean r13 = false;
            if (r9 == null) goto L32;
            if (r10 == null) goto L32;
            f.af(this.a, r9);
            int r14 = (int) r10.c();
            f.Ze(this.a).clear();
            if (r14 > 0) goto L16;
            this.a.ef().q(Boolean.FALSE);
        L29:
            this.a.gf().q(Integer.valueOf(r14));
            this.a.ff().q(f.Ze(this.a));
            androidx.lifecycle.t<MyFamilyOnlineWindow.WindowStatus> r15 = this.a.hf();
            MyFamilyOnlineWindow.WindowStatus r16 = MyFamilyOnlineWindow.WindowStatus.DATA;
        L30:
            r15.q(r16);
            return;
        L16:
            f.Ze(this.a).addAll(r10.a());
            Iterator r0 = f.Ze(this.a).iterator();
            Intrinsics.checkNotNullExpressionValue(r0, "_onlineMember.iterator()");
            int r1 = 0;
        L18:
            if (r0.hasNext() == false) goto L25;
            Object r2 = r0.next();
            Intrinsics.checkNotNullExpressionValue(r2, "itr.next()");
            Long r3 = ((MemberWithStatus) r2).member.uid;
            long r4 = com.yy.appbase.account.b.n();
            if (r3 == null) goto L18;
            if (r3.longValue() != r4) goto L18;
            r0.remove();
            r1 = r1 + 1;
            goto L18
        L25:
            r14 = r14 - r1;
            androidx.lifecycle.t<Boolean> r5 = this.a.ef();
            if (r10.a().size() >= r10.c()) goto L28;
            r13 = true;
        L28:
            r5.q(Boolean.valueOf(r13));
        L32:
            com.yy.base.logger.m.l("MyFamilyOnlineVM", "init onSuccess return data is null", new Object[0]);
            r15 = this.a.hf();
            r16 = MyFamilyOnlineWindow.WindowStatus.ERROR;
            goto L30
        L5:
            r12 = null;
            goto L7
        }
    }

    static {
        k = new kotlin.reflect.l[]{z.i(new PropertyReference1Impl(f.class, "channelService", "getChannelService()Lcom/yy/hiyo/channel/base/IChannelCenterService;", 0))};
    }

    public f() {
        this.a = new androidx.lifecycle.t(MyFamilyOnlineWindow.WindowStatus.NONE);
        ArrayList<MemberWithStatus> r0 = new ArrayList();
        this.b = r0;
        this.c = new androidx.lifecycle.t(r0);
        this.d = new androidx.lifecycle.t(0);
        this.f = new androidx.lifecycle.t(Boolean.FALSE);
        this.i = new com.yy.appbase.util.w(com.yy.hiyo.channel.base.l.class);
        this.j = cf();
    }

    public static final /* synthetic */ com.yy.hiyo.proto.r.d Xe(f r0) {
        return r0.j;
    }

    public static final /* synthetic */ w Ye(f r0) {
        return r0.g;
    }

    public static final /* synthetic */ ArrayList Ze(f r0) {
        return r0.b;
    }

    public static final /* synthetic */ void af(f r0, com.yy.hiyo.proto.r.d r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void bf(f r0, w r1) {
        r0.g = r1;
    }

    private final com.yy.hiyo.proto.r.d cf() {
        com.yy.hiyo.proto.r.d r0 = new com.yy.hiyo.proto.r.d();
        r0.a = 0;
        r0.b = 0;
        r0.c = 30;
        return r0;
    }

    private final com.yy.hiyo.channel.base.l df() {
        return (com.yy.hiyo.channel.base.l) this.i.a(this, k[0]);
    }

    private final d1.e kf() {
        return new b(this);
    }

    @NotNull
    public final androidx.lifecycle.t<Boolean> ef() {
        return this.f;
    }

    @NotNull
    public final androidx.lifecycle.t<List<MemberWithStatus>> ff() {
        return this.c;
    }

    @NotNull
    public final androidx.lifecycle.t<Integer> gf() {
        return this.d;
    }

    @NotNull
    public final androidx.lifecycle.t<MyFamilyOnlineWindow.WindowStatus> hf() {
        return this.a;
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public final void m710if(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "gid");
        this.h = r4;
        d1.e r0 = kf();
        this.g = new w(r0, ReqToken.REQ_INIT);
        this.j = cf();
        this.a.q(MyFamilyOnlineWindow.WindowStatus.LOADING);
        com.yy.hiyo.channel.base.l r1 = df();
        if (r1 == null) goto L9;
        com.yy.hiyo.channel.base.service.j r5 = r1.tm(r4);
        if (r5 == null) goto L9;
        d1 r6 = r5.t3();
        if (r6 == null) goto L9;
        r6.l7(this.j, r0);
        Unit r7 = Unit.a;
    L10:
        if (r7 != null) goto L13;
        this.a.q(MyFamilyOnlineWindow.WindowStatus.ERROR);
        this.g = null;
        return;
    L13:
        return;
    L9:
        r7 = null;
        goto L10
    }

    public final void jf() {
        w r0 = this.g;
        if (r0 == null) goto L5;
        ReqToken r1 = r0.b();
    L7:
        if (r1 == ReqToken.REQ_INIT) goto L36;
        w r2 = this.g;
        if (r2 == null) goto L11;
        ReqToken r3 = r2.b();
    L12:
        ReqToken r4 = ReqToken.REQ_REFRESH;
        if (r3 == r4) goto L36;
        String r5 = this.h;
        if (r5 != null) goto L18;
    L21:
        boolean r6 = true;
    L22:
        if (r6 == false) goto L25;
        com.yy.base.logger.m.l("MyFamilyOnlineVM", "refresh: gid is empty", new Object[0]);
        return;
    L25:
        d1.e r7 = kf();
        this.g = new w(r7, r4);
        this.j = cf();
        com.yy.hiyo.channel.base.l r8 = df();
        if (r8 == null) goto L32;
        com.yy.hiyo.channel.base.service.j r9 = r8.tm(this.h);
        if (r9 == null) goto L32;
        d1 r10 = r9.t3();
        if (r10 == null) goto L32;
        r10.l7(this.j, r7);
        Unit r11 = Unit.a;
    L33:
        if (r11 != null) goto L38;
        this.a.q(MyFamilyOnlineWindow.WindowStatus.ERROR);
        this.g = null;
        return;
    L38:
        return;
    L32:
        r11 = null;
        goto L33
    L18:
        if (r5.length() == 0) goto L21;
        r6 = false;
        goto L22
    L11:
        r3 = null;
    L36:
        com.yy.base.logger.m.l("MyFamilyOnlineVM", "refresh: is requesting", new Object[0]);
        return;
    L5:
        r1 = null;
        goto L7
    }

    public final void loadMore() {
        w r0 = this.g;
        if (r0 == null) goto L5;
        ReqToken r1 = r0.b();
    L6:
        ReqToken r2 = ReqToken.REQ_REFRESH;
        if (r1 == r2) goto L42;
        w r3 = this.g;
        if (r3 == null) goto L11;
        ReqToken r4 = r3.b();
    L13:
        if (r4 == ReqToken.REQ_INIT) goto L42;
        w r5 = this.g;
        if (r5 == null) goto L17;
        ReqToken r6 = r5.b();
    L19:
        if (r6 == ReqToken.REQ_LOAD_MORE) goto L42;
        String r7 = this.h;
        if (r7 != null) goto L24;
    L27:
        boolean r8 = true;
    L28:
        if (r8 == false) goto L31;
        com.yy.base.logger.m.l("MyFamilyOnlineVM", "loadMore: gid is empty", new Object[0]);
        return;
    L31:
        a r9 = new a(this);
        this.g = new w(r9, r2);
        com.yy.hiyo.channel.base.l r10 = df();
        if (r10 == null) goto L38;
        com.yy.hiyo.channel.base.service.j r11 = r10.tm(this.h);
        if (r11 == null) goto L38;
        d1 r12 = r11.t3();
        if (r12 == null) goto L38;
        r12.l7(this.j, r9);
        Unit r13 = Unit.a;
    L39:
        if (r13 != null) goto L44;
        this.g = null;
        return;
    L44:
        return;
    L38:
        r13 = null;
        goto L39
    L24:
        if (r7.length() == 0) goto L27;
        r8 = false;
        goto L28
    L17:
        r6 = null;
        goto L19
    L11:
        r4 = null;
    L42:
        com.yy.base.logger.m.l("MyFamilyOnlineVM", "loadMore: is requesting", new Object[0]);
        return;
    L5:
        r1 = null;
        goto L6
    }
}
