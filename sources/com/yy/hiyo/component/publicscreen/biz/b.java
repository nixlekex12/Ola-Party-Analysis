package com.yy.hiyo.component.publicscreen.biz;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.callback.a0;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.cbase.publicscreen.msg.EnterRoomMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.transform.k0;
import com.yy.hiyo.mvp.base.j;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    @NotNull
    private static final a f = null;

    @Nullable
    private e a;

    @Nullable
    private com.yy.hiyo.mvp.base.b<q> b;

    @Nullable
    private EnterRoomMsg c;

    @Nullable
    private EnterRoomMsg d;

    @NotNull
    private final j.a<q> e;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.component.publicscreen.biz.b$b, reason: collision with other inner class name */
    public static final class C1784b implements a0 {
        final /* synthetic */ long a;
        final /* synthetic */ long b;
        final /* synthetic */ b c;

        C1784b(long r1, long r3, b r5) {
            this.a = r1;
            this.b = r3;
            this.c = r5;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r2, @NotNull String r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            Intrinsics.checkNotNullParameter(r4, "response");
            m.d("EnterRoomMsgController", "on fail!!! msg:" + r3 + ", reason:" + r4, new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r9, @NotNull List<? extends UserInfoKS> r10) {
            Intrinsics.checkNotNullParameter(r10, "userInfoKSList");
            if (r.f(r10) == false) goto L5;
            return;
        L5:
            if (r10.size() < 2) goto L41;
            Iterator<? extends UserInfoKS> r11 = r10.iterator();
            String r12 = null;
            UserInfoKS r0 = null;
            UserInfoKS r1 = null;
        L8:
            if (r11.hasNext() == false) goto L16;
            UserInfoKS r2 = r11.next();
            long r3 = r2.uid;
            if (r3 == this.a) goto L11;
            if (r3 != this.b) goto L8;
            r1 = r2;
            goto L8
        L11:
            r0 = r2;
            goto L8
        L16:
            if (r0 == null) goto L30;
            if (r1 == null) goto L30;
            String r4 = x0.l(R.string.tips_miniradio_user_enter_room, new Object[]{r1.nick});
            e r5 = b.b(this.c);
            if (r5 == null) goto L24;
            com.yy.hiyo.channel.base.service.j r6 = r5.getChannel();
            if (r6 == null) goto L24;
            r12 = r6.e();
        L24:
            PureTextMsg r13 = com.yy.hiyo.component.publicscreen.j.F(r12, r4, 1, 0);
            List<MsgSection> r7 = r13.getSections();
            com.yy.hiyo.component.publicscreen.msg.d.a r8 = com.yy.hiyo.component.publicscreen.msg.d.a;
            String r14 = r0.nick;
            if (r14 != null) goto L27;
            r14 = "";
        L27:
            r7.add(0, r8.b(r14, this.a));
            r13.setMsgState(1);
            k0.i(r13);
            e r15 = b.b(this.c);
            if (r15 == null) goto L42;
            Intrinsics.checkNotNullExpressionValue(r13, RemoteMessageConst.MessageBody.MSG);
            r15.a(r13);
            return;
        L42:
            return;
        L30:
            com.yy.base.featurelog.d.b("FTVoiceRoomChat", "showMiniRadioMsg userinfo=null", new Object[0]);
            return;
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    static {
        f = new a(null);
    }

    public b() {
        this.e = new com.yy.hiyo.component.publicscreen.biz.a(this);
    }

    public static /* synthetic */ void a(b r0, q r1) {
        h(r0, r1);
    }

    public static final /* synthetic */ e b(b r0) {
        return r0.a;
    }

    private final void c(BaseImMsg r7) {
        if ((r7 instanceof EnterRoomMsg) == true) goto L5;
        return;
    L5:
        EnterRoomMsg r8 = (EnterRoomMsg) r7;
        boolean r1 = true;
        boolean r4 = false;
        if (r8.isNobleEntry() == false) goto L35;
        if (this.d == null) goto L33;
        e r0 = this.a;
        if (r0 == null) goto L33;
        com.yy.hiyo.channel.base.service.j r5 = r0.getChannel();
        if (r5 == null) goto L18;
        y r6 = r5.x();
        if (r6 == null) goto L18;
        ChannelDetailInfo r9 = r6.a1();
        if (r9 == null) goto L18;
        ChannelInfo r10 = r9.baseInfo;
    L18:
        com.yy.hiyo.channel.base.service.j r2 = r0.getChannel();
        if (r2 == null) goto L31;
        com.yy.hiyo.channel.base.service.plugin.a r3 = r2.R2();
        if (r3 == null) goto L31;
        ChannelPluginData r11 = r3.yf();
        if (r11 == null) goto L31;
        Intrinsics.checkNotNullExpressionValue(r11, "curPluginData");
        if (r11.mode == 14) goto L27;
    L29:
        r1 = false;
    L30:
        r4 = r1;
        goto L31
    L27:
        if (r11.isVideoMode() == false) goto L29;
    L31:
        if (r4 == false) goto L33;
        com.yy.appbase.account.b.n();
    L33:
        this.d = r8;
        return;
    L35:
        if (this.c == null) goto L60;
        e r12 = this.a;
        if (r12 == null) goto L60;
        com.yy.hiyo.channel.base.service.j r13 = r12.getChannel();
        if (r13 == null) goto L45;
        y r14 = r13.x();
        if (r14 == null) goto L45;
        ChannelDetailInfo r15 = r14.a1();
        if (r15 == null) goto L45;
        ChannelInfo r16 = r15.baseInfo;
    L45:
        com.yy.hiyo.channel.base.service.j r17 = r12.getChannel();
        if (r17 == null) goto L58;
        com.yy.hiyo.channel.base.service.plugin.a r18 = r17.R2();
        if (r18 == null) goto L58;
        ChannelPluginData r19 = r18.yf();
        if (r19 == null) goto L58;
        Intrinsics.checkNotNullExpressionValue(r19, "curPluginData");
        if (r19.mode == 14) goto L54;
    L56:
        r1 = false;
    L57:
        r4 = r1;
        goto L58
    L54:
        if (r19.isVideoMode() == false) goto L56;
    L58:
        if (r4 == false) goto L60;
        com.yy.appbase.account.b.n();
    L60:
        this.c = r8;
    }

    private final void d() {
        e r0 = this.a;
        if (r0 == null) goto L7;
        com.yy.hiyo.channel.base.service.j r1 = r0.getChannel();
        if (r1 == null) goto L7;
        EnterParam r2 = r1.v();
    L8:
        boolean r3 = false;
        if (r2 != null) goto L11;
    L13:
        if (r3 == false) goto L18;
        long r4 = r2.matchedUid;
        if (r4 <= 0) goto L19;
        g(r4, com.yy.appbase.account.b.n());
        return;
    L19:
        return;
    L18:
        return;
    L11:
        if (r2.entry != 20) goto L13;
        r3 = true;
    L7:
        r2 = null;
        goto L8
    }

    private final void f(NotifyDataDefine.JoinNotify r18) {
        if (r18 == null) goto L28;
        long r5 = 0;
        if (r18.user <= 0) goto L28;
        if (com.yy.appbase.account.b.n() == r18.user) goto L30;
        m.l("FTVoiceRoomChat", "append enterRoomMsg uid=" + r18.user, new Object[0]);
        e r1 = this.a;
        if (r1 == null) goto L20;
        com.yy.hiyo.channel.base.service.j r2 = r1.getChannel();
        if (r2 == null) goto L20;
        y r3 = r2.x();
        if (r3 == null) goto L20;
        ChannelDetailInfo r4 = r3.a1();
        if (r4 == null) goto L20;
        ChannelInfo r6 = r4.baseInfo;
        if (r6 == null) goto L20;
        r5 = r6.ownerUid;
    L20:
        e r12 = this.a;
        if (r12 == null) goto L31;
        String r7 = r18.nick;
        long r8 = r18.user;
        String r9 = r18.icon;
        boolean r10 = r18.isBBSEnter;
        int r11 = r18.source;
        boolean r13 = r18.isNobleEnter;
        String r14 = r18.nobleIcon;
        if (com.yy.appbase.account.b.n() != r5) goto L25;
        boolean r15 = true;
    L26:
        EnterRoomMsg r16 = com.yy.hiyo.component.publicscreen.j.h(r7, r8, r9, r10, r11, r13, r14, r15, r18.userType, r18);
        Intrinsics.checkNotNullExpressionValue(r16, "generateEnterRoomMsg(joi…ify.userType, joinNotify)");
        r12.a(r16);
        return;
    L25:
        r15 = false;
        goto L26
    L31:
        return;
    L30:
        return;
    L28:
        com.yy.base.featurelog.d.b("FTVoiceRoomChat", "handleEnterRoom notify null", new Object[0]);
    }

    private final void g(long r10, long r12) {
        m.l("EnterRoomMsgController", "handleRadioStation notify uid:" + r10 + " , receiveMatchUid:" + r12, new Object[0]);
        if (r10 > 0) goto L5;
        return;
    L5:
        if (r12 <= 0) goto L10;
        List r0 = Arrays.asList(new Long[]{Long.valueOf(r10), Long.valueOf(r12)});
        com.yy.appbase.kvomodule.d r1 = com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class);
        Intrinsics.e(r1);
        ((com.yy.appbase.kvomodule.module.c) r1).z(e0.c(r0), new C1784b(r10, r12, this));
        return;
    }

    private static final void h(b r4, q r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        int r0 = r5.b;
        if (r0 != q.b.e) goto L6;
        r4.f(r5.c.a);
        return;
    L6:
        if (r0 != q.b.z) goto L10;
        r4.g(com.yy.appbase.account.b.n(), r5.c.w.a);
        return;
    }

    public final void e() {
        com.yy.hiyo.mvp.base.b<q> r0 = this.b;
        if (r0 == null) goto L5;
        r0.b(this.e);
    L5:
        this.a = null;
    }

    public final void i(@NotNull BaseImMsg r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        c(r2);
    }

    public final void j(@NotNull e r2, @NotNull com.yy.hiyo.mvp.base.b<q> r3) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        Intrinsics.checkNotNullParameter(r3, "notfify");
        this.a = r2;
        this.b = r3;
        if (r3 == null) goto L5;
        r3.a(this.e);
    L5:
        d();
    }
}
