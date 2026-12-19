package com.yy.hiyo.im.session.recommend;

import android.app.Application;
import android.os.Message;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.DiscoveryChannelParams;
import com.yy.hiyo.im.session.viewmodel.BizViewModel;
import com.yy.hiyo.proto.callback.k;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.EventTracking;
import net.ihago.room.api.rrec.ImRecomReq;
import net.ihago.room.api.rrec.ImRecomRes;
import net.ihago.room.api.rrec.ImRecomType;
import net.ihago.room.api.rrec.RoomList;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class ChannelGroupRecommendViewModel extends BizViewModel {

    @NotNull
    private final t<h> f;
    private boolean g;

    @NotNull
    private final j h;

    public static final class a extends k<ImRecomRes> {
        final /* synthetic */ ChannelGroupRecommendViewModel g;
        final /* synthetic */ boolean h;

        a(ChannelGroupRecommendViewModel r1, boolean r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ImRecomRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.l("IM_RECOMMEND", "recommend onError " + r3 + ' ' + r4, new Object[0]);
            ChannelGroupRecommendViewModel.gf(this.g).n(null);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ImRecomRes) r1, r2, r4);
        }

        public void x(@NotNull ImRecomRes r8, long r9, @Nullable String r11) {
            Intrinsics.checkNotNullParameter(r8, CrashHianalyticsData.MESSAGE);
            super.w(r8, r9, r11);
            m.l("IM_RECOMMEND", "recommend success " + r9 + ' ' + r11 + ' ' + r8, new Object[0]);
            t r10 = ChannelGroupRecommendViewModel.gf(this.g);
            Object r1 = null;
            if (Intrinsics.c(r8.is_group_discover, Boolean.TRUE) == false) goto L8;
            m.l("IM_RECOMMEND", "recommend is group discover", new Object[0]);
            if (d1.g("im_chat_session_discover_group_deleted", false) == true) goto L81;
            r1 = h.a.a;
        L81:
            r10.q(r1);
            return;
        L8:
            String r2 = "";
            if (this.h == false) goto L74;
            Map<Integer, RoomList> r12 = r8.im_recom_type_chs;
            if (r12 == null) goto L81;
            RoomList r4 = r12.get(Integer.valueOf(ImRecomType.IM_RECOM_TYPE_EDGE_BALL.getValue()));
            if (r4 == null) goto L24;
            List<RoomTabItem> r5 = r4.chs;
            if (r5 == null) goto L24;
            RoomTabItem r6 = (RoomTabItem) r.j0(r5);
            if (r6 == null) goto L24;
            m.l("IM_RECOMMEND", "recommend EdgeBall", new Object[0]);
            String r13 = r8.token;
            if (r13 == null) goto L22;
            Intrinsics.checkNotNullExpressionValue(r13, "message.token ?: \"\"");
            r2 = r13;
        L22:
            Object r14 = new h.b.C1963b(r6, r2);
        L23:
            r1 = r14;
        L24:
            RoomList r7 = r12.get(Integer.valueOf(ImRecomType.IM_RECOM_TYPE_3D.getValue()));
            if (r7 == null) goto L35;
            List<RoomTabItem> r15 = r7.chs;
            if (r15 == null) goto L35;
            RoomTabItem r16 = (RoomTabItem) r.j0(r15);
            if (r16 == null) goto L35;
            m.l("IM_RECOMMEND", "recommend party3d", new Object[0]);
            String r17 = r8.token;
            if (r17 == null) goto L34;
            Intrinsics.checkNotNullExpressionValue(r17, "message.token ?: \"\"");
            r2 = r17;
        L34:
            r14 = new h.b.e(r16, r2);
        L35:
            RoomList r18 = r12.get(Integer.valueOf(ImRecomType.IM_RECOM_TYPE_GANG_UP.getValue()));
            if (r18 == null) goto L46;
            List<RoomTabItem> r19 = r18.chs;
            if (r19 == null) goto L46;
            RoomTabItem r20 = (RoomTabItem) r.j0(r19);
            if (r20 == null) goto L46;
            m.l("IM_RECOMMEND", "recommend GangUp", new Object[0]);
            String r21 = r8.token;
            if (r21 != null) goto L44;
            r21 = "";
        L45:
            Object r22 = new h.b.c(r20, r21);
        L47:
            if (r22 == null) goto L49;
        L48:
            r1 = r22;
            goto L81
        L49:
            RoomList r23 = r12.get(Integer.valueOf(ImRecomType.IM_RECOM_TYPE_HOT.getValue()));
            if (r23 == null) goto L60;
            List<RoomTabItem> r24 = r23.chs;
            if (r24 == null) goto L60;
            RoomTabItem r25 = (RoomTabItem) r.j0(r24);
            if (r25 == null) goto L60;
            m.l("IM_RECOMMEND", "recommend Hot", new Object[0]);
            String r26 = r8.token;
            if (r26 != null) goto L58;
            r26 = "";
        L59:
            r22 = new h.b.d(r25, r26);
        L61:
            if (r22 != null) goto L48;
            RoomList r110 = r12.get(Integer.valueOf(ImRecomType.IM_RECOM_TYPE_SOCIAL.getValue()));
            if (r110 == null) goto L81;
            List<RoomTabItem> r111 = r110.chs;
            if (r111 == null) goto L81;
            RoomTabItem r112 = (RoomTabItem) r.j0(r111);
            if (r112 == null) goto L81;
            m.l("IM_RECOMMEND", "recommend Communication", new Object[0]);
            String r27 = r8.token;
            if (r27 == null) goto L73;
            Intrinsics.checkNotNullExpressionValue(r27, "message.token ?: \"\"");
            r2 = r27;
        L73:
            r1 = new h.b.a(r112, r2);
            goto L81
        L58:
            Intrinsics.checkNotNullExpressionValue(r26, "message.token ?: \"\"");
        L60:
            r22 = null;
            goto L61
        L44:
            Intrinsics.checkNotNullExpressionValue(r21, "message.token ?: \"\"");
        L46:
            r22 = null;
            goto L47
        L74:
            List<RoomTabItem> r113 = r8.channels;
            Intrinsics.checkNotNullExpressionValue(r113, "message.channels");
            RoomTabItem r114 = (RoomTabItem) r.j0(r113);
            if (r114 == null) goto L81;
            m.l("IM_RECOMMEND", "recommend Hot old", new Object[0]);
            String r28 = r8.token;
            if (r28 == null) goto L80;
            Intrinsics.checkNotNullExpressionValue(r28, "message.token ?: \"\"");
            r2 = r28;
        L80:
            r1 = new h.b.d(r114, r2);
            goto L81
        }
    }

    public ChannelGroupRecommendViewModel(@NotNull Application r2) {
        Intrinsics.checkNotNullParameter(r2, "application");
        super(r2);
        this.f = new t();
        this.h = new j();
    }

    public static final /* synthetic */ t gf(ChannelGroupRecommendViewModel r0) {
        return r0.f;
    }

    private final void jf(h.b r10) {
        String r3 = r10.a().id;
        EnterParam.b r0 = EnterParam.of(r3).Z(110).e0(true).o0("token", r10.b());
        FirstEntType r4 = FirstEntType.IM;
        boolean r5 = r10 instanceof h.b.a;
        if (r5 == false) goto L6;
        String r8 = "5";
    L17:
        EnterParam r1 = r0.a0(new EntryInfo(r4, "1", r8)).V();
        Intrinsics.checkNotNullExpressionValue(r1, "of(channelId)\n          …   )\n            .build()");
        Message r2 = Message.obtain();
        r2.what = com.yy.appbase.a.d.f;
        r2.obj = r1;
        v.r().v(r2);
        if ((r10 instanceof h.b.d) == false) goto L20;
        String r6 = "1";
    L32:
        g r7 = g.a;
        String r9 = r10.a().gameid;
        Intrinsics.checkNotNullExpressionValue(r9, "imRecommendRes.roomTabItem.gameid");
        Intrinsics.checkNotNullExpressionValue(r3, RemoteMessageConst.Notification.CHANNEL_ID);
        String r11 = r10.b();
        if (r10.a().event_tracking_id != EventTracking.EVENT_TRACKING_COLD_BOOST) goto L35;
        boolean r12 = true;
    L36:
        r7.g(r9, r3, r11, r6, r12);
        return;
    L35:
        r12 = false;
        goto L36
    L20:
        if (r5 == false) goto L24;
        String r13 = "2";
    L22:
        r6 = r13;
        goto L32
    L24:
        if ((r10 instanceof h.b.c) == false) goto L27;
        r13 = "3";
        goto L22
    L27:
        if ((r10 instanceof h.b.e) == false) goto L30;
        r13 = "4";
        goto L22
    L30:
        if ((r10 instanceof h.b.C1963b) == false) goto L39;
        r6 = "5";
        goto L32
    L39:
        throw new NoWhenBranchMatchedException();
    L6:
        if ((r10 instanceof h.b.c) == false) goto L9;
        r8 = "6";
        goto L17
    L9:
        if ((r10 instanceof h.b.d) == false) goto L12;
        r8 = "1";
        goto L17
    L12:
        if ((r10 instanceof h.b.e) == false) goto L15;
        r8 = "8";
        goto L17
    L15:
        if ((r10 instanceof h.b.C1963b) == false) goto L41;
        r8 = "9";
        goto L17
    L41:
        throw new NoWhenBranchMatchedException();
    }

    public static /* synthetic */ LiveData lf(ChannelGroupRecommendViewModel r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = true;
    L6:
        return r0.kf(r1);
    }

    public final void hf() {
        h r0 = this.f.f();
        if (r0 != null) goto L5;
        return;
    L5:
        g r1 = g.a;
        r1.c();
        if ((r0 instanceof h.a) == false) goto L9;
        v.r().e(com.yy.hiyo.channel.b.g, new DiscoveryChannelParams(DiscoveryChannelParams.From.IM_SESSION));
        r1.a();
        return;
    L9:
        if ((r0 instanceof h.b) == false) goto L21;
        h.b r2 = (h.b) r0;
        jf(r2);
        this.h.a(r2.c());
        boolean r3 = true;
        if ((r2 instanceof h.b.c) == false) goto L13;
        boolean r4 = true;
    L14:
        if (r4 == true) goto L17;
        r3 = r2 instanceof h.b.e;
    L17:
        if (r3 == false) goto L22;
        kf(false);
        return;
    L22:
        return;
    L13:
        r4 = r2 instanceof h.b.a;
        goto L14
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public final void m780if() {
        if ((this.f.f() instanceof h.a) == false) goto L5;
        d1.u("im_chat_session_discover_group_deleted", true);
    L5:
        this.g = true;
        kf(false);
    }

    @NotNull
    public final LiveData<h> kf(boolean r7) {
        if (this.g == true) goto L5;
        if (r7 == false) goto L20;
        m.l("IM_RECOMMEND", "recommend use cache", new Object[0]);
        h r8 = this.f.f();
        if (r8 == null) goto L20;
        if ((r8 instanceof h.b.d) == false) goto L19;
        if (com.yy.hiyo.im.session.utils.b.a.b() == false) goto L19;
        this.f.q(null);
    L19:
        return this.f;
    L20:
        boolean r9 = !com.yy.appbase.account.b.s();
        if (r9 == false) goto L27;
        List<Integer> r4 = this.h.b();
        if (r4.isEmpty() == false) goto L25;
    L24:
        this.f.q(null);
    L9:
        return this.f;
    L25:
        m.l("IM_RECOMMEND", "recommend request " + r4, new Object[0]);
        ImRecomReq r0 = new ImRecomReq.Builder().limit(1).im_recom_types(r4).build();
        String r1 = "{\n            // 构造请求房间类…stType).build()\n        }";
    L26:
        Intrinsics.checkNotNullExpressionValue(r0, r1);
        com.yy.hiyo.proto.r.o().H(r0, new a(this, r9));
        goto L9
    L27:
        com.yy.hiyo.im.session.utils.b r5 = com.yy.hiyo.im.session.utils.b.a;
        if (r5.b() == false) goto L30;
    L33:
        m.l("IM_RECOMMEND", "recommend should not request hot", new Object[0]);
        goto L24
    L30:
        if (r5.c() == false) goto L33;
        m.l("IM_RECOMMEND", "recommend request hot", new Object[0]);
        r0 = new ImRecomReq.Builder().limit(1).build();
        r1 = "{\n            if (!HotRe…s\n            }\n        }";
        goto L26
    L5:
        if (this.f.f() == null) goto L7;
        this.f.q(null);
    L7:
        m.l("IM_RECOMMEND", "recommend is deleted", new Object[0]);
        goto L9
    }
}
