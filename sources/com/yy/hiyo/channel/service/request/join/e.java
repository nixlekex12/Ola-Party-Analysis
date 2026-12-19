package com.yy.hiyo.channel.service.request.join;

import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import biz.CInfo;
import biz.ChannelMember;
import biz.ClientHardware;
import biz.PluginInfo;
import biz.SeatUser;
import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.t;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.f1;
import com.yy.appbase.unifyconfig.config.q9;
import com.yy.appbase.unifyconfig.config.r9;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelDynamicInfo;
import com.yy.hiyo.channel.base.bean.ChannelExtInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelLeaveResp;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.c1;
import com.yy.hiyo.channel.base.bean.d1;
import com.yy.hiyo.channel.base.bean.h1;
import com.yy.hiyo.channel.base.bean.j1;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.t0;
import com.yy.hiyo.channel.base.bean.u0;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.module.main.EnterChannelCallbackWrap;
import com.yy.hiyo.channel.v2;
import com.yy.hiyo.proto.p0;
import com.yy.hiyo.proto.r;
import common.Detail;
import common.DetailTypeURI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import net.ihago.channel.srv.mgr.BanInfo;
import net.ihago.channel.srv.mgr.ECode;
import net.ihago.channel.srv.mgr.EnterExt;
import net.ihago.channel.srv.mgr.EnterReq;
import net.ihago.channel.srv.mgr.EnterRes;
import net.ihago.channel.srv.mgr.GameContext;
import net.ihago.channel.srv.mgr.GetMyFamilyReq;
import net.ihago.channel.srv.mgr.GetMyFamilyRes;
import net.ihago.channel.srv.mgr.GetMyJoinedReq;
import net.ihago.channel.srv.mgr.GetMyJoinedRes;
import net.ihago.channel.srv.mgr.GetUserJoinedReq;
import net.ihago.channel.srv.mgr.GetUserJoinedRes;
import net.ihago.channel.srv.mgr.HiidoInfo;
import net.ihago.channel.srv.mgr.LeaveReq;
import net.ihago.channel.srv.mgr.LeaveRes;
import net.ihago.channel.srv.mgr.MatchInfo;
import net.ihago.channel.srv.mgr.MobileDeviceSpec;
import net.ihago.channel.srv.mgr.ShowInfo;
import net.ihago.channel.srv.mgr.TransEnterInfo;
import net.ihago.channel.srv.mgr.TranscodeInfo;
import net.ihago.channel.srv.mgr.UserARGift;
import net.ihago.ktv.api.biz.UserLevelMickReq;
import net.ihago.ktv.api.biz.UserLevelMickRes;
import net.ihago.money.api.family.GetFamilyProfileReq;
import net.ihago.money.api.family.GetFamilyProfileRes;
import net.ihago.room.api.rrec.GetUserRecentlyHistoryReq;
import net.ihago.room.api.rrec.GetUserRecentlyHistoryRes;

/* JADX INFO: loaded from: classes7.dex */
public class e extends com.yy.hiyo.channel.base.a {
    private static k d;
    private static k e;

    @NonNull
    private final net.ihago.channel.srv.mgr.a b;
    private com.yy.hiyo.channel.service.request.b<l.f> c;

    class a extends com.yy.hiyo.proto.callback.d<GetMyJoinedRes> {
        final /* synthetic */ long d;
        final /* synthetic */ e f;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.join.e$a$a, reason: collision with other inner class name */
        class RunnableC1745a implements Runnable {
            final /* synthetic */ a a;

            RunnableC1745a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                m.d("ChannelRequest_Join", "getMyJoinedChannels error Timeout!", new Object[0]);
                e.w(this.a.f, 100, new Exception("Time out!"));
                e.E(this.a.f).d();
                com.yy.hiyo.channel.base.a.o("channel/myjoin", SystemClock.uptimeMillis() - this.a.d, false, 99);
            }
        }

        class b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ int b;
            final /* synthetic */ a c;

            b(a r1, String r2, int r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                e r0 = this.c.f;
                StringBuilder r2 = new StringBuilder();
                String r3 = this.a;
                if (r3 != null) goto L6;
                r3 = "";
            L6:
                r2.append(r3);
                r2.append(" code:");
                r2.append(this.b);
                e.w(r0, 100, new Exception(r2.toString()));
                m.d("ChannelRequest_Join", "getMyJoinedChannels netError code:%d, reason:%s!", new Object[]{Integer.valueOf(this.b), this.a});
                e.E(this.c.f).d();
                com.yy.hiyo.channel.base.a.o("channel/myjoin", SystemClock.uptimeMillis() - this.c.d, false, this.b);
            }
        }

        a(e r1, long r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        @UiThread
        @Deprecated
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((GetMyJoinedRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new b(this, r2, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new RunnableC1745a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        @UiThread
        public /* bridge */ /* synthetic */ void l(@NonNull GetMyJoinedRes r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        @UiThread
        @Deprecated
        public void m(@Nullable GetMyJoinedRes r2) {
            if (com.yy.base.g.f == true) goto L7;
            e.E(this.f).d();
            return;
        L7:
            throw new RuntimeException("ChannelRequest_Join error, use old result!");
        }

        @UiThread
        public void n(@NonNull GetMyJoinedRes r19, long r20, String r22) {
            String r3 = "";
            if (r.u(r20) == false) goto L58;
            ArrayList r2 = new ArrayList(r19.cinfos.size());
            List<CInfo> r7 = r19.cinfos;
            List<GetMyJoinedRes.ChannelMemberAndCID> r8 = r19.channel_members;
            if (r7 != null) goto L7;
        L57:
            m.l("ChannelRequest_Join", "getMyJoinedChannels success datas:%s!", new Object[]{r2.toString()});
            e.v(this.f, r2);
            com.yy.hiyo.channel.base.a.o("channel/myjoin", SystemClock.uptimeMillis() - this.d, true, r20);
        L62:
            e.E(this.f).d();
            return;
        L7:
            if (r7.size() <= 0) goto L57;
            if (r7.size() != r19.game_msg_entry.size()) goto L11;
            boolean r9 = true;
        L12:
            Iterator<CInfo> r10 = r7.iterator();
            int r11 = 0;
        L14:
            if (r10.hasNext() == false) goto L57;
            CInfo r12 = r10.next();
            if (r12 == null) goto L14;
            MyJoinChannelItem r13 = com.yy.hiyo.channel.base.a.d(r12);
            Iterator<GetMyJoinedRes.ChannelMemberAndCID> r14 = r8.iterator();
            boolean r15 = false;
        L19:
            if (r14.hasNext() == false) goto L28;
            GetMyJoinedRes.ChannelMemberAndCID r16 = r14.next();
            if (p1.k(r12.cid, r16.cid) == false) goto L27;
            r13.myRoleData = com.yy.hiyo.channel.base.a.b(r16.member);
            PluginInfo r5 = r16.plugin_info;
            if (r5 == null) goto L27;
            if (com.yy.base.utils.r.e(r5.pid) == true) goto L27;
            r13.mPluginData = com.yy.hiyo.channel.base.a.f(r16.plugin_info, "", r16.cid);
        L27:
            r15 = true;
            goto L19
        L28:
            if (r15 == true) goto L35;
            if (com.yy.base.g.f == false) goto L35;
            throw new RuntimeException("后台返回无效数据，没有一一对应，没有返回角色信息！");
        L35:
            if (p1.G(r13.cid) == false) goto L40;
            if (r13.ownerUid <= 0) goto L40;
            r2.add(r13);
        L43:
            if (r11 >= com.yy.base.utils.r.t(r19.role_count)) goto L46;
            r13.roleCount = r19.role_count.get(r11).intValue();
        L46:
            if (r11 >= com.yy.base.utils.r.t(r19.role_limit)) goto L49;
            r13.roleLimit = r19.role_limit.get(r11).intValue();
        L49:
            if (r11 < com.yy.base.utils.r.t(r19.is_video_anchor)) goto L51;
        L53:
            r13.roomShowType = r12.room_show_type.intValue();
            r13.channelShowPermit = r12.channel_show_permit.intValue();
            if (r9 == false) goto L56;
            r13.transClient = r19.game_msg_entry.get(r11).booleanValue();
        L56:
            r11 = r11 + 1;
            goto L14
        L51:
            if (r19.is_video_anchor.get(r11).booleanValue() == false) goto L53;
            r13.videoAnchors.add(Long.valueOf(com.yy.appbase.account.b.n()));
        L40:
            if (com.yy.base.g.f == false) goto L43;
            m.e("ChannelRequest_Join", new RuntimeException("后台返回了无效数据," + r13));
            goto L43
        L11:
            r9 = false;
            goto L12
        L58:
            m.d("ChannelRequest_Join", "getMyJoinedChannels error code:%d!", new Object[]{Long.valueOf(r20)});
            e r1 = this.f;
            StringBuilder r6 = new StringBuilder();
            r6.append("code:");
            r6.append(r20);
            r6.append(" msg:");
            if (r22 == null) goto L61;
            r3 = r22;
        L61:
            r6.append(r3);
            e.w(r1, 100, new Exception(r6.toString()));
            com.yy.hiyo.channel.base.a.o("channel/myjoin", SystemClock.uptimeMillis() - this.d, false, r20);
            goto L62
        }
    }

    class b implements Runnable {
        final /* synthetic */ l.f a;
        final /* synthetic */ e b;

        b(e r1, l.f r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.t(this.b, this.a);
        }
    }

    class c extends com.yy.hiyo.proto.callback.k<GetUserRecentlyHistoryRes> {
        final /* synthetic */ com.yy.appbase.callback.b g;

        c(com.yy.appbase.callback.b r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((GetUserRecentlyHistoryRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r3, int r4) {
            super.u(r3, r4);
            com.yy.appbase.callback.b r0 = this.g;
            if (r0 == null) goto L6;
            r0.W8(r4, r3, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((GetUserRecentlyHistoryRes) r1, r2, r4);
        }

        public void x(@NonNull GetUserRecentlyHistoryRes r3, long r4, String r6) {
            super.w(r3, r4, r6);
            if (q(r4) == false) goto L7;
            String r5 = r3.cid;
            com.yy.appbase.callback.b r7 = this.g;
            if (r7 == null) goto L11;
            r7.O1(r5, new Object[0]);
            return;
        L11:
            return;
        L7:
            com.yy.appbase.callback.b r8 = this.g;
            if (r8 == null) goto L13;
            r8.W8((int) r4, r6, new Object[0]);
            return;
        }
    }

    class d implements com.yy.hiyo.channel.base.service.j.e {
        d() {
        }

        @Override // com.yy.hiyo.channel.base.service.j.e
        public void a(int r1, String r2, Exception r3) {
            m.l("ChannelRequest_Join", "leaveLastJoinChannel error!", new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.j.e
        public void b(String r2, ChannelLeaveResp r3) {
            m.l("ChannelRequest_Join", "leaveLastJoinChannel success!", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.join.e$e, reason: collision with other inner class name */
    class C1746e implements com.yy.hiyo.channel.base.service.j.e {
        C1746e() {
        }

        @Override // com.yy.hiyo.channel.base.service.j.e
        public void a(int r1, String r2, Exception r3) {
            m.l("ChannelRequest_Join", "leaveLastJoinChannel error!", new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.j.e
        public void b(String r2, ChannelLeaveResp r3) {
            m.l("ChannelRequest_Join", "leaveLastJoinChannel success!", new Object[0]);
        }
    }

    class f extends com.yy.hiyo.proto.callback.k<UserLevelMickRes> {
        f() {
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((UserLevelMickRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r3, int r4) {
            super.u(r3, r4);
            m.l("ChannelRequest_Join", "clearMySong error reason: %s, code: %s", new Object[]{r3, Integer.valueOf(r4)});
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((UserLevelMickRes) r1, r2, r4);
        }

        public void x(@NonNull UserLevelMickRes r1, long r2, String r4) {
            super.w(r1, r2, r4);
            m.l("ChannelRequest_Join", "clearMySong success", new Object[0]);
        }
    }

    class g implements Runnable {
        final /* synthetic */ EnterParam a;
        final /* synthetic */ j1 b;
        final /* synthetic */ long c;
        final /* synthetic */ EnterReq.Builder d;
        final /* synthetic */ com.yy.hiyo.channel.base.service.j.c f;
        final /* synthetic */ boolean g;

        class a extends com.yy.hiyo.proto.callback.d<EnterRes> {
            final /* synthetic */ g d;

            /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.join.e$g$a$a, reason: collision with other inner class name */
            class RunnableC1747a implements Runnable {
                final /* synthetic */ a a;

                RunnableC1747a(a r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    g r0 = this.a.d;
                    com.yy.hiyo.channel.base.service.j.c r1 = r0.f;
                    if (r1 == null) goto L5;
                    r1.p(r0.a, 100, "retryWhenTimeout", new Exception("Time out!"));
                L5:
                    m.d("ChannelRequest_Join", "join channel error timeout! startTime: %d", new Object[]{Long.valueOf(this.a.d.c)});
                    com.yy.hiyo.channel.base.a.o("channel/join", SystemClock.uptimeMillis() - this.a.d.c, false, 99);
                }
            }

            class b implements Runnable {
                final /* synthetic */ String a;
                final /* synthetic */ int b;
                final /* synthetic */ a c;

                b(a r1, String r2, int r3) {
                    this.c = r1;
                    this.a = r2;
                    this.b = r3;
                }

                @Override // java.lang.Runnable
                public void run() {
                    g r0 = this.c.d;
                    com.yy.hiyo.channel.base.service.j.c r1 = r0.f;
                    if (r1 == null) goto L9;
                    EnterParam r2 = r0.a;
                    StringBuilder r4 = new StringBuilder();
                    String r5 = this.a;
                    if (r5 != null) goto L8;
                    r5 = "";
                L8:
                    r4.append(r5);
                    r4.append(" code:");
                    r4.append(this.b);
                    r1.p(r2, 100, "retryWhenError", new Exception(r4.toString()));
                L9:
                    m.d("ChannelRequest_Join", "join channel netError code:%d, reason:%s!, startTime: %d", new Object[]{Integer.valueOf(this.b), this.a, Long.valueOf(this.c.d.c)});
                    com.yy.hiyo.channel.base.a.o("channel/join", SystemClock.uptimeMillis() - this.c.d.c, false, this.b);
                }
            }

            a(g r1) {
                this.d = r1;
            }

            @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
            @UiThread
            @Deprecated
            public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
                m((EnterRes) r1);
            }

            @Override // com.yy.hiyo.proto.callback.b
            public boolean f(boolean r1, String r2, int r3) {
                u.W(new b(this, r2, r3));
                return false;
            }

            @Override // com.yy.hiyo.proto.callback.b
            public boolean g(boolean r1) {
                u.W(new RunnableC1747a(this));
                return false;
            }

            @Override // com.yy.hiyo.proto.callback.d
            @UiThread
            public /* bridge */ /* synthetic */ void l(@NonNull EnterRes r1, long r2, String r4) {
                n(r1, r2, r4);
            }

            @UiThread
            @Deprecated
            public void m(@Nullable EnterRes r2) {
                if (com.yy.base.g.f == true) goto L6;
                return;
            L6:
                throw new RuntimeException("ChannelRequest_Join error, use old result!");
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r15v21 */
            /* JADX WARN: Type inference failed for: r15v7, types: [com.yy.hiyo.channel.base.service.j$e] */
            /* JADX WARN: Type inference failed for: r15v8 */
            /* JADX WARN: Type inference failed for: r6v6 */
            /* JADX WARN: Type inference failed for: r6v68 */
            /* JADX WARN: Type inference failed for: r6v7, types: [net.ihago.channel.srv.mgr.BanInfo] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @UiThread
            public void n(@NonNull EnterRes r41, long r42, String r44) {
                boolean r13 = e.u(r41);
                long r14 = SystemClock.uptimeMillis();
                boolean r2 = r.u(r42);
                if (r2 == false) goto L6;
                if (r13 == true) goto L6;
                long r16 = 101;
            L8:
                if (r2 == false) goto L11;
                if (r13 == false) goto L11;
                boolean r18 = true;
            L13:
                if (r18 == false) goto L95;
                ChannelDetailInfo r3 = new ChannelDetailInfo();
                r3.baseInfo = com.yy.hiyo.channel.base.a.m(r41.cinfo);
                ChannelDynamicInfo r4 = new ChannelDynamicInfo();
                r3.dynamicInfo = r4;
                r4.onlines = r41.onlines.intValue();
                r3.dynamicInfo.topOnlines = r41.top_onlines.intValue();
                r3.dynamicInfo.mCurrentPlayBgUid = r41.bg_music_uid.longValue();
                ChannelDynamicInfo r5 = r3.dynamicInfo;
                if (r41.bg_music_uid.longValue() <= 0) goto L17;
                boolean r6 = true;
            L18:
                r5.mBgmPlaying = r6;
                r3.dynamicInfo.mIsAllSeatLock = r41.all_video_seats_locked.booleanValue();
                r3.baseInfo.showUid = r41.show_uid.longValue();
                r3.baseInfo.theme = com.yy.hiyo.channel.base.a.j(r41.background);
                r3.baseInfo.forbidAge = r41.forbid_age.booleanValue();
                r3.baseInfo.canWatchRtc = r41.radio_rtc.booleanValue();
                r3.baseInfo.videoStreamInfo = r41.middleware_info;
                if (com.yy.base.utils.r.f(r41.trans_info) == true) goto L24;
                Iterator<TransEnterInfo> r7 = r41.trans_info.iterator();
            L22:
                if (r7.hasNext() == false) goto L24;
                TransEnterInfo r8 = r7.next();
                r3.extInfo.transEnterInfo.put(r8.key, r8.value);
            L24:
                ChannelExtInfo r9 = r3.extInfo;
                if (this.d.a.entry != EnterParam.e.p) goto L27;
                boolean r10 = true;
            L28:
                r9.assistGameStartMatch = r10;
                r9.giftTransToken = r41.gift_trans_token;
                com.yy.hiyo.channel.service.entered.a.a.b(r41.cinfo.cid, r3);
                x r11 = new x();
                r11.h = r41.old.booleanValue();
                r11.i = r41.upgrade.booleanValue();
                r11.b = com.yy.hiyo.channel.base.a.f(r41.plugin_info, "join", r3.baseInfo.gid);
                m.d("ChannelRequest_Join", "plugin info ext:%s", new Object[]{r41.plugin_info.ext});
                r11.g = com.yy.hiyo.channel.base.a.c(r41.open_game);
                r11.j = r41.light_affect;
                GameContext r12 = r41.game_ctx;
                m.l("ChannelRequest_Join", "joinGroupInner, onSuccess, game_ctx:{start: %s, ctx: %s, url: %s}", new Object[]{r12.start, r12.ctx, r12.url});
                r11.b.update(r12.start.booleanValue(), r12.ctx, r12.url);
                r11.a = com.yy.hiyo.channel.base.a.e(r41.media_token);
                ArrayList r15 = new ArrayList();
                List<SeatUser> r17 = r41.seat_users;
                if (r17 != null) goto L31;
            L40:
                long r28 = r14;
            L41:
                BanInfo r19 = r41.ban_info;
                if (r19 != null) goto L44;
            L46:
                ChannelMember r20 = r41.member;
                if (r20 == null) goto L52;
                if (r20.role.intValue() <= 0) goto L52;
                ChannelUser r21 = ChannelUser.obtain(r20);
                r11.f = r21;
                r21.isShowChannelNick = r41.cinfo.hidden_channel_nick.booleanValue();
                r11.f.isShowChannelTitle = r41.cinfo.show_channel_title.booleanValue();
            L52:
                if (com.yy.appbase.account.b.n() != r3.baseInfo.ownerUid) goto L57;
                this.d.a.setExtra("RECOMMEND_TAG_ID", r41.tag_id);
                if (r11.b.isPaidLive() == false) goto L63;
                com.yy.hiyo.voice.base.channelvoice.c r22 = com.yy.hiyo.voice.base.channelvoice.c.a;
                this.d.a.setExtra("PAID_LIVE_SETTING", new c1(r22.b().getInt("last_paid_live_price", -1), r22.b().getInt("last_paid_live_audience_num", -1), false));
            L63:
                ChannelInfo r23 = r3.baseInfo;
                if (r23 != null) goto L66;
            L79:
                g r24 = this.d;
                com.yy.hiyo.channel.base.service.j.c r25 = r24.f;
                if (r25 == null) goto L82;
                r25.p(r24.a, 101, "", new Exception());
            L82:
                m.d("ChannelRequest_Join", "join channel fail data error， cinfo:%s, cdata:%s", new Object[]{r3.toString(), r11.toString()});
                r16 = 101;
                r18 = false;
            L84:
                if (com.yy.base.utils.g.e() == true) goto L86;
            L90:
                boolean r26 = this.d.g;
                String r27 = r3.baseInfo.gid;
                if (r26 == false) goto L93;
                e.z(r27);
            L94:
                Object r29 = "ChannelRequest_Join";
                boolean r210 = r13;
                long r34 = r16;
                ?? r110 = 0;
                char r111 = 2;
                char r211 = 3;
                char r212 = 1;
                String r112 = "";
            L217:
                Object[] r30 = new Object[5];
                r30[0] = Long.valueOf(r42);
                r30[r212] = r44;
                if (r41.result.__isDefaultInstance() == true) goto L220;
                String r31 = r41.result.errmsg;
            L221:
                r30[r111] = r31;
                if (r210 == false) goto L224;
                String r1 = "true";
            L225:
                r30[r211] = r1;
                r30[4] = Long.valueOf(this.d.c);
                m.l(r29, "join channel response, error code:%d,errMsg: %s, errortips:%s,dataValid:%s, startTime: %d", r30);
                if (r34 > 200) goto L228;
                com.yy.hiyo.channel.base.a.o("channel/join", r28 - this.d.c, r18, r34);
            L228:
                if (r18 == false) goto L230;
            L234:
                y r32 = y.a(v2.i);
                r32.b = new Pair(this.d.a.roomId, Long.valueOf(r42));
                z.i().l(r32);
                return;
            L230:
                if (this.d.a.isRejoin == false) goto L234;
                if (f1.b.a() == false) goto L234;
                m.l(r29, "rejoin fail,leave channel", new Object[0]);
                e.a0(this.d.a.roomId, r110, false);
                goto L234
            L224:
                r1 = "false";
                goto L225
            L220:
                r31 = r112;
                goto L221
            L93:
                e.A(r27, r11.b.mode);
                goto L94
            L86:
                if (r3.baseInfo.ownerUid > 0) goto L90;
                throw new RuntimeException("why ownerUid is invalid!");
            L66:
                if (p1.E(r23.gid) == true) goto L79;
                if (com.yy.hiyo.channel.service.request.join.h.a(r11.b.getPluginId()) == false) goto L75;
                g r33 = this.d;
                com.yy.hiyo.channel.base.service.j.c r35 = r33.f;
                if (r35 == null) goto L73;
                r35.p(r33.a, 1016, "", new Exception());
            L73:
                com.yy.appbase.ui.toast.h.c(x0.k(R.string.short_tips_game_not_compat), 0);
                return;
            L75:
                m.l("ChannelRequest_Join", "join channel success cinfo:%s, cdata:%s", new Object[]{r3.toString(), r11.toString()});
                z.i().l(y.b(com.yy.appbase.notify.a.Z, r3.baseInfo.getChannelId()));
                e.x(r41);
                g r36 = this.d;
                com.yy.hiyo.channel.base.service.j.c r37 = r36.f;
                if (r37 == null) goto L78;
                r37.e(r36.a, r3, r11);
            L78:
                SystemClock.uptimeMillis();
                long r38 = this.d.c;
                e.y(r11.b);
                goto L84
            L57:
                if (r11.b.isPaidLive() == false) goto L63;
                if (r41.paid_show_status.is_paid.booleanValue() == false) goto L61;
                ChannelPluginData r39 = r11.b;
                d1 r40 = new d1(-1, -1, 0, r41.paid_show_status.show_elapsed.longValue());
            L62:
                r39.setPaidLiveStatus(r40);
                goto L63
            L61:
                r39 = r11.b;
                r40 = new d1(r41.paid_show_status.remain_free_time.longValue(), r41.paid_show_status.viewer_free_time.longValue(), r41.paid_show_status.ticket.longValue(), r41.paid_show_status.show_elapsed.longValue());
                goto L62
            L44:
                if (r19.banned.longValue() <= 0) goto L46;
                com.yy.hiyo.channel.base.bean.j r43 = new com.yy.hiyo.channel.base.bean.j(r3.baseInfo.gid, r19.reason.longValue());
                r43.c = r19.banned.longValue();
                r11.e = r43;
                goto L46
            L31:
                if (r17.size() <= 0) goto L40;
                Iterator<SeatUser> r45 = r17.iterator();
            L34:
                if (r45.hasNext() == false) goto L39;
                SeatUser r46 = r45.next();
                m1 r47 = new m1();
                Iterator<SeatUser> r213 = r45;
                int r48 = r46.seat.intValue();
                r47.a = r48;
                if (r48 > 0) goto L38;
                r47.a = 0;
            L38:
                r47.b = r46.uid.longValue();
                r47.c = r46.status.longValue();
                r47.d = r46.ts.longValue();
                r15.add(r47);
                r45 = r213;
                r14 = r14;
                goto L34
            L39:
                r28 = r14;
                r11.d = r41.seat_pattern.intValue();
                r11.c = r15;
                goto L41
            L27:
                r10 = false;
                goto L28
            L17:
                r6 = false;
                goto L18
            L95:
                r28 = r14;
                if (this.d.f == null) goto L215;
                String r113 = e.O(r41);
                m.l("ChannelRequest_Join", "join channel callBack != null", new Object[0]);
                if (r42 != ECode.ONLINE_LIMIT.getValue()) goto L101;
                g r49 = this.d;
                r111 = 2;
                Object r310 = "ChannelRequest_Join";
                Exception r114 = null;
                r211 = 3;
                String r50 = "";
                r49.f.A(r49.a, r113, r42, r44);
            L100:
                r210 = r13;
                r212 = 1;
                r112 = r50;
                Exception r115 = r114;
            L197:
                if (r42 != ECode.LIVE_FULL.getValue()) goto L199;
                g r51 = this.d;
                r51.f.p(r51.a, (int) r42, r112, r115);
                r29 = r310;
                Exception r116 = r115;
            L216:
                r34 = r16;
                r110 = r116;
                goto L217
            L199:
                Object r52 = r310;
                m.l(r52, "join channel no define error code", new Object[0]);
                if (r41.ban_info.__isDefaultInstance() == true) goto L202;
                ?? r53 = r41.ban_info;
            L203:
                if (r53 != 0) goto L205;
            L207:
                r29 = r52;
                int r54 = LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY;
                if (com.yy.hiyo.proto.callback.d.k(r41.result) == false) goto L210;
                r54 = 1016;
            L210:
                StringBuilder r55 = new StringBuilder();
                r55.append("code:");
                r55.append(r42);
                r55.append(" msg:");
                if (r44 == null) goto L213;
                String r56 = r44;
            L214:
                r55.append(r56);
                String r57 = r55.toString();
                g r58 = this.d;
                r58.f.p(r58.a, r54, r57, new Exception(r57));
                e.B(this.d.a, r54, r42, r57);
                r116 = r115;
                goto L216
            L213:
                r56 = r112;
                goto L214
            L205:
                if (r53.banned.longValue() <= 0) goto L207;
                com.yy.hiyo.channel.base.bean.j r59 = new com.yy.hiyo.channel.base.bean.j(this.d.a.roomId, r53.reason.longValue());
                r59.c = r53.banned.longValue();
                g r60 = this.d;
                r29 = r52;
                r60.f.g(r60.a, r59, r113, r42, r44);
                r116 = r115;
                goto L216
            L202:
                r53 = r115;
                goto L203
            L101:
                r310 = "ChannelRequest_Join";
                r50 = "";
                r115 = null;
                r114 = null;
                r114 = null;
                r114 = null;
                r114 = null;
                r114 = null;
                r114 = null;
                r114 = null;
                r114 = null;
                r114 = null;
                r114 = null;
                r114 = null;
                r115 = null;
                r111 = 2;
                r211 = 3;
                if (r42 != ECode.PRIVATE.getValue()) goto L105;
                g r61 = this.d;
                r61.f.c(r61.a, r113, r42, r44);
                goto L100
            L105:
                if (r42 != ECode.PASSWORD_ERROR.getValue()) goto L111;
                if (p1.E(this.d.a.password) == true) goto L112;
                g r62 = this.d;
                r62.f.r(r62.a, r113, r42, r44);
            L112:
                g r63 = this.d;
                r63.f.k(r63.a, r113, r42, r44);
                goto L100
            L111:
                if (r42 == ECode.LOCKED.getValue()) goto L112;
                if (r42 != ECode.PASSWORD_TRY_LIMIT.getValue()) goto L117;
                g r64 = this.d;
                r64.f.v(r64.a, r113, r42, r44);
                goto L100
            L117:
                if (r42 != ECode.KICK_OFF_FROZE.getValue()) goto L120;
                g r65 = this.d;
                r65.f.h(r65.a, r113, r42, r44);
                goto L100
            L120:
                if (r42 != ECode.CHANNEL_NOT_EXISTS.getValue()) goto L123;
                g r66 = this.d;
                r66.f.q(r66.a, r113, r42, r44);
                goto L100
            L123:
                if (r42 != ECode.INVITE_EXPIRE.getValue()) goto L126;
                g r67 = this.d;
                r67.f.i(r67.a, r113, r42, r44);
                goto L100
            L126:
                if (r42 != ECode.INVITE_MAX_LIMIT.getValue()) goto L129;
                g r68 = this.d;
                r68.f.C(r68.a, r113, r42, r44);
                goto L100
            L129:
                if (r42 != ECode.NOT_MATCH_CHANNEL.getValue()) goto L135;
                g r69 = this.d;
                EnterParam r70 = r69.a;
                com.yy.hiyo.channel.base.c r71 = r70.gameInfo;
                com.yy.hiyo.channel.base.service.j.c r72 = r69.f;
                if (r71 == null) goto L133;
                r72.B(r70, r42, r44);
                goto L100
            L133:
                r72.x(r70, r113, r42, r44);
                goto L100
            L135:
                if (r42 != ECode.CHANNEL_All_DISBAND.getValue()) goto L138;
                g r73 = this.d;
                r73.f.j(r73.a, r113, r42, r44);
                goto L100
            L138:
                if (r42 != ECode.CHANNEL_DISBAND_RETRY_OTHER.getValue()) goto L141;
                g r74 = this.d;
                r210 = r13;
                r112 = r50;
                r74.f.d(r41.disband_try_cid, r74.a, r113, r42, r44);
            L140:
                r212 = 1;
                goto L197
            L141:
                r210 = r13;
                r112 = r50;
                if (r42 != ECode.GLOBAL_PLUGIN_NOT_ARROW.getValue()) goto L145;
                g r75 = this.d;
                r75.f.y(r75.a, r113, r42, r44);
                goto L140
            L145:
                if (r42 != ECode.OWNER_NO_IN_ROOM.getValue()) goto L148;
                g r76 = this.d;
                r76.f.b(r76.a, r113, r42, r44);
                goto L140
            L148:
                if (r42 != ECode.CLIENT_HARDWARE_BAD_PERFORMANCE.getValue()) goto L151;
                g r77 = this.d;
                r77.f.E(r77.a, r113, r42, r44);
                goto L140
            L151:
                if (r42 != ECode.CHANNEL_SHOW_NUM_LIMIT.getValue()) goto L154;
                g r78 = this.d;
                r78.f.f(r78.a, r113, r42, r44);
                goto L140
            L154:
                if (r42 != ECode.ONLY_ARROW_MEMBER_ENTER.getValue()) goto L157;
                g r79 = this.d;
                r79.f.o(r79.a, r113, r42, r44);
                goto L140
            L157:
                if (r42 != ECode.SENSITIVE.getValue()) goto L160;
                g r80 = this.d;
                r80.f.t(r80.a, r113, r42, r44);
                goto L140
            L160:
                if (r42 != ECode.BLACK_LIST_NOT_ALLOW.getValue()) goto L163;
                g r81 = this.d;
                r81.f.s(r81.a, r113, r42, r44);
                goto L140
            L163:
                if (r42 != ECode.NOT_ALLOW_CAUSE_BLACK_LIST.getValue()) goto L166;
                g r82 = this.d;
                r82.f.a(r82.a, r113, r42, r44);
                goto L140
            L166:
                if (r42 != ECode.FORBID_AGE.getValue()) goto L169;
                g r83 = this.d;
                r83.f.m(r83.a, r113, r42, r44);
                goto L140
            L169:
                if (r42 != ECode.ENTER_LIMIT_POPUP_WINDOW.getValue()) goto L172;
                g r84 = this.d;
                r84.f.z(r84.a, r113, r42, r44);
                goto L140
            L172:
                if (r42 != ECode.CHANNEL_MODIFY_CREATE_UID_LIMIT.getValue()) goto L175;
                this.d.f.D(r42, r44);
                goto L140
            L175:
                if (r42 != ECode.NO_3D_PARTY_PERMIT.getValue()) goto L178;
                g r85 = this.d;
                r85.f.l(r85.a, r113, r42, r44);
                goto L140
            L178:
                if (r42 != ECode.SCENE_NO_PERMIT.getValue()) goto L181;
                g r86 = this.d;
                r86.f.w(r86.a, r113, r42, r44);
                goto L140
            L181:
                if (r42 != ECode.SCENE_EXPIRE.getValue()) goto L184;
                g r87 = this.d;
                r87.f.u(r87.a, r113, r42, r44);
                goto L140
            L184:
                if (r42 != ECode.GAMBLING_NO_PERMIT.getValue()) goto L140;
                if (com.yy.base.utils.r.f(r41.trans_info) == true) goto L194;
                Iterator<TransEnterInfo> r88 = r41.trans_info.iterator();
                long r89 = 0;
            L189:
                if (r88.hasNext() == false) goto L193;
                TransEnterInfo r90 = r88.next();
                if (p1.k(r90.key, "net.ihago.channel.srv.mgr:viplevel") == false) goto L189;
                r89 = p1.P(r90.value);
                goto L189
            L193:
                long r91 = r89;
            L195:
                g r92 = this.d;
                r212 = 1;
                r92.f.n(r92.a, r91, r113, r42, r44);
                goto L197
            L194:
                r91 = 0;
                goto L195
            L215:
                r29 = "ChannelRequest_Join";
                r210 = r13;
                r116 = null;
                r111 = 2;
                r211 = 3;
                r212 = 1;
                r112 = "";
            L11:
                r18 = false;
            L6:
                r16 = r42;
                goto L8
            }
        }

        g(EnterParam r1, j1 r2, long r3, EnterReq.Builder r5, com.yy.hiyo.channel.base.service.j.c r6, boolean r7) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r5;
            this.f = r6;
            this.g = r7;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object[] r0 = new Object[3];
            r0[0] = this.a;
            Object r1 = this.b;
            if (r1 != null) goto L6;
            r1 = "";
        L6:
            r0[1] = r1;
            r0[2] = Long.valueOf(this.c);
            m.l("ChannelRequest_Join", "join channel start real, requestParams:%s, roomlistEventBean:%s, startTime: %d", r0);
            ClientHardware r2 = new ClientHardware(new ClientHardware.CpuInfo(com.yy.base.utils.u.g(), Integer.valueOf(com.yy.base.utils.u.f()), com.yy.base.utils.u.e(), Long.valueOf(com.yy.base.utils.u.p()), Long.valueOf(com.yy.base.utils.u.o())), Integer.valueOf(com.yy.base.utils.xml.a.c()), Build.MODEL, Build.MANUFACTURER);
            EnterReq r3 = this.d.hardware(r2).build();
            r.o().N(p1.I(this.a.roomId), r3, new a(this));
        }
    }

    class h extends com.yy.hiyo.proto.callback.d<LeaveRes> {
        final /* synthetic */ com.yy.hiyo.channel.base.service.j.e d;
        final /* synthetic */ String f;
        final /* synthetic */ boolean g;
        final /* synthetic */ long h;

        class a implements Runnable {
            final /* synthetic */ h a;

            a(h r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                m.d("ChannelRequest_Join", "leaveGroup time out cid:%s!", new Object[]{this.a.f});
                com.yy.hiyo.channel.base.service.j.e r0 = this.a.d;
                if (r0 == null) goto L5;
                r0.a(100, "", new Exception("Time out!"));
            L5:
                com.yy.hiyo.channel.base.a.o("channel/leave", SystemClock.uptimeMillis() - this.a.h, false, 99);
            }
        }

        class b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ int b;
            final /* synthetic */ h c;

            b(h r1, String r2, int r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.hiyo.channel.base.service.j.e r0 = this.c.d;
                if (r0 == null) goto L9;
                StringBuilder r3 = new StringBuilder();
                String r4 = this.a;
                if (r4 != null) goto L8;
                r4 = "";
            L8:
                r3.append(r4);
                r3.append(" code:");
                r3.append(this.b);
                r0.a(100, "", new Exception(r3.toString()));
            L9:
                m.d("ChannelRequest_Join", "leaveGroup netError code:%d, reason:%s!", new Object[]{Integer.valueOf(this.b), this.a});
                com.yy.hiyo.channel.base.a.o("channel/leave", SystemClock.uptimeMillis() - this.c.h, false, this.b);
            }
        }

        h(com.yy.hiyo.channel.base.service.j.e r1, String r2, boolean r3, long r4) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
            this.h = r4;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        @UiThread
        @Deprecated
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((LeaveRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new b(this, r2, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        @UiThread
        public /* bridge */ /* synthetic */ void l(@NonNull LeaveRes r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        @UiThread
        @Deprecated
        public void m(@Nullable LeaveRes r2) {
            if (com.yy.base.g.f == true) goto L6;
            return;
        L6:
            throw new RuntimeException("ChannelRequest_Join error, use old result!");
        }

        @UiThread
        public void n(@NonNull LeaveRes r11, long r12, String r14) {
            if (this.d == null) goto L6;
            this.d.b(this.f, new ChannelLeaveResp(true, r11.join_count.longValue(), r11.show_time.intValue(), false));
        L6:
            if (r.u(r12) == false) goto L8;
            m.l("ChannelRequest_Join", "leaveGroup success cid:%s", new Object[]{this.f});
        L14:
            if (this.g == false) goto L16;
            e.C(this.f);
        L17:
            com.yy.hiyo.channel.base.a.o("channel/leave", SystemClock.uptimeMillis() - this.h, true, r12);
            return;
        L16:
            e.D(this.f);
            goto L17
        L8:
            Object[] r15 = new Object[3];
            r15[0] = this.f;
            r15[1] = Long.valueOf(r12);
            if (r11.result.__isDefaultInstance() == true) goto L11;
            String r13 = r11.result.errmsg;
        L12:
            r15[2] = r13;
            m.d("ChannelRequest_Join", "leaveGroup error cid:%s,code:%d,tips:%s", r15);
            goto L14
        L11:
            r13 = "";
            goto L12
        }
    }

    class i extends com.yy.hiyo.proto.callback.d<GetUserJoinedRes> {
        final /* synthetic */ l.f d;
        final /* synthetic */ long f;
        final /* synthetic */ e g;

        i(e r1, l.f r2, long r3) {
            this.g = r1;
            this.d = r2;
            this.f = r3;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        @UiThread
        @Deprecated
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((GetUserJoinedRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r11, String r12, int r13) {
            m.d("ChannelRequest_Join", "getUserJoinedGroupsInner retryWhenError", new Object[0]);
            com.yy.hiyo.channel.base.a.o("channel/userjoin", SystemClock.uptimeMillis() - this.f, false, r13);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r11) {
            m.d("ChannelRequest_Join", "getUserJoinedGroupsInner retryWhenTimeout", new Object[0]);
            com.yy.hiyo.channel.base.a.o("channel/userjoin", SystemClock.uptimeMillis() - this.f, false, 99);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        @UiThread
        public /* bridge */ /* synthetic */ void l(@NonNull GetUserJoinedRes r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        @UiThread
        @Deprecated
        public void m(@Nullable GetUserJoinedRes r2) {
            if (com.yy.base.g.f == true) goto L6;
            return;
        L6:
            throw new RuntimeException("ChannelRequest_Join error, use old result!");
        }

        @UiThread
        public void n(@NonNull GetUserJoinedRes r17, long r18, String r20) {
            if (r.u(r18) == false) goto L56;
            ArrayList<MyJoinChannelItem> r2 = new ArrayList(r17.cinfos.size());
            List<CInfo> r6 = r17.cinfos;
            List<GetUserJoinedRes.ChannelMemberAndCID> r7 = r17.channel_members;
            if (r6 != null) goto L7;
        L52:
            l.f r1 = this.d;
            if (r1 == null) goto L55;
            r1.b(r2);
        L55:
            m.l("ChannelRequest_Join", "getUserJoinedGroupsInner success datas:%s!", new Object[]{r2.toString()});
            long r8 = SystemClock.uptimeMillis() - this.f;
            boolean r9 = true;
        L57:
            com.yy.hiyo.channel.base.a.o("channel/userjoin", r8, r9, r18);
            return;
        L7:
            if (r6.size() <= 0) goto L52;
            Iterator<CInfo> r10 = r6.iterator();
            int r11 = 0;
        L10:
            if (r10.hasNext() == false) goto L52;
            CInfo r12 = r10.next();
            if (r12 == null) goto L10;
            MyJoinChannelItem r13 = com.yy.hiyo.channel.base.a.d(r12);
            Iterator<GetUserJoinedRes.ChannelMemberAndCID> r14 = r7.iterator();
            boolean r15 = false;
        L15:
            if (r14.hasNext() == false) goto L24;
            GetUserJoinedRes.ChannelMemberAndCID r16 = r14.next();
            if (p1.k(r12.cid, r16.cid) == false) goto L23;
            r13.myRoleData = com.yy.hiyo.channel.base.a.b(r16.member);
            PluginInfo r19 = r16.plugin_info;
            if (r19 == null) goto L23;
            if (com.yy.base.utils.r.e(r19.pid) == true) goto L23;
            r13.mPluginData = com.yy.hiyo.channel.base.a.f(r16.plugin_info, "", r16.cid);
        L23:
            r15 = true;
            goto L15
        L24:
            if (r15 == true) goto L31;
            if (com.yy.base.g.f == false) goto L31;
            throw new RuntimeException("后台返回无效数据，没有一一对应，没有返回角色信息！");
        L31:
            if (p1.G(r13.cid) == false) goto L36;
            if (r13.ownerUid <= 0) goto L36;
            r2.add(r13);
        L39:
            if (r11 >= com.yy.base.utils.r.t(r17.role_count)) goto L42;
            r13.roleCount = r17.role_count.get(r11).intValue();
        L42:
            if (r11 >= com.yy.base.utils.r.t(r17.role_limit)) goto L45;
            r13.roleLimit = r17.role_limit.get(r11).intValue();
        L45:
            if (r11 < com.yy.base.utils.r.t(r17.is_common_channels)) goto L47;
        L51:
            r11 = r11 + 1;
            r13.roomShowType = r12.room_show_type.intValue();
            r13.channelShowPermit = r12.channel_show_permit.intValue();
            goto L10
        L47:
            if (r17.is_common_channels.get(r11).booleanValue() == false) goto L49;
            MyJoinChannelItem.ChannelJoinStateWithLocalUid r110 = MyJoinChannelItem.ChannelJoinStateWithLocalUid.LOCAL_UID_HAS_JOIN;
        L50:
            r13.channelJoinedStateWithLocalUid = r110;
            goto L51
        L49:
            r110 = MyJoinChannelItem.ChannelJoinStateWithLocalUid.LOCAL_UID_NOT_JOIN;
        L36:
            if (com.yy.base.g.f == false) goto L39;
            m.e("ChannelRequest_Join", new RuntimeException("后台返回了无效数据," + r13));
            goto L39
        L56:
            m.d("ChannelRequest_Join", "getUserJoinedGroupsInner error code:%d!", new Object[]{Long.valueOf(r18)});
            r8 = SystemClock.uptimeMillis() - this.f;
            r9 = false;
            goto L57
        }
    }

    class j extends com.yy.hiyo.proto.callback.d<GetFamilyProfileRes> {
        final /* synthetic */ com.yy.appbase.callback.b d;
        final /* synthetic */ e f;

        j(e r1, com.yy.appbase.callback.b r2) {
            this.f = r1;
            this.d = r2;
        }

        public static /* synthetic */ void m(com.yy.appbase.callback.b r0, boolean r1) {
            p(r0, r1);
        }

        public static /* synthetic */ void n(com.yy.appbase.callback.b r0, boolean r1, String r2, int r3) {
            o(r0, r1, r2, r3);
        }

        private static /* synthetic */ void o(com.yy.appbase.callback.b r3, boolean r4, String r5, int r6) {
            if (r3 == null) goto L5;
            r3.W8(-4, "getFamilyInfo retryWhenError " + r4 + r5 + r6, new Object[0]);
            return;
        }

        private static /* synthetic */ void p(com.yy.appbase.callback.b r3, boolean r4) {
            if (r3 == null) goto L5;
            r3.W8(-3, "getFamilyInfo retryWhenTimeout " + r4, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(final boolean r3, final String r4, final int r5) {
            final com.yy.appbase.callback.b r0 = this.d;
            u.W(new com.yy.hiyo.channel.service.request.join.f(r0, r3, r4, r5));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(final boolean r3) {
            final com.yy.appbase.callback.b r0 = this.d;
            u.W(new com.yy.hiyo.channel.service.request.join.g(r0, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull GetFamilyProfileRes r1, long r2, String r4) {
            q(r1, r2, r4);
        }

        public void q(@NonNull GetFamilyProfileRes r4, long r5, String r7) {
            super.l(r4, r5, r7);
            if (r.u(r5) == false) goto L7;
            m.l("ChannelRequest_Join", "getFaimilyinfo: " + r4, new Object[0]);
            com.yy.appbase.callback.b r6 = this.d;
            if (r6 == null) goto L11;
            r6.O1(r4, new Object[0]);
            return;
        L11:
            return;
        L7:
            com.yy.appbase.callback.b r8 = this.d;
            if (r8 == null) goto L13;
            r8.W8(-2, p1.p("getFamilyInfo code:%d, msg:%s", new Object[]{Long.valueOf(r5), r7}), new Object[0]);
            return;
        }
    }

    public e() {
        this.b = (net.ihago.channel.srv.mgr.a) p0.a(net.ihago.channel.srv.mgr.a.class);
    }

    static /* synthetic */ void A(String r0, int r1) {
        g0(r0, r1);
    }

    static /* synthetic */ void B(EnterParam r0, long r1, long r3, String r5) {
        j0(r0, r1, r3, r5);
    }

    static /* synthetic */ void C(String r0) {
        h0(r0);
    }

    static /* synthetic */ void D(String r0) {
        i0(r0);
    }

    static /* synthetic */ com.yy.hiyo.channel.service.request.b E(e r0) {
        return r0.c;
    }

    private static void F(ChannelPluginData r1) {
        if (r1.isParty3D() == false) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.ad.a.a(com.yy.hiyo.channel.ad.a.b(r1));
        if (ChannelDefine.n(r1.mode) == false) goto L9;
        com.yy.hiyo.channel.ad.a.a(com.yy.hiyo.channel.ad.a.d());
        return;
    }

    public static void G() {
        String r2 = com.yy.base.utils.d1.p("key_last_unfinished_ktv_3d_room", "");
        if (p1.G(r2) == false) goto L6;
        m.l("ChannelRequest_Join", "clearMySong lastCid:%s", new Object[]{r2});
        r.o().M(new UserLevelMickReq.Builder().cid(r2).uid(Long.valueOf(com.yy.appbase.account.b.n())).build(), new f());
        com.yy.base.utils.d1.y("key_last_unfinished_ktv_3d_room", "");
        return;
    }

    public static void H(String r2, com.yy.appbase.callback.b<String> r3) {
        GetUserRecentlyHistoryReq r4 = new GetUserRecentlyHistoryReq.Builder().gid(r2).build();
        r.o().H(r4, new c(r3));
    }

    private static String I(List<t0> r3) {
        StringBuilder r0 = new StringBuilder();
        r0.append("{");
        Iterator<t0> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        t0 r1 = r4.next();
        r0.append("[");
        r0.append(r1.toString());
        r0.append("]");
        goto L4
    L6:
        r0.append("}");
        return r0.toString();
    }

    private void M(l.f r5) {
        if (this.c != null) goto L6;
        this.c = new com.yy.hiyo.channel.service.request.b();
    L6:
        if (this.c.c() == false) goto L9;
        this.c.a(r5);
        return;
    L9:
        this.c.e(r5);
        m.l("ChannelRequest_Join", "getMyJoinedChannels!", new Object[0]);
        GetMyJoinedReq r6 = new GetMyJoinedReq.Builder().return_roles(Boolean.TRUE).build();
        long r0 = SystemClock.uptimeMillis();
        r.o().M(r6, new a(this, r0));
    }

    @Nullable
    private static String N() {
        long r3 = com.yy.base.utils.d1.n("key_once_push_id", -1);
        long r6 = com.yy.base.utils.d1.n("key_once_push_click_ts", -1);
        if (r3 != (-1)) goto L5;
        return null;
    L5:
        if (r6 == (-1)) goto L12;
        com.yy.base.utils.d1.t("key_once_push_id");
        com.yy.base.utils.d1.t("key_once_push_click_ts");
        if (Math.abs(System.currentTimeMillis() - r6) < CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L9;
        return null;
    L9:
        return "" + r3;
    L12:
        return null;
    }

    public static String O(EnterRes r5) {
        Iterator<Detail> r6 = r5.result.details.iterator();
        String r0 = "";
    L4:
        if (r6.hasNext() == false) goto L10;
        Detail r1 = r6.next();
        if (DetailTypeURI.DETAIL_TYPE_URI_LOCALIZE_MESSAGE.getValue() != r1.type_uri.intValue()) goto L4;
        m.l("ChannelRequest_Join", "getShowMsg msgTip:%s", new Object[]{r1.localize_message.message});
        String r2 = r1.localize_message.message;
        if (r2 == null) goto L4;
        r0 = r2;
        goto L4
    L10:
        return r0;
    }

    private static void Q(EnterRes r7) {
        if (r7.transcode_options.__isDefaultInstance() == true) goto L28;
        ArrayList r0 = new ArrayList();
        HashSet r1 = new HashSet();
        int r3 = 0;
    L6:
        if (r3 >= r7.transcode_options.transcode_info.size()) goto L9;
        TranscodeInfo r4 = r7.transcode_options.transcode_info.get(r3);
        t0 r5 = new t0();
        u0.k(r5, r4);
        r0.add(r5);
        r1.add(r4.transcode_middleground_mode_v2);
        r3 = r3 + 1;
        goto L6
    L9:
        if (r1.isEmpty() == false) goto L11;
    L14:
        com.yy.appbase.unifyconfig.config.a r2 = UnifyConfig.INSTANCE.getConfigData(BssCode.RADIO_LIVE_CONFIG);
        if ((r2 instanceof q9) == false) goto L24;
        r9 r6 = ((q9) r2).b();
        if (r6 == null) goto L24;
        if (com.yy.base.utils.r.f(r6.r()) == true) goto L24;
        r0.clear();
        Iterator<r9.b> r8 = r6.r().iterator();
    L22:
        if (r8.hasNext() == false) goto L24;
        r9.b r9 = r8.next();
        t0 r10 = new t0();
        r10.b(r9.a());
        r9.b();
        r0.add(r10);
    L24:
        m.l("ChannelRequest_Join", "set anchor code rate:%s,ar_gift=%s", new Object[]{I(r0), r7.users_ar_gift});
        com.yy.hiyo.channel.cbase.module.common.a r11 = com.yy.hiyo.channel.cbase.module.common.a.a;
        r11.p(r0);
        r11.i().clear();
        Iterator<UserARGift> r12 = r7.users_ar_gift.iterator();
    L26:
        if (r12.hasNext() == false) goto L33;
        UserARGift r13 = r12.next();
        com.yy.hiyo.channel.cbase.module.common.a.a.i().put(r13.uid, r13.close);
        goto L26
    L33:
        return;
    L11:
        if (r1.size() != 1) goto L24;
        if (r1.contains(0) == false) goto L24;
    L28:
        com.yy.hiyo.channel.cbase.module.common.a.a.p(Collections.emptyList());
    }

    private static boolean R(EnterRes r5) {
        if (r5 != null) goto L4;
    L10:
        return false;
    L4:
        if (r5.cinfo.__isDefaultInstance() == true) goto L10;
        if (r5.cinfo.owner.longValue() <= 0) goto L10;
        if (com.yy.base.utils.r.e(r5.cinfo.cid) == true) goto L10;
        return true;
    }

    public static void S(final EnterParam r3, final com.yy.hiyo.channel.base.service.j.c r4) {
        if (r.o().v() == false) goto L5;
        U(r3, r4, true);
        return;
    L5:
        m.w("ChannelRequest_Join", "joinGroup web socket not connect", new Object[0]);
        k r0 = new k();
        e = r0;
        r0.f(new com.yy.hiyo.channel.service.request.join.c(r3, r4));
    }

    public static void T(final EnterParam r3, final com.yy.hiyo.channel.base.service.j.c r4) {
        if (r.o().v() == false) goto L5;
        U(r3, r4, false);
        return;
    L5:
        m.w("ChannelRequest_Join", "joinGroup web socket not connect", new Object[0]);
        k r0 = new k();
        d = r0;
        r0.f(new com.yy.hiyo.channel.service.request.join.d(r3, r4));
    }

    private static void U(EnterParam r19, com.yy.hiyo.channel.base.service.j.c r20, boolean r21) {
        ShowInfo r2 = null;
        j1 r3 = (j1) r19.getExtra("ROOM_LIST_EVENT", null);
        r19.myUid = com.yy.appbase.account.b.n();
        m.l("ChannelRequest_Join", "join channel start, requestParams:%s", new Object[]{r19});
        UserInfoKS r8 = ((g0) ServiceManagerProxy.d().U(g0.class)).u3(com.yy.appbase.account.b.n());
        long r9 = ((t) ServiceManagerProxy.d().U(t.class)).rN();
        h1 r0 = (h1) r19.getExtra("from_recommend_info", null);
        String r6 = "";
        if (r0 == null) goto L5;
        String r1 = r0.a();
    L6:
        String r7 = (String) r19.getExtra("deep_link_source", "");
        p1.G(r19.preSource);
        EntryInfo r11 = r19.entryInfo;
        String r12 = "-1";
        if (r11 == null) goto L16;
        String r13 = String.valueOf(r11.getFirstEntType().getValue());
        if (r11.getSecondEntType() == null) goto L11;
        String r14 = r11.getSecondEntType();
    L13:
        if (r11.getThirdEntType() == null) goto L15;
        r12 = r11.getThirdEntType();
    L15:
        String r15 = r12;
        r12 = r13;
    L17:
        HiidoInfo.Builder r4 = new HiidoInfo.Builder().sid((String) r19.getExtra("JOIN_SESSION", "")).alg(r1);
        if (r3 == null) goto L20;
        r6 = r3.u();
    L20:
        HiidoInfo.Builder r5 = r4.tab_id(r6).dl_source(r7).act_id(r19.activityId).act_ext(r19.activityExtend).e_a(r12).e_b(r14).e_c(r15);
        String r10 = N();
        if (TextUtils.isEmpty(r10) == true) goto L23;
        r5.push_id(r10);
    L23:
        EnterReq.Builder r16 = new EnterReq.Builder();
        long r17 = r19.matchedUid;
        EnterReq.Builder r18 = r16.user_info(com.yy.hiyo.channel.base.a.i(r8, r9, r17, EnterParam.e.d, r19.postId, r17, r19.roomGameMatchUid)).source(Integer.valueOf(r19.entry)).selector(com.yy.hiyo.channel.base.a.n()).password(r19.password).enter_token(r19.pwdToken).rejoin(Boolean.valueOf(r19.isRejoin)).vip(Integer.valueOf(r19.isVipSeat ? 1 : 0)).card_id(Long.valueOf(r19.cardId)).min_base(Boolean.valueOf(r21));
        if (r19.isRejoin == true) goto L26;
        r2 = r19.showInfo;
    L26:
        EnterReq.Builder r22 = r18.show_info(r2);
        List<EnterExt> r23 = r19.reqExtra;
        if (r23 != null) goto L29;
        r23 = Collections.EMPTY_LIST;
    L29:
        EnterReq.Builder r24 = r22.exts(r23).hiido_info(r5.build());
        r24.device_spec(new MobileDeviceSpec.Builder().cpu(com.yy.base.utils.u.e()).model(Build.MODEL).android_version(Build.VERSION.RELEASE).ram_size_mb(Integer.valueOf(com.yy.base.utils.xml.a.c())).build());
        m.l("ChannelRequest_Join", "set mobile info", new Object[0]);
        if (TextUtils.isEmpty(r19.roomId) == false) goto L34;
        com.yy.hiyo.channel.base.c r25 = r19.gameInfo;
        if (r25 == null) goto L34;
        r24.game_id(r25.a);
    L36:
        if (r19.isRejoin == true) goto L46;
        MatchInfo.Builder r26 = new MatchInfo.Builder();
        r26.been_ktv(Boolean.valueOf(com.yy.base.utils.d1.g("key_ktv_hasjoin", false)));
        long r27 = ((Long) r19.getExtra("micup_song_id", 0L)).longValue();
        if (r27 <= 0) goto L40;
        r26.song_id(Long.valueOf(r27));
    L40:
        List<String> r28 = r19.matchGameIds;
        if (r28 != null) goto L43;
    L45:
        r24.match_info(r26.build());
        goto L46
    L43:
        if (r28.isEmpty() == true) goto L45;
        r26.game_ids.addAll(r28);
    L46:
        u.q(new g(r19, r3, SystemClock.uptimeMillis(), r24, r20, r21));
        return;
    L34:
        r24.cid(r19.roomId);
        goto L36
    L11:
        r14 = "-1";
        goto L13
    L16:
        r15 = "-1";
        r14 = r15;
        goto L17
    L5:
        r1 = "";
        goto L6
    }

    private static /* synthetic */ Unit V(com.yy.appbase.callback.b r5, GetMyFamilyRes r6) {
        if (r6 == null) goto L5;
        CInfo r7 = r6.cinfo;
    L6:
        String r1 = p1.p("getMyJoinedFamilyChannel cInfo:%s", new Object[]{r7});
        m.l("ChannelRequest_Join", r1, new Object[0]);
        if (r5 == null) goto L11;
        if (r7 == null) goto L10;
        r5.O1(com.yy.hiyo.channel.base.a.d(r7), new Object[0]);
        goto L11
    L10:
        r5.W8(-1, r1, new Object[0]);
    L11:
        return null;
    L5:
        r7 = null;
        goto L6
    }

    private static /* synthetic */ Unit W(com.yy.appbase.callback.b r2, GetMyFamilyRes r3, Long r4, String r5) {
        if (r2 == null) goto L6;
        r2.W8(r4.intValue(), p1.p("getMyJoinedFamilyChannel code:%d, msg:%s", new Object[]{r4, r5}), new Object[0]);
        return null;
    L6:
        return null;
    }

    private static /* synthetic */ Unit X(EnterParam r4, com.yy.hiyo.channel.base.service.j.c r5, Boolean r6) {
        m.l("ChannelRequest_Join", "web socket connected: %s", new Object[]{r6});
        if (r6.booleanValue() == false) goto L5;
        U(r4, r5, true);
    L7:
        e = null;
        return null;
    L5:
        if (r5 == null) goto L7;
        r5.p(r4, 100, x0.k(R.string.network_error), new IllegalStateException("socket not connected"));
        goto L7
    }

    private static /* synthetic */ Unit Y(EnterParam r4, com.yy.hiyo.channel.base.service.j.c r5, Boolean r6) {
        m.l("ChannelRequest_Join", "web socket connected: %s", new Object[]{r6});
        if (r6.booleanValue() == false) goto L5;
        U(r4, r5, false);
    L7:
        d = null;
        return null;
    L5:
        if (r5 == null) goto L7;
        r5.p(r4, 100, x0.k(R.string.network_error), new IllegalStateException("socket not connected"));
        goto L7
    }

    public static void Z(String r1, com.yy.hiyo.channel.base.service.j.e r2) {
        a0(r1, r2, true);
    }

    public static void a0(String r10, com.yy.hiyo.channel.base.service.j.e r11, boolean r12) {
        LeaveReq r0 = new LeaveReq.Builder().cid(r10).min_base(Boolean.valueOf(r12)).build();
        m.l("ChannelRequest_Join", "leaveGroup cid:%s", new Object[]{r10});
        r.o().N(r10, r0, new h(r11, r10, r12, SystemClock.uptimeMillis()));
    }

    public static void b0() {
        String r0 = com.yy.base.utils.d1.p("lastjoinedbroadcastCid", "");
        if (p1.G(r0) == false) goto L6;
        m.l("ChannelRequest_Join", "leaveLastJoinChannel:%s", new Object[]{r0});
        a0(r0, new C1746e(), true);
        return;
    }

    public static void c0() {
        String r0 = com.yy.base.utils.d1.p("lastjoinedcid", "");
        if (p1.G(r0) == false) goto L6;
        m.l("ChannelRequest_Join", "leaveLastJoinChannel:%s", new Object[]{r0});
        a0(r0, new d(), false);
        return;
    }

    private void d0(int r3, Exception r4) {
        List<l.f> r0 = this.c.b();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() <= 0) goto L12;
        Iterator<l.f> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L13;
        r1.next().a(r3, r4);
        goto L8
    L13:
        return;
    }

    private void e0(ArrayList<MyJoinChannelItem> r3) {
        List<l.f> r0 = this.c.b();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() <= 0) goto L12;
        Iterator<l.f> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L13;
        r1.next().b(r3);
        goto L8
    L13:
        return;
    }

    private static void f0(String r1) {
        com.yy.base.utils.d1.y("lastjoinedbroadcastCid", r1);
    }

    private static void g0(String r2, int r3) {
        if (r3 == 19) goto L5;
    L6:
        com.yy.base.utils.d1.y("lastjoinedcid", r2);
        return;
    L5:
        if (com.yy.hiyo.channel.base.bean.l.b.a() == true) goto L6;
    }

    private static void h0(String r3) {
        if (p1.k(r3, com.yy.base.utils.d1.p("lastjoinedbroadcastCid", "")) == false) goto L6;
        com.yy.base.utils.d1.y("lastjoinedbroadcastCid", "");
        return;
    }

    private static void i0(String r3) {
        if (p1.k(r3, com.yy.base.utils.d1.p("lastjoinedcid", "")) == false) goto L6;
        com.yy.base.utils.d1.y("lastjoinedcid", "");
        return;
    }

    private static void j0(EnterParam r9, long r10, long r12, String r14) {
        EnterParam.d r0 = r9.callBack;
        if ((r0 instanceof EnterChannelCallbackWrap) == false) goto L6;
        ((EnterChannelCallbackWrap) r0).a(r9, r10, r12, r14);
        return;
    }

    public static /* synthetic */ Unit p(com.yy.appbase.callback.b r0, GetMyFamilyRes r1, Long r2, String r3) {
        return W(r0, r1, r2, r3);
    }

    public static /* synthetic */ Unit q(EnterParam r0, com.yy.hiyo.channel.base.service.j.c r1, Boolean r2) {
        return Y(r0, r1, r2);
    }

    public static /* synthetic */ Unit r(com.yy.appbase.callback.b r0, GetMyFamilyRes r1) {
        return V(r0, r1);
    }

    public static /* synthetic */ Unit s(EnterParam r0, com.yy.hiyo.channel.base.service.j.c r1, Boolean r2) {
        return X(r0, r1, r2);
    }

    static /* synthetic */ void t(e r0, l.f r1) {
        r0.M(r1);
    }

    static /* synthetic */ boolean u(EnterRes r0) {
        return R(r0);
    }

    static /* synthetic */ void v(e r0, ArrayList r1) {
        r0.e0(r1);
    }

    static /* synthetic */ void w(e r0, int r1, Exception r2) {
        r0.d0(r1, r2);
    }

    static /* synthetic */ void x(EnterRes r0) {
        Q(r0);
    }

    static /* synthetic */ void y(ChannelPluginData r0) {
        F(r0);
    }

    static /* synthetic */ void z(String r0) {
        f0(r0);
    }

    public void J(String r3, com.yy.appbase.callback.b<GetFamilyProfileRes> r4) {
        GetFamilyProfileReq r5 = new GetFamilyProfileReq.Builder().fid(r3).build();
        r.o().M(r5, new j(this, r4));
    }

    public void K(final com.yy.appbase.callback.b<MyJoinChannelItem> r3) {
        GetMyFamilyReq r0 = new GetMyFamilyReq.Builder().build();
        this.b.i(r0).a().a(new com.yy.hiyo.channel.service.request.join.a(r3)).a(new com.yy.hiyo.channel.service.request.join.b(r3));
    }

    public void L(l.f r2) {
        if (u.O() == false) goto L5;
        M(r2);
        return;
    L5:
        u.W(new b(this, r2));
    }

    public void P(long r4, l.i r6, l.f r7) {
        m.l("ChannelRequest_Join", "getUserJoinedGroupsInner", new Object[0]);
        GetUserJoinedReq r5 = new GetUserJoinedReq.Builder().uid(Long.valueOf(r4)).return_roles(Boolean.TRUE).return_common_channels(Boolean.valueOf(r6.a)).sort_type(Integer.valueOf(r6.b)).build();
        long r8 = SystemClock.uptimeMillis();
        r.o().M(r5, new i(this, r7, r8));
    }
}
