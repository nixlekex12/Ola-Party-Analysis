package com.yy.hiyo.wallet.base.privilege.service;

import androidx.annotation.UiThread;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.s1;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import net.ihago.money.api.privilege.GetRoomSeatWheatsReq;
import net.ihago.money.api.privilege.GetRoomSeatWheatsRes;
import net.ihago.money.api.privilege.GetUserWheatReq;
import net.ihago.money.api.privilege.GetUserWheatRes;
import net.ihago.money.api.privilege.GetWheatCfgReq;
import net.ihago.money.api.privilege.GetWheatCfgRes;
import net.ihago.money.api.privilege.PrivilegeNotify;
import net.ihago.money.api.privilege.Uri;
import net.ihago.money.api.privilege.UserWheatChange;
import net.ihago.money.api.privilege.UserWheatInfo;
import net.ihago.money.api.privilege.WheatCfg;
import net.ihago.money.api.privilege.WheatInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class f extends com.yy.hiyo.wallet.base.privilege.service.b<com.yy.hiyo.wallet.base.privilege.bean.b> implements com.yy.hiyo.proto.callback.f<PrivilegeNotify> {

    @NotNull
    public static final a g = null;

    @NotNull
    private String c;

    @Nullable
    private b d;

    @NotNull
    private String f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        @UiThread
        void a(long r1, @NotNull com.yy.hiyo.wallet.base.privilege.bean.b r3);
    }

    @SourceDebugExtension
    public static final class c extends k<GetWheatCfgRes> {
        final /* synthetic */ f g;
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.privilege.c<List<com.yy.hiyo.wallet.base.privilege.bean.b>> h;

        c(f r1, com.yy.hiyo.wallet.base.revenue.privilege.c<List<com.yy.hiyo.wallet.base.privilege.bean.b>> r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetWheatCfgRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            this.h.onFailed(r4, r3);
            m.l("NobleColorService", "fetchConfigs error: " + r4 + ',' + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetWheatCfgRes) r1, r2, r4);
        }

        public void x(@NotNull GetWheatCfgRes r23, long r24, @NotNull String r26) {
            Intrinsics.checkNotNullParameter(r23, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r26, RemoteMessageConst.MessageBody.MSG);
            super.w(r23, r24, r26);
            if (q(r24) == false) goto L17;
            WheatCfg r5 = r23.cfg;
            Map<Long, WheatInfo> r9 = r5.infos;
            f r10 = this.g;
            String r6 = r5.version;
            Intrinsics.checkNotNullExpressionValue(r6, "message.cfg.version");
            f.p(r10, r6);
            if (r23.ver_same.booleanValue() == true) goto L11;
            Intrinsics.checkNotNullExpressionValue(r9, "map");
            ArrayList r1 = new ArrayList(r9.size());
            Iterator<Map.Entry<Long, WheatInfo>> r7 = r9.entrySet().iterator();
        L8:
            if (r7.hasNext() == false) goto L10;
            WheatInfo r11 = r7.next().getValue();
            Long r12 = r11.id;
            Intrinsics.checkNotNullExpressionValue(r12, "value.id");
            long r13 = r12.longValue();
            Integer r14 = r11.change_type;
            Intrinsics.checkNotNullExpressionValue(r14, "value.change_type");
            int r15 = r14.intValue();
            Integer r16 = r11.change_direction;
            Intrinsics.checkNotNullExpressionValue(r16, "value.change_direction");
            int r17 = r16.intValue();
            List<String> r18 = r11.colors;
            Intrinsics.checkNotNullExpressionValue(r18, "value.colors");
            Boolean r8 = r11.is_roll;
            Intrinsics.checkNotNullExpressionValue(r8, "value.is_roll");
            r1.add(new com.yy.hiyo.wallet.base.privilege.bean.b(r13, r15, r17, r18, r8.booleanValue(), null, 0, 96, null));
            goto L8
        L10:
            this.g.k(r1);
        L16:
            this.h.b(r1);
            m.l("NobleColorService", "fetchConfigs success: " + r24 + ',' + r26, new Object[0]);
            return;
        L11:
            Map<Integer, com.yy.hiyo.wallet.base.privilege.bean.b> r2 = this.g.g();
            ArrayList r19 = new ArrayList(r2.size());
            Iterator<Map.Entry<Integer, com.yy.hiyo.wallet.base.privilege.bean.b>> r3 = r2.entrySet().iterator();
        L13:
            if (r3.hasNext() == false) goto L15;
            r19.add(r3.next().getValue());
            goto L13
        L15:
            r1 = r19;
            goto L16
        L17:
            this.h.onFailed((int) r24, r26);
            m.l("NobleColorService", "fetchConfigs error: " + r24 + ',' + r26, new Object[0]);
        }
    }

    @SourceDebugExtension
    public static final class d extends k<GetRoomSeatWheatsRes> {
        final /* synthetic */ f g;
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.privilege.c<Map<Long, com.yy.hiyo.wallet.base.privilege.bean.b>> h;
        final /* synthetic */ Ref$ObjectRef<Map<Long, com.yy.hiyo.wallet.base.privilege.bean.b>> i;

        d(f r1, com.yy.hiyo.wallet.base.revenue.privilege.c<Map<Long, com.yy.hiyo.wallet.base.privilege.bean.b>> r2, Ref$ObjectRef<Map<Long, com.yy.hiyo.wallet.base.privilege.bean.b>> r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetRoomSeatWheatsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            this.h.onFailed(r4, r3);
            m.l("NobleColorService", "fetchMultiUserPrivilege error:" + r4 + ',' + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetRoomSeatWheatsRes) r1, r2, r4);
        }

        public void x(@NotNull GetRoomSeatWheatsRes r24, long r25, @NotNull String r27) {
            Intrinsics.checkNotNullParameter(r24, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r27, RemoteMessageConst.MessageBody.MSG);
            super.w(r24, r25, r27);
            if (q(r25) == false) goto L15;
            Map<Long, UserWheatInfo> r1 = r24.infos;
            Intrinsics.checkNotNullExpressionValue(r1, "infoMap");
            f r5 = this.g;
            ArrayList r9 = new ArrayList(r1.size());
            Iterator<Map.Entry<Long, UserWheatInfo>> r2 = r1.entrySet().iterator();
        L6:
            if (r2.hasNext() == false) goto L8;
            Map.Entry<Long, UserWheatInfo> r10 = r2.next();
            WheatInfo r11 = r10.getValue().info;
            Long r12 = r10.getKey();
            Long r13 = r11.id;
            Intrinsics.checkNotNullExpressionValue(r13, "value.id");
            long r15 = r13.longValue();
            Integer r14 = r11.change_type;
            Intrinsics.checkNotNullExpressionValue(r14, "value.change_type");
            int r6 = r14.intValue();
            Integer r16 = r11.change_direction;
            Intrinsics.checkNotNullExpressionValue(r16, "value.change_direction");
            int r17 = r16.intValue();
            List<String> r7 = r11.colors;
            Intrinsics.checkNotNullExpressionValue(r7, "value.colors");
            Boolean r18 = r11.is_roll;
            Intrinsics.checkNotNullExpressionValue(r18, "value.is_roll");
            boolean r19 = r18.booleanValue();
            String r20 = r5.t();
            Long r110 = r10.getValue().expired_ts;
            Intrinsics.checkNotNullExpressionValue(r110, "it.value.expired_ts");
            r9.add(o.a(r12, new com.yy.hiyo.wallet.base.privilege.bean.b(r15, r6, r17, r7, r19, r20, r110.longValue())));
            goto L6
        L8:
            Map r3 = j0.t(r9);
            Map<Long, com.yy.hiyo.wallet.base.privilege.bean.b> r8 = this.g.e();
            f r21 = this.g;
            LinkedHashMap r22 = new LinkedHashMap();
            Iterator r23 = r3.entrySet().iterator();
        L10:
            if (r23.hasNext() == false) goto L14;
            Map.Entry r111 = (Map.Entry) r23.next();
            if (r21.x((com.yy.hiyo.wallet.base.privilege.bean.b) r111.getValue()) == false) goto L10;
            r22.put(r111.getKey(), r111.getValue());
            goto L10
        L14:
            r8.putAll(r22);
            this.h.b(j0.o(this.i.element, r3));
            m.l("NobleColorService", "fetchMultiUserPrivilege success:" + r25 + ',' + r27, new Object[0]);
            return;
        L15:
            this.h.onFailed((int) r25, r27);
            m.l("NobleColorService", "fetchMultiUserPrivilege error:" + r25 + ',' + r27, new Object[0]);
        }
    }

    public static final class e extends k<GetUserWheatRes> {
        final /* synthetic */ f g;
        final /* synthetic */ long h;
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.privilege.c<com.yy.hiyo.wallet.base.privilege.bean.b> i;

        e(f r1, long r2, com.yy.hiyo.wallet.base.revenue.privilege.c<com.yy.hiyo.wallet.base.privilege.bean.b> r4) {
            this.g = r1;
            this.h = r2;
            this.i = r4;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetUserWheatRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            this.i.onFailed(r3, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetUserWheatRes) r1, r2, r4);
        }

        public void x(@NotNull GetUserWheatRes r20, long r21, @Nullable String r23) {
            Intrinsics.checkNotNullParameter(r20, "res");
            if (q(r21) == false) goto L8;
            UserWheatInfo r1 = r20.info;
            Long r9 = r1.info.id;
            Intrinsics.checkNotNullExpressionValue(r9, "info.info.id");
            long r10 = r9.longValue();
            Integer r11 = r1.info.change_type;
            Intrinsics.checkNotNullExpressionValue(r11, "info.info.change_type");
            int r12 = r11.intValue();
            Integer r13 = r1.info.change_direction;
            Intrinsics.checkNotNullExpressionValue(r13, "info.info.change_direction");
            int r14 = r13.intValue();
            List<String> r15 = r1.info.colors;
            Intrinsics.checkNotNullExpressionValue(r15, "info.info.colors");
            Boolean r16 = r1.info.is_roll;
            Intrinsics.checkNotNullExpressionValue(r16, "info.info.is_roll");
            boolean r17 = r16.booleanValue();
            String r18 = this.g.t();
            Long r2 = r1.expired_ts;
            Intrinsics.checkNotNullExpressionValue(r2, "info.expired_ts");
            com.yy.hiyo.wallet.base.privilege.bean.b r5 = new com.yy.hiyo.wallet.base.privilege.bean.b(r10, r12, r14, r15, r17, r18, r2.longValue());
            if (this.g.x(r5) == false) goto L7;
            this.g.e().put(Long.valueOf(this.h), r5);
        L7:
            this.i.b(r5);
            m.l("NobleColorService", "fetchUserPrivilege success:" + r21 + ',' + r23, new Object[0]);
            return;
        L8:
            this.i.onFailed((int) r21, r23);
            m.l("NobleColorService", "fetchUserPrivilege error:" + r21 + ',' + r23, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.base.privilege.service.f$f, reason: collision with other inner class name */
    public static final class C2460f implements com.yy.hiyo.wallet.base.revenue.privilege.c<List<? extends com.yy.hiyo.wallet.base.privilege.bean.b>> {
        final /* synthetic */ f a;
        final /* synthetic */ UserWheatChange b;

        C2460f(f r1, UserWheatChange r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable List<com.yy.hiyo.wallet.base.privilege.bean.b> r14) {
            com.yy.hiyo.wallet.base.privilege.bean.b r15 = this.a.f((int) this.b.wheat_id.longValue());
            if (r15 == null) goto L8;
            UserWheatChange r0 = this.b;
            f r1 = this.a;
            long r3 = r15.a();
            int r5 = r15.e();
            int r6 = r15.c();
            List<String> r7 = r15.b();
            boolean r8 = r15.f();
            String r9 = r0.cid;
            Intrinsics.checkNotNullExpressionValue(r9, "updatedNotify.cid");
            Long r16 = r0.expire_ts;
            Intrinsics.checkNotNullExpressionValue(r16, "updatedNotify.expire_ts");
            com.yy.hiyo.wallet.base.privilege.bean.b r12 = new com.yy.hiyo.wallet.base.privilege.bean.b(r3, r5, r6, r7, r8, r9, r16.longValue());
            Long r17 = r0.uid;
            Intrinsics.checkNotNullExpressionValue(r17, "updatedNotify.uid");
            r1.l(r17.longValue(), r12);
            b r18 = r1.w();
            if (r18 == null) goto L9;
            Long r2 = r0.uid;
            Intrinsics.checkNotNullExpressionValue(r2, "updatedNotify.uid");
            r18.a(r2.longValue(), r12);
            return;
        L9:
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.privilege.c
        public /* bridge */ /* synthetic */ void b(List<? extends com.yy.hiyo.wallet.base.privilege.bean.b> r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.privilege.c
        public void onFailed(int r3, @Nullable String r4) {
            com.yy.hiyo.wallet.base.privilege.bean.b r5 = this.a.e().get(this.b.uid);
            if (r5 == null) goto L8;
            f r6 = this.a;
            UserWheatChange r0 = this.b;
            b r7 = r6.w();
            if (r7 == null) goto L9;
            Long r1 = r0.uid;
            Intrinsics.checkNotNullExpressionValue(r1, "updatedNotify.uid");
            r7.a(r1.longValue(), r5);
            return;
        L9:
            return;
        }
    }

    static {
        g = new a(null);
    }

    public f() {
        this.c = "";
        this.f = "";
        r.o().B(this);
    }

    public static /* synthetic */ void m(f r0, long r1, com.yy.hiyo.wallet.base.revenue.privilege.c r3) {
        s(r0, r1, r3);
    }

    public static /* synthetic */ void n(com.yy.hiyo.wallet.base.revenue.privilege.c r0, f r1) {
        r(r0, r1);
    }

    public static /* synthetic */ void o(com.yy.hiyo.wallet.base.revenue.privilege.c r0) {
        q(r0);
    }

    public static final /* synthetic */ void p(f r0, String r1) {
        r0.c = r1;
    }

    private static final void q(com.yy.hiyo.wallet.base.revenue.privilege.c r1) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        r1.b(j0.h());
    }

    private static final void r(com.yy.hiyo.wallet.base.revenue.privilege.c r1, f r2) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r1.b(r2.v());
    }

    private static final void s(f r1, long r2, com.yy.hiyo.wallet.base.revenue.privilege.c r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$callback");
        com.yy.hiyo.wallet.base.privilege.bean.b r3 = r1.e().get(Long.valueOf(r2));
        if (r3 == null) goto L6;
        r4.b(r3);
        return;
    }

    public final void A(@Nullable b r1) {
        this.d = r1;
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ long Yz() {
        return com.yy.hiyo.proto.notify.a.c(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.Map] */
    @Override // com.yy.hiyo.wallet.base.privilege.service.b, com.yy.hiyo.wallet.base.p.b
    public void b(@NotNull List<Long> r8, boolean r9, @NotNull final com.yy.hiyo.wallet.base.revenue.privilege.c<Map<Long, com.yy.hiyo.wallet.base.privilege.bean.b>> r10) {
        Intrinsics.checkNotNullParameter(r8, "uids");
        Intrinsics.checkNotNullParameter(r10, "callback");
        Ref$ObjectRef r11 = new Ref$ObjectRef();
        r11.element = j0.h();
        ArrayList r0 = new ArrayList();
        Iterator<T> r12 = r8.iterator();
    L4:
        if (r12.hasNext() == false) goto L12;
        Object r1 = r12.next();
        if (((Number) r1).longValue() == 0) goto L8;
        boolean r2 = true;
    L9:
        if (r2 == false) goto L4;
        r0.add(r1);
        goto L4
    L8:
        r2 = false;
        goto L9
    L12:
        if (r0.isEmpty() == false) goto L15;
        u.W(new com.yy.hiyo.wallet.base.privilege.service.e(r10));
        return;
    L15:
        GetRoomSeatWheatsReq r13 = new GetRoomSeatWheatsReq.Builder().cid(this.f).uid(r0).build();
        r.o().M(r13, new d(this, r10, r11));
    }

    @Override // com.yy.hiyo.wallet.base.p.c
    public void c(@NotNull com.yy.hiyo.wallet.base.revenue.privilege.c<List<com.yy.hiyo.wallet.base.privilege.bean.b>> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        GetWheatCfgReq r0 = new GetWheatCfgReq.Builder().version(this.c).build();
        r.o().M(r0, new c(this, r4));
    }

    @Override // com.yy.hiyo.wallet.base.p.b
    public void d(final long r4, boolean r6, @NotNull final com.yy.hiyo.wallet.base.revenue.privilege.c<com.yy.hiyo.wallet.base.privilege.bean.b> r7) {
        Intrinsics.checkNotNullParameter(r7, "callback");
        if (r4 > 0) goto L6;
        u.W(new com.yy.hiyo.wallet.base.privilege.service.c(r7, this));
        return;
    L6:
        if (r6 == false) goto L8;
    L11:
        GetUserWheatReq r8 = new GetUserWheatReq.Builder().uid(Long.valueOf(r4)).build();
        r.o().M(r8, new e(this, r4, r7));
        return;
    L8:
        if (x(e().get(Long.valueOf(r4))) == false) goto L11;
        u.W(new com.yy.hiyo.wallet.base.privilege.service.d(this, r4, r7));
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean g0() {
        return com.yy.hiyo.proto.callback.e.a(this);
    }

    @Override // com.yy.hiyo.wallet.base.privilege.service.b
    public /* bridge */ /* synthetic */ com.yy.hiyo.wallet.base.revenue.privilege.a h() {
        return v();
    }

    @Override // com.yy.hiyo.proto.notify.b
    @NotNull
    public String h1() {
        return "net.ihago.money.api.privilege";
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean od() {
        return com.yy.hiyo.proto.notify.a.a(this);
    }

    @NotNull
    public final String t() {
        return this.f;
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* bridge */ /* synthetic */ void u(Object r1) {
        y((PrivilegeNotify) r1);
    }

    @NotNull
    protected com.yy.hiyo.wallet.base.privilege.bean.b v() {
        return new com.yy.hiyo.wallet.base.privilege.bean.b(0, 0, 0, null, false, null, 0, 127, null);
    }

    @Nullable
    public final b w() {
        return this.d;
    }

    public final boolean x(@Nullable com.yy.hiyo.wallet.base.privilege.bean.b r8) {
        if (r8 != null) goto L5;
    L19:
        return false;
    L5:
        if (r8.a() <= 0) goto L19;
        List<String> r2 = r8.b();
        if (r2 != null) goto L9;
    L12:
        boolean r3 = true;
    L13:
        if (r3 == true) goto L19;
        if (r8.d() > 0) goto L17;
        return true;
    L17:
        if ((s1.k() / ((long) 1000)) >= r8.d()) goto L19;
        return true;
    L9:
        if (r2.isEmpty() == true) goto L12;
        r3 = false;
        goto L13
    }

    public void y(@NotNull PrivilegeNotify r6) {
        Intrinsics.checkNotNullParameter(r6, "notify");
        if (r6.uri != Uri.UriUserWheatChange) goto L10;
        UserWheatChange r7 = r6.user_wheat_change;
        m.l("NobleColorService", "onNotify, cid:" + r7.cid + ",isShow:" + r7.is_show + ",id:" + r7.wheat_id + ", expire_ts:" + r7.expire_ts, new Object[0]);
        Boolean r0 = r7.is_show;
        Intrinsics.checkNotNullExpressionValue(r0, "updatedNotify.is_show");
        if (r0.booleanValue() == false) goto L11;
        Long r1 = r7.wheat_id;
        Intrinsics.checkNotNullExpressionValue(r1, "updatedNotify.wheat_id");
        if (r1.longValue() <= 0) goto L12;
        c(new C2460f(this, r7));
        return;
    L12:
        return;
    L11:
        return;
    }

    public final void z(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ Class zJ() {
        return com.yy.hiyo.proto.notify.a.b(this);
    }
}
