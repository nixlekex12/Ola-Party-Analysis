package com.yy.hiyo.channel.service.channelgroup;

import androidx.lifecycle.t;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.base.service.channelpartyactivity.ChannelActivityModuleData;
import com.yy.hiyo.proto.callback.d;
import com.yy.hiyo.proto.callback.e;
import com.yy.hiyo.proto.callback.f;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import net.ihago.channel.srv.callact.ActInfo;
import net.ihago.channel.srv.callact.ActMsg;
import net.ihago.channel.srv.callact.ActStatus;
import net.ihago.channel.srv.callact.BatchGetLatestCreateReq;
import net.ihago.channel.srv.callact.GetConfigReq;
import net.ihago.channel.srv.callact.GetConfigRes;
import net.ihago.channel.srv.callact.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class GroupActivityService implements com.yy.hiyo.channel.base.service.channelpartyactivity.b {

    @NotNull
    private final String a;
    private boolean b;

    @NotNull
    private final ChannelActivityModuleData c;

    @NotNull
    private t<List<ActInfo>> d;

    @NotNull
    private com.yy.hiyo.channel.base.service.channelpartyactivity.b.a f;

    @NotNull
    private final b g;
    private final int h;

    public static final class a extends d<GetConfigRes> {
        final /* synthetic */ GroupActivityService d;

        a(GroupActivityService r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, @Nullable String r5, int r6) {
            m.l(GroupActivityService.c(this.d), "getConfig retryWhenError canRetry = " + r4 + " , reason = " + r5 + " , code = " + r6, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.l(GroupActivityService.c(this.d), "getConfig retryWhenError canRetry = " + r4, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetConfigRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetConfigRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.l(r4, r5, r7);
            m.l(GroupActivityService.c(this.d), "getConfig onResponse message = " + r4 + " , code = " + r5 + " , msgTip = " + r7, new Object[0]);
            if (r.u(r5) == false) goto L6;
            this.d.p(r4);
            return;
        }
    }

    public static final class b implements f<ActMsg> {
        final /* synthetic */ GroupActivityService a;

        b(GroupActivityService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull ActMsg r4) {
            Intrinsics.checkNotNullParameter(r4, "notify");
            m.l(GroupActivityService.c(this.a), "onNotify " + r4.uri + ", " + Uri.fromValue(r4.uri.intValue()), new Object[0]);
            int r0 = r4.uri.intValue();
            if (r0 != Uri.UriActCreate.getValue()) goto L6;
            GroupActivityService.b(this.a).setActivity(r4.act_create_msg.act_info);
            GroupActivityService.e(this.a, ActStatus.ACT_STATUS_PLANNING.getValue(), r4.act_create_msg.act_info);
            GroupActivityService.d(this.a, r4.act_create_msg.act_info);
            return;
        L6:
            if (r0 != Uri.UriActPrepare.getValue()) goto L10;
            GroupActivityService.b(this.a).setActivity(r4.act_prepare_msg.act_info);
            GroupActivityService r1 = this.a;
            int r2 = ActStatus.ACT_STATUS_PLANNING.getValue();
            ActInfo r5 = r4.act_prepare_msg.act_info;
        L8:
            GroupActivityService.e(r1, r2, r5);
            return;
        L10:
            if (r0 != Uri.UriActCancel.getValue()) goto L13;
            GroupActivityService.b(this.a).setActivity(r4.act_cancel_msg.act_info);
            r1 = this.a;
            r2 = ActStatus.ACT_STATUS_CANCELED.getValue();
            r5 = r4.act_cancel_msg.act_info;
            goto L8
        L13:
            if (r0 != Uri.UriActStart.getValue()) goto L16;
            GroupActivityService.b(this.a).setActivity(r4.act_start_msg.act_info);
            r1 = this.a;
            r2 = ActStatus.ACT_STATUS_PROCESSING.getValue();
            r5 = r4.act_start_msg.act_info;
            goto L8
        L16:
            if (r0 != Uri.UriActEnd.getValue()) goto L19;
            GroupActivityService.b(this.a).setActivity(r4.act_end_msg.act_info);
            r1 = this.a;
            r2 = ActStatus.ACT_STATUS_DELETE.getValue();
            r5 = r4.act_end_msg.act_info;
            goto L8
        L19:
            if (r0 != Uri.UriAwardSettle.getValue()) goto L24;
            GroupActivityService_AwardKt.c(this.a, r4);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.channel.srv.callact";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((ActMsg) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public GroupActivityService() {
        this.a = "GroupActivityService";
        this.c = new ChannelActivityModuleData();
        this.d = new t();
        this.f = new com.yy.hiyo.channel.base.service.channelpartyactivity.b.a();
        b r0 = new b(this);
        this.g = r0;
        r.o().B(r0);
        this.h = 50;
    }

    public static final /* synthetic */ ChannelActivityModuleData b(GroupActivityService r0) {
        return r0.c;
    }

    public static final /* synthetic */ String c(GroupActivityService r0) {
        return r0.a;
    }

    public static final /* synthetic */ void d(GroupActivityService r0, ActInfo r1) {
        r0.n(r1);
    }

    public static final /* synthetic */ void e(GroupActivityService r0, int r1, ActInfo r2) {
        r0.s(r1, r2);
    }

    private final void i(int r1, ActInfo r2) {
        if (r2 == null) goto L5;
        l(r2);
        return;
    }

    private final void l(ActInfo r6) {
        Integer r0 = r6.status;
        int r1 = ActStatus.ACT_STATUS_PLANNING.getValue();
        if (r0 != null) goto L6;
    L8:
        boolean r2 = false;
    L9:
        boolean r3 = !Intrinsics.c(d1.o("key_is_show_entrance_red_point_cur_act"), r6.act_id);
        if (r2 == false) goto L14;
        if (r3 == false) goto L15;
        d1.u("key_is_show_entrance_red_point" + r6.cid, true);
        d1.y("key_is_show_entrance_red_point_cur_act", r6.act_id);
        return;
    L15:
        return;
    L14:
        return;
    L6:
        if (r0.intValue() != r1) goto L8;
        r2 = true;
        goto L9
    }

    private final void n(ActInfo r4) {
        if (r4 == null) goto L4;
        String r5 = r4.cid;
    L5:
        if (r5 != null) goto L8;
        r5 = "";
    L8:
        if ((!h.C(r5)) == false) goto L11;
        this.c.getRedPointMap().put(r5, Boolean.valueOf(d1.g("key_is_show_entrance_red_point" + r5, false)));
        return;
    L11:
        return;
    L4:
        r5 = null;
        goto L5
    }

    private final void q(final List<String> r4, final Function1<? super List<ActInfo>, Unit> r5) {
        if (r4 != null) goto L4;
    L7:
        boolean r0 = true;
    L8:
        if (r0 == false) goto L10;
        return;
    L10:
        BatchGetLatestCreateReq.Builder r1 = new BatchGetLatestCreateReq.Builder();
        r1.cids = r4;
        p0.a r2 = p0.a;
        Object r3 = net.ihago.channel.srv.callact.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r3, "T::class.java.newInstance()");
        BatchGetLatestCreateReq r6 = r1.build();
        Intrinsics.checkNotNullExpressionValue(r6, "reqBuilder.build()");
        ((net.ihago.channel.srv.callact.a) ((l) r3)).a(r6).a().a(new GroupActivityService$realFetchNewestCreateChannelActivityList$1(this, r4, r5)).a(new GroupActivityService$realFetchNewestCreateChannelActivityList$2(this));
        return;
    L4:
        if (r4.isEmpty() == true) goto L7;
        r0 = false;
        goto L8
    }

    private final void s(int r3, ActInfo r4) {
        i(r3, r4);
        this.c.setValue("activity_state", Integer.valueOf(r3));
        this.c.setValue("kvo_room_channel_activity", r4);
    }

    @Override // com.yy.hiyo.channel.base.service.channelpartyactivity.b
    public void EC(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        f(kotlin.collections.r.e(r2), new GroupActivityService$fetchNewestCreateChannelActivity$1(this));
    }

    @Override // com.yy.hiyo.channel.base.service.channelpartyactivity.b
    @NotNull
    public ChannelActivityModuleData Li() {
        return this.c;
    }

    @Override // com.yy.hiyo.channel.base.service.channelpartyactivity.b
    public boolean Tc(@NotNull ActInfo r9) {
        Intrinsics.checkNotNullParameter(r9, "actInfo");
        if (h().a() != 0) goto L5;
        return false;
    L5:
        long r0 = System.currentTimeMillis();
        long r5 = 1000;
        if ((r9.end_at.longValue() * r5) > r0) goto L8;
        return false;
    L8:
        if (((r9.start_at.longValue() * r5) - r0) > h().a()) goto L12;
        return true;
    L12:
        return false;
    }

    @Override // com.yy.hiyo.channel.base.service.channelpartyactivity.b
    public void clear() {
        this.c.setActivity(null);
        this.c.setRoomActivityInfo(null);
    }

    public final void f(@NotNull List<String> r7, @NotNull Function1<? super List<ActInfo>, Unit> r8) {
        Intrinsics.checkNotNullParameter(r7, "cidList");
        Intrinsics.checkNotNullParameter(r8, "success");
        if (r7.size() <= this.h) goto L17;
        ArrayList r0 = new ArrayList();
        int r1 = 0;
        Iterator<T> r9 = r7.iterator();
        int r3 = 1;
    L6:
        if (r9.hasNext() == false) goto L15;
        Object r4 = r9.next();
        int r5 = r1 + 1;
        if (r1 >= 0) goto L10;
        kotlin.collections.r.v();
    L10:
        r0.add((String) r4);
        r3 = r3 + 1;
        if (r3 != this.h) goto L13;
        q(r0, r8);
        r0 = new ArrayList();
        r3 = 1;
    L13:
        r1 = r5;
        goto L6
    L15:
        if ((!r0.isEmpty()) == false) goto L22;
        q(r0, r8);
        return;
    L22:
        return;
    L17:
        q(r7, r8);
    }

    @Override // com.yy.hiyo.channel.base.service.channelpartyactivity.b
    public void ff() {
        new com.yy.hiyo.channel.service.request.join.e().L(new GroupActivityService$fetchMyJoinChannelPlanActivity$1(this));
    }

    @Override // com.yy.hiyo.channel.base.service.channelpartyactivity.b
    public void getConfig() {
        if (this.b == false) goto L5;
        return;
    L5:
        r.o().M(new GetConfigReq.Builder().build(), new a(this));
    }

    @Override // com.yy.hiyo.channel.base.service.channelpartyactivity.b
    @Nullable
    public ActInfo gk(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        List<ActInfo> r0 = yt().f();
        if (r0 == null) goto L15;
        Iterator<T> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L25;
        ActInfo r2 = (ActInfo) r1.next();
        if (r2.cid.equals(r5) == false) goto L6;
        Integer r3 = r2.status;
        int r4 = ActStatus.ACT_STATUS_PLANNING.getValue();
        if (r3 == null) goto L6;
        if (r3.intValue() != r4) goto L6;
        return r2;
    L25:
        return null;
    L15:
        return null;
    }

    @NotNull
    public com.yy.hiyo.channel.base.service.channelpartyactivity.b.a h() {
        return this.f;
    }

    public void p(@NotNull GetConfigRes r4) {
        Intrinsics.checkNotNullParameter(r4, "configRes");
        this.b = true;
        com.yy.hiyo.channel.base.service.channelpartyactivity.b.a r0 = h();
        Long r1 = r4.notify_before_start;
        Intrinsics.checkNotNullExpressionValue(r1, "configRes.notify_before_start");
        r0.e(r1.longValue());
        Long r2 = r4.act_last_max;
        Intrinsics.checkNotNullExpressionValue(r2, "configRes.act_last_max");
        r0.b(r2.longValue());
        Long r3 = r4.act_last_min;
        Intrinsics.checkNotNullExpressionValue(r3, "configRes.act_last_min");
        r0.c(r3.longValue());
        Long r5 = r4.act_less_start;
        Intrinsics.checkNotNullExpressionValue(r5, "configRes.act_less_start");
        r0.d(r5.longValue());
    }

    @Override // com.yy.hiyo.channel.base.service.channelpartyactivity.b
    @NotNull
    public t<List<ActInfo>> yt() {
        return this.d;
    }
}
