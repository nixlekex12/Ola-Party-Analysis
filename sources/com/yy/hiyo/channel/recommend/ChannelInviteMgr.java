package com.yy.hiyo.channel.recommend;

import com.live.party.R;
import com.yy.appbase.account.b;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.recommend.bean.c;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ChannelInviteMgr {

    @NotNull
    public static final ChannelInviteMgr a = null;
    private static int b;
    private static boolean c;

    public static final class a implements t {
        final /* synthetic */ Function1<String, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super String, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
            Function1<String, Unit> r3 = this.a;
            String r4 = x0.k(R.string.channel_invite_msg_3);
            Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.channel_invite_msg_3)");
            r3.invoke(r4);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r2) {
            Intrinsics.checkNotNullParameter(r2, "userInfo");
            if (r2.get(0).sex != 0) goto L5;
            String r3 = x0.k(R.string.channel_invite_msg_4);
            String r0 = "getString(R.string.channel_invite_msg_4)";
        L6:
            Intrinsics.checkNotNullExpressionValue(r3, r0);
            this.a.invoke(r3);
            return;
        L5:
            r3 = x0.k(R.string.channel_invite_msg_3);
            r0 = "getString(R.string.channel_invite_msg_3)";
            goto L6
        }
    }

    static {
        a = new ChannelInviteMgr();
    }

    private ChannelInviteMgr() {
    }

    public static final /* synthetic */ void a(boolean r0) {
        c = r0;
    }

    private final void b(c r7, Function1<? super String, Unit> r8) {
        int r0 = Random.Default.nextInt(3);
        if (r0 == 0) goto L14;
        if (r0 != 1) goto L6;
        String r9 = x0.k(R.string.channel_invite_msg_2);
        Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string.channel_invite_msg_2)");
    L16:
        r8.invoke(r9);
        return;
    L6:
        if (r0 == 2) goto L8;
        r9 = x0.l(R.string.channel_invite_msg_1, new Object[]{r7.getOwnerNick()});
    L15:
        Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string.chann…msg_1, channel.ownerNick)");
        goto L16
    L8:
        long r1 = b.n();
        g0 r10 = (g0) ServiceManagerProxy.getService(g0.class);
        if (r1 <= 0) goto L12;
        if (r10 == null) goto L12;
        r10.EB(r1, new a(r8));
    L12:
        x0.k(R.string.channel_invite_msg_3);
        return;
    L14:
        r9 = x0.l(R.string.channel_invite_msg_1, new Object[]{r7.getOwnerNick()});
        goto L15
    }

    private final int c() {
        return 2;
    }

    private final boolean d() {
        if (c() != 0) goto L7;
        m.l("ChannelInviteMgr", "AB配置为关，不展示", new Object[0]);
        return false;
    L7:
        if (c == false) goto L10;
        m.l("ChannelInviteMgr", "当次生命周期是否已通知过，不展示", new Object[0]);
        return false;
    L10:
        int r0 = b + 1;
        b = r0;
        if (r0 > c()) goto L14;
        m.l("ChannelInviteMgr", "showedTimes = " + b + "，requireTimes > " + c() + "，不展示", new Object[0]);
        return false;
    L14:
        m.l("ChannelInviteMgr", "showedTimes = " + b, new Object[0]);
        if (d1.l("key_channel_toast_show_with_noclick_times", 0) <= 3) goto L18;
        m.l("ChannelInviteMgr", "已连续超过3次未点击通知，不展示", new Object[0]);
        return false;
    L18:
        return true;
    }

    @JvmStatic
    public static final void e() {
        a.g();
        c = true;
    }

    private final void g() {
        b = 0;
        d1.w("key_channel_toast_show_with_noclick_times", 0);
    }

    private final void h(final c r2) {
        b(r2, new ChannelInviteMgr$sendInviteNotify$1(r2));
    }

    public final void f(@Nullable c r3) {
        if (r3 != null) goto L5;
        m.l("ChannelInviteMgr", "未获取到数据，不展示", new Object[0]);
        return;
    L5:
        if (d() == false) goto L9;
        h(r3);
        return;
    }
}
