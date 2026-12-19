package com.yy.hiyo.channel.service.request.config;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.base.bean.ChannelPermissionData;
import com.yy.hiyo.channel.base.bean.b1;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.SeatPatternInfo;
import net.ihago.channel.srv.mgr.StartShowPageReq;
import net.ihago.channel.srv.mgr.StartShowPageRes;
import net.ihago.channel.srv.mgr.StartShowPageType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a extends com.yy.hiyo.channel.base.a {

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.config.a$a, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C1737a extends com.yy.hiyo.proto.callback.d<StartShowPageRes> {
        final /* synthetic */ a d;
        final /* synthetic */ com.yy.appbase.callback.b<ChannelPermissionData> f;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.config.a$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1738a implements Runnable {
            final /* synthetic */ com.yy.appbase.callback.b a;
            final /* synthetic */ ChannelPermissionData b;

            public RunnableC1738a(com.yy.appbase.callback.b r1, ChannelPermissionData r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.O1(this.b, new Object[0]);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.config.a$a$b */
        @SourceDebugExtension
        public static final class b implements Runnable {
            final /* synthetic */ com.yy.appbase.callback.b a;
            final /* synthetic */ long b;
            final /* synthetic */ String c;

            public b(com.yy.appbase.callback.b r1, long r2, String r4) {
                this.a = r1;
                this.b = r2;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.W8((int) this.b, this.c, new Object[0]);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.config.a$a$c */
        @SourceDebugExtension
        public static final class c implements Runnable {
            final /* synthetic */ com.yy.appbase.callback.b a;
            final /* synthetic */ int b;
            final /* synthetic */ String c;

            public c(com.yy.appbase.callback.b r1, int r2, String r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.W8(this.b, this.c, new Object[0]);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.config.a$a$d */
        @SourceDebugExtension
        public static final class d implements Runnable {
            final /* synthetic */ com.yy.appbase.callback.b a;

            public d(com.yy.appbase.callback.b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.W8(100, "ChannelPermissionRequestManager#getPermission retryWhenTimeout", new Object[0]);
            }
        }

        C1737a(a r1, com.yy.appbase.callback.b<ChannelPermissionData> r2) {
            this.d = r1;
            this.f = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, @Nullable String r5, int r6) {
            m.d("ChannelPermissionRequestManager", "getPermission retryWhenError. errorCode:" + r6 + " reason:" + r5, new Object[0]);
            com.yy.appbase.callback.b<ChannelPermissionData> r7 = this.f;
            if (u.O() == false) goto L5;
            r7.W8(r6, r5, new Object[0]);
        L6:
            return false;
        L5:
            u.W(new c(r7, r6, r5));
            goto L6
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            m.d("ChannelPermissionRequestManager", "getPermission retryWhenTimeout.", new Object[0]);
            com.yy.appbase.callback.b<ChannelPermissionData> r0 = this.f;
            if (u.O() == false) goto L5;
            r0.W8(100, "ChannelPermissionRequestManager#getPermission retryWhenTimeout", new Object[0]);
        L6:
            return false;
        L5:
            u.W(new d(r0));
            goto L6
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(StartShowPageRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull StartShowPageRes r38, long r39, @Nullable String r41) {
            Intrinsics.checkNotNullParameter(r38, CrashHianalyticsData.MESSAGE);
            if (r.u(r39) == false) goto L14;
            Boolean r2 = r38.permit_share_screen;
            Intrinsics.checkNotNullExpressionValue(r2, "message.permit_share_screen");
            if (r2.booleanValue() == true) goto L7;
        L9:
            boolean r3 = false;
        L10:
            Boolean r4 = r38.permit_multivideo;
            Intrinsics.checkNotNullExpressionValue(r4, "message.permit_multivideo");
            boolean r10 = r4.booleanValue();
            Boolean r5 = r38.permit_radio_audio;
            Intrinsics.checkNotNullExpressionValue(r5, "message.permit_radio_audio");
            boolean r11 = r5.booleanValue();
            Boolean r6 = r38.permit_radio_video;
            Intrinsics.checkNotNullExpressionValue(r6, "message.permit_radio_video");
            boolean r12 = r6.booleanValue();
            Boolean r7 = r38.permit_chat;
            Intrinsics.checkNotNullExpressionValue(r7, "message.permit_chat");
            boolean r13 = r7.booleanValue();
            Integer r8 = r38.max_channel_count;
            Intrinsics.checkNotNullExpressionValue(r8, "message.max_channel_count");
            int r9 = r8.intValue();
            String r14 = r38.cid;
            Intrinsics.checkNotNullExpressionValue(r14, "message.cid");
            Integer r15 = r38.max_show_channel_count;
            Intrinsics.checkNotNullExpressionValue(r15, "message.max_show_channel_count");
            int r16 = r15.intValue();
            String r17 = r38.room_avatar;
            Intrinsics.checkNotNullExpressionValue(r17, "message.room_avatar");
            String r18 = r38.room_avatar_3d_party;
            Intrinsics.checkNotNullExpressionValue(r18, "message.room_avatar_3d_party");
            Boolean r19 = r38.is_cover_audit;
            Intrinsics.checkNotNullExpressionValue(r19, "message.is_cover_audit");
            boolean r110 = r19.booleanValue();
            Integer r20 = r38.mod_cname_limit_time;
            Intrinsics.checkNotNullExpressionValue(r20, "message.mod_cname_limit_time");
            int r21 = r20.intValue();
            Boolean r22 = r38.only_live;
            Intrinsics.checkNotNullExpressionValue(r22, "message.only_live");
            boolean r23 = r22.booleanValue();
            List<Integer> r24 = r38.tabs;
            Intrinsics.checkNotNullExpressionValue(r24, "message.tabs");
            List<Long> r25 = r38.chat_seat_patterns;
            Intrinsics.checkNotNullExpressionValue(r25, "message.chat_seat_patterns");
            Long r26 = r38.chat_current_seat_pattern;
            Intrinsics.checkNotNullExpressionValue(r26, "message.chat_current_seat_pattern");
            long r27 = r26.longValue();
            List<Long> r28 = r38.paid_show_steps.tickets;
            Intrinsics.checkNotNullExpressionValue(r28, "message.paid_show_steps.tickets");
            List<Long> r29 = r38.paid_show_steps.viewers;
            Intrinsics.checkNotNullExpressionValue(r29, "message.paid_show_steps.viewers");
            Long r30 = r38.paid_show_steps.viewer_free_time;
            Intrinsics.checkNotNullExpressionValue(r30, "message.paid_show_steps.viewer_free_time");
            ChannelPermissionData r31 = new ChannelPermissionData(r10, r11, r12, r13, r9, r14, r16, r17, r18, r110, r21, r23, r3, r24, r25, r27, new b1(r28, r29, r30.longValue(), false, 8, null));
            com.yy.hiyo.channel.creator.service.c r32 = (com.yy.hiyo.channel.creator.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.creator.service.c.class);
            a r33 = this.d;
            List<SeatPatternInfo> r34 = r38.usable_seat_patterns;
            Intrinsics.checkNotNullExpressionValue(r34, "message.usable_seat_patterns");
            r32.rD(r33.p(r34));
            com.yy.hiyo.channel.creator.service.c r35 = (com.yy.hiyo.channel.creator.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.creator.service.c.class);
            a r36 = this.d;
            List<SeatPatternInfo> r37 = r38.current_seat_patterns;
            Intrinsics.checkNotNullExpressionValue(r37, "message.current_seat_patterns");
            r35.B3(r36.p(r37));
            m.l("ChannelPermissionRequestManager", "getPermission success multiVideoPermission:" + r31 + ", movie:" + r38.permit_share_screen + ", huawei:" + l.y0 + " 3dcover = " + r38.room_avatar_3d_party, new Object[0]);
            String r40 = "key_permit_multivideo" + com.yy.appbase.account.b.n();
            Boolean r42 = r38.permit_multivideo;
            Intrinsics.checkNotNullExpressionValue(r42, "message.permit_multivideo");
            d1.u(r40, r42.booleanValue());
            String r43 = "key_permit_radio_audio" + com.yy.appbase.account.b.n();
            Boolean r44 = r38.permit_radio_audio;
            Intrinsics.checkNotNullExpressionValue(r44, "message.permit_radio_audio");
            d1.u(r43, r44.booleanValue());
            String r45 = "key_permit_radio_video" + com.yy.appbase.account.b.n();
            Boolean r46 = r38.permit_radio_video;
            Intrinsics.checkNotNullExpressionValue(r46, "message.permit_radio_video");
            d1.u(r45, r46.booleanValue());
            d1.u("key_permitmovie" + com.yy.appbase.account.b.n(), r3);
            d1.y("key_create_channel_tab_list" + com.yy.appbase.account.b.n(), com.yy.base.utils.json.a.o(r38.tabs));
            com.yy.appbase.callback.b<ChannelPermissionData> r1 = this.f;
            if (u.O() == false) goto L13;
            r1.O1(r31, new Object[0]);
            return;
        L13:
            u.W(new RunnableC1738a(r1, r31));
            return;
        L7:
            if (l.y0 == false) goto L9;
            r3 = true;
            goto L10
        L14:
            m.d("ChannelPermissionRequestManager", "getPermission respond err. errorCode:" + r39 + " reason:" + r41, new Object[0]);
            com.yy.appbase.callback.b<ChannelPermissionData> r47 = this.f;
            if (u.O() == false) goto L17;
            r47.W8((int) r39, r41, new Object[0]);
            return;
        L17:
            u.W(new b(r47, r39, r41));
        }
    }

    public a() {
    }

    @NotNull
    public final List<com.yy.hiyo.channel.creator.bean.e> p(@NotNull List<SeatPatternInfo> r6) {
        Intrinsics.checkNotNullParameter(r6, "listInfo");
        ArrayList r0 = new ArrayList();
        Iterator<T> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        SeatPatternInfo r1 = (SeatPatternInfo) r7.next();
        com.yy.hiyo.channel.creator.bean.e r2 = new com.yy.hiyo.channel.creator.bean.e();
        String r3 = r1.pid;
        Intrinsics.checkNotNullExpressionValue(r3, "it.pid");
        r2.d(r3);
        List<Integer> r4 = r1.patterns;
        Intrinsics.checkNotNullExpressionValue(r4, "it.patterns");
        r2.c(r4);
        r0.add(r2);
        goto L4
    L6:
        return r0;
    }

    public final void q(@NotNull com.yy.appbase.callback.b<ChannelPermissionData> r4, boolean r5, @Nullable String r6) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        m.l("ChannelPermissionRequestManager", "getPermission", new Object[0]);
        if (r5 == false) goto L5;
        StartShowPageType r7 = StartShowPageType.SSPT_GROUP_INNER_SHOW;
    L6:
        int r8 = r7.getValue();
        StartShowPageReq r9 = new StartShowPageReq.Builder().channel_cid(r6).type(Integer.valueOf(r8)).build();
        r.o().M(r9, new C1737a(this, r4));
        return;
    L5:
        r7 = StartShowPageType.SSPT_MAIN_SHOW;
        goto L6
    }
}
