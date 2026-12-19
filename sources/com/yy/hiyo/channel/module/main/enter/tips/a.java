package com.yy.hiyo.channel.module.main.enter.tips;

import android.content.Context;
import android.text.TextUtils;
import com.live.party.R;
import com.yy.appbase.account.b;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.kvomodule.e;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.base.env.l;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.base.callback.g;
import com.yy.hiyo.channel.base.callback.h;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.module.main.m;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final Context a;

    @NotNull
    private final m b;

    @NotNull
    private final String c;

    @Nullable
    private h d;
    private int e;
    private int f;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.main.enter.tips.a$a, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C1415a implements h {
        final /* synthetic */ a a;

        C1415a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.callback.h
        public /* synthetic */ void B(String r1, String r2, BaseImMsg r3) {
            g.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.callback.h
        public void b(@Nullable String r10, @Nullable q r11) {
            if (TextUtils.isEmpty(r10) == true) goto L102;
            String r1 = null;
            if (Intrinsics.c(r10, a.a(this.a).ZO()) == true) goto L12;
            l.c r0 = l.o();
            if (r0 == null) goto L9;
            String r2 = r0.u();
        L11:
            if (Intrinsics.c(r10, r2) == true) goto L12;
            return;
        L9:
            r2 = null;
        L12:
            if (r11 == null) goto L14;
            Integer r3 = Integer.valueOf(r11.b);
        L15:
            int r4 = q.b.N;
            boolean r5 = false;
            if (r3 != null) goto L19;
        L63:
            int r6 = q.b.I;
            if (r3 != null) goto L67;
        L94:
            int r12 = q.b.n0;
            if (r3 != null) goto L98;
            return;
        L98:
            if (r3.intValue() != r12) goto L112;
            Context r13 = a.b(this.a);
            int r14 = R.string.tip_completed_close_room;
        L100:
            ToastUtils.l(r13, r14);
            return;
        L112:
            return;
        L67:
            if (r3.intValue() != r6) goto L94;
            NotifyDataDefine.UserRoleChange r15 = r11.c.L;
            if (r15 == null) goto L106;
            a r7 = this.a;
            if (r15.uid != b.n()) goto L107;
            com.yy.base.logger.m.l(a.e(r7), "newrole: " + r15.roleType + " oldRoleType: " + r15.oldRoleType, new Object[0]);
            if (a.d(r7) == r15.roleType) goto L75;
        L77:
            a.g(r7, r15.roleType);
            a.f(r7, r15.oldRoleType);
            int r8 = r15.roleType;
            if (r8 > 1) goto L88;
            if (Intrinsics.c(r15.type, "2") == true) goto L82;
            return;
        L82:
            if (r15.channelType != 1) goto L91;
            ToastUtils.l(a.b(r7), R.string.tips_channel_has_been_remove_role);
            v r16 = v.r();
            if (r16 == null) goto L86;
            r16.d(com.yy.appbase.a.d.g, 1, -1, r10);
        L86:
            ((ImModule) e.i(ImModule.class)).w(r10);
            return;
        L91:
            ToastUtils.l(a.b(r7), R.string.tips_channel_remove_master_role);
            return;
        L88:
            if (r8 == 5) goto L90;
        L92:
            if (r8 != 10) goto L111;
            r13 = a.b(r7);
            r14 = R.string.tips_channel_has_been_set_master;
            goto L100
        L111:
            return;
        L90:
            if (r15.oldRoleType != 10) goto L92;
        L75:
            if (a.c(r7) != r15.oldRoleType) goto L77;
            return;
        L107:
            return;
        L106:
            return;
        L19:
            if (r3.intValue() != r4) goto L63;
            c0 r9 = ServiceManagerProxy.d();
            if (r9 == null) goto L25;
            com.yy.hiyo.channel.base.l r17 = (com.yy.hiyo.channel.base.l) r9.U(com.yy.hiyo.channel.base.l.class);
            if (r17 == null) goto L25;
            j r18 = r17.tm(r10);
        L26:
            UserInfoKS r19 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(b.n());
            if (r19 == null) goto L29;
            String r20 = r19.nick;
        L31:
            if (Intrinsics.c(r20, r11.c.Q.fromNick) == false) goto L44;
            if (r18 == null) goto L42;
            y r110 = r18.x();
            if (r110 == null) goto L42;
            ChannelDetailInfo r111 = r110.a1();
            if (r111 == null) goto L42;
            ChannelInfo r112 = r111.baseInfo;
            if (r112 == null) goto L42;
            if (r112.isFamily() != true) goto L42;
            boolean r113 = true;
        L43:
            if (r113 == true) goto L44;
        L60:
            v r114 = v.r();
            if (r114 == null) goto L104;
            r114.d(com.yy.appbase.a.d.g, 1, -1, r10);
            return;
        L104:
            return;
        L42:
            r113 = false;
        L44:
            if (r18 == null) goto L48;
            com.yy.hiyo.channel.base.service.plugin.a r115 = r18.R2();
            if (r115 == null) goto L48;
            ChannelPluginData r116 = r115.yf();
        L49:
            if (r116 != null) goto L51;
        L53:
            if (r5 == false) goto L59;
            l.c r117 = l.o();
            if (r117 == null) goto L58;
            r1 = r117.u();
        L58:
            if (TextUtils.isEmpty(r1) == true) goto L60;
        L59:
            ToastUtils.l(a.b(this.a), R.string.tips_disband_room_new_notify);
            goto L60
        L51:
            if (r116.mode != 1) goto L53;
            r5 = true;
        L48:
            r116 = null;
            goto L49
        L29:
            r20 = null;
        L25:
            r18 = null;
            goto L26
        L14:
            r3 = null;
            goto L15
        }
    }

    public a(@NotNull Context r2, @NotNull m r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "channelController");
        this.a = r2;
        this.b = r3;
        this.c = "ChannelTipsManager";
        this.e = -1;
        this.f = -1;
    }

    public static final /* synthetic */ m a(a r0) {
        return r0.b;
    }

    public static final /* synthetic */ Context b(a r0) {
        return r0.a;
    }

    public static final /* synthetic */ int c(a r0) {
        return r0.f;
    }

    public static final /* synthetic */ int d(a r0) {
        return r0.e;
    }

    public static final /* synthetic */ String e(a r0) {
        return r0.c;
    }

    public static final /* synthetic */ void f(a r0, int r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void g(a r0, int r1) {
        r0.e = r1;
    }

    public final void h() {
        this.e = -1;
        this.f = -1;
        if (this.d != null) goto L10;
        this.d = new C1415a(this);
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L11;
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) r0.U(com.yy.hiyo.channel.base.l.class);
        if (r1 == null) goto L12;
        r1.Cb(this.d);
        return;
    L12:
        return;
    L11:
        return;
    }

    public final void i() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) r0.U(com.yy.hiyo.channel.base.l.class);
        if (r1 == null) goto L7;
        r1.Fl(this.d);
    L7:
        this.d = null;
    }
}
