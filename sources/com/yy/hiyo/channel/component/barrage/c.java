package com.yy.hiyo.channel.component.barrage;

import androidx.lifecycle.t;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.u1;
import com.yy.hiyo.channel.base.service.k;
import com.yy.hiyo.channel.base.service.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.nobleprize.GetUserShoutInfoReq;
import net.ihago.money.api.nobleprize.GetUserShoutInfoRes;
import net.ihago.money.api.nobleprize.MoneyNobleMsg;
import net.ihago.money.api.nobleprize.MoneyNobleUri;
import net.ihago.money.api.nobleprize.SendShoutReq;
import net.ihago.money.api.nobleprize.SendShoutRes;
import net.ihago.money.api.nobleprize.ShoutMsgNotify;
import net.ihago.money.api.nobleprize.SimpleCardInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    @NotNull
    public static final a c = null;

    @NotNull
    private final t<com.yy.hiyo.channel.base.bean.video.a> a;

    @NotNull
    private b b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.hiyo.proto.callback.f<MoneyNobleMsg> {
        final /* synthetic */ c a;
        final /* synthetic */ List<k.a> b;

        b(c r1, List<k.a> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull MoneyNobleMsg r8) {
            Intrinsics.checkNotNullParameter(r8, "notify");
            m.l("BarrageModel", "onNotify kUriShoutMsg " + r8.uri, new Object[0]);
            MoneyNobleUri r0 = r8.uri;
            if (r0 != MoneyNobleUri.kUriShoutMsg) goto L18;
            ShoutMsgNotify r9 = r8.shout_msg;
            if (r9 == null) goto L34;
            List<k.a> r1 = this.b;
            com.yy.hiyo.channel.base.bean.barrage.c r2 = new com.yy.hiyo.channel.base.bean.barrage.c();
            Long r3 = r9.sender;
            Intrinsics.checkNotNullExpressionValue(r3, "it.sender");
            r2.e(r3.longValue());
            Integer r4 = r9.sender_vip_lv;
            Intrinsics.checkNotNullExpressionValue(r4, "it.sender_vip_lv");
            r2.w(r4.intValue());
            Integer r5 = r9.sender_noble_lv;
            Intrinsics.checkNotNullExpressionValue(r5, "it.sender_noble_lv");
            r2.r(r5.intValue());
            String r6 = r9.sender_avatar_url;
            Intrinsics.checkNotNullExpressionValue(r6, "it.sender_avatar_url");
            r2.p(r6);
            r2.u(r9.msg);
            Long r7 = r9.priority;
            Intrinsics.checkNotNullExpressionValue(r7, "it.priority");
            r2.d(r7.longValue());
            String r10 = r9.pop_url;
            Intrinsics.checkNotNullExpressionValue(r10, "it.pop_url");
            r2.s(r10);
            String r11 = r9.skin_url;
            Intrinsics.checkNotNullExpressionValue(r11, "it.skin_url");
            r2.q(r11);
            String r12 = r9.font_color;
            Intrinsics.checkNotNullExpressionValue(r12, "it.font_color");
            r2.t(r12);
            l r13 = (l) ServiceManagerProxy.getService(l.class);
            List<SimpleCardInfo> r14 = r9.card;
            if (r14 != null) goto L9;
            r14 = r.m();
        L9:
            ArrayList r15 = new ArrayList(r.w(r14, 10));
            Iterator<T> r16 = r14.iterator();
        L11:
            if (r16.hasNext() == false) goto L13;
            SimpleCardInfo r17 = (SimpleCardInfo) r16.next();
            u1.a r18 = u1.f;
            Intrinsics.checkNotNullExpressionValue(r17, "card");
            r15.add(r18.c(r17));
            goto L11
        L13:
            r2.v(r13.OE(r15));
            Iterator<T> r19 = r1.iterator();
        L15:
            if (r19.hasNext() == false) goto L37;
            ((k.a) r19.next()).a(r2);
            goto L15
        L37:
            return;
        L34:
            return;
        L18:
            if (r0 != MoneyNobleUri.kUriIssueShout) goto L35;
            com.yy.hiyo.channel.base.bean.video.a r20 = this.a.a().f();
            if (r20 == null) goto L23;
            Integer r21 = r8.issue_shout.remain_cnt;
            Intrinsics.checkNotNullExpressionValue(r21, "notify.issue_shout.remain_cnt");
            r20.i(r21.intValue());
        L23:
            com.yy.hiyo.channel.base.bean.video.a r22 = this.a.a().f();
            if (r22 == null) goto L27;
            Long r23 = r8.issue_shout.reset_seconds;
            Intrinsics.checkNotNullExpressionValue(r23, "notify.issue_shout.reset_seconds");
            r22.j(r23.longValue());
        L27:
            com.yy.hiyo.channel.base.bean.video.a r24 = this.a.a().f();
            if (r24 == null) goto L36;
            Boolean r25 = r8.issue_shout.has;
            Intrinsics.checkNotNullExpressionValue(r25, "notify.issue_shout.has");
            r24.g(r25.booleanValue());
            return;
        L36:
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.nobleprize";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((MoneyNobleMsg) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.barrage.c$c, reason: collision with other inner class name */
    public static final class C1248c extends com.yy.hiyo.proto.callback.k<GetUserShoutInfoRes> {
        final /* synthetic */ c g;
        final /* synthetic */ com.yy.appbase.callback.b<com.yy.hiyo.channel.base.bean.video.a> h;

        C1248c(c r1, com.yy.appbase.callback.b<com.yy.hiyo.channel.base.bean.video.a> r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetUserShoutInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.l("BarrageModel", "reqBarrageConfig onError " + r3 + " , " + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetUserShoutInfoRes) r1, r2, r4);
        }

        public void x(@NotNull GetUserShoutInfoRes r9, long r10, @Nullable String r12) {
            Intrinsics.checkNotNullParameter(r9, CrashHianalyticsData.MESSAGE);
            super.w(r9, r10, r12);
            com.yy.hiyo.channel.base.bean.video.a r11 = this.g.a().f();
            if (r11 == null) goto L5;
            boolean r13 = r11.e();
        L6:
            Boolean r0 = r9.has;
            Intrinsics.checkNotNullExpressionValue(r0, "message.has");
            boolean r1 = r0.booleanValue();
            Integer r2 = r9.daily_limit;
            Intrinsics.checkNotNullExpressionValue(r2, "message.daily_limit");
            int r3 = r2.intValue();
            Integer r4 = r9.remain_cnt;
            Intrinsics.checkNotNullExpressionValue(r4, "message.remain_cnt");
            int r5 = r4.intValue();
            String r6 = r9.pop_url;
            Long r7 = r9.reset_seconds;
            Intrinsics.checkNotNullExpressionValue(r7, "message.reset_seconds");
            long r8 = r7.longValue();
            Boolean r14 = r9.is_white_list;
            Intrinsics.checkNotNullExpressionValue(r14, "message.is_white_list");
            com.yy.hiyo.channel.base.bean.video.a r15 = new com.yy.hiyo.channel.base.bean.video.a(r1, r3, r5, r6, r8, r14.booleanValue());
            r15.h(r13);
            this.g.a().q(r15);
            com.yy.appbase.callback.b<com.yy.hiyo.channel.base.bean.video.a> r16 = this.h;
            if (r16 == null) goto L9;
            r16.O1(r15, new Object[0]);
        L9:
            m.l("BarrageModel", "reqBarrageConfig onResponse " + r9.remain_cnt + "message " + r9.reset_seconds + ", " + r9.is_white_list, new Object[0]);
            return;
        L5:
            r13 = false;
            goto L6
        }
    }

    public static final class d extends com.yy.hiyo.proto.callback.k<SendShoutRes> {
        final /* synthetic */ c g;
        final /* synthetic */ com.yy.appbase.callback.b<Long> h;

        d(c r1, com.yy.appbase.callback.b<Long> r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SendShoutRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            com.yy.appbase.callback.b<Long> r0 = this.h;
            if (r0 == null) goto L5;
            r0.W8(r5, r4, new Object[0]);
        L5:
            m.l("BarrageModel", "sendBarrageMsg onError " + r4 + " , " + r5, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SendShoutRes) r1, r2, r4);
        }

        public void x(@NotNull SendShoutRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.w(r3, r4, r6);
            if (com.yy.hiyo.proto.r.u(r4) == false) goto L8;
            com.yy.hiyo.channel.base.bean.video.a r7 = this.g.a().f();
            if (r7 == null) goto L8;
            Integer r0 = r3.remain_cnt;
            Intrinsics.checkNotNullExpressionValue(r0, "message.remain_cnt");
            r7.i(r0.intValue());
        L8:
            com.yy.appbase.callback.b<Long> r8 = this.h;
            if (r8 == null) goto L11;
            r8.O1(Long.valueOf(r4), new Object[0]);
        L11:
            m.l("BarrageModel", "sendBarrageMsg onResponse " + r3.remain_cnt, new Object[0]);
        }
    }

    static {
        c = new a(null);
    }

    public c(@NotNull List<k.a> r2, @NotNull t<com.yy.hiyo.channel.base.bean.video.a> r3) {
        Intrinsics.checkNotNullParameter(r2, "listeners");
        Intrinsics.checkNotNullParameter(r3, "barrageConfig");
        this.a = r3;
        this.b = new b(this, r2);
    }

    @NotNull
    public final t<com.yy.hiyo.channel.base.bean.video.a> a() {
        return this.a;
    }

    public final void b() {
        com.yy.hiyo.proto.r.o().B(this.b);
    }

    public final void c(@Nullable com.yy.appbase.callback.b<com.yy.hiyo.channel.base.bean.video.a> r4) {
        GetUserShoutInfoReq r0 = new GetUserShoutInfoReq().newBuilder().build();
        com.yy.hiyo.proto.r.o().M(r0, new C1248c(this, r4));
    }

    public final void d(@NotNull String r3, @NotNull String r4, @Nullable com.yy.appbase.callback.b<Long> r5) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        SendShoutReq r6 = new SendShoutReq(r4).newBuilder().msg(r4).build();
        com.yy.hiyo.proto.r.o().N(r3, r6, new d(this, r5));
    }

    public final void e() {
        com.yy.hiyo.proto.r.o().S(this.b);
    }
}
