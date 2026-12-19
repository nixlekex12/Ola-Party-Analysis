package com.yy.hiyo.channel.service.request.role;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import biz.ChannelMember;
import com.google.android.gms.location.LocationRequest;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.a1;
import com.yy.hiyo.channel.base.bean.n0;
import com.yy.hiyo.channel.base.bean.w0;
import com.yy.hiyo.channel.base.bean.y0;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.proto.r;
import common.ERet;
import common.Result;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.ihago.channel.srv.mgr.AcceptRoleReq;
import net.ihago.channel.srv.mgr.AcceptRoleRes;
import net.ihago.channel.srv.mgr.BannedReq;
import net.ihago.channel.srv.mgr.BannedRes;
import net.ihago.channel.srv.mgr.BannedStatus;
import net.ihago.channel.srv.mgr.BatchSetRoleReq;
import net.ihago.channel.srv.mgr.BatchSetRoleRes;
import net.ihago.channel.srv.mgr.ECode;
import net.ihago.channel.srv.mgr.GetBannedStatusReq;
import net.ihago.channel.srv.mgr.GetBannedStatusRes;
import net.ihago.channel.srv.mgr.GetCurrentChannelsReq;
import net.ihago.channel.srv.mgr.GetCurrentChannelsRes;
import net.ihago.channel.srv.mgr.GetMemberListV2Req;
import net.ihago.channel.srv.mgr.GetMemberListV2Res;
import net.ihago.channel.srv.mgr.GetOnlinesReq;
import net.ihago.channel.srv.mgr.GetOnlinesRes;
import net.ihago.channel.srv.mgr.GetPartyOnlinesReq;
import net.ihago.channel.srv.mgr.GetPartyOnlinesRes;
import net.ihago.channel.srv.mgr.GetPartyOnlinesWithStatusReq;
import net.ihago.channel.srv.mgr.GetPartyOnlinesWithStatusRes;
import net.ihago.channel.srv.mgr.JoinApplyReq;
import net.ihago.channel.srv.mgr.JoinApplyRes;
import net.ihago.channel.srv.mgr.JoinApproveReq;
import net.ihago.channel.srv.mgr.JoinApproveRes;
import net.ihago.channel.srv.mgr.KickOffReq;
import net.ihago.channel.srv.mgr.KickOffRes;
import net.ihago.channel.srv.mgr.MemberListInfo;
import net.ihago.channel.srv.mgr.RetStatus;
import net.ihago.channel.srv.mgr.SetRoleReq;
import net.ihago.channel.srv.mgr.SetRoleRes;

/* JADX INFO: loaded from: classes7.dex */
public class a extends com.yy.hiyo.channel.base.a {
    private com.yy.hiyo.channel.service.request.b<com.yy.hiyo.channel.base.a.InterfaceC1205a> b;
    private long c;
    private String d;
    private long e;
    private BannedStatus f;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.role.a$a, reason: collision with other inner class name */
    class C1748a extends com.yy.hiyo.proto.callback.d<JoinApplyRes> {
        final /* synthetic */ d1.k d;
        final /* synthetic */ String f;
        final /* synthetic */ long g;
        final /* synthetic */ a h;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.role.a$a$a, reason: collision with other inner class name */
        class RunnableC1749a implements Runnable {
            final /* synthetic */ C1748a a;

            RunnableC1749a(C1748a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                C1748a r0 = this.a;
                d1.k r1 = r0.d;
                if (r1 == null) goto L5;
                r1.a(r0.f, 100, "", new Exception("Time out!"));
            L5:
                com.yy.base.logger.m.l("ChannelRequest_Role", "applyJoin error, cid:%s,code:%s", new Object[]{this.a.f, "Time out!"});
                com.yy.hiyo.channel.base.a.o("channel/joinaplly", SystemClock.uptimeMillis() - this.a.g, false, 99);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.role.a$a$b */
        class b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ C1748a c;

            b(C1748a r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.d("ChannelRequest_Role", "applyJoin netError cid:%s, code:%d, reason:%s!", new Object[]{this.c.f, Integer.valueOf(this.a), this.b});
                C1748a r0 = this.c;
                d1.k r1 = r0.d;
                if (r1 == null) goto L9;
                String r2 = r0.f;
                StringBuilder r4 = new StringBuilder();
                String r5 = this.b;
                if (r5 != null) goto L8;
                r5 = "";
            L8:
                r4.append(r5);
                r4.append(" code:");
                r4.append(this.a);
                r1.a(r2, 100, "", new Exception(r4.toString()));
            L9:
                com.yy.hiyo.channel.base.a.o("channel/joinaplly", SystemClock.uptimeMillis() - this.c.g, false, this.a);
            }
        }

        C1748a(a r1, d1.k r2, String r3, long r4) {
            this.h = r1;
            this.d = r2;
            this.f = r3;
            this.g = r4;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        @UiThread
        @Deprecated
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((JoinApplyRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new b(this, r3, r2));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new RunnableC1749a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        @UiThread
        public /* bridge */ /* synthetic */ void l(@NonNull JoinApplyRes r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        @UiThread
        @Deprecated
        public void m(@Nullable JoinApplyRes r2) {
            if (com.yy.base.g.f == true) goto L6;
            return;
        L6:
            throw new RuntimeException("ChannelRequest_Role error, use old result!");
        }

        @UiThread
        public void n(@NonNull JoinApplyRes r12, long r13, String r15) {
            if (r.u(r13) == false) goto L17;
            String r16 = r12.apply_id;
            ChannelUser r5 = null;
            if (r12.member.__isDefaultInstance() == true) goto L7;
            ChannelMember r14 = r12.member;
        L8:
            d1.k r0 = this.d;
            if (r0 == null) goto L14;
            String r6 = this.f;
            if (r14 == null) goto L13;
            r5 = com.yy.hiyo.channel.base.a.b(r14);
        L13:
            r0.k(r6, r16, r5);
        L14:
            com.yy.base.logger.m.l("ChannelRequest_Role", "applyJoin success, cid:%s,applyId:%s", new Object[]{this.f, r16});
            long r7 = SystemClock.uptimeMillis() - this.g;
            boolean r8 = true;
        L15:
            com.yy.hiyo.channel.base.a.o("channel/joinaplly", r7, r8, r13);
            return;
        L7:
            r14 = null;
            goto L8
        L17:
            if (this.d == null) goto L54;
            String r1 = "";
            if (r13 != ECode.ROLE_NUM_LIMIT.getValue()) goto L22;
            this.d.q(this.f);
        L49:
            Object[] r17 = new Object[3];
            r17[0] = this.f;
            r17[1] = Long.valueOf(r13);
            if (r12.result.__isDefaultInstance() == true) goto L52;
            r1 = r12.result.errmsg;
        L52:
            r17[2] = r1;
            com.yy.base.logger.m.d("ChannelRequest_Role", "applyJoin error cid:%s,code:%d,errortips:%s", r17);
            r7 = SystemClock.uptimeMillis() - this.g;
            r8 = false;
            goto L15
        L22:
            if (r13 != ECode.JOIN_NUM_LIMIT.getValue()) goto L25;
            this.d.l(this.f);
            goto L49
        L25:
            if (r13 != ECode.JOIN_BAN_FOREVER.getValue()) goto L28;
            this.d.o(this.f);
            goto L49
        L28:
            if (r13 != ECode.STILL_IN_CHANNEL.getValue()) goto L31;
            this.d.m(this.f);
            goto L49
        L31:
            if (r13 != ECode.ALREADY_HAS_FAMILY.getValue()) goto L34;
            this.d.c(this.f);
            goto L49
        L34:
            if (r13 != ECode.FAMILY_JOIN_APPLY_NOT_CONDITION.getValue()) goto L37;
            this.d.p(this.f, r12);
            goto L49
        L37:
            if (r13 != ECode.JOIN_FAMILY_FROZE.getValue()) goto L40;
            this.d.b(this.f, r12.leave_family_froze.intValue());
            goto L49
        L40:
            if (r13 != ECode.NOT_ALLOW_CAUSE_BLACK_LIST.getValue()) goto L42;
            this.d.n(this.f, r12.result.errmsg);
            goto L49
        L42:
            d1.k r9 = this.d;
            if (r9 == null) goto L49;
            String r10 = this.f;
            StringBuilder r11 = new StringBuilder();
            r11.append("code:");
            r11.append(r13);
            r11.append(" msg:");
            if (r15 == null) goto L47;
            String r18 = r15;
        L48:
            r11.append(r18);
            r9.a(r10, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, r15, new Exception(r11.toString()));
            goto L49
        L47:
            r18 = "";
            goto L48
        }
    }

    class b extends com.yy.hiyo.proto.callback.d<GetPartyOnlinesWithStatusRes> {
        final /* synthetic */ com.yy.hiyo.channel.base.a.e d;
        final /* synthetic */ r.d f;
        final /* synthetic */ long g;
        final /* synthetic */ String h;
        final /* synthetic */ a i;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.role.a$b$a, reason: collision with other inner class name */
        class RunnableC1750a implements Runnable {
            final /* synthetic */ b a;

            RunnableC1750a(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a.d != null) goto L5;
                return;
            L5:
                com.yy.base.logger.m.d("ChannelRequest_Role", "getChannelOnlineUserList TimeOut!", new Object[0]);
                this.a.d.a(100, "", new Exception("Time out!"));
                com.yy.hiyo.channel.base.a.o("channel/channelonlinel", SystemClock.uptimeMillis() - this.a.g, false, 99);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.role.a$b$b, reason: collision with other inner class name */
        class RunnableC1751b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ b c;

            RunnableC1751b(b r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.c.d != null) goto L5;
                return;
            L5:
                com.yy.base.logger.m.d("ChannelRequest_Role", "getChannelOnlineUserWithStatusList netError code:%d, reason:%s!", new Object[]{Integer.valueOf(this.a), this.b});
                com.yy.hiyo.channel.base.a.e r0 = this.c.d;
                StringBuilder r3 = new StringBuilder();
                String r4 = this.b;
                if (r4 != null) goto L9;
                r4 = "";
            L9:
                r3.append(r4);
                r3.append(" code:");
                r3.append(this.a);
                r0.a(100, "", new Exception(r3.toString()));
                com.yy.hiyo.channel.base.a.o("channel/channelonlinel", SystemClock.uptimeMillis() - this.c.g, false, this.a);
            }
        }

        b(a r1, com.yy.hiyo.channel.base.a.e r2, r.d r3, long r4, String r6) {
            this.i = r1;
            this.d = r2;
            this.f = r3;
            this.g = r4;
            this.h = r6;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new RunnableC1751b(this, r3, r2));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new RunnableC1750a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        @UiThread
        public /* bridge */ /* synthetic */ void l(@NonNull GetPartyOnlinesWithStatusRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        @UiThread
        public void m(@NonNull GetPartyOnlinesWithStatusRes r19, long r20, String r22) {
            if (this.d != null) goto L6;
            return;
        L6:
            if (r.u(r20) == false) goto L14;
            r.d r2 = r.y(r19.page);
            a1 r7 = new a1();
            if (r2.d > 0) goto L10;
            r2.d = r19.in_group.size() + r19.in_hago.size();
        L10:
            r7.g(r2.d);
            r7.f(r19.in_hago);
            r7.h(r19.in_group);
            r7.e(r19.members);
            this.d.b(r7, this.f, r2);
            com.yy.hiyo.channel.base.a.o("channel/channelonlinel", SystemClock.uptimeMillis() - this.g, true, r20);
            if (com.yy.base.g.f == true) goto L13;
            com.yy.base.logger.m.l("ChannelRequest_Role", "getChannelOnlineUserWithStatusList success gid:%s!", new Object[]{this.h});
            return;
        L13:
            com.yy.base.logger.m.l("ChannelRequest_Role", "getChannelOnlineUserWithStatusList success gid:%s,page:%s,onlineInfo:%s!", new Object[]{this.h, r2.toString(), r7.toString()});
            return;
        L14:
            Object[] r3 = new Object[2];
            r3[0] = Long.valueOf(r20);
            if (r19.result.__isDefaultInstance() == true) goto L17;
            String r1 = r19.result.errmsg;
        L18:
            r3[1] = r1;
            com.yy.base.logger.m.d("ChannelRequest_Role", "getChannelOnlineUserWithStatusList error code:%d,errortips:%s", r3);
            com.yy.hiyo.channel.base.a.e r4 = this.d;
            StringBuilder r5 = new StringBuilder();
            r5.append("code:");
            r5.append(r20);
            r5.append(" msg:");
            if (r22 == null) goto L21;
            String r6 = r22;
        L22:
            r5.append(r6);
            r4.a(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, "", new Exception(r5.toString()));
            com.yy.hiyo.channel.base.a.o("channel/channelonlinel", SystemClock.uptimeMillis() - this.g, false, r20);
            return;
        L21:
            r6 = "";
            goto L22
        L17:
            r1 = "";
            goto L18
        }
    }

    class c extends com.yy.hiyo.proto.callback.d<GetPartyOnlinesRes> {
        final /* synthetic */ com.yy.hiyo.channel.base.a.d d;
        final /* synthetic */ r.d f;
        final /* synthetic */ long g;
        final /* synthetic */ String h;
        final /* synthetic */ a i;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.role.a$c$a, reason: collision with other inner class name */
        class RunnableC1752a implements Runnable {
            final /* synthetic */ c a;

            RunnableC1752a(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a.d != null) goto L5;
                return;
            L5:
                com.yy.base.logger.m.d("ChannelRequest_Role", "getChannelOnlineUserList TimeOut!", new Object[0]);
                this.a.d.a(100, "", new Exception("Time out!"));
                com.yy.hiyo.channel.base.a.o("channel/channelonlinel", SystemClock.uptimeMillis() - this.a.g, false, 99);
            }
        }

        class b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ c c;

            b(c r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.c.d != null) goto L5;
                return;
            L5:
                com.yy.base.logger.m.d("ChannelRequest_Role", "getChannelOnlineUserList netError code:%d, reason:%s!", new Object[]{Integer.valueOf(this.a), this.b});
                com.yy.hiyo.channel.base.a.d r0 = this.c.d;
                StringBuilder r3 = new StringBuilder();
                String r4 = this.b;
                if (r4 != null) goto L9;
                r4 = "";
            L9:
                r3.append(r4);
                r3.append(" code:");
                r3.append(this.a);
                r0.a(100, "", new Exception(r3.toString()));
                com.yy.hiyo.channel.base.a.o("channel/channelonlinel", SystemClock.uptimeMillis() - this.c.g, false, this.a);
            }
        }

        c(a r1, com.yy.hiyo.channel.base.a.d r2, r.d r3, long r4, String r6) {
            this.i = r1;
            this.d = r2;
            this.f = r3;
            this.g = r4;
            this.h = r6;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new b(this, r3, r2));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new RunnableC1752a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        @UiThread
        public /* bridge */ /* synthetic */ void l(@NonNull GetPartyOnlinesRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        @UiThread
        public void m(@NonNull GetPartyOnlinesRes r19, long r20, String r22) {
            if (this.d != null) goto L6;
            return;
        L6:
            if (r.u(r20) == false) goto L17;
            r.d r2 = r.y(r19.page);
            y0 r7 = new y0();
            if (r2 != null) goto L10;
        L12:
            long r8 = r2.d;
        L13:
            r7.i(r8);
            r7.j(r19.uids);
            this.d.b(r7, this.f, r2);
            com.yy.hiyo.channel.base.a.o("channel/channelonlinel", SystemClock.uptimeMillis() - this.g, true, r20);
            if (com.yy.base.g.f == true) goto L16;
            com.yy.base.logger.m.l("ChannelRequest_Role", "getChannelOnlineUserList success gid:%s!", new Object[]{this.h});
            return;
        L16:
            com.yy.base.logger.m.l("ChannelRequest_Role", "getChannelOnlineUserList success gid:%s,page:%s,onlineInfo:%s!", new Object[]{this.h, r2.toString(), r7.toString()});
            return;
        L10:
            if (r2.d > 0) goto L12;
            r2.d = r19.uids.size();
            r8 = r19.uids.size();
            goto L13
        L17:
            Object[] r3 = new Object[2];
            r3[0] = Long.valueOf(r20);
            if (r19.result.__isDefaultInstance() == true) goto L20;
            String r1 = r19.result.errmsg;
        L21:
            r3[1] = r1;
            com.yy.base.logger.m.d("ChannelRequest_Role", "getChannelOnlineUserList error code:%d,errortips:%s", r3);
            com.yy.hiyo.channel.base.a.d r4 = this.d;
            StringBuilder r5 = new StringBuilder();
            r5.append("code:");
            r5.append(r20);
            r5.append(" msg:");
            if (r22 == null) goto L24;
            String r6 = r22;
        L25:
            r5.append(r6);
            r4.a(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, "", new Exception(r5.toString()));
            com.yy.hiyo.channel.base.a.o("channel/channelonlinel", SystemClock.uptimeMillis() - this.g, false, r20);
            return;
        L24:
            r6 = "";
            goto L25
        L20:
            r1 = "";
            goto L21
        }
    }

    class d extends com.yy.hiyo.proto.callback.d<GetOnlinesRes> {
        final /* synthetic */ com.yy.hiyo.channel.base.a.d d;
        final /* synthetic */ r.d f;
        final /* synthetic */ long g;
        final /* synthetic */ String h;
        final /* synthetic */ a i;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.role.a$d$a, reason: collision with other inner class name */
        class RunnableC1753a implements Runnable {
            final /* synthetic */ d a;

            RunnableC1753a(d r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a.d != null) goto L5;
                return;
            L5:
                com.yy.base.logger.m.d("ChannelRequest_Role", "getOnlineUserList TimeOut!", new Object[0]);
                this.a.d.a(100, "", new Exception("Time out!"));
                com.yy.hiyo.channel.base.a.o("channel/onlinel", SystemClock.uptimeMillis() - this.a.g, false, 99);
            }
        }

        class b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ d c;

            b(d r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.c.d != null) goto L5;
                return;
            L5:
                com.yy.base.logger.m.d("ChannelRequest_Role", "getOnlineUserList netError code:%d, reason:%s!", new Object[]{Integer.valueOf(this.a), this.b});
                com.yy.hiyo.channel.base.a.d r0 = this.c.d;
                StringBuilder r3 = new StringBuilder();
                String r4 = this.b;
                if (r4 != null) goto L9;
                r4 = "";
            L9:
                r3.append(r4);
                r3.append(" code:");
                r3.append(this.a);
                r0.a(100, "", new Exception(r3.toString()));
                com.yy.hiyo.channel.base.a.o("channel/onlinel", SystemClock.uptimeMillis() - this.c.g, false, this.a);
            }
        }

        d(a r1, com.yy.hiyo.channel.base.a.d r2, r.d r3, long r4, String r6) {
            this.i = r1;
            this.d = r2;
            this.f = r3;
            this.g = r4;
            this.h = r6;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        @UiThread
        @Deprecated
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((GetOnlinesRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new b(this, r3, r2));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new RunnableC1753a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        @UiThread
        public /* bridge */ /* synthetic */ void l(@NonNull GetOnlinesRes r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        @UiThread
        @Deprecated
        public void m(@Nullable GetOnlinesRes r2) {
            if (com.yy.base.g.f == true) goto L6;
            return;
        L6:
            throw new RuntimeException("ChannelRequest_Role error, use old result!");
        }

        @UiThread
        public void n(@NonNull GetOnlinesRes r19, long r20, String r22) {
            if (this.d != null) goto L6;
            return;
        L6:
            if (r.u(r20) == false) goto L17;
            r.d r2 = r.y(r19.page);
            y0 r7 = new y0();
            if (r2 != null) goto L10;
        L12:
            long r8 = r2.d;
        L13:
            r7.i(r8);
            r7.m(r19.vip_uids);
            r7.j(r19.uids);
            r7.n(r19.uid_wears);
            r7.l(r19.uid_cards);
            r7.k(r19.potential_user);
            r7.h(r19.new_user_infos);
            this.d.b(r7, this.f, r2);
            com.yy.hiyo.channel.base.a.o("channel/onlinel", SystemClock.uptimeMillis() - this.g, true, r20);
            if (com.yy.base.g.f == true) goto L16;
            com.yy.base.logger.m.l("ChannelRequest_Role", "getOnlineUserList success gid:%s!, size=%d", new Object[]{this.h, Integer.valueOf(r19.uids.size())});
            return;
        L16:
            com.yy.base.logger.m.l("ChannelRequest_Role", "getOnlineUserList success gid:%s,page:%s,onlineInfo:%s!", new Object[]{this.h, r2.toString(), r7.toString()});
            return;
        L10:
            if (r2.d > 0) goto L12;
            r2.d = r19.uids.size();
            r8 = r19.uids.size();
            goto L13
        L17:
            Object[] r3 = new Object[2];
            r3[0] = Long.valueOf(r20);
            if (r19.result.__isDefaultInstance() == true) goto L20;
            String r1 = r19.result.errmsg;
        L21:
            r3[1] = r1;
            com.yy.base.logger.m.d("ChannelRequest_Role", "getOnlineUserList error code:%d,errortips:%s", r3);
            com.yy.hiyo.channel.base.a.d r4 = this.d;
            StringBuilder r5 = new StringBuilder();
            r5.append("code:");
            r5.append(r20);
            r5.append(" msg:");
            if (r22 == null) goto L24;
            String r6 = r22;
        L25:
            r5.append(r6);
            r4.a(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, "", new Exception(r5.toString()));
            com.yy.hiyo.channel.base.a.o("channel/onlinel", SystemClock.uptimeMillis() - this.g, false, r20);
            return;
        L24:
            r6 = "";
            goto L25
        L20:
            r1 = "";
            goto L21
        }
    }

    class e implements Runnable {
        final /* synthetic */ com.yy.hiyo.channel.base.a.f a;
        final /* synthetic */ String b;
        final /* synthetic */ long c;
        final /* synthetic */ BannedStatus d;
        final /* synthetic */ a f;

        e(a r1, com.yy.hiyo.channel.base.a.f r2, String r3, long r4, BannedStatus r6) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.channel.base.a.f r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(this.b, this.c, this.d.BanTime.longValue(), this.d.BanLeftTime.longValue());
            return;
        }
    }

    class f extends com.yy.hiyo.proto.callback.d<GetBannedStatusRes> {
        final /* synthetic */ long d;
        final /* synthetic */ com.yy.hiyo.channel.base.a.f f;
        final /* synthetic */ String g;
        final /* synthetic */ long h;
        final /* synthetic */ a i;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.role.a$f$a, reason: collision with other inner class name */
        class RunnableC1754a implements Runnable {
            final /* synthetic */ f a;

            RunnableC1754a(f r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.d("ChannelRequest_Role", "GetBannedStatus error TimeOut!", new Object[0]);
                f r0 = this.a;
                com.yy.hiyo.channel.base.a.f r1 = r0.f;
                if (r1 == null) goto L5;
                r1.a(r0.g, 100, "", new Exception("Time out!"));
            L5:
                com.yy.hiyo.channel.base.a.o("channel/banned", SystemClock.uptimeMillis() - this.a.h, false, 99);
            }
        }

        class b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ f c;

            b(f r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.d("ChannelRequest_Role", "GetBannedStatus netError code:%d, reason:%s!", new Object[]{Integer.valueOf(this.a), this.b});
                f r0 = this.c;
                com.yy.hiyo.channel.base.a.f r1 = r0.f;
                if (r1 == null) goto L5;
                r1.a(r0.g, 100, "", new Exception("Time out!"));
            L5:
                com.yy.hiyo.channel.base.a.o("channel/banned", SystemClock.uptimeMillis() - this.c.h, false, this.a);
            }
        }

        f(a r1, long r2, com.yy.hiyo.channel.base.a.f r4, String r5, long r6) {
            this.i = r1;
            this.d = r2;
            this.f = r4;
            this.g = r5;
            this.h = r6;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        @UiThread
        @Deprecated
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((GetBannedStatusRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new b(this, r3, r2));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new RunnableC1754a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        @UiThread
        public /* bridge */ /* synthetic */ void l(@NonNull GetBannedStatusRes r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        @UiThread
        @Deprecated
        public void m(@Nullable GetBannedStatusRes r2) {
            if (com.yy.base.g.f == true) goto L6;
            return;
        L6:
            throw new RuntimeException("ChannelRequest_Role error, use old result!");
        }

        @UiThread
        public void n(@NonNull GetBannedStatusRes r17, long r18, String r20) {
            if (r.u(r18) == false) goto L24;
            List<BannedStatus> r0 = r17.list;
            if (r0 != null) goto L7;
        L23:
            com.yy.hiyo.channel.base.a.o("channel/banned", SystemClock.uptimeMillis() - this.h, true, -1);
            return;
        L7:
            if (r0.size() <= 0) goto L23;
            BannedStatus r1 = r0.get(0);
            if (r1 == null) goto L23;
            long r6 = r1.uid.longValue();
            long r10 = this.d;
            if (r6 != r10) goto L23;
            com.yy.hiyo.channel.base.a.f r8 = this.f;
            if (r8 == null) goto L15;
            r8.b(this.g, r10, r1.BanTime.longValue(), r1.BanLeftTime.longValue());
        L15:
            com.yy.base.logger.m.l("ChannelRequest_Role", "GetBannedStatus success cid:%s,uid:%s, banned left time:%d , banned time:%d", new Object[]{this.g, String.valueOf(this.d), r1.BanLeftTime, r1.BanTime});
            monitor-enter(a.class);
            a.v(this.i, r1);     // Catch: Throwable -> L20
            a.w(this.i, this.g);     // Catch: Throwable -> L20
            a.x(this.i, this.d);     // Catch: Throwable -> L20
            a.y(this.i, SystemClock.elapsedRealtime());     // Catch: Throwable -> L20
            monitor-exit(a.class);     // Catch: Throwable -> L20
        L20:
            th = move-exception;
            throw th;
        L24:
            com.yy.hiyo.channel.base.a.o("channel/banned", SystemClock.uptimeMillis() - this.h, false, r18);
            Object[] r4 = new Object[2];
            r4[0] = Long.valueOf(r18);
            if (r17.result.__isDefaultInstance() == true) goto L27;
            String r2 = r17.result.errmsg;
        L28:
            r4[1] = r2;
            com.yy.base.logger.m.d("ChannelRequest_Role", "GetBannedStatus error code:%d,errortips:%s", r4);
            com.yy.hiyo.channel.base.a.f r3 = this.f;
            if (r3 == null) goto L35;
            r3.a(this.g, (int) r18, "", null);
            return;
        L35:
            return;
        L27:
            r2 = "";
            goto L28
        }
    }

    class g extends com.yy.hiyo.proto.callback.d<GetCurrentChannelsRes> {
        final /* synthetic */ List d;
        final /* synthetic */ d1.n f;
        final /* synthetic */ long g;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.role.a$g$a, reason: collision with other inner class name */
        class RunnableC1755a implements Runnable {
            final /* synthetic */ g a;

            RunnableC1755a(g r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.d("ChannelRequest_Role", "getCurrentChannels error TimeOut!", new Object[0]);
                d1.n r0 = this.a.f;
                if (r0 == null) goto L5;
                r0.a(100, "", new Exception("Time out!"));
            L5:
                com.yy.hiyo.channel.base.a.o("channel/getCurrent", SystemClock.uptimeMillis() - this.a.g, false, 99);
            }
        }

        class b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ g c;

            b(g r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.d("ChannelRequest_Role", "getCurrentChannels netError code:%d, reason:%s!", new Object[]{Integer.valueOf(this.a), this.b});
                d1.n r0 = this.c.f;
                if (r0 == null) goto L5;
                r0.a(100, "", new Exception("Time out!"));
            L5:
                com.yy.hiyo.channel.base.a.o("channel/getCurrent", SystemClock.uptimeMillis() - this.c.g, false, this.a);
            }
        }

        g(List r1, d1.n r2, long r3) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        @UiThread
        @Deprecated
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((GetCurrentChannelsRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new b(this, r3, r2));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new RunnableC1755a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        @UiThread
        public /* bridge */ /* synthetic */ void l(@NonNull GetCurrentChannelsRes r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        @UiThread
        @Deprecated
        public void m(@Nullable GetCurrentChannelsRes r2) {
            if (com.yy.base.g.f == true) goto L6;
            return;
        L6:
            throw new RuntimeException("ChannelRequest_Role error, use old result!");
        }

        @UiThread
        public void n(@NonNull GetCurrentChannelsRes r15, long r16, String r18) {
            if (r.u(r16) == false) goto L26;
            List<String> r2 = r15.rids;
            HashMap<Long, String> r6 = new HashMap(this.d.size());
            if (r2 != null) goto L7;
        L18:
            d1.n r3 = this.f;
            if (r3 == null) goto L22;
            r3.b(r6);
            this.f.c(r6, r15.onlines);
        L22:
            if (com.yy.base.g.f == true) goto L24;
            com.yy.base.logger.m.l("ChannelRequest_Role", "getCurrentChannels success inChannelMap size:%d", new Object[]{Integer.valueOf(r6.size())});
        L25:
            com.yy.hiyo.channel.base.a.o("channel/getCurrent", SystemClock.uptimeMillis() - this.g, true, -1);
            return;
        L24:
            com.yy.base.logger.m.l("ChannelRequest_Role", "getCurrentChannels success inChannelMap size:%s", new Object[]{r6.toString()});
            goto L25
        L7:
            if (r2.size() <= 0) goto L18;
            Iterator r7 = this.d.iterator();     // Catch: Exception -> L13
            int r8 = 0;
        L10:
            if (r7.hasNext() == false) goto L18;
            r6.put((Long) r7.next(), r2.get(r8));     // Catch: Exception -> L13
            r8 = r8 + 1;
        L14:
            if (com.yy.base.g.f == false) goto L18;
            throw new RuntimeException("getCurrentChannels return data error:uids size:" + this.d.size() + " data size:" + r2.size());
        L26:
            com.yy.hiyo.channel.base.a.o("channel/getCurrent", SystemClock.uptimeMillis() - this.g, false, r16);
            com.yy.base.logger.m.d("ChannelRequest_Role", "getCurrentChannels error code:%d,errortips:%s", new Object[]{Long.valueOf(r16), r18});
            d1.n r1 = this.f;
            if (r1 == null) goto L34;
            r1.a((int) r16, "", new IllegalStateException("getCurrentChannels error"));
            return;
        }
    }

    class h extends com.yy.hiyo.proto.callback.d<JoinApproveRes> {
        final /* synthetic */ d1.l d;
        final /* synthetic */ String f;
        final /* synthetic */ n0 g;
        final /* synthetic */ long h;
        final /* synthetic */ a i;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.role.a$h$a, reason: collision with other inner class name */
        class RunnableC1756a implements Runnable {
            final /* synthetic */ h a;

            RunnableC1756a(h r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                h r0 = this.a;
                d1.l r1 = r0.d;
                if (r1 == null) goto L5;
                r1.a(r0.f, 100, "", new Exception("Time out!"));
            L5:
                h r3 = this.a;
                com.yy.base.logger.m.d("ChannelRequest_Role", "joinApprove error, cid:%s,applyId:%s,code:%s", new Object[]{r3.f, r3.g.a, "Time out!"});
                com.yy.hiyo.channel.base.a.o("channel/joinapprove", SystemClock.uptimeMillis() - this.a.h, false, 99);
            }
        }

        class b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ h c;

            b(h r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.d("ChannelRequest_Role", "joinApprove error, cid:%s,code:%d, reason:%s!", new Object[]{this.c.f, Integer.valueOf(this.a), this.b});
                h r0 = this.c;
                d1.l r1 = r0.d;
                if (r1 == null) goto L9;
                String r2 = r0.f;
                StringBuilder r4 = new StringBuilder();
                String r5 = this.b;
                if (r5 != null) goto L8;
                r5 = "";
            L8:
                r4.append(r5);
                r4.append(" code:");
                r4.append(this.a);
                r1.a(r2, 100, "", new Exception(r4.toString()));
            L9:
                com.yy.hiyo.channel.base.a.o("channel/joinapprove", SystemClock.uptimeMillis() - this.c.h, false, this.a);
            }
        }

        h(a r1, d1.l r2, String r3, n0 r4, long r5) {
            this.i = r1;
            this.d = r2;
            this.f = r3;
            this.g = r4;
            this.h = r5;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        @UiThread
        @Deprecated
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((JoinApproveRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new b(this, r3, r2));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new RunnableC1756a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        @UiThread
        public /* bridge */ /* synthetic */ void l(@NonNull JoinApproveRes r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        @UiThread
        @Deprecated
        public void m(@Nullable JoinApproveRes r2) {
            if (com.yy.base.g.f == true) goto L6;
            return;
        L6:
            throw new RuntimeException("ChannelRequest_Role error, use old result!");
        }

        @UiThread
        public void n(@NonNull JoinApproveRes r12, long r13, String r15) {
            if (r.u(r13) == false) goto L10;
            ChannelMember r14 = r12.member;
            d1.l r16 = this.d;
            if (r16 == null) goto L7;
            r16.k(this.f, this.g.a, com.yy.hiyo.channel.base.a.b(r14));
        L7:
            com.yy.base.logger.m.l("ChannelRequest_Role", "joinApprove success, cid:%s,applyId:%s", new Object[]{this.f, this.g.a});
            long r5 = SystemClock.uptimeMillis() - this.h;
            boolean r7 = true;
        L8:
            com.yy.hiyo.channel.base.a.o("channel/joinapprove", r5, r7, r13);
            return;
        L10:
            if (this.d == null) goto L65;
            String r0 = "";
            if (r13 != ECode.ROLE_NUM_LIMIT.getValue()) goto L15;
            this.d.i(this.f, this.g.a);
        L60:
            Object[] r17 = new Object[3];
            r17[0] = this.f;
            r17[1] = Long.valueOf(r13);
            if (r12.result.__isDefaultInstance() == true) goto L63;
            r0 = r12.result.errmsg;
        L63:
            r17[2] = r0;
            com.yy.base.logger.m.d("ChannelRequest_Role", "joinApprove error, cid:%s,code:%d,errortips:%s", r17);
            r5 = SystemClock.uptimeMillis() - this.h;
            r7 = false;
            goto L8
        L15:
            if (r13 != ECode.JOIN_NUM_LIMIT.getValue()) goto L18;
            this.d.e(this.f, this.g.a);
            goto L60
        L18:
            if (r13 != ECode.NO_PERMIT.getValue()) goto L20;
        L59:
            this.d.n(this.f, this.g.a);
            goto L60
        L20:
            if (r13 == ERet.kRetErrPermissionDenied.getValue()) goto L59;
            if (r13 == ECode.ALREADY_CHANGED.getValue()) goto L58;
            ECode r6 = ECode.OTHER_REJECTED;
            if (r13 == r6.getValue()) goto L58;
            if (r13 != ECode.STILL_IN_CHANNEL.getValue()) goto L31;
            this.d.c(this.f, this.g.a);
            goto L60
        L31:
            if (r13 != ECode.CHANNEL_NOT_EXISTS.getValue()) goto L34;
            this.d.l(this.f, r13);
            goto L60
        L34:
            if (r13 != ECode.CHANNEL_BANNED.getValue()) goto L37;
            this.d.h(this.f, r13);
            goto L60
        L37:
            if (r13 != ECode.JOIN_BAN_FOREVER.getValue()) goto L40;
            this.d.j(this.f, r13);
            goto L60
        L40:
            if (r13 != ECode.NOT_IN_CHANNEL.getValue()) goto L43;
            this.d.f(this.f, r13);
            goto L60
        L43:
            if (r13 != r6.getValue()) goto L46;
            this.d.g(this.f, r13);
            goto L60
        L46:
            if (r13 != ECode.NO_ARROW.getValue()) goto L49;
            this.d.d(this.f, r13);
            goto L60
        L49:
            if (r13 != ECode.ALREADY_HAS_FAMILY.getValue()) goto L51;
            this.d.m(this.f, r13);
            goto L60
        L51:
            d1.l r8 = this.d;
            if (r8 == null) goto L60;
            String r9 = this.f;
            StringBuilder r10 = new StringBuilder();
            r10.append("code:");
            r10.append(r13);
            r10.append(" msg:");
            if (r15 != null) goto L57;
            r15 = "";
        L57:
            r10.append(r15);
            r8.a(r9, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, "", new Exception(r10.toString()));
        L58:
            this.d.b(this.f, this.g.a);
            goto L60
        }
    }

    class i extends com.yy.hiyo.proto.callback.d<SetRoleRes> {
        final /* synthetic */ d1.p d;
        final /* synthetic */ String f;
        final /* synthetic */ long g;
        final /* synthetic */ long h;
        final /* synthetic */ a i;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.role.a$i$a, reason: collision with other inner class name */
        class RunnableC1757a implements Runnable {
            final /* synthetic */ i a;

            RunnableC1757a(i r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                i r0 = this.a;
                d1.p r1 = r0.d;
                if (r1 == null) goto L5;
                r1.a(r0.f, 100, "", new Exception("Time out!"));
            L5:
                com.yy.base.logger.m.d("ChannelRequest_Role", "setRole error, cid:%s,code:%s", new Object[]{this.a.f, "Time out!"});
                com.yy.hiyo.channel.base.a.o("channel/setrole", SystemClock.uptimeMillis() - this.a.h, false, 99);
            }
        }

        class b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ i c;

            b(i r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.d("ChannelRequest_Role", "setRole netError cid:%s,code:%d, reason:%s!", new Object[]{this.c.f, Integer.valueOf(this.a), this.b});
                i r0 = this.c;
                d1.p r1 = r0.d;
                if (r1 == null) goto L9;
                String r2 = r0.f;
                StringBuilder r4 = new StringBuilder();
                String r5 = this.b;
                if (r5 != null) goto L8;
                r5 = "";
            L8:
                r4.append(r5);
                r4.append(" code:");
                r4.append(this.a);
                r1.a(r2, 100, "", new Exception(r4.toString()));
            L9:
                com.yy.hiyo.channel.base.a.o("channel/setrole", SystemClock.uptimeMillis() - this.c.h, false, this.a);
            }
        }

        i(a r1, d1.p r2, String r3, long r4, long r6) {
            this.i = r1;
            this.d = r2;
            this.f = r3;
            this.g = r4;
            this.h = r6;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        @UiThread
        @Deprecated
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((SetRoleRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new b(this, r3, r2));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new RunnableC1757a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        @UiThread
        public /* bridge */ /* synthetic */ void l(@NonNull SetRoleRes r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        @UiThread
        @Deprecated
        public void m(@Nullable SetRoleRes r2) {
            if (com.yy.base.g.f == true) goto L6;
            return;
        L6:
            throw new RuntimeException("ChannelRequest_Role error, use old result!");
        }

        @UiThread
        public void n(@NonNull SetRoleRes r17, long r18, String r20) {
            if (r.u(r18) == false) goto L10;
            String r1 = r17.set_id;
            d1.p r2 = this.d;
            if (r2 == null) goto L7;
            r2.d(this.f, this.g, p1.G(r1));
        L7:
            com.yy.base.logger.m.l("ChannelRequest_Role", "setRole success, cid:%s,uid:%s,setId:%s", new Object[]{this.f, String.valueOf(this.g), r1});
            long r3 = SystemClock.uptimeMillis() - this.h;
            boolean r4 = true;
        L8:
            com.yy.hiyo.channel.base.a.o("channel/setrole", r3, r4, r18);
            return;
        L10:
            if (this.d == null) goto L50;
            String r5 = "";
            if (r18 != ECode.ROLE_NUM_LIMIT.getValue()) goto L15;
            this.d.f();
        L45:
            Object[] r10 = new Object[4];
            r10[0] = this.f;
            r10[1] = String.valueOf(this.g);
            r10[2] = Long.valueOf(r18);
            if (r17.result.__isDefaultInstance() == true) goto L48;
            r5 = r17.result.errmsg;
        L48:
            r10[3] = r5;
            com.yy.base.logger.m.d("ChannelRequest_Role", "setRole error, cid:%s,uid:%s,code:%d,errortips:%s", r10);
            r3 = SystemClock.uptimeMillis() - this.h;
            r4 = false;
            goto L8
        L15:
            if (r18 != ECode.JOIN_NUM_LIMIT.getValue()) goto L18;
            this.d.i();
            goto L45
        L18:
            if (r18 != ECode.NO_PERMIT.getValue()) goto L20;
        L44:
            this.d.h(this.f);
            goto L45
        L20:
            if (r18 == ERet.kRetErrPermissionDenied.getValue()) goto L44;
            if (r18 != ECode.STILL_IN_CHANNEL.getValue()) goto L25;
        L43:
            this.d.g(this.f);
            goto L45
        L25:
            if (r18 == ECode.NOT_IN_CHANNEL.getValue()) goto L43;
            if (r18 != ECode.ALREADY_HAS_FAMILY.getValue()) goto L31;
            this.d.c(this.f);
            goto L45
        L31:
            if (r18 != ECode.FAMILY_JOIN_APPLY_NOT_CONDITION.getValue()) goto L33;
        L42:
            this.d.e(this.f);
            goto L45
        L33:
            if (r18 == ECode.FAMILY_SET_ROLE_NOT_CONDITION.getValue()) goto L42;
            d1.p r11 = this.d;
            if (r11 == null) goto L45;
            String r12 = this.f;
            StringBuilder r14 = new StringBuilder();
            r14.append("code:");
            r14.append(r18);
            r14.append(" msg:");
            if (r20 == null) goto L40;
            String r15 = r20;
        L41:
            r14.append(r15);
            r11.a(r12, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, "", new Exception(r14.toString()));
            goto L45
        L40:
            r15 = "";
            goto L41
        }
    }

    class j extends com.yy.hiyo.proto.callback.d<AcceptRoleRes> {
        final /* synthetic */ d1.a d;
        final /* synthetic */ String f;
        final /* synthetic */ String g;
        final /* synthetic */ long h;
        final /* synthetic */ a i;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.role.a$j$a, reason: collision with other inner class name */
        class RunnableC1758a implements Runnable {
            final /* synthetic */ j a;

            RunnableC1758a(j r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                j r0 = this.a;
                d1.a r1 = r0.d;
                if (r1 == null) goto L5;
                r1.a(r0.f, 100, "", new Exception("Time out!"));
            L5:
                j r3 = this.a;
                com.yy.base.logger.m.d("ChannelRequest_Role", "AcceptRole error, cid:%s,inviteId:%s,code:%s", new Object[]{r3.f, r3.g, "Time out!"});
                com.yy.hiyo.channel.base.a.o("channel/acceptrole", SystemClock.uptimeMillis() - this.a.h, false, 99);
            }
        }

        class b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ j c;

            b(j r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.d("ChannelRequest_Role", "AcceptRole netError cid:%s, code:%d, reason:%s!", new Object[]{this.c.f, Integer.valueOf(this.a), this.b});
                j r0 = this.c;
                d1.a r1 = r0.d;
                if (r1 == null) goto L9;
                String r2 = r0.f;
                StringBuilder r4 = new StringBuilder();
                String r5 = this.b;
                if (r5 != null) goto L8;
                r5 = "";
            L8:
                r4.append(r5);
                r4.append(" code:");
                r4.append(this.a);
                r1.a(r2, 100, "", new Exception(r4.toString()));
            L9:
                com.yy.hiyo.channel.base.a.o("channel/acceptrole", SystemClock.uptimeMillis() - this.c.h, false, this.a);
            }
        }

        j(a r1, d1.a r2, String r3, String r4, long r5) {
            this.i = r1;
            this.d = r2;
            this.f = r3;
            this.g = r4;
            this.h = r5;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        @UiThread
        @Deprecated
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((AcceptRoleRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new b(this, r3, r2));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new RunnableC1758a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        @UiThread
        public /* bridge */ /* synthetic */ void l(@NonNull AcceptRoleRes r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        @UiThread
        @Deprecated
        public void m(@Nullable AcceptRoleRes r2) {
            if (com.yy.base.g.f == true) goto L6;
            return;
        L6:
            throw new RuntimeException("ChannelRequest_Role error, use old result!");
        }

        @UiThread
        public void n(@NonNull AcceptRoleRes r11, long r12, String r14) {
            if (r.u(r12) == false) goto L10;
            ChannelUser r13 = com.yy.hiyo.channel.base.a.b(r11.member);
            d1.a r15 = this.d;
            if (r15 == null) goto L7;
            r15.m(this.f, r13);
        L7:
            com.yy.base.logger.m.l("ChannelRequest_Role", "AcceptRole success, cid:%s,inviteid:%s,User:%s", new Object[]{this.f, this.g, r13});
            long r5 = SystemClock.uptimeMillis() - this.h;
            boolean r7 = true;
        L8:
            com.yy.hiyo.channel.base.a.o("channel/acceptrole", r5, r7, r12);
            return;
        L10:
            if (this.d != null) goto L12;
            return;
        L12:
            if (r12 != ECode.ROLE_NUM_LIMIT.getValue()) goto L15;
            this.d.i(this.f, this.g);
        L49:
            com.yy.base.logger.m.d("ChannelRequest_Role", "AcceptRole error, cid:%s,inviteId:%s,code:%s", new Object[]{this.f, this.g, Long.valueOf(r12)});
            r5 = SystemClock.uptimeMillis() - this.h;
            r7 = false;
            goto L8
        L15:
            if (r12 != ECode.JOIN_NUM_LIMIT.getValue()) goto L18;
            this.d.e(this.f, this.g);
            goto L49
        L18:
            if (r12 != ECode.ALREADY_CHANGED.getValue()) goto L21;
            this.d.n(this.f, this.g);
            goto L49
        L21:
            if (r12 != ECode.STILL_IN_CHANNEL.getValue()) goto L24;
            this.d.c(this.f, this.g);
            goto L49
        L24:
            if (r12 != ECode.CHANNEL_NOT_EXISTS.getValue()) goto L27;
            this.d.l(this.f, r12);
            goto L49
        L27:
            if (r12 != ECode.CHANNEL_BANNED.getValue()) goto L30;
            this.d.h(this.f, r12);
            goto L49
        L30:
            if (r12 != ECode.JOIN_BAN_FOREVER.getValue()) goto L33;
            this.d.j(this.f, r12);
            goto L49
        L33:
            if (r12 != ECode.NOT_IN_CHANNEL.getValue()) goto L36;
            this.d.f(this.f, r12);
            goto L49
        L36:
            if (r12 != ECode.OTHER_REJECTED.getValue()) goto L39;
            this.d.g(this.f, r12);
            goto L49
        L39:
            if (r12 != ECode.JOIN_FAMILY_FROZE.getValue()) goto L42;
            this.d.b(this.f, r11.leave_family_froze.intValue());
            goto L49
        L42:
            if (r12 != ECode.NO_ARROW.getValue()) goto L44;
            this.d.d(this.f, r12);
            goto L49
        L44:
            d1.a r16 = this.d;
            String r0 = this.f;
            StringBuilder r8 = new StringBuilder();
            r8.append("code:");
            r8.append(r12);
            r8.append(" msg:");
            if (r14 != null) goto L48;
            r14 = "";
        L48:
            r8.append(r14);
            r16.a(r0, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, "", new Exception(r8.toString()));
            goto L49
        }
    }

    class k extends com.yy.hiyo.proto.callback.d<BatchSetRoleRes> {
        final /* synthetic */ Set d;
        final /* synthetic */ d1.q f;
        final /* synthetic */ String g;
        final /* synthetic */ long h;
        final /* synthetic */ a i;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.role.a$k$a, reason: collision with other inner class name */
        class RunnableC1759a implements Runnable {
            final /* synthetic */ k a;

            RunnableC1759a(k r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                k r0 = this.a;
                d1.q r1 = r0.f;
                if (r1 == null) goto L5;
                r1.a(r0.g, 100, "", new Exception("Time out!"));
            L5:
                com.yy.base.logger.m.d("ChannelRequest_Role", "setRole error, cid:%s,code:%s", new Object[]{this.a.g, "Time out!"});
                com.yy.hiyo.channel.base.a.o("channel/setroles", SystemClock.uptimeMillis() - this.a.h, false, 99);
            }
        }

        class b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ k c;

            b(k r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.d("ChannelRequest_Role", "setRole netError cid:%s,code:%d, reason:%s!", new Object[]{this.c.g, Integer.valueOf(this.a), this.b});
                k r0 = this.c;
                d1.q r1 = r0.f;
                if (r1 == null) goto L9;
                String r2 = r0.g;
                StringBuilder r4 = new StringBuilder();
                String r5 = this.b;
                if (r5 != null) goto L8;
                r5 = "";
            L8:
                r4.append(r5);
                r4.append(" code:");
                r4.append(this.a);
                r1.a(r2, 100, "", new Exception(r4.toString()));
            L9:
                com.yy.hiyo.channel.base.a.o("channel/setroles", SystemClock.uptimeMillis() - this.c.h, false, this.a);
            }
        }

        k(a r1, Set r2, d1.q r3, String r4, long r5) {
            this.i = r1;
            this.d = r2;
            this.f = r3;
            this.g = r4;
            this.h = r5;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        @UiThread
        @Deprecated
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((BatchSetRoleRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new b(this, r3, r2));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new RunnableC1759a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        @UiThread
        public /* bridge */ /* synthetic */ void l(@NonNull BatchSetRoleRes r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        @UiThread
        @Deprecated
        public void m(@Nullable BatchSetRoleRes r2) {
            if (com.yy.base.g.f == true) goto L6;
            return;
        L6:
            throw new RuntimeException("ChannelRequest_Role error, use old result!");
        }

        @UiThread
        public void n(@NonNull BatchSetRoleRes r17, long r18, String r20) {
            if (r.u(r18) == false) goto L31;
            List<SetRoleRes> r1 = r17.set_role_ress;
            if (r1 == null) goto L9;
            if (r1.size() != this.d.size()) goto L9;
        L10:
            HashMap<Long, d1.r> r2 = new HashMap(this.d.size());
            Iterator r3 = this.d.iterator();
            int r10 = 0;
        L12:
            if (r3.hasNext() == false) goto L24;
            Long r11 = (Long) r3.next();
            d1.r r12 = new d1.r();
            SetRoleRes r13 = r1.get(r10);
            if (r13 == null) goto L23;
            Result r14 = r13.result;
            if (r14 == null) goto L18;
            long r15 = r14.errcode.longValue();
        L19:
            boolean r8 = r.u(r15);
            r12.b = r8;
            if (r8 == false) goto L22;
            r12.c = p1.G(r13.set_id);
            goto L23
        L22:
            r12.d = r15;
            goto L23
        L18:
            r15 = -1;
        L23:
            r12.a = r11.longValue();
            r10 = r10 + 1;
            r2.put(r11, r12);
            goto L12
        L24:
            d1.q r4 = this.f;
            if (r4 == null) goto L27;
            r4.b(this.g, r2);
        L27:
            com.yy.base.logger.m.l("ChannelRequest_Role", "setRoles success, cid:%s,uids length:%d,", new Object[]{this.g, Integer.valueOf(this.d.size())});
            long r5 = SystemClock.uptimeMillis() - this.h;
            boolean r6 = true;
        L47:
            com.yy.hiyo.channel.base.a.o("channel/setroles", r5, r6, r18);
            return;
        L9:
            if (com.yy.base.g.f == false) goto L10;
            throw new RuntimeException("return data size not match request!");
        L31:
            if (r18 != ECode.ALREADY_HAS_FAMILY.getValue()) goto L36;
            d1.q r7 = this.f;
            if (r7 == null) goto L53;
            r7.c(this.g);
            return;
        L53:
            return;
        L36:
            if (r18 != ECode.FAMILY_JOIN_APPLY_NOT_CONDITION.getValue()) goto L41;
            d1.q r9 = this.f;
            if (r9 == null) goto L55;
            r9.e(this.g);
            return;
        L55:
            return;
        L41:
            if (this.f == null) goto L57;
            Object[] r16 = new Object[4];
            r16[0] = this.g;
            r16[1] = Integer.valueOf(this.d.size());
            r16[2] = Long.valueOf(r18);
            if (r17.result.__isDefaultInstance() == true) goto L45;
            String r19 = r17.result.errmsg;
        L46:
            r16[3] = r19;
            com.yy.base.logger.m.d("ChannelRequest_Role", "setRole error, cid:%s,uids length:%d,code:%d,errortips:%s", r16);
            this.f.a(this.g, (int) r18, r20, new Exception(r20));
            r5 = SystemClock.uptimeMillis() - this.h;
            r6 = false;
            goto L47
        L45:
            r19 = "";
            goto L46
        }
    }

    class l extends com.yy.hiyo.proto.callback.d<KickOffRes> {
        final /* synthetic */ com.yy.hiyo.channel.base.service.j.d d;
        final /* synthetic */ String f;
        final /* synthetic */ long g;
        final /* synthetic */ long h;
        final /* synthetic */ a i;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.role.a$l$a, reason: collision with other inner class name */
        class RunnableC1760a implements Runnable {
            final /* synthetic */ l a;

            RunnableC1760a(l r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.hiyo.channel.base.service.j.d r0 = this.a.d;
                if (r0 == null) goto L5;
                r0.a(100, "", new Exception("Time out!"));
            L5:
                com.yy.base.logger.m.d("ChannelRequest_Role", "kickoff error Timeout!", new Object[0]);
                com.yy.hiyo.channel.base.a.o("channel/kickoff", SystemClock.uptimeMillis() - this.a.h, false, 99);
            }
        }

        class b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ l c;

            b(l r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.d("ChannelRequest_Role", "kickoff netError code:%d, reason:%s!", new Object[]{Integer.valueOf(this.a), this.b});
                com.yy.hiyo.channel.base.service.j.d r0 = this.c.d;
                if (r0 == null) goto L9;
                StringBuilder r3 = new StringBuilder();
                String r4 = this.b;
                if (r4 != null) goto L8;
                r4 = "";
            L8:
                r3.append(r4);
                r3.append(" code:");
                r3.append(this.a);
                r0.a(100, "", new Exception(r3.toString()));
            L9:
                com.yy.hiyo.channel.base.a.o("channel/kickoff", SystemClock.uptimeMillis() - this.c.h, false, this.a);
            }
        }

        l(a r1, com.yy.hiyo.channel.base.service.j.d r2, String r3, long r4, long r6) {
            this.i = r1;
            this.d = r2;
            this.f = r3;
            this.g = r4;
            this.h = r6;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        @UiThread
        @Deprecated
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((KickOffRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new b(this, r3, r2));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new RunnableC1760a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        @UiThread
        public /* bridge */ /* synthetic */ void l(@NonNull KickOffRes r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        @UiThread
        @Deprecated
        public void m(@Nullable KickOffRes r2) {
            if (com.yy.base.g.f == true) goto L6;
            return;
        L6:
            throw new RuntimeException("ChannelRequest_Role error, use old result!");
        }

        @UiThread
        public void n(@NonNull KickOffRes r12, long r13, String r15) {
            if (r.u(r13) == false) goto L10;
            com.yy.hiyo.channel.base.service.j.d r5 = this.d;
            if (r5 == null) goto L7;
            r5.b(this.f, this.g, -1);
        L7:
            com.yy.base.logger.m.l("ChannelRequest_Role", "kickOff cid:%s, uid:%s success!", new Object[]{this.f, String.valueOf(this.g)});
            long r6 = SystemClock.uptimeMillis() - this.h;
            boolean r7 = true;
        L8:
            com.yy.hiyo.channel.base.a.o("channel/kickoff", r6, r7, r13);
            return;
        L10:
            if (r13 != 1820) goto L12;
            ToastUtils.m(com.yy.base.g.b, R.string.tips_high_pay_level_kickoff, 0);
            return;
        L12:
            com.yy.hiyo.channel.base.service.j.d r0 = this.d;
            if (r0 == null) goto L27;
            String r8 = "";
            if (r0 == null) goto L21;
            StringBuilder r9 = new StringBuilder();
            r9.append("code:");
            r9.append(r13);
            r9.append(" msg:");
            if (r15 != null) goto L20;
            r15 = "";
        L20:
            r9.append(r15);
            r0.a(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, "", new Exception(r9.toString()));
        L21:
            Object[] r16 = new Object[2];
            r16[0] = Long.valueOf(r13);
            if (r12.result.__isDefaultInstance() == true) goto L24;
            r8 = r12.result.errmsg;
        L24:
            r16[1] = r8;
            com.yy.base.logger.m.d("ChannelRequest_Role", "kickoff error code:%d,errortips:%s", r16);
            r6 = SystemClock.uptimeMillis() - this.h;
            r7 = false;
            goto L8
        }
    }

    class m implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ long b;
        final /* synthetic */ com.yy.hiyo.channel.base.a.InterfaceC1205a c;
        final /* synthetic */ a d;

        m(a r1, String r2, long r3, com.yy.hiyo.channel.base.a.InterfaceC1205a r5) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.q(this.d, this.a, this.b, this.c);
        }
    }

    class n extends com.yy.hiyo.proto.callback.d<GetMemberListV2Res> {
        final /* synthetic */ String d;
        final /* synthetic */ long f;
        final /* synthetic */ com.yy.hiyo.channel.base.a.InterfaceC1205a g;
        final /* synthetic */ a h;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.role.a$n$a, reason: collision with other inner class name */
        class RunnableC1761a implements Runnable {
            final /* synthetic */ n a;

            RunnableC1761a(n r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                n r0 = this.a;
                a.u(r0.h, r0.d, 100, "", new Exception("Time out!"));
                com.yy.base.logger.m.d("ChannelRequest_Role", "getAllMembers Timeout!", new Object[0]);
                a.r(this.a.h).d();
                com.yy.hiyo.channel.base.a.o("channel/getrole", SystemClock.uptimeMillis() - this.a.f, false, 99);
            }
        }

        class b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ n c;

            b(n r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.d("ChannelRequest_Role", "getAllMembers netError code:%d, reason:%s!", new Object[]{Integer.valueOf(this.a), this.b});
                n r0 = this.c;
                a r1 = r0.h;
                String r2 = r0.d;
                StringBuilder r3 = new StringBuilder();
                String r4 = this.b;
                if (r4 != null) goto L6;
                r4 = "";
            L6:
                r3.append(r4);
                r3.append(" code:");
                r3.append(this.a);
                a.u(r1, r2, 100, "", new Exception(r3.toString()));
                a.r(this.c.h).d();
                com.yy.hiyo.channel.base.a.o("channel/getrole", SystemClock.uptimeMillis() - this.c.f, false, this.a);
            }
        }

        n(a r1, String r2, long r3, com.yy.hiyo.channel.base.a.InterfaceC1205a r5) {
            this.h = r1;
            this.d = r2;
            this.f = r3;
            this.g = r5;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        @UiThread
        @Deprecated
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((GetMemberListV2Res) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new b(this, r3, r2));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new RunnableC1761a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        @UiThread
        public /* bridge */ /* synthetic */ void l(@NonNull GetMemberListV2Res r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        @UiThread
        @Deprecated
        public void m(@Nullable GetMemberListV2Res r2) {
            if (com.yy.base.g.f == true) goto L7;
            a.r(this.h).d();
            return;
        L7:
            throw new RuntimeException("ChannelRequest_Role error, use old result!");
        }

        @UiThread
        public void n(@NonNull GetMemberListV2Res r24, long r25, String r27) {
            if (r.u(r25) == false) goto L7;
            long r15 = r24.cid_info.ver.longValue();
            List<ChannelMember> r13 = r24.cid_info.members;
            MemberListInfo r2 = r24.pid_info;
            a.s(this.h, new w0(this.d, r15, r13, r24.cid_info.party_status), new w0(r2.cid, r2.ver.longValue(), r24.pid_info.members, r24.pid_info.party_status));
            com.yy.base.logger.m.l("ChannelRequest_Role", "getAllMembers success cid:%s, ver:%s", new Object[]{this.d, String.valueOf(r15)});
            long r3 = SystemClock.uptimeMillis() - this.f;
            boolean r4 = true;
        L5:
            com.yy.hiyo.channel.base.a.o("channel/getrole", r3, r4, r25);
        L22:
            a.r(this.h).d();
            return;
        L7:
            if (this.g == null) goto L22;
            String r9 = "";
            if (r25 != ECode.CHANNEL_NOT_EXISTS.getValue()) goto L12;
            a.t(this.h, this.d, 1011);
        L18:
            Object[] r5 = new Object[2];
            r5[0] = Long.valueOf(r25);
            if (r24.result.__isDefaultInstance() == true) goto L21;
            r9 = r24.result.errmsg;
        L21:
            r5[1] = r9;
            com.yy.base.logger.m.d("ChannelRequest_Role", "getAllMembers error code:%d,errortips:%s", r5);
            r3 = SystemClock.uptimeMillis() - this.f;
            r4 = false;
            goto L5
        L12:
            if (this.g == null) goto L18;
            a r6 = this.h;
            String r7 = this.d;
            StringBuilder r12 = new StringBuilder();
            r12.append("code:");
            r12.append(r25);
            r12.append(" msg:");
            if (r27 == null) goto L16;
            String r14 = r27;
        L17:
            r12.append(r14);
            a.u(r6, r7, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, "", new Exception(r12.toString()));
            goto L18
        L16:
            r14 = "";
            goto L17
        }
    }

    class o extends com.yy.hiyo.proto.callback.d<BannedRes> {
        final /* synthetic */ com.yy.hiyo.channel.base.a.g d;
        final /* synthetic */ String f;
        final /* synthetic */ long g;
        final /* synthetic */ long h;
        final /* synthetic */ a i;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.role.a$o$a, reason: collision with other inner class name */
        class RunnableC1762a implements Runnable {
            final /* synthetic */ o a;

            RunnableC1762a(o r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.hiyo.channel.base.a.g r0 = this.a.d;
                if (r0 == null) goto L5;
                r0.a(100, "", new Exception("Time out!"));
            L5:
                com.yy.base.logger.m.d("ChannelRequest_Role", "setBanned error Timeout!", new Object[0]);
                com.yy.hiyo.channel.base.a.o("channel/banned", SystemClock.uptimeMillis() - this.a.h, false, 99);
            }
        }

        class b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ int b;
            final /* synthetic */ o c;

            b(o r1, String r2, int r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.hiyo.channel.base.a.g r0 = this.c.d;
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
                com.yy.base.logger.m.d("ChannelRequest_Role", "setBanned netError code:%d, reason:%s!", new Object[]{Integer.valueOf(this.b), this.a});
                com.yy.hiyo.channel.base.a.o("channel/banned", SystemClock.uptimeMillis() - this.c.h, false, this.b);
            }
        }

        o(a r1, com.yy.hiyo.channel.base.a.g r2, String r3, long r4, long r6) {
            this.i = r1;
            this.d = r2;
            this.f = r3;
            this.g = r4;
            this.h = r6;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        @UiThread
        @Deprecated
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((BannedRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new b(this, r2, r3));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new RunnableC1762a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        @UiThread
        public /* bridge */ /* synthetic */ void l(@NonNull BannedRes r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        @UiThread
        @Deprecated
        public void m(@Nullable BannedRes r2) {
            if (com.yy.base.g.f == true) goto L6;
            return;
        L6:
            throw new RuntimeException("ChannelRequest_Role error, use old result!");
        }

        @UiThread
        public void n(@NonNull BannedRes r11, long r12, String r14) {
            if (r.u(r12) == false) goto L10;
            com.yy.hiyo.channel.base.a.g r13 = this.d;
            if (r13 == null) goto L7;
            r13.onSuccess();
        L7:
            com.yy.base.logger.m.l("ChannelRequest_Role", "setBanned success cid:%s, uid:%s", new Object[]{this.f, String.valueOf(this.g)});
            long r5 = SystemClock.uptimeMillis() - this.h;
            boolean r7 = true;
        L8:
            com.yy.hiyo.channel.base.a.o("channel/banned", r5, r7, r12);
            return;
        L10:
            if (r12 != 1820) goto L13;
            ToastUtils.m(com.yy.base.g.b, R.string.tips_high_pay_level_banned, 0);
            return;
        L13:
            if (this.d == null) goto L33;
            String r0 = "";
            if (r12 != 3) goto L17;
        L26:
            this.d.c();
        L27:
            Object[] r15 = new Object[2];
            r15[0] = Long.valueOf(r12);
            if (r11.result.__isDefaultInstance() == true) goto L30;
            r0 = r11.result.errmsg;
        L30:
            r15[1] = r0;
            com.yy.base.logger.m.d("ChannelRequest_Role", "setBanned error code:%d,errortips:%s", r15);
            r5 = SystemClock.uptimeMillis() - this.h;
            r7 = false;
            goto L8
        L17:
            if (r12 == ECode.NO_PERMIT.getValue()) goto L26;
            com.yy.hiyo.channel.base.a.g r6 = this.d;
            if (r6 == null) goto L27;
            StringBuilder r8 = new StringBuilder();
            r8.append("code:");
            r8.append(r12);
            r8.append(" msg:");
            if (r14 != null) goto L25;
            r14 = "";
        L25:
            r8.append(r14);
            r6.a(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, "", new Exception(r8.toString()));
            goto L27
        }
    }

    public a() {
        this.d = "";
    }

    private void B(String r8, long r9, com.yy.hiyo.channel.base.a.InterfaceC1205a r11) {
        if (this.b != null) goto L6;
        this.b = new com.yy.hiyo.channel.service.request.b();
    L6:
        if (this.b.c() == false) goto L9;
        this.b.a(r11);
        return;
    L9:
        this.b.e(r11);
        com.yy.base.logger.m.l("ChannelRequest_Role", "getAllMembers cid:%s, ver:%s", new Object[]{r8, String.valueOf(r9)});
        com.yy.hiyo.channel.base.service.j r0 = null;
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r1 == null) goto L12;
        r0 = r1.tm(r8);
    L12:
        long r3 = 0;
        if (r0 != null) goto L15;
    L23:
        String r2 = "";
    L24:
        GetMemberListV2Req.Builder r10 = new GetMemberListV2Req.Builder().cid(r8).cid_ver(Long.valueOf(r9)).selector(P()).ret_status(new RetStatus(Boolean.TRUE));
        if (TextUtils.isEmpty(r2) == true) goto L27;
        r10.pid(r2).pid_ver(Long.valueOf(r3));
    L27:
        r.o().N(r8, r10.build(), new n(this, r8, SystemClock.uptimeMillis(), r11));
        return;
    L15:
        if (r0.R2().yf().mode == 1) goto L23;
        if (r0.x() == null) goto L23;
        if (r0.x().a1() == null) goto L23;
        r2 = r0.x().a1().baseInfo.pid;
        com.yy.hiyo.channel.base.service.j r4 = r1.tm(r2);
        if (r4 == null) goto L24;
        r3 = r4.t3().N5();
        goto L24
    }

    public static void F(boolean r1, boolean r2, List<Long> r3, d1.n r4) {
        G(r1, r2, false, r3, r4);
    }

    public static void G(boolean r4, boolean r5, boolean r6, List<Long> r7, d1.n r8) {
        com.yy.base.logger.m.l("ChannelRequest_Role", "geetCurrentChannels uids:%s", new Object[]{String.valueOf(r7.size())});
        r.o().M(new GetCurrentChannelsReq.Builder().uids(r7).only_public(Boolean.valueOf(!r4)).only_member(Boolean.valueOf(r5)).ret_online(Boolean.valueOf(r6)).build(), new g(r7, r8, SystemClock.uptimeMillis()));
    }

    private void L(w0 r3, w0 r4) {
        List<com.yy.hiyo.channel.base.a.InterfaceC1205a> r0 = this.b.b();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() <= 0) goto L18;
        Iterator<com.yy.hiyo.channel.base.a.InterfaceC1205a> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L19;
        com.yy.hiyo.channel.base.a.InterfaceC1205a r2 = r1.next();
        if (r2 == null) goto L8;
        r2.b(r3, r4);
        goto L8
    L19:
        return;
    }

    private void M(String r3, int r4, String r5, Exception r6) {
        List<com.yy.hiyo.channel.base.a.InterfaceC1205a> r0 = this.b.b();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() <= 0) goto L12;
        Iterator<com.yy.hiyo.channel.base.a.InterfaceC1205a> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L13;
        r1.next().a(r3, r4, r5, r6);
        goto L8
    L13:
        return;
    }

    private void N(String r3, int r4) {
        List<com.yy.hiyo.channel.base.a.InterfaceC1205a> r0 = this.b.b();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.size() <= 0) goto L12;
        Iterator<com.yy.hiyo.channel.base.a.InterfaceC1205a> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L13;
        r1.next().c(r3, r4);
        goto L8
    L13:
        return;
    }

    private ChannelMember O(int r2) {
        ChannelMember.Builder r0 = new ChannelMember.Builder();
        r0.role(Integer.valueOf(r2));
        return r0.build();
    }

    private ChannelMember P() {
        ChannelUser r0 = new ChannelUser();
        r0.roleType = 1;
        r0.source = 1;
        r0.remark = "1";
        r0.inviter = 1;
        r0.uid = 1;
        r0.time = 1;
        r0.msgReceiveMode = 1;
        r0.title = 0;
        return com.yy.hiyo.channel.base.a.h(r0);
    }

    static /* synthetic */ void q(a r0, String r1, long r2, com.yy.hiyo.channel.base.a.InterfaceC1205a r4) {
        r0.B(r1, r2, r4);
    }

    static /* synthetic */ com.yy.hiyo.channel.service.request.b r(a r0) {
        return r0.b;
    }

    static /* synthetic */ void s(a r0, w0 r1, w0 r2) {
        r0.L(r1, r2);
    }

    static /* synthetic */ void t(a r0, String r1, int r2) {
        r0.N(r1, r2);
    }

    static /* synthetic */ void u(a r0, String r1, int r2, String r3, Exception r4) {
        r0.M(r1, r2, r3, r4);
    }

    static /* synthetic */ BannedStatus v(a r0, BannedStatus r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ String w(a r0, String r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ long x(a r0, long r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ long y(a r0, long r1) {
        r0.e = r1;
        return r1;
    }

    public void A(String r8, long r9, com.yy.hiyo.channel.base.a.InterfaceC1205a r11) {
        if (u.O() == false) goto L5;
        B(r8, r9, r11);
        return;
    L5:
        u.W(new m(this, r8, r9, r11));
    }

    public void C(String r15, long r16, com.yy.hiyo.channel.base.a.f r18) {
        monitor-enter(a.class);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (p1.k(r15, this.d) == true) goto L7;
    L15:
        monitor-exit(a.class);     // Catch: Throwable -> L18
        com.yy.base.logger.m.l("ChannelRequest_Role", "GetBannedStatus cid:%s,uid:%s", new Object[]{r15, String.valueOf(r16)});
        ArrayList r1 = new ArrayList();
        r1.add(Long.valueOf(r16));
        r.o().N(r15, new GetBannedStatusReq.Builder().cid(r15).uids(r1).build(), new f(this, r16, r18, r15, SystemClock.uptimeMillis()));
        return;
    L7:
        if (r16 != this.c) goto L15;
        if (this.f == null) goto L15;
        if ((SystemClock.elapsedRealtime() - this.e) >= 2000) goto L15;
        u.W(new e(this, r18, r15, r16, this.f));     // Catch: Throwable -> L18
        com.yy.base.logger.m.l("ChannelRequest_Role", "GetBannedStatus 命中缓存 cid:%s,uid:%s", new Object[]{r15, String.valueOf(r16)});     // Catch: Throwable -> L18
        monitor-exit(a.class);     // Catch: Throwable -> L18
    }

    public void D(String r11, r.d r12, com.yy.hiyo.channel.base.a.d r13) {
        com.yy.base.logger.m.l("ChannelRequest_Role", "getChannelOnlineUserList gid:%s,page:%s", new Object[]{r11, r12});
        r.o().N(r11, new GetPartyOnlinesReq.Builder().cid(r11).page(r.z(r12)).build(), new c(this, r13, r12, SystemClock.uptimeMillis(), r11));
    }

    public void E(String r11, r.d r12, com.yy.hiyo.channel.base.a.e r13) {
        com.yy.base.logger.m.l("ChannelRequest_Role", "getChannelOnlineUserWithStatusList gid:%s,page:%s", new Object[]{r11, r12});
        r.o().N(r11, new GetPartyOnlinesWithStatusReq.Builder().cid(r11).page(r.z(r12)).build(), new b(this, r13, r12, SystemClock.uptimeMillis(), r11));
    }

    public void H(String r10, r.d r11, boolean r12, com.yy.hiyo.channel.base.a.d r13) {
        com.yy.base.logger.m.l("ChannelRequest_Role", "getOnlineUserList gid:%s,page:%s", new Object[]{r10, r11});
        r.o().N(r10, new GetOnlinesReq.Builder().cid(r10).page(r.z(r11)).only_potential(Boolean.valueOf(r12)).build(), new d(this, r13, r11, SystemClock.uptimeMillis(), r10));
    }

    public void I(String r12, n0 r13, d1.l r14) {
        JoinApproveReq r0 = new JoinApproveReq.Builder().apply_id(r13.a).accept(Boolean.valueOf(r13.b)).reject_forever(Boolean.valueOf(r13.d)).reason(r13.c).member(O(r13.e)).build();
        com.yy.base.logger.m.l("ChannelRequest_Role", "joinApprove cid:%s, data:%s", new Object[]{r12, r13.toString()});
        r.o().N(r12, r0, new h(this, r14, r12, r13, SystemClock.uptimeMillis()));
    }

    public void J(String r8, long r9, com.yy.hiyo.channel.base.service.j.d r11, int r12) {
        K(r8, r9, true, r11, r12);
    }

    public void K(String r13, long r14, boolean r16, com.yy.hiyo.channel.base.service.j.d r17, int r18) {
        KickOffReq r9 = new KickOffReq.Builder().cid(r13).uid(Long.valueOf(r14)).type(Integer.valueOf(r18)).build();
        com.yy.base.logger.m.l("ChannelRequest_Role", "kickOff cid:%s, uid:%s, reason:%s, onlyThis:%d", new Object[]{r13, String.valueOf(r14), Integer.valueOf(r18), String.valueOf(r16)});
        r.o().N(r13, r9, new l(this, r17, r13, r14, SystemClock.uptimeMillis()));
    }

    public void Q(String r9, long r10, long r12, com.yy.hiyo.channel.base.a.g r14) {
        R(r9, r10, true, r12, r14);
    }

    public void R(String r9, long r10, boolean r12, long r13, com.yy.hiyo.channel.base.a.g r15) {
        boolean r1 = false;
        com.yy.base.logger.m.l("ChannelRequest_Role", "setBanned cid:%s, uid:%s", new Object[]{r9, String.valueOf(r10)});
        BannedReq.Builder r14 = new BannedReq.Builder().cid(r9).only_this(Boolean.valueOf(r12)).uid(Long.valueOf(r10)).time(Long.valueOf(r13));
        if (r13 <= 0) goto L5;
        r1 = true;
    L5:
        r.o().N(r9, r14.banned(Boolean.valueOf(r1)).build(), new o(this, r15, r9, r10, SystemClock.uptimeMillis()));
    }

    public void S(String r13, long r14, int r16, String r17, d1.p r18) {
        SetRoleReq r9 = new SetRoleReq.Builder().cid(r13).uid(Long.valueOf(r14)).role(Integer.valueOf(r16)).source(r17).build();
        com.yy.base.logger.m.l("ChannelRequest_Role", "setRole cid:%s, uid:%s, roleType:%d, source:%s", new Object[]{r13, String.valueOf(r14), Integer.valueOf(r16), r17});
        r.o().N(r13, r9, new i(this, r18, r13, r14, SystemClock.uptimeMillis()));
    }

    public void T(String r9, HashMap<Long, Integer> r10, String r11, d1.q r12) {
        Set<Long> r2 = r10.keySet();
        ArrayList r0 = new ArrayList(r2.size());
        Iterator<Long> r1 = r2.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        Long r3 = r1.next();
        r0.add(new SetRoleReq.Builder().cid(r9).uid(r3).role(r10.get(r3)).source(r11).build());
        goto L4
    L6:
        BatchSetRoleReq r7 = new BatchSetRoleReq.Builder().set_role_reqs(r0).build();
        if (com.yy.base.g.f == false) goto L9;
        com.yy.base.logger.m.l("ChannelRequest_Role", "setRoles cid:%s, source:%s, uidAndRoles:%s", new Object[]{r9, r11, r10.toString()});
    L10:
        r.o().N(r9, r7, new k(this, r2, r12, r9, SystemClock.uptimeMillis()));
        return;
    L9:
        com.yy.base.logger.m.l("ChannelRequest_Role", "setRoles cid:%s, source:%s, uidAndRoles size:%d", new Object[]{r9, r11, Integer.valueOf(r10.size())});
        goto L10
    }

    public void p(String r11, String r12, boolean r13, d1.a r14) {
        AcceptRoleReq r15 = new AcceptRoleReq.Builder().accept(Boolean.valueOf(r13)).set_id(r12).build();
        com.yy.base.logger.m.l("ChannelRequest_Role", "AcceptRole cid:%s, inviteId:%s", new Object[]{r11, r12});
        r.o().N(r11, r15, new j(this, r14, r11, r12, SystemClock.uptimeMillis()));
    }

    public void z(String r8, String r9, String r10, String r11, d1.k r12) {
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        JoinApplyReq.Builder r1 = new JoinApplyReq.Builder().cid(r8);
        String r2 = "";
        if (r0 == null) goto L5;
        String r3 = r0.nick;
    L6:
        JoinApplyReq.Builder r4 = r1.nick(r3);
        if (r0 == null) goto L9;
        r2 = r0.avatar;
    L9:
        JoinApplyReq r13 = r4.avatar(r2).source(r9).invite_id(r10).reason(r11).build();
        com.yy.base.logger.m.l("ChannelRequest_Role", "applyJoin cid:%s, source:%s", new Object[]{r8, r9});
        r.o().N(r8, r13, new C1748a(this, r12, r8, SystemClock.uptimeMillis()));
        return;
    L5:
        r3 = "";
        goto L6
    }
}
