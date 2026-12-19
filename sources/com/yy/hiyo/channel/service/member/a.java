package com.yy.hiyo.channel.service.member;

import biz.CInfo;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.k1;
import com.yy.hiyo.channel.base.service.n;
import com.yy.hiyo.channel.base.service.o;
import com.yy.hiyo.channel.base.service.p;
import com.yy.hiyo.channel.base.service.q;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.ModifyReq;
import net.ihago.channel.srv.mgr.ModifyRes;
import net.ihago.channel.srv.mgr.SetRemarkReq;
import net.ihago.channel.srv.mgr.SetRemarkRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a extends com.yy.hiyo.channel.service.a implements o {

    @NotNull
    private static final C1707a i = null;

    @NotNull
    private final List<q> d;

    @NotNull
    private Map<String, ChannelUser> f;

    @NotNull
    private Map<String, Boolean> g;

    @NotNull
    private Map<String, Boolean> h;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.member.a$a, reason: collision with other inner class name */
    private static final class C1707a {
        private C1707a() {
        }

        public /* synthetic */ C1707a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements d1.g {
        final /* synthetic */ long a;
        final /* synthetic */ n b;

        b(long r1, n r3) {
            this.a = r1;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.g
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.g
        public void b(@Nullable String r3, @Nullable HashMap<Long, ChannelUser> r4) {
            if (r4 == null) goto L4;
            ChannelUser r5 = r4.get(Long.valueOf(this.a));
        L6:
            if (r5 == null) goto L8;
            m.l("ChannelMemberService", "fetchChannelMemberInfoByUid success member1:%s", new Object[]{r5});
            this.b.a(r5);
            return;
        L8:
            m.l("ChannelMemberService", "fetchChannelMemberInfoByUid fail, no data", new Object[0]);
            this.b.b(-1, "");
            return;
        L4:
            r5 = null;
            goto L6
        }
    }

    public static final class c implements n {
        final /* synthetic */ String a;
        final /* synthetic */ a b;

        c(String r1, a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.n
        public void a(@NotNull ChannelUser r4) {
            Intrinsics.checkNotNullParameter(r4, "user");
            m.l("ChannelMemberService", "fetchSelfChannelMemberInfo, cid:%s", new Object[]{this.a});
            a.Th(this.b).put(this.a, r4);
        }

        @Override // com.yy.hiyo.channel.base.service.n
        public void b(long r2, @Nullable String r4) {
            m.l("ChannelMemberService", "fetchSelfChannelMemberInfo fail, code:%s, msg:%s", new Object[]{Long.valueOf(r2), r4});
        }
    }

    public static final class d extends com.yy.hiyo.proto.callback.d<ModifyRes> {
        final /* synthetic */ com.yy.hiyo.channel.base.service.b d;
        final /* synthetic */ String f;
        final /* synthetic */ boolean g;

        d(com.yy.hiyo.channel.base.service.b r1, String r2, boolean r3) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r5, @Nullable String r6, int r7) {
            m.l("ChannelMemberService", "setAutoInviteMicSwitch fail code:%s, reason:%s, cid:%s, switch:%s", new Object[]{Integer.valueOf(r7), r6, this.f, Boolean.valueOf(this.g)});
            this.d.b(r7, r6);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            m.l("ChannelMemberService", "setAutoInviteMicSwitch fail timeout, cid:%s, switch:%s", new Object[]{this.f, Boolean.valueOf(this.g)});
            this.d.b(-1, "timeout");
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(ModifyRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull ModifyRes r6, long r7, @Nullable String r9) {
            Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
            super.l(r6, r7, r9);
            if (r.u(r7) == false) goto L5;
            com.yy.hiyo.channel.base.service.b r8 = this.d;
            String r10 = this.f;
            Boolean r11 = r6.cinfo.not_auto_invite_micro;
            Intrinsics.checkNotNullExpressionValue(r11, "message.cinfo.not_auto_invite_micro");
            r8.c(r10, r11.booleanValue());
            m.l("ChannelMemberService", "setAutoInviteMicSwitch success, cid:%s, switch:%s", new Object[]{this.f, Boolean.valueOf(this.g)});
            return;
        L5:
            m.l("ChannelMemberService", "setAutoInviteMicSwitch fail, code:%s, reason:%s, cid:%s, switch:%s", new Object[]{Long.valueOf(r7), r9, this.f, Boolean.valueOf(this.g)});
            this.d.b(r7, r9);
        }
    }

    public static final class e extends com.yy.hiyo.proto.callback.d<SetRemarkRes> {
        final /* synthetic */ a d;
        final /* synthetic */ String f;
        final /* synthetic */ String g;
        final /* synthetic */ k1 h;

        e(a r1, String r2, String r3, k1 r4) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
            this.h = r4;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @NotNull String r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "reason");
            this.h.b(r5, r4);
            m.l("ChannelMemberService", "setChannelNick fail, code:%s, msg:%s", new Object[]{Integer.valueOf(r5), r4});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            this.h.b(-1, "timeout");
            m.l("ChannelMemberService", "setChannelNick fail timeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(SetRemarkRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull SetRemarkRes r5, long r6, @NotNull String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.MessageBody.MSG);
            super.l(r5, r6, r8);
            if (r.u(r6) == false) goto L8;
            ChannelUser r7 = (ChannelUser) a.Th(this.d).get(this.f);
            if (r7 == null) goto L7;
            r7.remark = this.g;
            a.Th(this.d).put(this.f, r7);
        L7:
            this.h.onSuccess(this.f, this.g);
            m.l("ChannelMemberService", "setChannelNick, success", new Object[0]);
            return;
        L8:
            k1 r0 = this.h;
            String r9 = r5.result.errmsg;
            Intrinsics.checkNotNullExpressionValue(r9, "message.result.errmsg");
            r0.b(r6, r9);
            m.l("ChannelMemberService", "setChannelNick fail, code:%s, msg:%s", new Object[]{Long.valueOf(r6), r8});
        }
    }

    public static final class f extends com.yy.hiyo.proto.callback.d<ModifyRes> {

        @NotNull
        private String d;
        private boolean f;
        final /* synthetic */ String g;
        final /* synthetic */ boolean h;
        final /* synthetic */ a i;
        final /* synthetic */ p j;

        f(String r1, boolean r2, a r3, p r4) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            this.j = r4;
            this.d = r1;
            this.f = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r5, @Nullable String r6, int r7) {
            m.l("ChannelMemberService", "setChannelNickSwitch fail code:%s, reason:%s, cid:%s, switch:%s", new Object[]{Integer.valueOf(r7), r6, this.g, Boolean.valueOf(this.h)});
            this.j.b(r7, r6);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            m.l("ChannelMemberService", "setChannelNickSwitch fail timeout, cid:%s, switch:%s", new Object[]{this.g, Boolean.valueOf(this.h)});
            this.j.b(-1, "timeout");
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(ModifyRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull ModifyRes r6, long r7, @Nullable String r9) {
            Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
            super.l(r6, r7, r9);
            if (r.u(r7) == false) goto L5;
            a.Nh(this.i).put(this.d, Boolean.valueOf(this.f));
            this.j.c(this.d, this.f);
            m.l("ChannelMemberService", "setChannelNickSwitch success, cid:%s, switch:%s", new Object[]{this.g, Boolean.valueOf(this.h)});
            return;
        L5:
            m.l("ChannelMemberService", "setChannelNickSwitch fail, code:%s, reason:%s, cid:%s, switch:%s", new Object[]{Long.valueOf(r7), r9, this.g, Boolean.valueOf(this.h)});
            this.j.b(r7, r9);
        }
    }

    static {
        i = new C1707a(null);
    }

    public a(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
        this.d = new ArrayList();
        this.f = new LinkedHashMap();
        this.g = new LinkedHashMap();
        this.h = new LinkedHashMap();
    }

    public static final /* synthetic */ Map Nh(a r0) {
        return r0.g;
    }

    public static final /* synthetic */ Map Th(a r0) {
        return r0.f;
    }

    @Override // com.yy.hiyo.channel.base.service.o
    public void B2(@NotNull String r4, @NotNull String r5, @NotNull k1 r6) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r5, "nick");
        Intrinsics.checkNotNullParameter(r6, "callback");
        m.l("ChannelMemberService", "setChannelNick, cid:%s, nick:%s", new Object[]{r4, r5});
        r.o().M(new SetRemarkReq.Builder().cid(r4).remark(r5).build(), new e(this, r4, r5, r6));
    }

    @Override // com.yy.hiyo.channel.base.service.o
    @Nullable
    public ChannelUser D4(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        ChannelUser r0 = this.f.get(r4);
        m.l("ChannelMemberService", "getMyChannelMemberInfo，cid:%s, channelUser:%s", new Object[]{r4, r0});
        return r0;
    }

    @Override // com.yy.hiyo.channel.base.service.o
    public void Da(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        m.l("ChannelMemberService", "fetchSelfChannelMemberInfo, cid:%s", new Object[]{r4});
        z5(r4, com.yy.appbase.account.b.n(), new c(r4, this));
    }

    @Override // com.yy.hiyo.channel.base.service.o
    @Nullable
    public Boolean I3(@Nullable String r5) {
        if (r5 != null) goto L6;
        m.l("ChannelMemberService", "getTitleSwitchStatus channelId null, return true", new Object[0]);
        return Boolean.TRUE;
    L6:
        Boolean r2 = this.h.get(r5);
        m.l("ChannelMemberService", "getTitleSwitchStatus channelId:%s, switch:%s", new Object[]{r5, r2});
        return r2;
    }

    @Override // com.yy.hiyo.channel.base.service.o
    public void J7(@NotNull String r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CHANNEL_ID);
        m.l("ChannelMemberService", "onSwitchChange cid:%s, switch:%s", new Object[]{r5, Boolean.valueOf(r6)});
        Iterator<T> r0 = this.d.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        q r1 = (q) r0.next();
        this.g.put(r5, Boolean.valueOf(r6));
        r1.a(r5, r6);
        goto L4
    }

    @Override // com.yy.hiyo.channel.base.service.o
    public void L6(@NotNull String r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        m.l("ChannelMemberService", "setTitleSwitchChange cid:%s, switch:%s", new Object[]{r4, Boolean.valueOf(r5)});
        this.h.put(r4, Boolean.valueOf(r5));
    }

    @Override // com.yy.hiyo.channel.base.service.o
    public void P1(@NotNull q r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.d.remove(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.o
    public void Q3(@NotNull String r5, boolean r6, @NotNull p r7) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r7, "callback");
        m.l("ChannelMemberService", "setChannelNickSwitch, cid:%s, switch:%s", new Object[]{r5, Boolean.valueOf(r6)});
        CInfo.Builder r0 = new CInfo.Builder();
        r0.cid = r5;
        r0.hidden_channel_nick = !r6;
        CInfo.Builder r1 = new CInfo.Builder();
        r1.hidden_channel_nick = true;
        r.o().M(new ModifyReq.Builder().cinfo(r0.build()).set_fields(r1.build()).build(), new f(r5, r6, this, r7));
    }

    @Override // com.yy.hiyo.channel.base.service.o
    public void i1(@NotNull q r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.d.add(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.o
    public void nf(@NotNull String r5, boolean r6, @NotNull com.yy.hiyo.channel.base.service.b r7) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r7, "callback");
        m.l("ChannelMemberService", "setAutoInviteMicSwitch, cid:%s, switch:%s", new Object[]{r5, Boolean.valueOf(r6)});
        CInfo.Builder r0 = new CInfo.Builder();
        r0.cid = r5;
        r0.not_auto_invite_micro = !r6;
        CInfo.Builder r1 = new CInfo.Builder();
        r1.not_auto_invite_micro = true;
        r.o().M(new ModifyReq.Builder().cinfo(r0.build()).set_fields(r1.build()).build(), new d(r7, r5, r6));
    }

    @Override // com.yy.hiyo.channel.base.service.o
    @Nullable
    public Boolean o6(@Nullable String r5) {
        if (r5 != null) goto L6;
        m.l("ChannelMemberService", "getSwitchStatus channelId null, return true", new Object[0]);
        return Boolean.TRUE;
    L6:
        Boolean r2 = this.g.get(r5);
        m.l("ChannelMemberService", "getSwitchStatus channelId:%s, switch:%s", new Object[]{r5, r2});
        return r2;
    }

    @Override // com.yy.hiyo.channel.base.service.o
    public void of(@NotNull String r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        m.l("ChannelMemberService", "setSwitchStatus channelId:%s, switch:%s", new Object[]{r4, Boolean.valueOf(r5)});
        this.g.put(r4, Boolean.valueOf(r5));
    }

    @Override // com.yy.hiyo.channel.base.service.o
    public void z5(@NotNull String r3, long r4, @NotNull n r6) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r6, "callback");
        if (p1.k(this.a.e(), r3) == false) goto L5;
        j r5 = this.a;
    L6:
        ArrayList r0 = new ArrayList();
        r0.add(Long.valueOf(r4));
        if (r5 == null) goto L12;
        d1 r7 = r5.t3();
        if (r7 == null) goto L13;
        r7.f9(r0, new b(r4, r6));
        return;
    L13:
        return;
    L12:
        return;
    L5:
        r5 = ((l) ServiceManagerProxy.getService(l.class)).tm(r3);
        goto L6
    }
}
